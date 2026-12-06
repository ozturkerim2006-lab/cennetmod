package com.cennetmod.v12.core;

import java.util.*;

public final class CombatCore {
    public enum Phase { IDLE, UPSWING, ACTIVE_HIT, RECOVERY }
    public enum AnimPriority { IDLE(0), MOVEMENT(10), ROLL(20), ATTACK(30), DEATH_HURT(40), FIRST_INTRO_LOCKED(100);
        public final int weight; AnimPriority(int w) { this.weight = w; }
    }

    public static final int MAX_AABB_CANDIDATES = 30;
    public static final int UPSWING_TICKS = 5;
    public static final int ACTIVE_HIT_TICKS = 3;
    public static final int RECOVERY_TICKS = 8;
    public static final double DEFAULT_RANGE = 3.0;
    public static final double DEFAULT_CONE_DEG = 100.0;
    public static final float DEFAULT_KNOCKBACK = 0.35F;

    public static final class PlayerCombatState {
        public Phase phase = Phase.IDLE;
        public int phaseTick = 0;
        public int comboStep = 0;
        public int rollCooldownTicks = 0;
        public int rollActiveTicks = 0;
        public int rollCharges = 1;
        public boolean introLocked = false;
        public final Set<UUID> hitTargets = new HashSet<>();
    }

    public static boolean canStartRoll(PlayerCombatState st, boolean usingItem, boolean airborne, boolean swimming) {
        if (st.introLocked || usingItem || airborne || swimming) return false;
        if (st.phase == Phase.ACTIVE_HIT) return false;
        return st.rollCharges > 0 && st.rollCooldownTicks <= 0;
    }

    public static boolean startRoll(PlayerCombatState st, boolean usingItem, boolean airborne, boolean swimming) {
        if (!canStartRoll(st, usingItem, airborne, swimming)) return false;
        st.rollCharges--;
        st.rollCooldownTicks = 80; // 4.0 sn @ 20 TPS
        st.rollActiveTicks = 6;    // 3.0 blok / 6 tick
        st.phase = Phase.IDLE;
        st.phaseTick = 0;
        return true;
    }

    public static int computeClampedTorchLight(int dx, int dy, int dz) {
        int d = Math.abs(dx) + Math.abs(dy) + Math.abs(dz);
        return (d > 3) ? 0 : Math.max(0, 14 - d);
    }
}
