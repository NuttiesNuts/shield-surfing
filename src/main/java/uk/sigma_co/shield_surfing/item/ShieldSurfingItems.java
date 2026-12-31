package uk.sigma_co.shield_surfing.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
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

	public static final ResourceKey<CreativeModeTab> SHIELDS_CREATIVE_TAB_KEY = ResourceKey.create(
		BuiltInRegistries.CREATIVE_MODE_TAB.key(), ShieldSurfing.id("shields_tab")
	);
	public static final CreativeModeTab SHIELDS_CREATIVE_TAB = FabricCreativeModeTab.builder()
		.icon(() -> new ItemStack(ShieldSurfingItems.KNIGHTS_SHIELD))
		.title(Component.translatable("itemGroup.shields"))
		.displayItems((params, output) -> {
			output.accept(ShieldSurfingItems.KNIGHTS_SHIELD);
		})
		.build();

	public static void initialize() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, SHIELDS_CREATIVE_TAB_KEY, SHIELDS_CREATIVE_TAB);

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
			.register((creativeTab) -> {
				creativeTab.insertAfter(Items.SHIELD, ShieldSurfingItems.KNIGHTS_SHIELD);
			});
	}
}
