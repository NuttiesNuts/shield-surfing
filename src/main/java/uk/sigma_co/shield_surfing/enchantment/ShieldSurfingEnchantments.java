package uk.sigma_co.shield_surfing.enchantment;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public class ShieldSurfingEnchantments {

	public static final ResourceKey<Enchantment> FROST_SURFER = key("frost_surfer");

	private static ResourceKey<Enchantment> key(String path) {
		Identifier id = ShieldSurfing.id(path);
		return ResourceKey.create(Registries.ENCHANTMENT, id);
	}
}
