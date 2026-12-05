package com.liuyue.igny.mixins.rule.instantSpawnEnderDragon;

import com.google.common.collect.ImmutableList;
import com.liuyue.igny.IGNYSettings;
import com.liuyue.igny.utils.RuleUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
//#if >= 26.1
/*$$import net.minecraft.world.level.dimension.end.DragonRespawnStage;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import net.minecraft.world.level.levelgen.feature.EndSpikeFeature;$$*/
//#if < 26.3
//$$ import net.minecraft.world.level.levelgen.feature.configurations.EndSpikeConfiguration;
//#else
//$$ import java.util.Optional;
//#endif
//#else
import net.minecraft.world.level.dimension.end.DragonRespawnAnimation;
import net.minecraft.world.level.dimension.end.EndDragonFight;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.SpikeConfiguration;
//#endif
import net.minecraft.world.level.levelgen.feature.Feature; //?< 26.3
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Mixin(value = EndDragonFight.class, priority = 1100) //#replace >= 26.1 ? @Mixin(value = EnderDragonFight.class, priority = 1100)
public abstract class EndDragonFightMixin {

    @Shadow
    protected abstract void spawnExitPortal(boolean bl);

    @Shadow
    protected abstract EnderDragon createNewDragon();

    @Shadow
    private List<EndCrystal> respawnCrystals;

    @Shadow
    @Nullable
    private DragonRespawnAnimation respawnStage; //#replace >= 26.1 ? private DragonRespawnStage respawnStage;

    @Shadow
    private boolean dragonKilled;

    @Shadow
    @Nullable
    private UUID dragonUUID;

    @Shadow
    @Final
    private ServerLevel level;

    @Shadow
    private int respawnTime;

    @Shadow
    @Nullable
    protected abstract BlockPattern.BlockPatternMatch findExitPortal();

    @Shadow
    @Final
    private BlockPattern exitPortalPattern;

    @Inject(method = "respawnDragon", at = @At(value = "HEAD"), cancellable = true)
    private void respawnDragon(List<EndCrystal> list , CallbackInfo ci) {
        if (IGNYSettings.INSTANT_SPAWN_ENDER_DRAGON.value()) {
            EndDragonFight self = (EndDragonFight) (Object) this; //#replace >= 26.1 ? EnderDragonFight self = (EnderDragonFight) (Object) this;
            if (!this.dragonKilled || this.respawnStage != null) {
                return;
            }
            for(BlockPattern.BlockPatternMatch blockPatternMatch = this.findExitPortal(); blockPatternMatch != null; blockPatternMatch = this.findExitPortal()) {
                for(int i = 0; i < this.exitPortalPattern.getWidth(); ++i) {
                    for(int j = 0; j < this.exitPortalPattern.getHeight(); ++j) {
                        for(int k = 0; k < this.exitPortalPattern.getDepth(); ++k) {
                            BlockInWorld blockInWorld = blockPatternMatch.getBlock(i, j, k);
                            BlockState patternState = blockInWorld.getState();
                            if (patternState.is(Blocks.BEDROCK) || patternState.is(Blocks.END_PORTAL)) {
                                this.level.setBlockAndUpdate(blockInWorld.getPos(), Blocks.END_STONE.defaultBlockState());
                            }
                        }
                    }
                }
            }
            this.respawnTime = 0;
            this.spawnExitPortal(false);
            ci.cancel();
            if (list != null) {
                for (var crystal : list) {
                    crystal.setBeamTarget(null);
                    this.level.explode(crystal, crystal.getX(), crystal.getY(), crystal.getZ(), 6.0F, net.minecraft.world.level.Level.ExplosionInteraction.NONE);
                    crystal.discard();
                }
            }
            this.respawnCrystals = new ArrayList<>();
            Object preventRule = RuleUtil.getCarpetRulesValue("carpet-ams-addition", "preventEndSpikeRespawn");
            if (!preventRule.equals("true")) {
                List<SpikeFeature.EndSpike> spikes = SpikeFeature.getSpikesForLevel(this.level); //#replace >= 26.1 ? List<EndSpikeFeature.EndSpike> spikes = EndSpikeFeature.getSpikesForLevel(this.level);
                if (preventRule.equals("keepEndCrystal")) {
                    for (SpikeFeature.EndSpike spike : spikes) { //#replace >= 26.1 ? for (EndSpikeFeature.EndSpike spike : spikes) {
                        EndCrystal crystal = getEndCrystal(spike);
                        this.level.addFreshEntity(crystal);
                    }
                } else if (preventRule.equals("false")) {
                    RandomSource random = RandomSource.create();
                    for (SpikeFeature.EndSpike spike : spikes) { //#replace >= 26.1 ? for (EndSpikeFeature.EndSpike spike : spikes) {
                        for (BlockPos pos : BlockPos.betweenClosed(
                                new BlockPos(spike.getCenterX() - 10, spike.getHeight() - 10, spike.getCenterZ() - 10),
                                new BlockPos(spike.getCenterX() + 10, spike.getHeight() + 10, spike.getCenterZ() + 10)
                        )) {
                            this.level.removeBlock(pos, false);
                        }
                        int centerX = spike.getCenterX();
                        int centerZ = spike.getCenterZ();
                        //#if >= 26.3
                        //$$ EndSpikeFeature feature = new EndSpikeFeature(ImmutableList.of(spike), true, Optional.of(new BlockPos(0, 128, 0)));
                        //#elseif >= 26.1
                        //$$ EndSpikeConfiguration config = new EndSpikeConfiguration(true, ImmutableList.of(spike), BlockPos.ZERO);
                        //#else
                        SpikeConfiguration config = new SpikeConfiguration(true, ImmutableList.of(spike), BlockPos.ZERO);
                        //#endif
                        //#if >= 26.3
                        //$$ feature.place(
                        //#else
                        Feature.END_SPIKE.place(
                                config,
                                //#endif
                                this.level,
                                this.level.getChunkSource().getGenerator(),
                                random,
                                new BlockPos(centerX, 45, centerZ)
                        );
                    }
                }
            }
            EnderDragon dragon = this.createNewDragon();
            if (dragon != null) {
                this.dragonKilled = false;
                this.dragonUUID = dragon.getUUID();
            }
            self.resetSpikeCrystals();
        }
    }

    @Unique
    private @NotNull EndCrystal getEndCrystal(SpikeFeature.EndSpike spike) { //#replace >= 26.1 ? private @NotNull EndCrystal getEndCrystal(EndSpikeFeature.EndSpike spike) {
        BlockPos crystalPos = new BlockPos(spike.getCenterX(), spike.getHeight() + 1, spike.getCenterZ());
        EndCrystal crystal = new EndCrystal(
                this.level,
                crystalPos.getX() + 0.5,
                crystalPos.getY(),
                crystalPos.getZ() + 0.5
        );
        crystal.setShowBottom(false);
        crystal.setBeamTarget(new BlockPos(0, 128, 0));
        return crystal;
    }
}