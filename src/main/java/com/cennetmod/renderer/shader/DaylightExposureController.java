package com.cennetmod.renderer.shader;

public final class DaylightExposureController {
    public static final float EV_MIN = -1.0F;
    public static final float EV_MAX = 1.0F;
    public static final float ADAPT_UP_PER_SEC = 2.0F;
    public static final float ADAPT_DOWN_PER_SEC = 1.0F;

    private float currentEV = -0.35F;

    public float update(float targetEV, float dtSeconds) {
        float clampedTarget = Math.max(EV_MIN, Math.min(EV_MAX, targetEV));
        float rate = (clampedTarget > currentEV) ? ADAPT_UP_PER_SEC : ADAPT_DOWN_PER_SEC;
        float alpha = 1.0F - (float) Math.exp(-rate * Math.max(0.0F, dtSeconds));
        currentEV += (clampedTarget - currentEV) * alpha;
        currentEV = Math.max(EV_MIN, Math.min(EV_MAX, currentEV));
        return currentEV;
    }

    public float getCurrentEV() {
        return currentEV;
    }
}
