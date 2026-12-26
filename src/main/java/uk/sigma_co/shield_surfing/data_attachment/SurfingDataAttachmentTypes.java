package uk.sigma_co.shield_surfing.data_attachment;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import uk.sigma_co.shield_surfing.ShieldSurfing;
import uk.sigma_co.shield_surfing.physics.SurfState;

public class SurfingDataAttachmentTypes {

	public static final AttachmentType<SurfState> SURF_STATE = AttachmentRegistry.create(
		ShieldSurfing.id("surf_state"),
		builder -> builder
		.initializer(SurfState::new) // The default value of the Attachment, if one has not been set.
	);

	public static void initialize(){}
}
