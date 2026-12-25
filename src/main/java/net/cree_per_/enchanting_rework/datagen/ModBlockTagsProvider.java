package net.cree_per_.enchanting_rework.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.cree_per_.enchanting_rework.block.ModBlocks;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getBlockResourceKey(ModBlocks.NEW_ENCHANTING_TABLE));
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL)
                .addOptionalTag(BlockTags.NEEDS_DIAMOND_TOOL)
                .setReplace(true);
    }
}