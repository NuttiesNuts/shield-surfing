package uk.sigma_co.shield_surfing.item;

import net.fabricmc.fabric.api.item.v1.EnchantingContext;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public abstract class SurfItem extends Item{
	public static final int DURABILITY = 512;

	@Override
	public boolean canBeEnchantedWith(ItemStack stack, Holder<Enchantment> enchantment, EnchantingContext context) {
		return enchantment.is(Enchantments.FROST_WALKER) || super.canBeEnchantedWith(stack, enchantment, context);
	}

	protected SurfItem(Properties properties) {
		super(properties);
	}
}
