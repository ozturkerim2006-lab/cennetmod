package com.cennetmod.entity.guve;

import com.cennetmod.entity.common.EntityConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;

import java.util.EnumSet;

/** Isiga 6-14 blok mesafede kumelenen, isik kapaninca 3-6 sn'de dagilan guve. Kendi dosyasi: GuveEntity + GuveModel + GuveRenderer + entity_config/guve.json */
public class GuveEntity extends PathfinderMob {
    public static final String ID = "guve";
    private final EntityConfig cfg = EntityConfig.load(ID);

    public GuveEntity(EntityType<? extends GuveEntity> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder attributes() {
        EntityConfig c = EntityConfig.load(ID);
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, c.num("health", 4.0D))
                .add(Attributes.FLYING_SPEED, c.num("speed", 0.6D))
                .add(Attributes.MOVEMENT_SPEED, 0.2D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(true);
        return nav;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new ApproachLightGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 1.0D));
    }

    @Override public boolean causeFallDamage(float d, float m, net.minecraft.world.damagesource.DamageSource s) { return false; }

    /** Isik kaynagina yaklas, kumelen; isik yok olunca disperse suresi boyunca uzaklas. */
    static class ApproachLightGoal extends Goal {
        private final GuveEntity m;
        private BlockPos light;
        private int scanCooldown = 0;
        private int lostTicks = 0;
        private int disperseTicks = 0;

        ApproachLightGoal(GuveEntity m) { this.m = m; setFlags(EnumSet.of(Flag.MOVE)); }

        private int minLight() { return m.cfg.integer("min_block_light", 13); }

        private BlockPos findLight() {
            double[] r = m.cfg.range("cluster_distance", 6, 14);
            for (int i = 0; i < 16; i++) { // 16 ornek: tam tarama yok (performans)
                double a = m.random.nextDouble() * Math.PI * 2.0D;
                double d = r[0] + m.random.nextDouble() * (r[1] - r[0]);
                BlockPos p = m.blockPosition().offset((int) (Math.cos(a) * d), m.random.nextInt(7) - 3, (int) (Math.sin(a) * d));
                if (m.level().getBrightness(LightLayer.BLOCK, p) >= minLight() && m.level().getBlockState(p).isAir()) return p;
            }
            return null;
        }

        @Override public boolean canUse() {
            if (--scanCooldown > 0) return false;
            scanCooldown = 20;
            light = findLight();
            return light != null;
        }

        @Override public boolean canContinueToUse() { return light != null && (disperseTicks > 0 || lostTicks == 0); }

        @Override public void start() { lostTicks = 0; disperseTicks = 0; }

        @Override public void stop() { light = null; m.getNavigation().stop(); }

        @Override public void tick() {
            if (light == null) return;
            boolean lit = m.level().getBrightness(LightLayer.BLOCK, light) >= minLight();
            if (lit && disperseTicks == 0) {
                if (m.tickCount % 20 == 0) {
                    m.getNavigation().moveTo(light.getX() + m.random.nextInt(5) - 2, light.getY() + m.random.nextInt(3) - 1, light.getZ() + m.random.nextInt(5) - 2, 1.0D);
                }
            } else {
                if (lostTicks == 0) {
                    lostTicks = 1;
                    disperseTicks = (int) (m.cfg.roll("disperse_seconds", 3, 6, m.random) * 20.0D);
                }
                if (m.tickCount % 20 == 0) {
                    m.getNavigation().moveTo(m.getX() + (m.random.nextDouble() - 0.5D) * 24.0D, m.getY() + m.random.nextInt(5) - 2, m.getZ() + (m.random.nextDouble() - 0.5D) * 24.0D, 1.4D);
                }
                if (--disperseTicks <= 0) { disperseTicks = 0; light = null; }
            }
        }
    }
}
