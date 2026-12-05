package com.liuyue.igny.mixins.rule.linkableEnderChest;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DropperBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.liuyue.igny.utils.interfaces.linkableEnderChest.LinkedEnderChest;

@Mixin(DropperBlock.class) //#replace >= 26.1 ? @Mixin(com.liuyue.igny.utils.compat.DummyClass.class)
public class DropperBlockMixin {
    //#if < 26.1
    @Shadow
    @Final
    private static DispenseItemBehavior DISPENSE_BEHAVIOUR;

    @Inject(method = "dispenseFrom", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/HopperBlockEntity;getContainerAt(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/Container;", shift = At.Shift.AFTER), cancellable = true)
    private void getContainerAt(ServerLevel level, BlockState state, BlockPos pos, CallbackInfo ci, @Local(ordinal = 0) ItemStack itemStack, @Local BlockSource blockSource, @Local int slot, @Local DispenserBlockEntity blockEntity, @Local Direction direction) {
        if (level.getBlockEntity(pos.relative(direction)) instanceof LinkedEnderChest chest && !chest.igny$isLinked()) {
            blockEntity.setItem(slot, DISPENSE_BEHAVIOUR.dispense(blockSource, itemStack));
            ci.cancel();
        }
    }
    //#endif
}
