package com.oldquark;

import com.oldquark.init.OldQuarkBlocks;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(OldQuarkMod.MODID)
public class OldQuarkMod {

    public static final String MODID = "oldquark";

    public OldQuarkMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        OldQuarkBlocks.BLOCKS.register(modEventBus);
        OldQuarkBlocks.ITEMS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(OldQuarkBlocks::setupClient);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.BUILDING_BLOCKS) return;

        event.accept(OldQuarkBlocks.ANDESITE_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.BAMBOO_BLOCK_ITEM);

        event.accept(OldQuarkBlocks.BASALT_ITEM);
        event.accept(OldQuarkBlocks.BASALT_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.BASALT_SLAB_ITEM);
        event.accept(OldQuarkBlocks.BASALT_WALL_ITEM);

        event.accept(OldQuarkBlocks.POLISHED_BASALT_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_BASALT_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_BASALT_SLAB_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_BASALT_WALL_ITEM);

        event.accept(OldQuarkBlocks.BASALT_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.BASALT_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.BASALT_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.BASALT_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.BASALT_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.BASALT_PILLAR_ITEM);
        event.accept(OldQuarkBlocks.BASALT_PILLAR_WALL_ITEM);

        event.accept(OldQuarkBlocks.BIOTITE_BLOCK_ITEM);
        event.accept(OldQuarkBlocks.BIOTITE);
        event.accept(OldQuarkBlocks.BIOTITE_BLOCK_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.BIOTITE_BLOCK_SLAB_ITEM);
        event.accept(OldQuarkBlocks.BIOTITE_BLOCK_WALL_ITEM);

        event.accept(OldQuarkBlocks.BIOTITE_ORE_ITEM);

        event.accept(OldQuarkBlocks.BIOTITE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.BIOTITE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.BIOTITE_PILLAR_ITEM);
        event.accept(OldQuarkBlocks.BIOTITE_PILLAR_WALL_ITEM);

        event.accept(OldQuarkBlocks.SMOOTH_BIOTITE_ITEM);
        event.accept(OldQuarkBlocks.SMOOTH_BIOTITE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.SMOOTH_BIOTITE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.SMOOTH_BIOTITE_WALL_ITEM);

        event.accept(OldQuarkBlocks.CHISELED_BIOTITE_BLOCK_ITEM);
        event.accept(OldQuarkBlocks.CHISELED_BIOTITE_BLOCK_WALL_ITEM);

        event.accept(OldQuarkBlocks.BRIMSTONE_ITEM);
        event.accept(OldQuarkBlocks.BRIMSTONE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.BRIMSTONE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.BRIMSTONE_WALL_ITEM);

        event.accept(OldQuarkBlocks.BRIMSTONE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.BRIMSTONE_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.BRIMSTONE_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.BRIMSTONE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.COBBEDSTONE_ITEM);
        event.accept(OldQuarkBlocks.COBBEDSTONE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.COBBEDSTONE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.COBBEDSTONE_WALL_ITEM);

        event.accept(OldQuarkBlocks.DIORITE_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_ITEM);
        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_WALL_ITEM);

        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.ELDER_PRISMARINE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.DARK_ELDER_PRISMARINE_ITEM);
        event.accept(OldQuarkBlocks.DARK_ELDER_PRISMARINE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.DARK_ELDER_PRISMARINE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.DARK_ELDER_PRISMARINE_WALL_ITEM);

        event.accept(OldQuarkBlocks.ELDER_SEA_LANTERN_ITEM);

        event.accept(OldQuarkBlocks.GLOWCELIUM_ITEM);
        event.accept(OldQuarkBlocks.GLOWSHROOM_ITEM);
        event.accept(OldQuarkBlocks.GLOWSHROOM_STEM_ITEM);
        event.accept(OldQuarkBlocks.GLOWSHROOM_BLOCK_ITEM);

        event.accept(OldQuarkBlocks.GRANITE_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.LIMESTONE_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.MARBLE_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_WALL_ITEM);

        event.accept(OldQuarkBlocks.POLISHED_MARBLE_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_MARBLE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_MARBLE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_MARBLE_WALL_ITEM);

        event.accept(OldQuarkBlocks.MARBLE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.MARBLE_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.MARBLE_PILLAR_ITEM);
        event.accept(OldQuarkBlocks.MARBLE_PILLAR_WALL_ITEM);

        event.accept(OldQuarkBlocks.CHISELED_MARBLE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.CHISELED_MARBLE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.CHARRED_NETHER_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.CHARRED_NETHER_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.CHARRED_NETHER_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.CHARRED_NETHER_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.MAGMA_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.MAGMA_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.MAGMA_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.MAGMA_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.SANDY_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.SANDY_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.SANDY_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.SANDY_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.SNOW_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.SNOW_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.SNOW_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.SNOW_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.SLATE_ITEM);
        event.accept(OldQuarkBlocks.SLATE_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.SLATE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.SLATE_WALL_ITEM);

        event.accept(OldQuarkBlocks.POLISHED_SLATE_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_SLATE_SLAB_ITEM);
        event.accept(OldQuarkBlocks.POLISHED_SLATE_WALL_ITEM);

        event.accept(OldQuarkBlocks.SLATE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.SLATE_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.SLATE_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.SLATE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.SLATE_PAVEMENT_ITEM);

        event.accept(OldQuarkBlocks.SLATE_PILLAR_ITEM);
        event.accept(OldQuarkBlocks.SLATE_PILLAR_WALL_ITEM);

        event.accept(OldQuarkBlocks.CHISELED_SLATE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.CHISELED_SLATE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.TWISTED_BLACKSTONE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.TWISTED_BLACKSTONE_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.TWISTED_BLACKSTONE_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.TWISTED_BLACKSTONE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.WEEPING_BLACKSTONE_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.WEEPING_BLACKSTONE_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.WEEPING_BLACKSTONE_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.WEEPING_BLACKSTONE_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.VANILLA_BASALT_BRICKS_ITEM);
        event.accept(OldQuarkBlocks.VANILLA_BASALT_BRICKS_STAIRS_ITEM);
        event.accept(OldQuarkBlocks.VANILLA_BASALT_BRICKS_SLAB_ITEM);
        event.accept(OldQuarkBlocks.VANILLA_BASALT_BRICKS_WALL_ITEM);

        event.accept(OldQuarkBlocks.PINK_BLOSSOM_LEAVES_ITEM);
        event.accept(OldQuarkBlocks.PINK_BLOSSOM_SAPLING_ITEM);
        event.accept(OldQuarkBlocks.BLUE_BLOSSOM_LEAVES_ITEM);
        event.accept(OldQuarkBlocks.BLUE_BLOSSOM_SAPLING_ITEM);
        event.accept(OldQuarkBlocks.LAVENDER_BLOSSOM_LEAVES_ITEM);
        event.accept(OldQuarkBlocks.LAVENDER_BLOSSOM_SAPLING_ITEM);
        event.accept(OldQuarkBlocks.ORANGE_BLOSSOM_LEAVES_ITEM);
        event.accept(OldQuarkBlocks.ORANGE_BLOSSOM_SAPLING_ITEM);
        event.accept(OldQuarkBlocks.RED_BLOSSOM_LEAVES_ITEM);
        event.accept(OldQuarkBlocks.RED_BLOSSOM_SAPLING_ITEM);
        event.accept(OldQuarkBlocks.YELLOW_BLOSSOM_LEAVES_ITEM);
        event.accept(OldQuarkBlocks.YELLOW_BLOSSOM_SAPLING_ITEM);

        event.accept(OldQuarkBlocks.RED_SLIME_BLOCK_ITEM);
        event.accept(OldQuarkBlocks.BLUE_SLIME_BLOCK_ITEM);
        event.accept(OldQuarkBlocks.CYAN_SLIME_BLOCK_ITEM);
        event.accept(OldQuarkBlocks.MAGENTA_SLIME_BLOCK_ITEM);
        event.accept(OldQuarkBlocks.YELLOW_SLIME_BLOCK_ITEM);

        event.accept(OldQuarkBlocks.PALLET_ITEM);
        event.accept(OldQuarkBlocks.SHALLOW_DIRT_ITEM);
    }
}
