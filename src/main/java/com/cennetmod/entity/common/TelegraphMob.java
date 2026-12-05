package com.cennetmod.entity.common;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/**
 * Telegraph'li saldiri: IDLE -> TELEGRAPH -> STRIKE -> RETREAT.
 * Telegraph yalnizca ses/parcacik/su dalgasi gibi gorulmeden de algilanan ipuclariyla yapilir (hedef: >=%70 gorulmeden).
 * Tum sayilar entity_config/<id>.json'dan gelir (BASLANGIC_VARSAYIMI).
 */
public abstract class TelegraphMob extends PathfinderMob {
    public enum Phase { IDLE, TELEGRAPH, STRIKE, RETREAT }

    protected final EntityConfig cfg;
    protected Phase phase = Phase.IDLE;
    protected int phaseTicks = 0;
    private boolean aggressiveTonight = false;
    private long lastRollDay = -1L;

    protected TelegraphMob(EntityType<? extends PathfinderMob> type, Level level, String configId) {
        super(type, level);
        this.cfg = EntityConfig.load(configId);
    }

    public Phase phase() { return phase; }

    /** Ses + parcacik + su dalgasi gibi gorus gerektirmeyen ipuclari. */
    protected abstract void telegraphEffect(ServerLevel level);

    protected boolean alwaysAggressive() { return false; }
    protected boolean canStartTelegraph() { return true; }
    protected void onStrikeFinished() { }

    protected void registerMovementGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new TelegraphAttackGoal(this));
        registerMovementGoals();
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /** Gece saldirganligi: her gece bir kez config araligindaki olasilikla zar atilir. */
    public boolean mayAttackNow() {
        if (alwaysAggressive() || getLastHurtByMob() != null) return true;
        long day = level().getDayTime() / 24000L;
        if (day != lastRollDay) {
            lastRollDay = day;
            aggressiveTonight = random.nextDouble() < cfg.roll("night_aggression_chance", 0.35, 0.55, random);
        }
        return level().isNight() && aggressiveTonight;
    }

    protected static class TelegraphAttackGoal extends Goal {
        private final TelegraphMob m;
        private LivingEntity target;

        TelegraphAttackGoal(TelegraphMob m) {
            this.m = m;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override public boolean canUse() {
            target = m.getTarget();
            return target != null && target.isAlive() && m.mayAttackNow() && m.canStartTelegraph();
        }

        @Override public boolean canContinueToUse() {
            return m.phase != Phase.IDLE || (target != null && target.isAlive() && m.mayAttackNow());
        }

        @Override public void stop() { m.phase = Phase.IDLE; m.phaseTicks = 0; m.getNavigation().stop(); }

        @Override public void tick() {
            if (target == null || !(m.level() instanceof ServerLevel sl)) return;
            double reach = m.cfg.num("reach", 2.0D) + target.getBbWidth() * 0.5D;
            double dist = Math.sqrt(m.distanceToSqr(target));
            switch (m.phase) {
                case IDLE -> {
                    m.getLookControl().setLookAt(target);
                    m.getNavigation().moveTo(target, 1.0D);
                    if (dist <= reach + 0.5D && m.canStartTelegraph()) {
                        m.phase = Phase.TELEGRAPH;
                        m.phaseTicks = (int) (m.cfg.roll("telegraph_seconds", 0.8, 1.5, m.random) * 20.0D);
                        m.getNavigation().stop();
                    }
                }
                case TELEGRAPH -> {
                    m.getLookControl().setLookAt(target);
                    if (m.phaseTicks % 4 == 0) m.telegraphEffect(sl);
                    if (--m.phaseTicks <= 0) { m.phase = Phase.STRIKE; m.phaseTicks = 4; }
                }
                case STRIKE -> {
                    if (dist <= reach + 1.0D) m.doHurtTarget(target);
                    m.onStrikeFinished();
                    m.phase = Phase.RETREAT;
                    m.phaseTicks = (int) (m.cfg.roll("retreat_seconds", 6, 10, m.random) * 20.0D);
                }
                case RETREAT -> {
                    if (m.phaseTicks % 20 == 0) {
                        Vec3 away = DefaultRandomPos.getPosAway(m, 10, 4, target.position());
                        if (away != null) m.getNavigation().moveTo(away.x, away.y, away.z, 1.1D);
                    }
                    if (--m.phaseTicks <= 0) m.phase = Phase.IDLE;
                }
            }
        }
    }
}
