package uk.sigma_co.shield_surfing;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.chunk.ChunkSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uk.sigma_co.shield_surfing.config.ShieldSurfingConfig;
import uk.sigma_co.shield_surfing.data_attachment.SurfingDataAttachmentTypes;
import uk.sigma_co.shield_surfing.enchantment.effect.ShieldSurfingEnchantmentEffects;
import uk.sigma_co.shield_surfing.item.ShieldSurfingItems;
import uk.sigma_co.shield_surfing.networking.protocol.*;
import uk.sigma_co.shield_surfing.networking.ShieldSurfingPackets;
import uk.sigma_co.shield_surfing.physics.SurfPhysics;
import uk.sigma_co.shield_surfing.sound.ShieldSurfingSounds;
import uk.sigma_co.shield_surfing.stats.ShieldSurfingStats;
import uk.sigma_co.shield_surfing.util.MthUtil;

public class ShieldSurfing implements ModInitializer {
	public static final String ID = "shield_surfing";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Another ModFest, another ShitFest of logs. Welcome aboard this ship- erm, console, and let's sail the high sea (of stacktraces and print logs I forgot to remove)");
		LOGGER.info("https://discord.com/channels/674795434509598731/1583981666790285383/1584326524805587175");

		ConfigRegistry.INSTANCE.register(ID, ModConfig.Type.SYNCED, ShieldSurfingConfig.SPEC);

		SurfingDataAttachmentTypes.initialize();
		ShieldSurfingItems.initialize();
		ShieldSurfingPackets.initialize();
		ShieldSurfingSounds.initialize();
		ShieldSurfingEnchantmentEffects.initialize();
		ShieldSurfingStats.initialize();

		EntityTrackingEvents.START_TRACKING.register((trackedEntity, entity) -> {
			if(entity instanceof ServerPlayer tracker && trackedEntity instanceof Player target) SurfPhysics.startTracking(tracker, target);
		});

		// Packet handling
		ServerPlayNetworking.registerGlobalReceiver(ServerboundSurfStatePacket.TYPE, (packet, context) -> {
			if(!Float.isFinite(packet.heading()) || !Float.isFinite(packet.turn())) return;
			var player = context.player();
			float heading = Mth.wrapDegrees(packet.heading());
			float turn = MthUtil.clamp(packet.turn(), -1, 1);
			SurfPhysics.state(player).applyRemote(heading, turn, packet.flags());
			sendToPlayersTrackingEntityAndSelf(player, new ClientboundSurfStatePacket(player.getId(), heading, turn, packet.flags()));
		});
		ServerPlayNetworking.registerGlobalReceiver(ServerboundWantsToSurfPacket.TYPE, (packet, context) -> {
			context.player().setAttached(SurfingDataAttachmentTypes.WANTS_TO_SURF, packet.wantsToSurf());
		});
		ServerPlayNetworking.registerGlobalReceiver(ServerboundSurfCrashPacket.TYPE, (packet, context) -> {
			if(context.player() instanceof ServerPlayer player) SurfPhysics.handleCrash(player, packet.impact());
		});
		ServerPlayNetworking.registerGlobalReceiver(ServerboundSurfBailPacket.TYPE, (packet, context) -> {
			SurfPhysics.handleBail(context.player());
		});
		ServerPlayNetworking.registerGlobalReceiver(ServerboundSurfCleanLandingPacket.TYPE, (packet, context) -> {
			context.player().awardStat(ShieldSurfingStats.SUCCESSFUL_TRICKS);
		});
		ClientPlayNetworking.registerGlobalReceiver(ClientboundSurfStatePacket.TYPE, (packet, context) -> {
			if(!(context.player().level().getEntity(packet.entityId()) instanceof Player player) || player.isLocalPlayer()) return;
			SurfPhysics.state(player).applyRemote(packet.heading(), packet.turn(), packet.flags());
		});
	}

	public static void sendToPlayersTrackingEntityAndSelf(Entity entity, CustomPacketPayload payload, CustomPacketPayload... payloads) {
		if (entity.level().isClientSide()) {
			throw new IllegalStateException("Cannot send clientbound payloads on the client");
		} else {
			ChunkSource var4 = entity.level().getChunkSource();
			if (var4 instanceof ServerChunkCache) {
				ServerChunkCache chunkCache = (ServerChunkCache)var4;
				chunkCache.sendToTrackingPlayersAndSelf(entity, ServerPlayNetworking.createClientboundPacket(payload));
			}

		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
