package com.oldquark.init;

import com.oldquark.block.GlowshroomBlock;
import com.oldquark.world.tree.BlueBlossomTreeGrower;
import com.oldquark.world.tree.LavenderBlossomTreeGrower;
import com.oldquark.world.tree.OrangeBlossomTreeGrower;
import com.oldquark.world.tree.PinkBlossomTreeGrower;
import com.oldquark.world.tree.RedBlossomTreeGrower;
import com.oldquark.world.tree.YellowBlossomTreeGrower;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OldQuarkBlocks {
    private static <T extends Block> RegistryObject<Item> fromBlock(RegistryObject<T> block) {
        return ITEMS.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static RegistryObject<Block> wallOf(RegistryObject<Block> parent) {
        return BLOCKS.register(parent.getId().getPath() + "_wall",
                () -> new WallBlock(BlockBehaviour.Properties.copy(parent.get())));
    }

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, "oldquark");

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "oldquark");

    public static final RegistryObject<Block> ANDESITE_PAVEMENT = BLOCKS.register("andesite_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BAMBOO_BLOCK = BLOCKS.register("bamboo_block", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> BASALT_BRICKS = BLOCKS.register("basalt_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT_BRICKS_SLAB = BLOCKS.register("basalt_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT_BRICKS_STAIRS = BLOCKS.register("basalt_bricks_stairs", () -> new StairBlock(BASALT_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT = BLOCKS.register("basalt", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT_PAVEMENT = BLOCKS.register("basalt_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT_PILLAR = BLOCKS.register("basalt_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT_SLAB = BLOCKS.register("basalt_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BASALT_STAIRS = BLOCKS.register("basalt_stairs", () -> new StairBlock(BASALT.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> BIOTITE_BLOCK = BLOCKS.register("biotite_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BIOTITE_BLOCK_SLAB = BLOCKS.register("biotite_block_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BIOTITE_BLOCK_STAIRS = BLOCKS.register("biotite_block_stairs", () -> new StairBlock(BIOTITE_BLOCK.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BIOTITE_BRICKS = BLOCKS.register("biotite_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BIOTITE_ORE = BLOCKS.register("biotite_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F)));
    public static final RegistryObject<Block> BIOTITE_PILLAR = BLOCKS.register("biotite_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> BLUE_BLOSSOM_LEAVES = BLOCKS.register("blue_blossom_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> BLUE_BLOSSOM_SAPLING = BLOCKS.register("blue_blossom_sapling", () -> new SaplingBlock(new BlueBlossomTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> BLUE_SLIME_BLOCK = BLOCKS.register("blue_slime_block", () -> new SlimeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.0F).noOcclusion()));

    public static final RegistryObject<Block> BRIMSTONE_BRICKS = BLOCKS.register("brimstone_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BRIMSTONE_BRICKS_SLAB = BLOCKS.register("brimstone_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BRIMSTONE_BRICKS_STAIRS = BLOCKS.register("brimstone_bricks_stairs", () -> new StairBlock(BRIMSTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BRIMSTONE = BLOCKS.register("brimstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BRIMSTONE_SLAB = BLOCKS.register("brimstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> BRIMSTONE_STAIRS = BLOCKS.register("brimstone_stairs", () -> new StairBlock(BRIMSTONE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> CHARRED_NETHER_BRICKS = BLOCKS.register("charred_nether_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> CHARRED_NETHER_BRICKS_SLAB = BLOCKS.register("charred_nether_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> CHARRED_NETHER_BRICKS_STAIRS = BLOCKS.register("charred_nether_bricks_stairs", () -> new StairBlock(CHARRED_NETHER_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> CHISELED_BIOTITE_BLOCK = BLOCKS.register("chiseled_biotite_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> CHISELED_MARBLE_BRICKS = BLOCKS.register("chiseled_marble_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> CHISELED_SLATE_BRICKS = BLOCKS.register("chiseled_slate_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> COBBEDSTONE = BLOCKS.register("cobbedstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> COBBEDSTONE_SLAB = BLOCKS.register("cobbedstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> COBBEDSTONE_SLAB_TOP = BLOCKS.register("cobbedstone_slab_top", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> COBBEDSTONE_STAIRS_INNER = BLOCKS.register("cobbedstone_stairs_inner", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> COBBEDSTONE_STAIRS = BLOCKS.register("cobbedstone_stairs", () -> new StairBlock(COBBEDSTONE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> COBBEDSTONE_STAIRS_OUTER = BLOCKS.register("cobbedstone_stairs_outer", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> CYAN_SLIME_BLOCK = BLOCKS.register("cyan_slime_block", () -> new SlimeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.0F).noOcclusion()));

    public static final RegistryObject<Block> DARK_ELDER_PRISMARINE = BLOCKS.register("dark_elder_prismarine", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> DARK_ELDER_PRISMARINE_SLAB = BLOCKS.register("dark_elder_prismarine_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> DARK_ELDER_PRISMARINE_STAIRS = BLOCKS.register("dark_elder_prismarine_stairs", () -> new StairBlock(DARK_ELDER_PRISMARINE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> DIORITE_PAVEMENT = BLOCKS.register("diorite_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> ELDER_PRISMARINE_BRICKS = BLOCKS.register("elder_prismarine_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> ELDER_PRISMARINE_BRICKS_SLAB = BLOCKS.register("elder_prismarine_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> ELDER_PRISMARINE_BRICKS_STAIRS = BLOCKS.register("elder_prismarine_bricks_stairs", () -> new StairBlock(ELDER_PRISMARINE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> ELDER_PRISMARINE = BLOCKS.register("elder_prismarine", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> ELDER_PRISMARINE_SLAB = BLOCKS.register("elder_prismarine_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> ELDER_PRISMARINE_STAIRS = BLOCKS.register("elder_prismarine_stairs", () -> new StairBlock(ELDER_PRISMARINE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> ELDER_SEA_LANTERN = BLOCKS.register("elder_sea_lantern", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F).lightLevel(state -> 15)));

    public static final RegistryObject<Block> GLOWCELIUM = BLOCKS.register("glowcelium", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5F)));
    public static final RegistryObject<Block> GLOWSHROOM = BLOCKS.register("glowshroom", () -> new GlowshroomBlock(BlockBehaviour.Properties.copy(Blocks.BROWN_MUSHROOM).strength(0.2F).noOcclusion().noCollission().lightLevel(state -> 15)));
    public static final RegistryObject<Block> GLOWSHROOM_STEM = BLOCKS.register("glowshroom_stem", () -> new Block(BlockBehaviour.Properties.of().strength(0.35F).noOcclusion().lightLevel(state -> 15)));
    public static final RegistryObject<Block> GLOWSHROOM_BLOCK = BLOCKS.register("glowshroom_block", () -> new Block(BlockBehaviour.Properties.of().strength(0.35F).noOcclusion().lightLevel(state -> 15)));
    public static final RegistryObject<Block> GRANITE_PAVEMENT = BLOCKS.register("granite_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> LAVENDER_BLOSSOM_LEAVES = BLOCKS.register("lavender_blossom_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> LAVENDER_BLOSSOM_SAPLING = BLOCKS.register("lavender_blossom_sapling", () -> new SaplingBlock(new LavenderBlossomTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> LIMESTONE_PAVEMENT = BLOCKS.register("limestone_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> MAGENTA_SLIME_BLOCK = BLOCKS.register("magenta_slime_block", () -> new SlimeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.0F).noOcclusion()));

    public static final RegistryObject<Block> MAGMA_BRICKS = BLOCKS.register("magma_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MAGMA_BRICKS_SLAB = BLOCKS.register("magma_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MAGMA_BRICKS_STAIRS = BLOCKS.register("magma_bricks_stairs", () -> new StairBlock(MAGMA_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> MARBLE_BRICKS = BLOCKS.register("marble_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE_BRICKS_SLAB = BLOCKS.register("marble_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE_BRICKS_STAIRS = BLOCKS.register("marble_bricks_stairs", () -> new StairBlock(MARBLE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE = BLOCKS.register("marble", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE_PAVEMENT = BLOCKS.register("marble_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE_PILLAR = BLOCKS.register("marble_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE_SLAB = BLOCKS.register("marble_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> MARBLE_STAIRS = BLOCKS.register("marble_stairs", () -> new StairBlock(MARBLE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> ORANGE_BLOSSOM_LEAVES = BLOCKS.register("orange_blossom_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> ORANGE_BLOSSOM_SAPLING = BLOCKS.register("orange_blossom_sapling", () -> new SaplingBlock(new OrangeBlossomTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> PALLET = BLOCKS.register("pallet", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F).noOcclusion().noCollission()));

    public static final RegistryObject<Block> PINK_BLOSSOM_LEAVES = BLOCKS.register("pink_blossom_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> PINK_BLOSSOM_SAPLING = BLOCKS.register("pink_blossom_sapling", () -> new SaplingBlock(new PinkBlossomTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> POLISHED_BASALT = BLOCKS.register("polished_basalt", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> POLISHED_BASALT_SLAB = BLOCKS.register("polished_basalt_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> POLISHED_BASALT_STAIRS = BLOCKS.register("polished_basalt_stairs", () -> new StairBlock(POLISHED_BASALT.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> POLISHED_MARBLE = BLOCKS.register("polished_marble", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> POLISHED_MARBLE_SLAB = BLOCKS.register("polished_marble_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> POLISHED_MARBLE_STAIRS = BLOCKS.register("polished_marble_stairs", () -> new StairBlock(POLISHED_MARBLE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> POLISHED_SLATE = BLOCKS.register("polished_slate", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> POLISHED_SLATE_SLAB = BLOCKS.register("polished_slate_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> RED_BLOSSOM_LEAVES = BLOCKS.register("red_blossom_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> RED_BLOSSOM_SAPLING = BLOCKS.register("red_blossom_sapling", () -> new SaplingBlock(new RedBlossomTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> RED_SLIME_BLOCK = BLOCKS.register("red_slime_block", () -> new SlimeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.0F).noOcclusion()));

    public static final RegistryObject<Block> SANDY_BRICKS = BLOCKS.register("sandy_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SANDY_BRICKS_SLAB = BLOCKS.register("sandy_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SANDY_BRICKS_STAIRS = BLOCKS.register("sandy_bricks_stairs", () -> new StairBlock(SANDY_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> SHALLOW_DIRT = BLOCKS.register("shallow_dirt", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.5F)));

    public static final RegistryObject<Block> SLATE_BRICKS = BLOCKS.register("slate_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE_BRICKS_SLAB = BLOCKS.register("slate_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE_BRICKS_STAIRS = BLOCKS.register("slate_bricks_stairs", () -> new StairBlock(SLATE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE = BLOCKS.register("slate", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE_PAVEMENT = BLOCKS.register("slate_pavement", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE_PILLAR = BLOCKS.register("slate_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE_SLAB = BLOCKS.register("slate_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SLATE_STAIRS = BLOCKS.register("slate_stairs", () -> new StairBlock(SLATE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> SMOOTH_BIOTITE = BLOCKS.register("smooth_biotite", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SMOOTH_BIOTITE_SLAB = BLOCKS.register("smooth_biotite_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SMOOTH_BIOTITE_STAIRS = BLOCKS.register("smooth_biotite_stairs", () -> new StairBlock(SMOOTH_BIOTITE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> SNOW_BRICKS = BLOCKS.register("snow_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SNOW_BRICKS_SLAB = BLOCKS.register("snow_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> SNOW_BRICKS_STAIRS = BLOCKS.register("snow_bricks_stairs", () -> new StairBlock(SNOW_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> TWISTED_BLACKSTONE_BRICKS = BLOCKS.register("twisted_blackstone_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> TWISTED_BLACKSTONE_BRICKS_SLAB = BLOCKS.register("twisted_blackstone_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> TWISTED_BLACKSTONE_BRICKS_STAIRS = BLOCKS.register("twisted_blackstone_bricks_stairs", () -> new StairBlock(TWISTED_BLACKSTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> VANILLA_BASALT_BRICKS = BLOCKS.register("vanilla_basalt_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> VANILLA_BASALT_BRICKS_SLAB = BLOCKS.register("vanilla_basalt_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> VANILLA_BASALT_BRICKS_STAIRS = BLOCKS.register("vanilla_basalt_bricks_stairs", () -> new StairBlock(VANILLA_BASALT_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> WEEPING_BLACKSTONE_BRICKS = BLOCKS.register("weeping_blackstone_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> WEEPING_BLACKSTONE_BRICKS_SLAB = BLOCKS.register("weeping_blackstone_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> WEEPING_BLACKSTONE_BRICKS_STAIRS = BLOCKS.register("weeping_blackstone_bricks_stairs", () -> new StairBlock(WEEPING_BLACKSTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F)));

    public static final RegistryObject<Block> YELLOW_BLOSSOM_LEAVES = BLOCKS.register("yellow_blossom_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> YELLOW_BLOSSOM_SAPLING = BLOCKS.register("yellow_blossom_sapling", () -> new SaplingBlock(new YellowBlossomTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> YELLOW_SLIME_BLOCK = BLOCKS.register("yellow_slime_block", () -> new SlimeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.0F).noOcclusion()));

    /*
     * Walls
     */
    public static final RegistryObject<Block> BASALT_BRICKS_WALL = wallOf(BASALT_BRICKS);
    public static final RegistryObject<Block> BASALT_WALL = wallOf(BASALT);
    public static final RegistryObject<Block> BASALT_PILLAR_WALL = wallOf(BASALT_PILLAR);
    public static final RegistryObject<Block> BIOTITE_BLOCK_WALL = wallOf(BIOTITE_BLOCK);
    public static final RegistryObject<Block> BIOTITE_BRICKS_WALL = wallOf(BIOTITE_BRICKS);
    public static final RegistryObject<Block> BIOTITE_PILLAR_WALL = wallOf(BIOTITE_PILLAR);
    public static final RegistryObject<Block> BRIMSTONE_BRICKS_WALL = wallOf(BRIMSTONE_BRICKS);
    public static final RegistryObject<Block> BRIMSTONE_WALL = wallOf(BRIMSTONE);
    public static final RegistryObject<Block> CHARRED_NETHER_BRICKS_WALL = wallOf(CHARRED_NETHER_BRICKS);
    public static final RegistryObject<Block> CHISELED_BIOTITE_BLOCK_WALL = wallOf(CHISELED_BIOTITE_BLOCK);
    public static final RegistryObject<Block> CHISELED_MARBLE_BRICKS_WALL = wallOf(CHISELED_MARBLE_BRICKS);
    public static final RegistryObject<Block> CHISELED_SLATE_BRICKS_WALL = wallOf(CHISELED_SLATE_BRICKS);
    public static final RegistryObject<Block> COBBEDSTONE_WALL = wallOf(COBBEDSTONE);
    public static final RegistryObject<Block> DARK_ELDER_PRISMARINE_WALL = wallOf(DARK_ELDER_PRISMARINE);
    public static final RegistryObject<Block> ELDER_PRISMARINE_BRICKS_WALL = wallOf(ELDER_PRISMARINE_BRICKS);
    public static final RegistryObject<Block> ELDER_PRISMARINE_WALL = wallOf(ELDER_PRISMARINE);
    public static final RegistryObject<Block> MAGMA_BRICKS_WALL = wallOf(MAGMA_BRICKS);
    public static final RegistryObject<Block> MARBLE_BRICKS_WALL = wallOf(MARBLE_BRICKS);
    public static final RegistryObject<Block> MARBLE_WALL = wallOf(MARBLE);
    public static final RegistryObject<Block> MARBLE_PILLAR_WALL = wallOf(MARBLE_PILLAR);
    public static final RegistryObject<Block> POLISHED_BASALT_WALL = wallOf(POLISHED_BASALT);
    public static final RegistryObject<Block> POLISHED_MARBLE_WALL = wallOf(POLISHED_MARBLE);
    public static final RegistryObject<Block> POLISHED_SLATE_WALL = wallOf(POLISHED_SLATE);
    public static final RegistryObject<Block> SANDY_BRICKS_WALL = wallOf(SANDY_BRICKS);
    public static final RegistryObject<Block> SLATE_BRICKS_WALL = wallOf(SLATE_BRICKS);
    public static final RegistryObject<Block> SLATE_WALL = wallOf(SLATE);
    public static final RegistryObject<Block> SLATE_PILLAR_WALL = wallOf(SLATE_PILLAR);
    public static final RegistryObject<Block> SMOOTH_BIOTITE_WALL = wallOf(SMOOTH_BIOTITE);
    public static final RegistryObject<Block> SNOW_BRICKS_WALL = wallOf(SNOW_BRICKS);
    public static final RegistryObject<Block> TWISTED_BLACKSTONE_BRICKS_WALL = wallOf(TWISTED_BLACKSTONE_BRICKS);
    public static final RegistryObject<Block> VANILLA_BASALT_BRICKS_WALL = wallOf(VANILLA_BASALT_BRICKS);
    public static final RegistryObject<Block> WEEPING_BLACKSTONE_BRICKS_WALL = wallOf(WEEPING_BLACKSTONE_BRICKS);

    /*
     * Block items
     */
    public static final RegistryObject<Item> ANDESITE_PAVEMENT_ITEM = fromBlock(ANDESITE_PAVEMENT);

    public static final RegistryObject<Item> BAMBOO_BLOCK_ITEM = fromBlock(BAMBOO_BLOCK);

    public static final RegistryObject<Item> BASALT_BRICKS_ITEM = fromBlock(BASALT_BRICKS);
    public static final RegistryObject<Item> BASALT_BRICKS_SLAB_ITEM = fromBlock(BASALT_BRICKS_SLAB);
    public static final RegistryObject<Item> BASALT_BRICKS_STAIRS_ITEM = fromBlock(BASALT_BRICKS_STAIRS);
    public static final RegistryObject<Item> BASALT_ITEM = fromBlock(BASALT);
    public static final RegistryObject<Item> BASALT_PAVEMENT_ITEM = fromBlock(BASALT_PAVEMENT);
    public static final RegistryObject<Item> BASALT_PILLAR_ITEM = fromBlock(BASALT_PILLAR);
    public static final RegistryObject<Item> BASALT_SLAB_ITEM = fromBlock(BASALT_SLAB);
    public static final RegistryObject<Item> BASALT_STAIRS_ITEM = fromBlock(BASALT_STAIRS);

    public static final RegistryObject<Item> BIOTITE = ITEMS.register("biotite", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BIOTITE_BLOCK_ITEM = fromBlock(BIOTITE_BLOCK);
    public static final RegistryObject<Item> BIOTITE_BLOCK_SLAB_ITEM = fromBlock(BIOTITE_BLOCK_SLAB);
    public static final RegistryObject<Item> BIOTITE_BLOCK_STAIRS_ITEM = fromBlock(BIOTITE_BLOCK_STAIRS);
    public static final RegistryObject<Item> BIOTITE_BRICKS_ITEM = fromBlock(BIOTITE_BRICKS);
    public static final RegistryObject<Item> BIOTITE_ORE_ITEM = fromBlock(BIOTITE_ORE);
    public static final RegistryObject<Item> BIOTITE_PILLAR_ITEM = fromBlock(BIOTITE_PILLAR);
    public static final RegistryObject<Item> BLUE_BLOSSOM_LEAVES_ITEM = fromBlock(BLUE_BLOSSOM_LEAVES);
    public static final RegistryObject<Item> BLUE_BLOSSOM_SAPLING_ITEM = fromBlock(BLUE_BLOSSOM_SAPLING);
    public static final RegistryObject<Item> BLUE_SLIME_BLOCK_ITEM = fromBlock(BLUE_SLIME_BLOCK);
    public static final RegistryObject<Item> BRIMSTONE_BRICKS_ITEM = fromBlock(BRIMSTONE_BRICKS);
    public static final RegistryObject<Item> BRIMSTONE_BRICKS_SLAB_ITEM = fromBlock(BRIMSTONE_BRICKS_SLAB);
    public static final RegistryObject<Item> BRIMSTONE_BRICKS_STAIRS_ITEM = fromBlock(BRIMSTONE_BRICKS_STAIRS);
    public static final RegistryObject<Item> BRIMSTONE_ITEM = fromBlock(BRIMSTONE);
    public static final RegistryObject<Item> BRIMSTONE_SLAB_ITEM = fromBlock(BRIMSTONE_SLAB);
    public static final RegistryObject<Item> BRIMSTONE_STAIRS_ITEM = fromBlock(BRIMSTONE_STAIRS);

    public static final RegistryObject<Item> CHARRED_NETHER_BRICKS_ITEM = fromBlock(CHARRED_NETHER_BRICKS);
    public static final RegistryObject<Item> CHARRED_NETHER_BRICKS_SLAB_ITEM = fromBlock(CHARRED_NETHER_BRICKS_SLAB);
    public static final RegistryObject<Item> CHARRED_NETHER_BRICKS_STAIRS_ITEM = fromBlock(CHARRED_NETHER_BRICKS_STAIRS);

    public static final RegistryObject<Item> CHISELED_BIOTITE_BLOCK_ITEM = fromBlock(CHISELED_BIOTITE_BLOCK);
    public static final RegistryObject<Item> CHISELED_MARBLE_BRICKS_ITEM = fromBlock(CHISELED_MARBLE_BRICKS);
    public static final RegistryObject<Item> CHISELED_SLATE_BRICKS_ITEM = fromBlock(CHISELED_SLATE_BRICKS);

    public static final RegistryObject<Item> COBBEDSTONE_ITEM = fromBlock(COBBEDSTONE);
    public static final RegistryObject<Item> COBBEDSTONE_SLAB_ITEM = fromBlock(COBBEDSTONE_SLAB);
    public static final RegistryObject<Item> COBBEDSTONE_STAIRS_ITEM = fromBlock(COBBEDSTONE_STAIRS);

    public static final RegistryObject<Item> CYAN_SLIME_BLOCK_ITEM = fromBlock(CYAN_SLIME_BLOCK);

    public static final RegistryObject<Item> DARK_ELDER_PRISMARINE_ITEM = fromBlock(DARK_ELDER_PRISMARINE);
    public static final RegistryObject<Item> DARK_ELDER_PRISMARINE_SLAB_ITEM = fromBlock(DARK_ELDER_PRISMARINE_SLAB);
    public static final RegistryObject<Item> DARK_ELDER_PRISMARINE_STAIRS_ITEM = fromBlock(DARK_ELDER_PRISMARINE_STAIRS);

    public static final RegistryObject<Item> DIORITE_PAVEMENT_ITEM = fromBlock(DIORITE_PAVEMENT);

    public static final RegistryObject<Item> ELDER_PRISMARINE_BRICKS_ITEM = fromBlock(ELDER_PRISMARINE_BRICKS);
    public static final RegistryObject<Item> ELDER_PRISMARINE_BRICKS_SLAB_ITEM = fromBlock(ELDER_PRISMARINE_BRICKS_SLAB);
    public static final RegistryObject<Item> ELDER_PRISMARINE_BRICKS_STAIRS_ITEM = fromBlock(ELDER_PRISMARINE_BRICKS_STAIRS);
    public static final RegistryObject<Item> ELDER_PRISMARINE_ITEM = fromBlock(ELDER_PRISMARINE);
    public static final RegistryObject<Item> ELDER_PRISMARINE_SLAB_ITEM = fromBlock(ELDER_PRISMARINE_SLAB);
    public static final RegistryObject<Item> ELDER_PRISMARINE_STAIRS_ITEM = fromBlock(ELDER_PRISMARINE_STAIRS);
    public static final RegistryObject<Item> ELDER_SEA_LANTERN_ITEM = fromBlock(ELDER_SEA_LANTERN);

    public static final RegistryObject<Item> GLOWCELIUM_ITEM = fromBlock(GLOWCELIUM);
    public static final RegistryObject<Item> GLOWSHROOM_ITEM = fromBlock(GLOWSHROOM);
    public static final RegistryObject<Item> GLOWSHROOM_STEM_ITEM = fromBlock(GLOWSHROOM_STEM);
    public static final RegistryObject<Item> GLOWSHROOM_BLOCK_ITEM = fromBlock(GLOWSHROOM_BLOCK);

    public static final RegistryObject<Item> GRANITE_PAVEMENT_ITEM = fromBlock(GRANITE_PAVEMENT);

    public static final RegistryObject<Item> LAVENDER_BLOSSOM_LEAVES_ITEM = fromBlock(LAVENDER_BLOSSOM_LEAVES);
    public static final RegistryObject<Item> LAVENDER_BLOSSOM_SAPLING_ITEM = fromBlock(LAVENDER_BLOSSOM_SAPLING);

    public static final RegistryObject<Item> LIMESTONE_PAVEMENT_ITEM = fromBlock(LIMESTONE_PAVEMENT);

    public static final RegistryObject<Item> MAGENTA_SLIME_BLOCK_ITEM = fromBlock(MAGENTA_SLIME_BLOCK);

    public static final RegistryObject<Item> MAGMA_BRICKS_ITEM = fromBlock(MAGMA_BRICKS);
    public static final RegistryObject<Item> MAGMA_BRICKS_SLAB_ITEM = fromBlock(MAGMA_BRICKS_SLAB);
    public static final RegistryObject<Item> MAGMA_BRICKS_STAIRS_ITEM = fromBlock(MAGMA_BRICKS_STAIRS);

    public static final RegistryObject<Item> MARBLE_BRICKS_ITEM = fromBlock(MARBLE_BRICKS);
    public static final RegistryObject<Item> MARBLE_BRICKS_SLAB_ITEM = fromBlock(MARBLE_BRICKS_SLAB);
    public static final RegistryObject<Item> MARBLE_BRICKS_STAIRS_ITEM = fromBlock(MARBLE_BRICKS_STAIRS);
    public static final RegistryObject<Item> MARBLE_ITEM = fromBlock(MARBLE);
    public static final RegistryObject<Item> MARBLE_PAVEMENT_ITEM = fromBlock(MARBLE_PAVEMENT);
    public static final RegistryObject<Item> MARBLE_PILLAR_ITEM = fromBlock(MARBLE_PILLAR);
    public static final RegistryObject<Item> MARBLE_SLAB_ITEM = fromBlock(MARBLE_SLAB);
    public static final RegistryObject<Item> MARBLE_STAIRS_ITEM = fromBlock(MARBLE_STAIRS);

    public static final RegistryObject<Item> ORANGE_BLOSSOM_LEAVES_ITEM = fromBlock(ORANGE_BLOSSOM_LEAVES);
    public static final RegistryObject<Item> ORANGE_BLOSSOM_SAPLING_ITEM = fromBlock(ORANGE_BLOSSOM_SAPLING);

    public static final RegistryObject<Item> PALLET_ITEM = fromBlock(PALLET);

    public static final RegistryObject<Item> PINK_BLOSSOM_LEAVES_ITEM = fromBlock(PINK_BLOSSOM_LEAVES);
    public static final RegistryObject<Item> PINK_BLOSSOM_SAPLING_ITEM = fromBlock(PINK_BLOSSOM_SAPLING);

    public static final RegistryObject<Item> POLISHED_BASALT_ITEM = fromBlock(POLISHED_BASALT);
    public static final RegistryObject<Item> POLISHED_BASALT_SLAB_ITEM = fromBlock(POLISHED_BASALT_SLAB);
    public static final RegistryObject<Item> POLISHED_BASALT_STAIRS_ITEM = fromBlock(POLISHED_BASALT_STAIRS);

    public static final RegistryObject<Item> POLISHED_MARBLE_ITEM = fromBlock(POLISHED_MARBLE);
    public static final RegistryObject<Item> POLISHED_MARBLE_SLAB_ITEM = fromBlock(POLISHED_MARBLE_SLAB);
    public static final RegistryObject<Item> POLISHED_MARBLE_STAIRS_ITEM = fromBlock(POLISHED_MARBLE_STAIRS);

    public static final RegistryObject<Item> POLISHED_SLATE_ITEM = fromBlock(POLISHED_SLATE);
    public static final RegistryObject<Item> POLISHED_SLATE_SLAB_ITEM = fromBlock(POLISHED_SLATE_SLAB);

    public static final RegistryObject<Item> RED_BLOSSOM_LEAVES_ITEM = fromBlock(RED_BLOSSOM_LEAVES);
    public static final RegistryObject<Item> RED_BLOSSOM_SAPLING_ITEM = fromBlock(RED_BLOSSOM_SAPLING);

    public static final RegistryObject<Item> RED_SLIME_BLOCK_ITEM = fromBlock(RED_SLIME_BLOCK);

    public static final RegistryObject<Item> SANDY_BRICKS_ITEM = fromBlock(SANDY_BRICKS);
    public static final RegistryObject<Item> SANDY_BRICKS_SLAB_ITEM = fromBlock(SANDY_BRICKS_SLAB);
    public static final RegistryObject<Item> SANDY_BRICKS_STAIRS_ITEM = fromBlock(SANDY_BRICKS_STAIRS);

    public static final RegistryObject<Item> SHALLOW_DIRT_ITEM = fromBlock(SHALLOW_DIRT);

    public static final RegistryObject<Item> SLATE_BRICKS_ITEM = fromBlock(SLATE_BRICKS);
    public static final RegistryObject<Item> SLATE_BRICKS_SLAB_ITEM = fromBlock(SLATE_BRICKS_SLAB);
    public static final RegistryObject<Item> SLATE_BRICKS_STAIRS_ITEM = fromBlock(SLATE_BRICKS_STAIRS);
    public static final RegistryObject<Item> SLATE_ITEM = fromBlock(SLATE);
    public static final RegistryObject<Item> SLATE_PAVEMENT_ITEM = fromBlock(SLATE_PAVEMENT);
    public static final RegistryObject<Item> SLATE_PILLAR_ITEM = fromBlock(SLATE_PILLAR);
    public static final RegistryObject<Item> SLATE_SLAB_ITEM = fromBlock(SLATE_SLAB);
    public static final RegistryObject<Item> SLATE_STAIRS_ITEM = fromBlock(SLATE_STAIRS);

    public static final RegistryObject<Item> SMOOTH_BIOTITE_ITEM = fromBlock(SMOOTH_BIOTITE);
    public static final RegistryObject<Item> SMOOTH_BIOTITE_SLAB_ITEM = fromBlock(SMOOTH_BIOTITE_SLAB);
    public static final RegistryObject<Item> SMOOTH_BIOTITE_STAIRS_ITEM = fromBlock(SMOOTH_BIOTITE_STAIRS);

    public static final RegistryObject<Item> SNOW_BRICKS_ITEM = fromBlock(SNOW_BRICKS);
    public static final RegistryObject<Item> SNOW_BRICKS_SLAB_ITEM = fromBlock(SNOW_BRICKS_SLAB);
    public static final RegistryObject<Item> SNOW_BRICKS_STAIRS_ITEM = fromBlock(SNOW_BRICKS_STAIRS);

    public static final RegistryObject<Item> TWISTED_BLACKSTONE_BRICKS_ITEM = fromBlock(TWISTED_BLACKSTONE_BRICKS);
    public static final RegistryObject<Item> TWISTED_BLACKSTONE_BRICKS_SLAB_ITEM = fromBlock(TWISTED_BLACKSTONE_BRICKS_SLAB);
    public static final RegistryObject<Item> TWISTED_BLACKSTONE_BRICKS_STAIRS_ITEM = fromBlock(TWISTED_BLACKSTONE_BRICKS_STAIRS);

    public static final RegistryObject<Item> VANILLA_BASALT_BRICKS_ITEM = fromBlock(VANILLA_BASALT_BRICKS);
    public static final RegistryObject<Item> VANILLA_BASALT_BRICKS_SLAB_ITEM = fromBlock(VANILLA_BASALT_BRICKS_SLAB);
    public static final RegistryObject<Item> VANILLA_BASALT_BRICKS_STAIRS_ITEM = fromBlock(VANILLA_BASALT_BRICKS_STAIRS);

    public static final RegistryObject<Item> WEEPING_BLACKSTONE_BRICKS_ITEM = fromBlock(WEEPING_BLACKSTONE_BRICKS);
    public static final RegistryObject<Item> WEEPING_BLACKSTONE_BRICKS_SLAB_ITEM = fromBlock(WEEPING_BLACKSTONE_BRICKS_SLAB);
    public static final RegistryObject<Item> WEEPING_BLACKSTONE_BRICKS_STAIRS_ITEM = fromBlock(WEEPING_BLACKSTONE_BRICKS_STAIRS);

    public static final RegistryObject<Item> YELLOW_BLOSSOM_LEAVES_ITEM = fromBlock(YELLOW_BLOSSOM_LEAVES);
    public static final RegistryObject<Item> YELLOW_BLOSSOM_SAPLING_ITEM = fromBlock(YELLOW_BLOSSOM_SAPLING);

    public static final RegistryObject<Item> YELLOW_SLIME_BLOCK_ITEM = fromBlock(YELLOW_SLIME_BLOCK);

    /*
     * Wall items
     */
    public static final RegistryObject<Item> BASALT_BRICKS_WALL_ITEM = fromBlock(BASALT_BRICKS_WALL);
    public static final RegistryObject<Item> BASALT_WALL_ITEM = fromBlock(BASALT_WALL);
    public static final RegistryObject<Item> BASALT_PILLAR_WALL_ITEM = fromBlock(BASALT_PILLAR_WALL);
    public static final RegistryObject<Item> BIOTITE_BLOCK_WALL_ITEM = fromBlock(BIOTITE_BLOCK_WALL);
    public static final RegistryObject<Item> BIOTITE_BRICKS_WALL_ITEM = fromBlock(BIOTITE_BRICKS_WALL);
    public static final RegistryObject<Item> BIOTITE_PILLAR_WALL_ITEM = fromBlock(BIOTITE_PILLAR_WALL);
    public static final RegistryObject<Item> BRIMSTONE_BRICKS_WALL_ITEM = fromBlock(BRIMSTONE_BRICKS_WALL);
    public static final RegistryObject<Item> BRIMSTONE_WALL_ITEM = fromBlock(BRIMSTONE_WALL);
    public static final RegistryObject<Item> CHARRED_NETHER_BRICKS_WALL_ITEM = fromBlock(CHARRED_NETHER_BRICKS_WALL);
    public static final RegistryObject<Item> CHISELED_BIOTITE_BLOCK_WALL_ITEM = fromBlock(CHISELED_BIOTITE_BLOCK_WALL);
    public static final RegistryObject<Item> CHISELED_MARBLE_BRICKS_WALL_ITEM = fromBlock(CHISELED_MARBLE_BRICKS_WALL);
    public static final RegistryObject<Item> CHISELED_SLATE_BRICKS_WALL_ITEM = fromBlock(CHISELED_SLATE_BRICKS_WALL);
    public static final RegistryObject<Item> COBBEDSTONE_WALL_ITEM = fromBlock(COBBEDSTONE_WALL);
    public static final RegistryObject<Item> DARK_ELDER_PRISMARINE_WALL_ITEM = fromBlock(DARK_ELDER_PRISMARINE_WALL);
    public static final RegistryObject<Item> ELDER_PRISMARINE_BRICKS_WALL_ITEM = fromBlock(ELDER_PRISMARINE_BRICKS_WALL);
    public static final RegistryObject<Item> ELDER_PRISMARINE_WALL_ITEM = fromBlock(ELDER_PRISMARINE_WALL);
    public static final RegistryObject<Item> MAGMA_BRICKS_WALL_ITEM = fromBlock(MAGMA_BRICKS_WALL);
    public static final RegistryObject<Item> MARBLE_BRICKS_WALL_ITEM = fromBlock(MARBLE_BRICKS_WALL);
    public static final RegistryObject<Item> MARBLE_WALL_ITEM = fromBlock(MARBLE_WALL);
    public static final RegistryObject<Item> MARBLE_PILLAR_WALL_ITEM = fromBlock(MARBLE_PILLAR_WALL);
    public static final RegistryObject<Item> POLISHED_BASALT_WALL_ITEM = fromBlock(POLISHED_BASALT_WALL);
    public static final RegistryObject<Item> POLISHED_MARBLE_WALL_ITEM = fromBlock(POLISHED_MARBLE_WALL);
    public static final RegistryObject<Item> POLISHED_SLATE_WALL_ITEM = fromBlock(POLISHED_SLATE_WALL);
    public static final RegistryObject<Item> SANDY_BRICKS_WALL_ITEM = fromBlock(SANDY_BRICKS_WALL);
    public static final RegistryObject<Item> SLATE_BRICKS_WALL_ITEM = fromBlock(SLATE_BRICKS_WALL);
    public static final RegistryObject<Item> SLATE_WALL_ITEM = fromBlock(SLATE_WALL);
    public static final RegistryObject<Item> SLATE_PILLAR_WALL_ITEM = fromBlock(SLATE_PILLAR_WALL);
    public static final RegistryObject<Item> SMOOTH_BIOTITE_WALL_ITEM = fromBlock(SMOOTH_BIOTITE_WALL);
    public static final RegistryObject<Item> SNOW_BRICKS_WALL_ITEM = fromBlock(SNOW_BRICKS_WALL);
    public static final RegistryObject<Item> TWISTED_BLACKSTONE_BRICKS_WALL_ITEM = fromBlock(TWISTED_BLACKSTONE_BRICKS_WALL);
    public static final RegistryObject<Item> VANILLA_BASALT_BRICKS_WALL_ITEM = fromBlock(VANILLA_BASALT_BRICKS_WALL);
    public static final RegistryObject<Item> WEEPING_BLACKSTONE_BRICKS_WALL_ITEM = fromBlock(WEEPING_BLACKSTONE_BRICKS_WALL);


    /*
     * Client rendering
     */

    public static void setupClient(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(BLUE_SLIME_BLOCK.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(CYAN_SLIME_BLOCK.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(MAGENTA_SLIME_BLOCK.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(RED_SLIME_BLOCK.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(YELLOW_SLIME_BLOCK.get(), RenderType.translucent());

            ItemBlockRenderTypes.setRenderLayer(GLOWSHROOM.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(GLOWSHROOM_STEM.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(GLOWSHROOM_BLOCK.get(), RenderType.translucent());
        });
    }
}
