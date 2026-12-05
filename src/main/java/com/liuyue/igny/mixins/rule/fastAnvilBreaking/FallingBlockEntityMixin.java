package com.liuyue.igny.mixins.rule.fastAnvilBreaking;

import com.liuyue.igny.IGNYSettings;
import com.llamalad7.mixinextras.sugar.Local;
//?>= 1.21.2 ? import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(FallingBlockEntity.class)
public class FallingBlockEntityMixin {
    @Shadow
    private BlockState blockState;

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/item/FallingBlockEntity;discard()V", ordinal = 3))
    private void tick(CallbackInfo ci, @Local BlockPos blockPos) {
        FallingBlockEntity self = (FallingBlockEntity) (Object) this;
        if (IGNYSettings.FAST_ANVIL_BREAKING.value() && this.blockState.is(BlockTags.ANVIL)) {
            Level level = self.level();
            if (level.isClientSide()) return;
            BlockPos endPos = new BlockPos(blockPos.getX(), level.getMaxBuildHeight(), blockPos.getZ());
            List<FallingBlockEntity> fallingEntities = level.getEntitiesOfClass(
                    FallingBlockEntity.class,
                    new AABB(blockPos.getCenter(), endPos.getCenter()) //#replace >= 26.2 ? new AABB(Vec3.atCenterOf(blockPos), Vec3.atCenterOf(endPos))
            );
            for (FallingBlockEntity entity : fallingEntities) {
                BlockState entityState = entity.getBlockState();
                if (entityState.is(BlockTags.ANVIL)) {
                    entity.spawnAtLocation(entityState.getBlock()); //#replace >= 1.21.2 ? entity.spawnAtLocation((ServerLevel) level, entityState.getBlock());
                    entity.discard();
                }
            }
            int maxY = level.getMaxBuildHeight();
            int baseY = blockPos.getY();

            for (int y = 1; baseY + y <= maxY; y++) {
                BlockPos checkPos = blockPos.above(y);
                boolean foundSomething = false;
                BlockState upperState = level.getBlockState(checkPos);
                if (upperState.is(BlockTags.ANVIL)) {
                    level.destroyBlock(checkPos, true);
                    foundSomething = true;
                }
                if (!foundSomething && !FallingBlock.isFree(upperState)) {
                    break;
                }
            }
        }
    }
}
