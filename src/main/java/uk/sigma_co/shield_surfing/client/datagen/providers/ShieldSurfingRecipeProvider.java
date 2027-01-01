package uk.sigma_co.shield_surfing.client.datagen.providers;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import uk.sigma_co.shield_surfing.item.ShieldSurfingItems;

public class ShieldSurfingRecipeProvider extends FabricRecipeProvider {
	public ShieldSurfingRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
		return new RecipeProvider(recipeContext, advancementContext) {
			@Override
			public void buildRecipes() {
				HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

				shaped(RecipeCategory.COMBAT, ShieldSurfingItems.KNIGHTS_SHIELD, 1)
					.pattern("XWX")
					.pattern("XXX")
					.pattern(" X ")
					.define('X', ConventionalItemTags.IRON_INGOTS)
					.define('W', ItemTags.WOODEN_TOOL_MATERIALS)
					.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
					.save(output);
			}
		};
	}

	@Override
	public String getName() {
		return "ShieldSurfingRecipeProvider";
	}
}
