package com.cennetmod.entity.yayinbaligi;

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

/** Yayin baligi. Suda dev dalga ve baloncukla telegraph verir. Kendi dosyasi: YayinBaligiEntity + YayinBaligiModel + YayinBaligiRenderer + entity_config/yayin_baligi.json */
public class YayinBaligiEntity extends TelegraphMob {
    public static final String ID = "yayin_baligi";

    public YayinBaligiEntity(EntityType<? extends YayinBaligiEntity> type, Level level) {
        super(type, level, ID);
    }

    public static AttributeSupplier.Builder attributes() {
        EntityConfig c = EntityConfig.load(ID);
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, c.num("health", 26))
                .add(Attributes.MOVEMENT_SPEED, c.num("speed", 0.9))
                .add(Attributes.ATTACK_DAMAGE, c.num("damage", 5))
                .add(Attributes.FOLLOW_RANGE, c.num("follow_range", 24.0D));
    }

    @Override
    protected void telegraphEffect(ServerLevel l) {
        l.sendParticles(ParticleTypes.BUBBLE, getX(), getY() + 0.1D, getZ(), 12, 0.6D, 0.1D, 0.6D, 0.02D);
        l.sendParticles(ParticleTypes.GLOW, getX(), getY() + 0.5D, getZ(), 3, 0.4D, 0.3D, 0.4D, 0.0D);
        this.playSound(SoundEvents.GENERIC_SWIM, 1.0F, 0.5F);
    }

    @Override
    protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
        return new net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation(this, level);
    }

    @Override
    protected void registerMovementGoals() {
        this.goalSelector.addGoal(5, new net.minecraft.world.entity.ai.goal.RandomSwimmingGoal(this, 1.0D, 40));
    }

    @Override protected int decreaseAirSupply(int air) { return air; }
    @Override public boolean isPushedByFluid() { return false; }

    @Override
    public void travel(net.minecraft.world.phys.Vec3 v) {
        if (isEffectiveAi() && isInWater()) {
            moveRelative(getSpeed(), v);
            move(net.minecraft.world.entity.MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.9D));
        } else {
            super.travel(v);
        }
    }
}
