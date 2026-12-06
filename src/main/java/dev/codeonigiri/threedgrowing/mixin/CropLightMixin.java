package dev.codeonigiri.threedgrowing.mixin;

import dev.codeonigiri.threedgrowing.PlantColumns;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.StemBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({CropBlock.class, StemBlock.class})
abstract class CropLightMixin {
    @Redirect(method = "randomTick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/server/level/ServerLevel;getRawBrightness(Lnet/minecraft/core/BlockPos;I)I"))
    private int threedgrowing$lightAtRoot(ServerLevel level, BlockPos pos, int skyDarken) {
        return level.getRawBrightness(PlantColumns.growthPosition(level, pos), skyDarken);
    }
}
