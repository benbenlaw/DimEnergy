package com.benbenlaw.dimenergy.data;

import com.benbenlaw.dimenergy.DimEnergy;
import com.benbenlaw.dimenergy.data.loot.DimEnergyBlockLoot;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = DimEnergy.MOD_ID)
public class DimEnergyDataGenerator {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {

        event.addProvider(DimEnergyTagsProvider::new);
        event.addProvider(DimEnergyModelProvider::new);
    }

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {

        event.lootTable(new LootTableProvider.SubProviderEntry(DimEnergyBlockLoot::new, LootContextParamSets.BLOCK))
                .recipe(DimEnergyRecipeProvider::new);
    }

}
