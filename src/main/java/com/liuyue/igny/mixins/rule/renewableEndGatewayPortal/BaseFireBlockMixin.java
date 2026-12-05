package com.liuyue.igny.mixins.rule.renewableEndGatewayPortal;

import com.liuyue.igny.IGNYSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType; //#replace >= 26.2 ? import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
//?>= 26.2 ? import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?>= 1.21.2 ? import net.minecraft.world.entity.EntitySpawnReason;

@Mixin(BaseFireBlock.class)
public class BaseFireBlockMixin {
    @Inject(method = "onPlace", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canSurvive(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z"), cancellable = true)
    private static void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston, CallbackInfo ci) {
        if (IGNYSettings.RENEWABLE_END_GATEWAY_PORTAL.value()) {
            boolean canPlacePortal = level.getBlockState(pos.relative(Direction.NORTH)).is(Blocks.DRAGON_EGG)
                    && level.getBlockState(pos.relative(Direction.SOUTH)).is(Blocks.DRAGON_EGG)
                    && level.getBlockState(pos.relative(Direction.EAST)).is(Blocks.DRAGON_EGG)
                    && level.getBlockState(pos.relative(Direction.WEST)).is(Blocks.DRAGON_EGG);
            if (canPlacePortal) {
                level.setBlock(pos, Blocks.END_GATEWAY.defaultBlockState(), 3);
                //#if >= 1.21.2
                //#if >= 26.2
                //$$ LightningBolt lightningBolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
                //#else
                //$$ LightningBolt lightningBolt = EntityType.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
                //#endif
                //#else
                LightningBolt lightningBolt = EntityType.LIGHTNING_BOLT.create(level);
                //#endif
                if (lightningBolt != null) {
                    lightningBolt.moveTo(pos.getCenter()); //#replace >= 26.2 ? lightningBolt.snapTo(Vec3.atCenterOf(pos));
                    level.addFreshEntity(lightningBolt);
                }
                ci.cancel();
            }
        }
    }
}
