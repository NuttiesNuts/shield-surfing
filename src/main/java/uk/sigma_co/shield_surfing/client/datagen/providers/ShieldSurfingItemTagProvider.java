package uk.sigma_co.shield_surfing.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.ShieldSurfingTags;

import java.util.concurrent.CompletableFuture;

public class ShieldSurfingItemTagProvider extends FabricTagsProvider.ItemTagsProvider{
	public ShieldSurfingItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		tag(ConventionalItemTags.SHIELD_TOOLS).add(ResourceKey.create(Registries.ITEM, ShieldSurfing.id("knights_shield")));
		tag(ShieldSurfingTags.SURFABLE_ITEMS).addTag(ConventionalItemTags.SHIELD_TOOLS);
		tag(ShieldSurfingTags.FROST_SURFER_ENCHANTABLE).addTag(ShieldSurfingTags.SURFABLE_ITEMS);
	}
}
