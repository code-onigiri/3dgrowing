package dev.codeonigiri.threedgrowing.mixin;

import dev.codeonigiri.threedgrowing.PlantColumns;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
abstract class PlantStateMixin {
    @Inject(method = "getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/shapes/VoxelShape;",
        at = @At("HEAD"), cancellable = true)
    private void threedgrowing$cachedCollision(BlockGetter level, BlockPos pos, CallbackInfoReturnable<VoxelShape> result) {
        if (PlantColumns.isCrop(threedgrowing$self()) && PlantColumns.isOnFarmland(level, PlantColumns.root(level, pos))) {
            result.setReturnValue(threedgrowing$self().getShape(level, pos));
        }
    }

    @Inject(method = "getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;",
        at = @At("HEAD"), cancellable = true)
    private void threedgrowing$entityCollision(BlockGetter level, BlockPos pos, CollisionContext context,
            CallbackInfoReturnable<VoxelShape> result) {
        if (PlantColumns.isCrop(threedgrowing$self()) && PlantColumns.isOnFarmland(level, PlantColumns.root(level, pos))) {
            result.setReturnValue(threedgrowing$self().getShape(level, pos, context));
        }
    }

    @Inject(method = "canBeReplaced(Lnet/minecraft/world/item/context/BlockPlaceContext;)Z", at = @At("HEAD"), cancellable = true)
    private void threedgrowing$placeAbove(BlockPlaceContext context, CallbackInfoReturnable<Boolean> result) {
        if (context.getClickedFace() == Direction.UP
                && context.getItemInHand().getItem() instanceof BlockItem item
                && PlantColumns.isCrop(item.getBlock().defaultBlockState())
                && PlantColumns.isCrop(threedgrowing$self())) {
            result.setReturnValue(false);
        }
    }

    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    private void threedgrowing$surviveAtRoot(LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> result) {
        if (PlantColumns.isCrop(threedgrowing$self())) {
            BlockPos root = PlantColumns.root(level, pos);
            if (!root.equals(pos) && PlantColumns.isOnFarmland(level, root)) {
                result.setReturnValue(threedgrowing$self().canSurvive(level, root));
            }
        }
    }

    @Inject(method = "onRemove", at = @At("TAIL"))
    private void threedgrowing$breakColumn(Level level, BlockPos pos, BlockState replacement, boolean moving, CallbackInfo callback) {
        if (level.isClientSide || !PlantColumns.isCrop(threedgrowing$self()) || PlantColumns.isCrop(replacement)) {
            return;
        }

        // Start at the top so removing a segment cannot recursively remove the column above it.
        BlockPos top = pos;
        while (!level.isOutsideBuildHeight(top.above()) && PlantColumns.isCrop(level.getBlockState(top.above()))) {
            top = top.above();
        }
        for (BlockPos segment = top; segment.getY() > pos.getY(); segment = segment.below()) {
            if (PlantColumns.isCrop(level.getBlockState(segment))) {
                level.destroyBlock(segment, true);
            }
        }
    }

    @Unique
    private BlockState threedgrowing$self() {
        return (BlockState) (Object) this;
    }
}
