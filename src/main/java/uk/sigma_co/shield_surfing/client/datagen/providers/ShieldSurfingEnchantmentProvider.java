package uk.sigma_co.shield_surfing.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.advancements.predicates.DamageSourcePredicate;
import net.minecraft.advancements.predicates.TagPredicate;
import net.minecraft.advancements.predicates.entity.EntityFlagsPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.DamageImmunity;
import net.minecraft.world.item.enchantment.effects.ReplaceDisk;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition;
import net.minecraft.world.level.storage.loot.predicates.InvertedLootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import uk.sigma_co.shield_surfing.ShieldSurfingTags;
import uk.sigma_co.shield_surfing.enchantment.ShieldSurfingEnchantments;
import uk.sigma_co.shield_surfing.enchantment.effect.FrostSurferEnchantmentEffect;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ShieldSurfingEnchantmentProvider extends FabricDynamicRegistryProvider {
	public ShieldSurfingEnchantmentProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	public static void bootstrap(BootstrapContext<Enchantment> context) {
		HolderGetter<DamageType> damageTypes = context.lookup(Registries.DAMAGE_TYPE);
		HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);
		HolderGetter<Item> items = context.lookup(Registries.ITEM);

		register(context, ShieldSurfingEnchantments.FROST_SURFER,
			Enchantment.enchantment(
					Enchantment.definition(
						items.getOrThrow(ShieldSurfingTags.FROST_SURFER_ENCHANTABLE), 2, 2, Enchantment.dynamicCost(10, 10), Enchantment.dynamicCost(25, 10), 4, EquipmentSlotGroup.OFFHAND))
				.exclusiveWith(enchantments.getOrThrow(ShieldSurfingTags.SURFABLE_EXCLUSIVE))
				.withEffect(
					EnchantmentEffectComponents.DAMAGE_IMMUNITY,
					DamageImmunity.INSTANCE,
					DamageSourceCondition.hasDamageSource(
						DamageSourcePredicate.Builder.damageType()
							.tag(TagPredicate.is(damageTypes, DamageTypeTags.BURN_FROM_STEPPING))
							.tag(TagPredicate.isNot(damageTypes, DamageTypeTags.BYPASSES_INVULNERABILITY))))
				.withEffect(
					EnchantmentEffectComponents.LOCATION_CHANGED,
					new FrostSurferEnchantmentEffect(LevelBasedValue.perLevel(3.0F, 1.0F)),
					AllOfCondition.allOf(
						LootItemEntityPropertyCondition.hasProperties(
							LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnGround(true))
						),
						InvertedLootItemCondition.invert(
							LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().vehicle(EntityPredicate.Builder.entity()))
						)))
		);
	}

	private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
		context.register(key, builder.build(key.identifier()));
	}

	@Override
	protected void configure(HolderLookup.Provider provider, Entries entries) {
		entries.addAll(provider.lookupOrThrow(Registries.ENCHANTMENT));
	}

	@Override
	public String getName() {
		return "Enchantments";
	}
}
