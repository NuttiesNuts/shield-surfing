package uk.sigma_co.shield_surfing.networking.protocol;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.shield_surfing.ShieldSurfing;

public record ClientboundSurfStatePacket(int entityId, float heading, float turn, int flags) implements CustomPacketPayload {
	public static final Type<ClientboundSurfStatePacket> TYPE = new Type<>(ShieldSurfing.id("surf_state_clientbound"));
	public static final StreamCodec<ByteBuf, ClientboundSurfStatePacket> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.VAR_INT, ClientboundSurfStatePacket::entityId,
		ByteBufCodecs.FLOAT, ClientboundSurfStatePacket::heading,
		ByteBufCodecs.FLOAT, ClientboundSurfStatePacket::turn,
		ByteBufCodecs.VAR_INT, ClientboundSurfStatePacket::flags,
		ClientboundSurfStatePacket::new
	);

	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
