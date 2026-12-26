package uk.sigma_co.shield_surfing.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.ShieldSurfingTags;
import uk.sigma_co.shield_surfing.item.ShieldSurfingItems;

import java.util.concurrent.CompletableFuture;

public class ShieldSurfingItemTagProvider extends FabricTagsProvider.ItemTagsProvider{
	public ShieldSurfingItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		builder(ShieldSurfingTags.SURFABLE_ITEMS)
			.forceAddTag(ConventionalItemTags.SHIELD_TOOLS);
		builder(ConventionalItemTags.SHIELD_TOOLS)
			.add(ResourceKey.create(Registries.ITEM, ShieldSurfing.id("knights_shield")));
	}
}
