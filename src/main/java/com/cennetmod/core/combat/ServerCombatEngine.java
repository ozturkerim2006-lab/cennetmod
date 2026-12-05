package com.cennetmod.core.combat;

import java.util.*;

public final class ServerCombatEngine {
    public static final int MAX_AABB_CANDIDATES = 30;

    public record Vec3d(double x, double y, double z) {
        public Vec3d sub(Vec3d o) { return new Vec3d(x - o.x, y - o.y, z - o.z); }
        public double dot(Vec3d o) { return x * o.x + y * o.y + z * o.z; }
        public double length() { return Math.sqrt(x * x + y * y + z * z); }
        public Vec3d normalize() {
            double l = length();
            return l < 1.0e-6 ? new Vec3d(0, 0, 1) : new Vec3d(x / l, y / l, z / l);
        }
    }

    public interface TargetProxy {
        UUID id();
        Vec3d center();
        double halfExtentXZ();
        double halfExtentY();
        boolean isValidTarget();
        boolean hasLineOfSightFrom(Vec3d attackerEye);
        void applyServerDamage(float damage, Vec3d knockbackDir, float knockbackStrength);
    }

    public static final class AttackState {
        public CombatPhase phase = CombatPhase.IDLE;
        public int phaseTick = 0;
        public int comboIndex = 0;
        public final Set<UUID> hitThisSwing = new HashSet<>();
    }

    public boolean tryStartAttack(AttackState st, boolean introLocked, float stamina, float staminaCost) {
        if (introLocked || st.phase != CombatPhase.IDLE || stamina < staminaCost) return false;
        st.phase = CombatPhase.UPSWING;
        st.phaseTick = 0;
        st.hitThisSwing.clear();
        return true;
    }

    public boolean canCancelIntoRoll(AttackState st, int upswingCancelLimit, int recoveryCancelAfter) {
        if (st.phase == CombatPhase.IDLE) return true;
        if (st.phase == CombatPhase.UPSWING) return st.phaseTick < upswingCancelLimit;
        if (st.phase == CombatPhase.RECOVERY) return st.phaseTick >= recoveryCancelAfter;
        return false;
    }

    public void tickServer(AttackState st, Vec3d eyePos, Vec3d lookDir, float baseDamage,
                           double range, double angleDeg, int upswingTicks, int activeTicks, int recoveryTicks,
                           float dmgMult, float knockback, List<TargetProxy> aabbCandidates) {
        if (st.phase == CombatPhase.IDLE) return;
        st.phaseTick++;

        switch (st.phase) {
            case UPSWING -> {
                if (st.phaseTick >= upswingTicks) {
                    st.phase = CombatPhase.ACTIVE_HIT;
                    st.phaseTick = 0;
                    st.hitThisSwing.clear();
                }
            }
            case ACTIVE_HIT -> {
                Vec3d forward = lookDir.normalize();
                double cosHalfCone = Math.cos(Math.toRadians(angleDeg * 0.5));
                int limit = Math.min(MAX_AABB_CANDIDATES, aabbCandidates.size());

                for (int i = 0; i < limit; i++) {
                    TargetProxy t = aabbCandidates.get(i);
                    if (!t.isValidTarget() || st.hitThisSwing.contains(t.id())) continue;

                    Vec3d delta = t.center().sub(eyePos);
                    double dist = delta.length();
                    if (dist - t.halfExtentXZ() > range) continue;
                    double alignment = delta.normalize().dot(forward);
                    if (alignment < cosHalfCone) continue;
                    if (!t.hasLineOfSightFrom(eyePos)) continue;

                    st.hitThisSwing.add(t.id());
                    t.applyServerDamage(baseDamage * dmgMult, delta.normalize(), knockback);
                }

                if (st.phaseTick >= activeTicks) {
                    st.phase = CombatPhase.RECOVERY;
                    st.phaseTick = 0;
                }
            }
            case RECOVERY -> {
                if (st.phaseTick >= recoveryTicks) {
                    st.phase = CombatPhase.IDLE;
                    st.phaseTick = 0;
                    st.comboIndex = (st.comboIndex + 1) % 3;
                }
            }
            default -> {}
        }
    }
}
