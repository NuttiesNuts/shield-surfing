package uk.sigma_co.shield_surfing.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import uk.sigma_co.shield_surfing.client.datagen.providers.ShieldSurfingEnchantmentProvider;
import uk.sigma_co.shield_surfing.client.datagen.providers.ShieldSurfingItemTagProvider;
import uk.sigma_co.shield_surfing.client.datagen.providers.ShieldSurfingRecipeProvider;

public class ShieldSurfingDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ShieldSurfingItemTagProvider::new);
		pack.addProvider(ShieldSurfingEnchantmentProvider::new);
		pack.addProvider(ShieldSurfingRecipeProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.ENCHANTMENT, ShieldSurfingEnchantmentProvider::bootstrap);
	}
}
