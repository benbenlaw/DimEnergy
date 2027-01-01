package com.benbenlaw.dimenergy.data;


import com.benbenlaw.dimenergy.DimEnergy;
import edivad.dimstorage.setup.ModRegistration;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

public class DimEnergyRecipeProvider extends RecipeProvider {

  public DimEnergyRecipeProvider(BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
    super(recipes, advancements);
  }

  @Override
  protected void buildRecipes() {

    this.shaped(RecipeCategory.MISC, DimEnergy.DIMENERGY.get())
            .pattern("aba")
            .pattern("bcb")
            .pattern("ada")
            .define('a', ModRegistration.DIMWALL)
            .define('b', Items.REDSTONE)
            .define('c', Items.REDSTONE_BLOCK)
            .define('d', ModRegistration.SOLIDDIMCORE)
            .unlockedBy(getHasName(Items.REDSTONE_BLOCK), has(Items.REDSTONE_BLOCK))
            .save(output);

    // RIFTS DISABLED
    // // Placeholder recipe: upgrade an energy cell into a rift energy cell
    // ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.MISC, RiftCompat.DIMRIFTENERGY.get())
    //         .requires(DimEnergy.DIMENERGY.get())
    //         .requires(Items.ENDER_EYE)
    //         .unlockedBy(getHasName(DimEnergy.DIMENERGY.get()), has(DimEnergy.DIMENERGY.get()))
    //         .save(output.withConditions(new ModLoadedCondition(RiftCompat.RIFTS_MOD_ID)));
  }
}