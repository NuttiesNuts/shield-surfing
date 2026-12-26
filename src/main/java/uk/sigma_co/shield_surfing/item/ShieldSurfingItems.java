package uk.sigma_co.shield_surfing.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import uk.sigma_co.shield_surfing.ShieldSurfing;

import java.util.function.Function;

public class ShieldSurfingItems {
	public static final Item KNIGHTS_SHIELD = register(
		ResourceKey.create(Registries.ITEM, ShieldSurfing.id("knights_shield")),
		KnightsShieldItem::new,
		new Item.Properties());


	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
		// Create the item instance.
		Item item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}


	public static void initialize() {
	}
}
