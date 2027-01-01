package uk.sigma_co.shield_surfing;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public final class ShieldSurfingTags {

	// Item Tags
	public static final TagKey<Item> SURFABLE_ITEMS = TagKey.create(Registries.ITEM, ShieldSurfing.id("surfable_items"));
	public static final TagKey<Item> FROST_SURFER_ENCHANTABLE = TagKey.create(Registries.ITEM, ShieldSurfing.id("frost_surfer_enchantable"));

	// Enchantment Tags
	public static final TagKey<Enchantment> SURFABLE_EXCLUSIVE = TagKey.create(Registries.ENCHANTMENT, ShieldSurfing.id("exclusive_set/surfable"));

	private ShieldSurfingTags() {}
}
