package net.cree_per_.enchanting_rework.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.cree_per_.enchanting_rework.block.ModBlocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.NEW_ENCHANTING_TABLE);
        add(Blocks.LAPIS_ORE, createOreDrop(Blocks.LAPIS_ORE, Items.LAPIS_LAZULI));
        add(Blocks.DEEPSLATE_LAPIS_ORE, createOreDrop(Blocks.DEEPSLATE_LAPIS_ORE, Items.LAPIS_LAZULI));
    }
}
