package uk.sigma_co.shield_surfing.networking;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import uk.sigma_co.shield_surfing.networking.protocol.*;

public class ShieldSurfingPackets {
	private ShieldSurfingPackets() {}

	public static void initialize() {
		PayloadTypeRegistry.serverboundPlay().register(ServerboundSurfStatePacket.TYPE, ServerboundSurfStatePacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(ServerboundWantsToSurfPacket.TYPE, ServerboundWantsToSurfPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(ServerboundSurfCrashPacket.TYPE, ServerboundSurfCrashPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(ServerboundSurfBailPacket.TYPE, ServerboundSurfBailPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(ServerboundSurfCleanLandingPacket.TYPE, ServerboundSurfCleanLandingPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(ClientboundSurfStatePacket.TYPE, ClientboundSurfStatePacket.STREAM_CODEC);
	}
}
