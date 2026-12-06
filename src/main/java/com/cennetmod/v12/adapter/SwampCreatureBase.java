package com.cennetmod.v12.adapter;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public abstract class SwampCreatureBase extends Monster {
    protected int telegraphTicks = 0;
    protected int retreatTicks = 0;
    protected int phaseWindowTicks = 0;

    protected SwampCreatureBase(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    protected int getTelegraphDurationTicks() { return 22; } // ~1.1 sn (0.8-1.5 sn araligi)
    protected int getRetreatDurationTicks() { return 140; }  // 7 sn (6-10 sn araligi)
    protected SoundEvent getTelegraphSound() { return SoundEvents.WATER_AMBIENT; }
    protected boolean isPassiveToLight() { return false; }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.15D, false));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.85D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        if (!isPassiveToLight()) {
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ServerLevel sl = (ServerLevel) this.level();
        if (retreatTicks > 0) {
            retreatTicks--;
            LivingEntity t = this.getTarget();
            if (t != null) {
                Vec3 away = this.position().subtract(t.position()).normalize().scale(0.28);
                this.setDeltaMovement(away.x, this.getDeltaMovement().y, away.z);
            }
            return;
        }

        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive() && this.distanceToSqr(target) < 16.0 * 16.0) {
            if (telegraphTicks == 0 && this.tickCount % 60 == 0) {
                telegraphTicks = getTelegraphDurationTicks();
                this.playSound(getTelegraphSound(), 0.9F, 0.85F);
                sl.sendParticles(ParticleTypes.SPLASH, getX(), getY() + 0.3, getZ(), 10, 0.5, 0.2, 0.5, 0.05);
            }
            if (telegraphTicks > 0) {
                telegraphTicks--;
                this.getNavigation().stop();
                sl.sendParticles(ParticleTypes.GLOW, getX(), getY() + getBbHeight() * 0.8, getZ(), 2, 0.25, 0.15, 0.25, 0.01);
            }
        }
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean ok = super.doHurtTarget(target);
        if (ok && !this.level().isClientSide) {
            this.retreatTicks = getRetreatDurationTicks();
        }
        return ok;
    }
}
