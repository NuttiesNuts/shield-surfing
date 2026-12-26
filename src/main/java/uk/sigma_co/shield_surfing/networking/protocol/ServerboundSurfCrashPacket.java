package uk.sigma_co.shield_surfing.networking.protocol;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public record ServerboundSurfCrashPacket(float impact) implements CustomPacketPayload {
	public static final Type<ServerboundSurfCrashPacket> TYPE = new Type<>(ShieldSurfing.id("surf_crash"));
	public static final StreamCodec<ByteBuf, ServerboundSurfCrashPacket> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.FLOAT, ServerboundSurfCrashPacket::impact,
		ServerboundSurfCrashPacket::new
	);

	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
