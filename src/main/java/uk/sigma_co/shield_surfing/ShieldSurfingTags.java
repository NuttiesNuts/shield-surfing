package uk.sigma_co.shield_surfing;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class ShieldSurfingTags {

	public static final TagKey<Item> SURFABLE_ITEMS = TagKey.create(Registries.ITEM, ShieldSurfing.id("surfable_items"));

	private ShieldSurfingTags() {}
}
