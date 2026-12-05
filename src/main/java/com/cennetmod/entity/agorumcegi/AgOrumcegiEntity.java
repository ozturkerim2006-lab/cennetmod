package com.cennetmod.entity.agorumcegi;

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

/** Aginin icinden cikan kucuk orumcek. Ip tiriltisi ve cikirtiyla telegraph verir. Kendi dosyasi: AgOrumcegiEntity + AgOrumcegiModel + AgOrumcegiRenderer + entity_config/ag_orumcegi.json */
public class AgOrumcegiEntity extends TelegraphMob {
    public static final String ID = "ag_orumcegi";

    public AgOrumcegiEntity(EntityType<? extends AgOrumcegiEntity> type, Level level) {
        super(type, level, ID);
    }

    public static AttributeSupplier.Builder attributes() {
        EntityConfig c = EntityConfig.load(ID);
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, c.num("health", 8))
                .add(Attributes.MOVEMENT_SPEED, c.num("speed", 0.32))
                .add(Attributes.ATTACK_DAMAGE, c.num("damage", 2))
                .add(Attributes.FOLLOW_RANGE, c.num("follow_range", 24.0D));
    }

    @Override
    protected void telegraphEffect(ServerLevel l) {
        l.sendParticles(ParticleTypes.CRIT, getX(), getY() + 0.1D, getZ(), 12, 0.6D, 0.1D, 0.6D, 0.02D);
        l.sendParticles(ParticleTypes.GLOW, getX(), getY() + 0.5D, getZ(), 3, 0.4D, 0.3D, 0.4D, 0.0D);
        this.playSound(SoundEvents.SPIDER_AMBIENT, 1.0F, 1.4F);
    }
}
