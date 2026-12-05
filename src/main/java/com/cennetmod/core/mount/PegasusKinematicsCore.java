package com.cennetmod.core.mount;

public final class PegasusKinematicsCore {
    public static final float BASE_SPEED = 0.30F;
    public static final float STRAFE_MULT = 0.50F;
    public static final float REVERSE_MULT = 0.25F;
    public static final float LEAN_CLAMP_DEG = 12.0F;
    public static final float PITCH_TRANSFER = 0.50F;

    public record DriveResult(float strafe, float forward, float bodyLeanDeg, float steeringYawDeg, float pitchDeg) {}

    public static float clamp(float v, float min, float max) {
        return Math.max(min, Math.min(max, v));
    }

    public static DriveResult compute(float xInput, float zInput, float passengerPitch) {
        float x = clamp(xInput, -1.0F, 1.0F);
        float z = clamp(zInput, -1.0F, 1.0F);
        float strafe = x * STRAFE_MULT;
        float forward = (z <= 0.0F) ? (z * REVERSE_MULT) : z;
        float lean = clamp(-x * LEAN_CLAMP_DEG, -LEAN_CLAMP_DEG, LEAN_CLAMP_DEG);
        float steer = clamp(x * 25.0F, -25.0F, 25.0F);
        return new DriveResult(strafe, forward, lean, steer, passengerPitch * PITCH_TRANSFER);
    }
}
