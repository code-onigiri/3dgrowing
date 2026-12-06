package dev.codeonigiri.threedgrowing.mixin;

import dev.codeonigiri.threedgrowing.PlantColumns;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(CropBlock.class)
abstract class CropGrowthMixin {
    @ModifyVariable(method = "getGrowthSpeed", at = @At("HEAD"), argsOnly = true)
    private static BlockPos threedgrowing$growthAtRoot(BlockPos pos, BlockState state, BlockGetter level) {
        return PlantColumns.growthPosition(level, pos);
    }
}
