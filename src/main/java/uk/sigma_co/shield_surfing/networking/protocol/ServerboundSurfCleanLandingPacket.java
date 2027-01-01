package uk.sigma_co.shield_surfing.networking.protocol;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public record ServerboundSurfCleanLandingPacket() implements CustomPacketPayload {
	public static final ServerboundSurfCleanLandingPacket INSTANCE = new ServerboundSurfCleanLandingPacket();
	public static final Type<ServerboundSurfCleanLandingPacket> TYPE = new Type<>(ShieldSurfing.id("surf_clean_landing"));
	public static final StreamCodec<ByteBuf, ServerboundSurfCleanLandingPacket> STREAM_CODEC = StreamCodec.unit(INSTANCE);

	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
