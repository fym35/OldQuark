package com.oldquark.world;

import com.oldquark.init.OldQuarkBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

public class OldQuarkConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUE_BLOSSOM_TREE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("oldquark", "blue_blossom_tree")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> LAVENDER_BLOSSOM_TREE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("oldquark", "lavender_blossom_tree")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_BLOSSOM_TREE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("oldquark", "orange_blossom_tree")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_BLOSSOM_TREE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("oldquark", "pink_blossom_tree")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_BLOSSOM_TREE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("oldquark", "red_blossom_tree")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_BLOSSOM_TREE =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("oldquark", "yellow_blossom_tree")
            );

    public static void bootstrap(
            BootstapContext<ConfiguredFeature<?, ?>> context
    ) {
        registerBlossomTree(context, BLUE_BLOSSOM_TREE, OldQuarkBlocks.BLUE_BLOSSOM_LEAVES.get());
        registerBlossomTree(context, LAVENDER_BLOSSOM_TREE, OldQuarkBlocks.LAVENDER_BLOSSOM_LEAVES.get());
        registerBlossomTree(context, ORANGE_BLOSSOM_TREE, OldQuarkBlocks.ORANGE_BLOSSOM_LEAVES.get());
        registerBlossomTree(context, PINK_BLOSSOM_TREE, OldQuarkBlocks.PINK_BLOSSOM_LEAVES.get());
        registerBlossomTree(context, RED_BLOSSOM_TREE, OldQuarkBlocks.RED_BLOSSOM_LEAVES.get());
        registerBlossomTree(context, YELLOW_BLOSSOM_TREE, OldQuarkBlocks.YELLOW_BLOSSOM_LEAVES.get());
    }

    private static void registerBlossomTree(
            BootstapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            net.minecraft.world.level.block.Block leaves
    ) {
        FeatureUtils.register(
                context,
                key,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.OAK_LOG),
                        new StraightTrunkPlacer(4, 2, 0),

                        BlockStateProvider.simple(leaves),
                        new BlobFoliagePlacer(
                                ConstantInt.of(2),
                                ConstantInt.of(0),
                                3
                        ),

                        new TwoLayersFeatureSize(1, 0, 1)
                )
                        .ignoreVines()
                        .build()
        );
    }

    private OldQuarkConfiguredFeatures() {
    }
}