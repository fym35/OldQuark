package com.oldquark.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.oldquark.init.OldQuarkBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;

public class GlowshroomBlock extends BushBlock implements BonemealableBlock {

    public static final MapCodec<GlowshroomBlock> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(propertiesCodec()).apply(instance, GlowshroomBlock::new));

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return CODEC;
    }

    public GlowshroomBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(OldQuarkBlocks.GLOWCELIUM.get());
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos belowPos = pos.below();
        return mayPlaceOn(level.getBlockState(belowPos), level, belowPos);
    }

    @Override
    public BlockState updateShape(
            BlockState state,
            Direction direction,
            BlockState neighborState,
            LevelAccessor level,
            BlockPos pos,
            BlockPos neighborPos
    ) {
        if (direction == Direction.DOWN && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }

        return super.updateShape(
                state,
                direction,
                neighborState,
                level,
                pos,
                neighborPos
        );
    }

    /*
     * Bonemeal
     */

    @Override
    public boolean isValidBonemealTarget(
            LevelReader level,
            BlockPos pos,
            BlockState state
    ) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(
            net.minecraft.world.level.Level level,
            RandomSource random,
            BlockPos pos,
            BlockState state
    ) {
        // Same idea as vanilla mushrooms: bonemeal doesn't
        // necessarily succeed every single time.
        return random.nextFloat() < 0.4F;
    }

    @Override
    public void performBonemeal(
            ServerLevel level,
            RandomSource random,
            BlockPos pos,
            BlockState state
    ) {
        growLargeGlowshroom(level, pos, random);
    }

    private void growLargeGlowshroom(
            ServerLevel level,
            BlockPos pos,
            RandomSource random
    ) {
        int height = 5 + random.nextInt(3); // 5-7 blocks tall

        /*
         * Cap begins at the top of the stem.
         *
         * Shape:
         *
         *       BBB
         *     BBBBBBB
         *    BBBBBBBBB
         *    BBBBBBBBB
         *     BBBBBBB
         *        S
         *        S
         *        S
         *        S
         *
         * B = glowshroom_block
         * S = glowshroom_stem
         */

        BlockPos capCenter = pos.above(height - 1);

        // Make sure the entire mushroom has enough room.
        if (!hasRoom(level, pos, height)) {
            return;
        }

        // Remove the small glowshroom.
        level.removeBlock(pos, false);

        /*
         * Stem
         */
        for (int y = 0; y < height; y++) {
            BlockPos stemPos = pos.above(y);

            if (canReplace(level, stemPos)) {
                level.setBlock(
                        stemPos,
                        OldQuarkBlocks.GLOWSHROOM_STEM.get()
                                .defaultBlockState(),
                        3
                );
            }
        }

        /*
         * Lower cap layer.
         *
         * Radius 3 with rounded corners.
         */
        makeCapLayer(level, capCenter, 3, true);

        /*
         * Middle/top layer.
         */
        makeCapLayer(level, capCenter.above(), 3, true);

        /*
         * Rounded upper layer.
         */
        makeCapLayer(level, capCenter.above(2), 2, true);

        /*
         * Small crown.
         */
        makeCapLayer(level, capCenter.above(3), 1, false);
    }

    private void makeCapLayer(
            ServerLevel level,
            BlockPos center,
            int radius,
            boolean roundCorners
    ) {
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {

                /*
                 * Cut the extreme corners off so the cap isn't
                 * just a giant square.
                 */
                if (roundCorners
                        && Math.abs(x) == radius
                        && Math.abs(z) == radius) {
                    continue;
                }

                BlockPos target = center.offset(x, 0, z);

                if (canReplace(level, target)) {
                    level.setBlock(
                            target,
                            OldQuarkBlocks.GLOWSHROOM_BLOCK.get()
                                    .defaultBlockState(),
                            3
                    );
                }
            }
        }
    }

    private boolean hasRoom(
            ServerLevel level,
            BlockPos base,
            int height
    ) {
        /*
         * Check a 7x7 area around the future cap and the
         * complete stem height.
         */
        for (int y = 0; y <= height + 2; y++) {
            int radius;

            if (y < height - 1) {
                radius = 0;
            } else {
                radius = 3;
            }

            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    BlockPos checkPos = base.offset(x, y, z);

                    /*
                     * The original glowshroom itself is allowed.
                     */
                    if (checkPos.equals(base)) {
                        continue;
                    }

                    if (!canReplace(level, checkPos)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private boolean canReplace(
            ServerLevel level,
            BlockPos pos
    ) {
        BlockState state = level.getBlockState(pos);

        return state.isAir()
                || state.canBeReplaced();
    }
}