package com.liuyue.igny.mixins.easterEgg;

import com.liuyue.igny.manager.EasterEggDataManager;
import com.liuyue.igny.utils.FestivalUtil;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.joml.Vector2d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.HashMap;
import java.util.Map;

//?>= 1.21.10 ? import net.minecraft.client.input.MouseButtonEvent;
//#if >= 26.1
//$$ import net.minecraft.client.gui.GuiGraphicsExtractor;
//#elseif > 1.19.4
import net.minecraft.client.gui.GuiGraphics;
//#else
//$$ import com.mojang.blaze3d.vertex.PoseStack;
//#endif

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    protected TitleScreenMixin(Component title) { super(title); }

    @Unique private static boolean isPrankFinishedPermanently = false;

    @Unique private final Map<AbstractWidget, Vector2d> originalPos = new HashMap<>();
    @Unique private final Map<AbstractWidget, Vector2d> currentPos = new HashMap<>();
    @Unique private final Map<AbstractWidget, Vector2d> velocity = new HashMap<>();
    @Unique private Button surrenderButton;

    @Unique private boolean isAprilFoolsActive = false;
    @Unique private double totalFleeDistance = 0;
    @Unique private int idleTicks = 0;
    @Unique private double lastMouseX = -1, lastMouseY = -1;

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo ci) {
        if (isPrankFinishedPermanently || !EasterEggDataManager.INSTANCE.isAprilFoolsActive()) return;

        if (!FestivalUtil.isAprilFoolsDay()) {
            isAprilFoolsActive = false;
            return;
        }

        isAprilFoolsActive = true;
        originalPos.clear();
        currentPos.clear();
        velocity.clear();
        totalFleeDistance = 0;
        idleTicks = 0;

        for (Renderable renderable : ((ScreenAccessor) this).getRenderalbe()) {
            if (renderable instanceof AbstractWidget widget) {
                Vector2d pos = new Vector2d(widget.getX(), widget.getY());
                originalPos.put(widget, new Vector2d(pos));
                currentPos.put(widget, new Vector2d(pos));
                velocity.put(widget, new Vector2d(0, 0));
            }
        }

        this.surrenderButton = Button.builder(Component.translatable("menu.igny.surrender"), button -> this.stopThePrank())
                .bounds(this.width - 80 - 4, this.height - 32, 80, 20)
                .build();

        this.surrenderButton.visible = false; //#replace >= 26.4 ? this.surrenderButton.setVisible(false);
        this.addRenderableWidget(this.surrenderButton);
    }

    @Inject(method = "mouseClicked", at = @At("RETURN"))
    private void onButtonClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) //#replace >= 1.21.10 ? private void onButtonClicked(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir)
    {
        if (!isAprilFoolsActive || !cir.getReturnValueZ() || !EasterEggDataManager.INSTANCE.isAprilFoolsActive()) return;

        for (Renderable renderable : ((ScreenAccessor) this).getRenderalbe()) {
            if (renderable instanceof AbstractWidget widget && widget != surrenderButton) {
                if (widget.isMouseOver(mouseX, mouseY)) //#replace >= 1.21.10 ? if (widget.isMouseOver(event.x(), event.y()))
                {
                    String key = getTranslationKey(widget);
                    if ("menu.singleplayer".equals(key) || "menu.multiplayer".equals(key)) {
                        this.stopThePrank();
                        break;
                    }
                }
            }
        }
    }

    @Unique
    private void stopThePrank() {
        isAprilFoolsActive = false;
        isPrankFinishedPermanently = true;

        for (Renderable renderable : ((ScreenAccessor) this).getRenderalbe()) {
            if (renderable instanceof AbstractWidget widget && originalPos.containsKey(widget)) {
                Vector2d orig = originalPos.get(widget);
                if (orig == null) continue;
                widget.setX((int) Math.round(orig.x));
                widget.setY((int) Math.round(orig.y));
            }
        }

        if (this.surrenderButton != null) {
            this.removeWidget(this.surrenderButton);
            this.surrenderButton = null;
        }
    }

    @Unique private static final double MAX_SPEED = 16.0;
    @Unique private static final double PUSH_RADIUS = 35.0;
    @Unique private static final double PUSH_STRENGTH = 16.0;
    @Unique private static final double IDLE_DISTANCE_SCALE = 15000.0;
    @Unique private static final int IDLE_TICKS_THRESHOLD = 100;

    @Inject(method = "render", at = @At("HEAD")) //#replace >= 26.1 ? @Inject(method = "extractRenderState", at = @At("HEAD"))
    //#if >= 26.4
    //$$ private void applyPhysics(GuiGraphicsExtractor graphics, CallbackInfo ci)
    //#elseif >= 26.1
    //$$ private void applyPhysics(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci)
    //#elseif > 1.19.4
    private void applyPhysics(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci)
    //#else
    //$$ private void applyPhysics(PoseStack poseStack, int mouseX, int mouseY, float partialTick, CallbackInfo ci)
    //#endif
    {
        if (!isAprilFoolsActive || !EasterEggDataManager.INSTANCE.isAprilFoolsActive()) return;

        //#if >= 26.4
        /*$$ net.minecraft.client.MouseHandler mouseHandler = net.minecraft.client.Minecraft.getInstance().mouseHandler;
        com.mojang.blaze3d.platform.Window window = net.minecraft.client.Minecraft.getInstance().getWindow();
        double mouseX = mouseHandler.getScaledXPos(window);
        double mouseY = mouseHandler.getScaledYPos(window);$$*/
        //#endif

        if (Math.abs(mouseX - lastMouseX) < 0.01 && Math.abs(mouseY - lastMouseY) < 0.01) {
            idleTicks++;
        } else {
            idleTicks = 0;
            lastMouseX = mouseX;
            lastMouseY = mouseY;
        }

        for (Renderable renderable : ((ScreenAccessor) this).getRenderalbe()) {
            if (!(renderable instanceof AbstractWidget widget) || widget == surrenderButton) continue;

            String key = getTranslationKey(widget);
            if (!("menu.singleplayer".equals(key) || "menu.multiplayer".equals(key))) continue;

            Vector2d pos = currentPos.get(widget);
            if (pos == null) continue;
            Vector2d vel = velocity.get(widget);

            double width = widget.getWidth();
            double height = widget.getHeight();
            double closestX = Math.max(pos.x, Math.min(mouseX, pos.x + width));
            double closestY = Math.max(pos.y, Math.min(mouseY, pos.y + height));
            double dxToRect = mouseX - closestX;
            double dyToRect = mouseY - closestY;
            double distanceSq = dxToRect * dxToRect + dyToRect * dyToRect;

            Vector2d acc = new Vector2d(0, 0);
            double difficulty = 1.0 / (1.0 + Math.pow(totalFleeDistance / IDLE_DISTANCE_SCALE, 2)) + 0.15;
            double radius = PUSH_RADIUS;
            if (distanceSq < radius * radius) {
                double distance = Math.sqrt(distanceSq);
                double centerX = pos.x + (width / 2.0);
                double centerY = pos.y + (height / 2.0);
                double dirX = mouseX - centerX;
                double dirY = mouseY - centerY;
                double dirDist = Math.sqrt(dirX * dirX + dirY * dirY);

                double safeDirDist = Math.max(dirDist, 1.0);
                double falloff = 1.0 - (distance / radius);
                double strength = PUSH_STRENGTH * difficulty;

                acc.x = -(dirX / safeDirDist) * strength * falloff;
                acc.y = -(dirY / safeDirDist) * strength * falloff;

                if (distance < 0.1) {
                    acc.x += (Math.random() - 0.5) * 10;
                    acc.y += (Math.random() - 0.5) * 10;
                }
            }

            if (idleTicks > IDLE_TICKS_THRESHOLD) {
                Vector2d orig = originalPos.get(widget);
                double distToOrig = pos.distance(orig);
                double fleeRadius = radius + 20.0;
                if (distanceSq < fleeRadius * fleeRadius) {
                    idleTicks = 0;
                } else if (distToOrig > 0.1) {
                    if (distToOrig < 0.5 && vel.length() < 0.1) {
                        pos.set(orig.x, orig.y);
                        vel.set(0, 0);
                    } else {
                        acc.x += (orig.x - pos.x) * 0.06;
                        acc.y += (orig.y - pos.y) * 0.06;
                    }
                }
            }

            vel.x = vel.x * 0.78 + acc.x;
            vel.y = vel.y * 0.78 + acc.y;

            double maxSpeed = MAX_SPEED;
            if (vel.length() > maxSpeed) vel.normalize().mul(maxSpeed);

            pos.x += vel.x;
            pos.y += vel.y;

            if (pos.x < -width) pos.x = this.width;
            else if (pos.x > this.width) pos.x = -width;
            if (pos.y < -height) pos.y = this.height;
            else if (pos.y > this.height) pos.y = -height;

            widget.setX((int) Math.round(pos.x));
            widget.setY((int) Math.round(pos.y));
            totalFleeDistance += vel.length();
            if (this.surrenderButton != null && !this.surrenderButton.visible && totalFleeDistance > 1.0) //#replace >= 26.4 ? if (this.surrenderButton != null && !this.surrenderButton.isVisible() && totalFleeDistance > 1.0)
            {
                this.surrenderButton.visible = true; //#replace >= 26.4 ? this.surrenderButton.setVisible(true);
            }
        }
    }

    @Unique
    private String getTranslationKey(AbstractWidget widget) {
        if (widget.getMessage().getContents() instanceof TranslatableContents tc) {
            return tc.getKey();
        }
        return "";
    }
}