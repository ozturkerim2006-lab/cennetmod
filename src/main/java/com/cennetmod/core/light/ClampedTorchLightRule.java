package com.cennetmod.core.light;

public final class ClampedTorchLightRule {
    public static final int MAX_PROPAGATION_DISTANCE = 3;

    public static int computeTorchLightContribution(int dx, int dy, int dz) {
        int manhattan = Math.abs(dx) + Math.abs(dy) + Math.abs(dz);
        if (manhattan > MAX_PROPAGATION_DISTANCE) return 0;
        return Math.max(0, 14 - manhattan);
    }
}
