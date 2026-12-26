package uk.sigma_co.shield_surfing.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import uk.sigma_co.shield_surfing.client.datagen.providers.ShieldSurfingBlockTagProvider;
import uk.sigma_co.shield_surfing.client.datagen.providers.ShieldSurfingItemTagProvider;

public class ShieldSurfingDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ShieldSurfingItemTagProvider::new);
//		pack.addProvider(ShieldSurfingBlockTagProvider::new);
	}
}
