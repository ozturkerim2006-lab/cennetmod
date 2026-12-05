package com.cennetmod.core.combat;

public final class ServerRollAbility {
    public static final double DEFAULT_DISTANCE_BLOCKS = 3.0;
    public static final int DEFAULT_COOLDOWN_TICKS = 80; // 4.0 sn @ 20 TPS
    public static final int DEFAULT_MAX_CHARGES = 1;

    public static final class RollState {
        public int cooldownTicks = 0;
        public int activeRollTicks = 0;
        public int iframeTicks = 0;
        public int charges = DEFAULT_MAX_CHARGES;
    }

    public boolean tryStartRoll(RollState st, boolean usingItem, boolean jumpingOrAirborne, boolean swimming,
                                boolean introLocked, boolean attackAllowsCancel, float currentStamina,
                                float staminaCost, boolean iframeEnabled, float testIframeSeconds) {
        if (introLocked || !attackAllowsCancel) return false;
        if (usingItem || jumpingOrAirborne || swimming) return false;
        if (st.charges < 1 || st.cooldownTicks > 0 || currentStamina < staminaCost) return false;

        st.charges--;
        st.cooldownTicks = DEFAULT_COOLDOWN_TICKS;
        st.activeRollTicks = 6;
        st.iframeTicks = iframeEnabled ? Math.min(3, (int) Math.floor(Math.min(0.15f, testIframeSeconds) * 20f)) : 0;
        return true;
    }

    public void tickServer(RollState st) {
        if (st.activeRollTicks > 0) st.activeRollTicks--;
        if (st.iframeTicks > 0) st.iframeTicks--;
        if (st.cooldownTicks > 0) {
            st.cooldownTicks--;
            if (st.cooldownTicks == 0 && st.charges < DEFAULT_MAX_CHARGES) {
                st.charges++;
            }
        }
    }
}
