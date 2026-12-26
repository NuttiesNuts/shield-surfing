package uk.sigma_co.shield_surfing.networking.protocol;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public record ServerboundSurfBailPacket() implements CustomPacketPayload {
	public static final ServerboundSurfBailPacket INSTANCE = new ServerboundSurfBailPacket();
	public static final Type<ServerboundSurfBailPacket> TYPE = new Type<>(ShieldSurfing.id("surf_bail"));
	public static final StreamCodec<ByteBuf, ServerboundSurfBailPacket> STREAM_CODEC = StreamCodec.unit(INSTANCE);

	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
