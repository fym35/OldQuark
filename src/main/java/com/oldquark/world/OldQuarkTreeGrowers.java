package com.oldquark.world;

import com.oldquark.world.OldQuarkConfiguredFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import java.util.Optional;

/**
 * Blossom tree growers for use with {@link net.minecraft.world.level.block.SaplingBlock}.
 *
 * <p>In 1.21.1 {@code TreeGrower} is a final class (no longer an extendable
 * {@code AbstractTreeGrower}), so each tree is a static instance instead of a subclass.</p>
 */
public class OldQuarkTreeGrowers {
    public static final TreeGrower BLUE_BLOSSOM = grower("blue_blossom", OldQuarkConfiguredFeatures.BLUE_BLOSSOM_TREE);
    public static final TreeGrower LAVENDER_BLOSSOM = grower("lavender_blossom", OldQuarkConfiguredFeatures.LAVENDER_BLOSSOM_TREE);
    public static final TreeGrower ORANGE_BLOSSOM = grower("orange_blossom", OldQuarkConfiguredFeatures.ORANGE_BLOSSOM_TREE);
    public static final TreeGrower PINK_BLOSSOM = grower("pink_blossom", OldQuarkConfiguredFeatures.PINK_BLOSSOM_TREE);
    public static final TreeGrower RED_BLOSSOM = grower("red_blossom", OldQuarkConfiguredFeatures.RED_BLOSSOM_TREE);
    public static final TreeGrower YELLOW_BLOSSOM = grower("yellow_blossom", OldQuarkConfiguredFeatures.YELLOW_BLOSSOM_TREE);

    private static TreeGrower grower(String name, ResourceKey<ConfiguredFeature<?, ?>> tree) {
        return new TreeGrower(name, Optional.empty(), Optional.of(tree), Optional.empty());
    }

    private OldQuarkTreeGrowers() {
    }
}
