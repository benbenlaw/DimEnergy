package com.benbenlaw.dimenergy.data;

import com.benbenlaw.dimenergy.DimEnergy;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class DimEnergyTagsProvider extends BlockTagsProvider {

  public DimEnergyTagsProvider(PackOutput packOutput,
                               CompletableFuture<HolderLookup.Provider> lookupProvider) {
    super(packOutput, lookupProvider);
  }

  @Override
  protected void addTags(HolderLookup.Provider provider) {
    // RIFTS DISABLED: add .addOptional(RiftCompat.DIMRIFTENERGY.key()) to both tags
    tag(BlockTags.MINEABLE_WITH_PICKAXE)
        .add(DimEnergy.DIMENERGY.key());
    tag(BlockTags.NEEDS_IRON_TOOL)
        .add(DimEnergy.DIMENERGY.key());
  }
}