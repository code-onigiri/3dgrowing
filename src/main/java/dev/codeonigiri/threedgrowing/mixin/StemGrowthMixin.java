package dev.codeonigiri.threedgrowing.mixin;

import dev.codeonigiri.threedgrowing.PlantColumns;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(StemBlock.class)
abstract class StemGrowthMixin {
    @Redirect(method = "randomTick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/server/level/ServerLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState threedgrowing$fruitSoil(ServerLevel level, BlockPos soilPos,
            BlockState stem, ServerLevel tickLevel, BlockPos stemPos, RandomSource random) {
        int groundY = PlantColumns.growthPosition(tickLevel, stemPos).getY() - 1;
        return level.getBlockState(soilPos.atY(groundY));
    }
}
