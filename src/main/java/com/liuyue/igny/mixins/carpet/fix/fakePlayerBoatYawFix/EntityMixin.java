package com.liuyue.igny.mixins.carpet.fix.fakePlayerBoatYawFix;

//#if < 1.21.11
import carpet.patches.EntityPlayerMPFake;
import com.liuyue.igny.IGNYSettings;
import net.minecraft.world.entity.vehicle.Boat;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//#endif

import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.world.entity.Entity;

@Mixin(Entity.class)
public class EntityMixin {
    //#if < 1.21.11
    //#if >= 1.21.9
    /*$$@Inject(method = "startRiding(Lnet/minecraft/world/entity/Entity;ZZ)Z",at= @At(value = "RETURN"))
    private void startRiding(Entity entity, boolean bl, boolean bl2, CallbackInfoReturnable<Boolean> cir) {$$*/
    //#else
    @Inject(method = "startRiding(Lnet/minecraft/world/entity/Entity;Z)Z",at= @At(value = "RETURN"))
    private void startRiding(Entity entity, boolean bl, CallbackInfoReturnable<Boolean> cir) {
    //#endif
        if (IGNYSettings.FAKE_PLAYER_BOAT_YAW_FIX.value() && cir.getReturnValueZ()) {
            Entity self = (Entity) (Object) this;
            if (self instanceof EntityPlayerMPFake && entity instanceof Boat) {
                float yRot = entity.getYRot();
                self.setYRot(yRot);
                self.setYHeadRot(yRot);
            }
        }
    }
    //#endif
}
