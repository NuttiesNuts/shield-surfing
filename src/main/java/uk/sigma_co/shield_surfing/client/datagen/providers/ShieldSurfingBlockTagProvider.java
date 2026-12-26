package uk.sigma_co.shield_surfing.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.BlockTags;
import uk.sigma_co.shield_surfing.ShieldSurfingTags;

import java.util.concurrent.CompletableFuture;

public class ShieldSurfingBlockTagProvider extends FabricTagsProvider.BlockTagsProvider{

	public ShieldSurfingBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {

	}
}
