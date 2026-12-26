package uk.sigma_co.shield_surfing.item;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import uk.sigma_co.shield_surfing.ShieldSurfing;

import java.util.function.Function;

public class ShieldSurfingItems {

	/*public static final Item SNOWBOARD = register(
		ResourceKey.create(Registries.ITEM, ShieldSurfing.id("snowboard")),
		SnowboardItem::new,
		new Item.Properties()
			.equippable(EquipmentSlot.FEET)
			.durability(SurfItem.DURABILITY)
			.component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)
	);*/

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
