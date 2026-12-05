package com.cennetmod.entity.bataklikelit;

import com.cennetmod.entity.common.EntityConfig;
import com.cennetmod.entity.common.TelegraphMob;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

/** Bolgesel elit bataklik canlisi. Bolge basina en fazla 1 aktif; 2-3 saldiri + 3-5 sn aciklik. Kendi dosyasi: BataklikElitEntity + BataklikElitModel + BataklikElitRenderer + entity_config/bataklik_elit.json */
public class BataklikElitEntity extends TelegraphMob {
    public static final String ID = "bataklik_elit";

    public BataklikElitEntity(EntityType<? extends BataklikElitEntity> type, Level level) {
        super(type, level, ID);
    }

    public static AttributeSupplier.Builder attributes() {
        EntityConfig c = EntityConfig.load(ID);
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, c.num("health", 120))
                .add(Attributes.MOVEMENT_SPEED, c.num("speed", 0.26))
                .add(Attributes.ATTACK_DAMAGE, c.num("damage", 10))
                .add(Attributes.FOLLOW_RANGE, c.num("follow_range", 24.0D));
    }

    @Override
    protected void telegraphEffect(ServerLevel l) {
        l.sendParticles(ParticleTypes.GLOW, getX(), getY() + 0.1D, getZ(), 12, 0.6D, 0.1D, 0.6D, 0.02D);
        l.sendParticles(ParticleTypes.GLOW, getX(), getY() + 0.5D, getZ(), 3, 0.4D, 0.3D, 0.4D, 0.0D);
        this.playSound(SoundEvents.WARDEN_HEARTBEAT, 1.0F, 0.8F);
    }

    private int attacksThisPhase = 0;
    private int attacksDone = 0;
    private int gapTicks = 0;
    private boolean claimed = false;

    @Override protected boolean alwaysAggressive() { return true; }
    @Override protected boolean canStartTelegraph() { return gapTicks <= 0; }
    public boolean isVulnerableWindow() { return gapTicks > 0; }

    @Override
    protected void onStrikeFinished() {
        if (attacksThisPhase <= 0) attacksThisPhase = (int) Math.round(cfg.roll("attacks_per_phase", 2, 3, random));
        if (++attacksDone >= attacksThisPhase) {
            attacksDone = 0;
            attacksThisPhase = 0;
            gapTicks = (int) (cfg.roll("phase_gap_seconds", 3, 5, random) * 20.0D);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        if (!claimed) {
            claimed = true;
            if (!EliteRegionLimiter.tryClaim(this)) { discard(); return; }
        }
        if (gapTicks > 0) gapTicks--;
    }

    @Override
    public void remove(RemovalReason reason) {
        EliteRegionLimiter.release(this);
        super.remove(reason);
    }
}
