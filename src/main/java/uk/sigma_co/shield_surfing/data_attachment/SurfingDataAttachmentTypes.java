package uk.sigma_co.shield_surfing.data_attachment;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.physics.SurfState;

public class SurfingDataAttachmentTypes {

	public static final AttachmentType<SurfState> SURF_STATE = AttachmentRegistry.create(
		ShieldSurfing.id("surf_state"),
		builder -> builder
		.initializer(SurfState::new)
	);

	public static final AttachmentType<Boolean> WANTS_TO_SURF = AttachmentRegistry.create(
		ShieldSurfing.id("wants_to_surf"),
		builder -> builder
			.syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
	);

	public static void initialize(){}
}
