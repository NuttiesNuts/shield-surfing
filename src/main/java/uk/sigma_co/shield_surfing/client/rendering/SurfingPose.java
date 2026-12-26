package uk.sigma_co.shield_surfing.client.rendering;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import uk.sigma_co.shield_surfing.util.MthUtil;

public final class SurfingPose {
    private static final float KNEE = 0.45f;
	private static final float TUCK_KNEE = 0.85f;
	private static final float AIR_LEG_BACK = 0.35f;
	private static final float BODY_PITCH = 0.25f;
	private static final float AIR_PITCH = 0.2f;
	private static final float FLIP_PITCH = 0.45f;
	private static final float LEG_SPLAY = 0.08f;
	private static final float AIR_SPREAD = 1.0f;
	private static final float SPIN_TWIST = 0.7f;
	private static final float STANCE_WIDTH = 4f;
	
    public static void flying(HumanoidModel<?> m) {
        float hipX = STANCE_WIDTH - 12 * Mth.cos(AIR_LEG_BACK) * Mth.sin(LEG_SPLAY);
        m.rightLeg.setPos(-hipX, 12, 0);
        m.rightLeg.setRotation(AIR_LEG_BACK, 0, LEG_SPLAY);
        m.leftLeg.setPos(hipX, 12, 0);
        m.leftLeg.setRotation(AIR_LEG_BACK, 0, -LEG_SPLAY);
    }

    public static void ride(HumanoidModel<?> m, SurfableRenderData.Ride r) {
        float air = r.air(), flip = r.flipAnim(), spin = r.spinAnim(), tuck = r.tuck(), brake = r.brake();

        float groundKnee = Mth.lerp(tuck, KNEE, TUCK_KNEE) + 0.15f * brake;
        float hipKnee = Mth.lerp(air, groundKnee, KNEE);
        float legRot = Mth.lerp(air, -groundKnee, AIR_LEG_BACK);
        float splayCos = Mth.cos(LEG_SPLAY), splaySin = Mth.sin(LEG_SPLAY);
        float hipY = 24 - 12 * Mth.cos(hipKnee) * splayCos;
        float hipX = STANCE_WIDTH - 12 * Mth.cos(legRot) * splaySin;
        float hipZ = 12 * Mth.sin(hipKnee);
        float feetY = hipY + 12 * Mth.cos(legRot) * splayCos;
        float feetZ = hipZ + 12 * Mth.sin(legRot);

        float pitch = BODY_PITCH + 0.35f * r.curve() - 0.35f * brake + 0.3f * tuck + air * (AIR_PITCH + FLIP_PITCH * flip);
        float bodyY = hipY - 12 * Mth.cos(pitch);
        float bodyZ = hipZ - 12 * Mth.sin(pitch);
        float shoulderY = bodyY + 2 * Mth.cos(pitch);
        float shoulderZ = bodyZ + 2 * Mth.sin(pitch);
        float twist = SPIN_TWIST * spin;
        float shoulderX = 5 * Mth.cos(twist), shoulderShift = 5 * Mth.sin(twist);

        m.head.x = 0;
        m.head.y = bodyY;
        m.head.z = bodyZ;
        m.head.yRot = MthUtil.clamp(m.head.yRot + 0.6f * spin, -Mth.HALF_PI, Mth.HALF_PI);
        m.head.zRot = 0;
        m.body.setPos(0, bodyY, bodyZ);
        m.body.setRotation(pitch, twist, 0);

        float spread = Mth.lerp(air, 0.55f + 0.3f * brake - 0.25f * tuck, AIR_SPREAD) + 0.4f * Mth.abs(spin);
        float armPitch = Mth.lerp(air, -0.3f * pitch - 0.4f * tuck, -0.5f);
        m.rightArm.setPos(-shoulderX, shoulderY, shoulderZ + shoulderShift);
        m.rightArm.setRotation(armPitch, twist, spread);
        m.leftArm.setPos(shoulderX, shoulderY, shoulderZ - shoulderShift);
        m.leftArm.setRotation(armPitch, twist, -spread - 0.3f * flip);
        aim(m.rightArm, flip, -2, feetY - 1, feetZ - 4.5f);

        m.rightLeg.setPos(-hipX, hipY, hipZ);
        m.rightLeg.setRotation(legRot, 0, LEG_SPLAY);
        m.leftLeg.setPos(hipX, hipY, hipZ);
        m.leftLeg.setRotation(legRot, 0, -LEG_SPLAY);
		m.root().y -= 1;
    }

    private static void aim(ModelPart arm, float w, float x, float y, float z) {
        float dx = x - arm.x, dy = y - arm.y, dz = z - arm.z;
        float len = Mth.sqrt(dx * dx + dy * dy + dz * dz);
        if (w <= 0 || len < 1e-4f) return;
        arm.xRot = Mth.lerp(w, arm.xRot, (float) Math.asin(MthUtil.clamp(dz / len, -1, 1)));
        arm.yRot = Mth.lerp(w, arm.yRot, 0);
        arm.zRot = Mth.lerp(w, arm.zRot, (float) Mth.atan2(-dx, dy));
    }
}
