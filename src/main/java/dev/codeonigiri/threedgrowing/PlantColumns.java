package dev.codeonigiri.threedgrowing;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.AttachedStemBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;

public final class PlantColumns {
    private static final TagKey<Block> STACKABLE = tag("stackable");
    private static final TagKey<Block> NON_STACKABLE = tag("non_stackable");

    private PlantColumns() {}

    public static boolean isCrop(BlockState state) {
        if (state.isAir() || !state.getFluidState().isEmpty() || state.is(NON_STACKABLE)) {
            return false;
        }

        return state.is(STACKABLE)
            || state.is(BlockTags.CROPS)
            || state.getBlock() instanceof CropBlock
            || state.getBlock() instanceof StemBlock
            || state.getBlock() instanceof AttachedStemBlock;
    }

    public static BlockPos root(BlockGetter level, BlockPos pos) {
        BlockPos root = pos;
        while (root.getY() > level.getMinBuildHeight() && isCrop(level.getBlockState(root.below()))) {
            root = root.below();
        }
        return root;
    }

    public static BlockPos growthPosition(BlockGetter level, BlockPos pos) {
        BlockPos root = root(level, pos);
        return !root.equals(pos) && isOnFarmland(level, root) ? root : pos;
    }

    public static boolean isOnFarmland(BlockGetter level, BlockPos root) {
        if (root.getY() <= level.getMinBuildHeight()) {
            return false;
        }

        BlockState soil = level.getBlockState(root.below());
        return soil.getBlock() instanceof FarmBlock || soil.is(Tags.Blocks.VILLAGER_FARMLANDS);
    }

    private static TagKey<Block> tag(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ThreeDGrowing.MOD_ID, path));
    }
}
