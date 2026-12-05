package com.cennetmod.entity.anakonda;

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

/** Anakonda. Bitki hisirtisi ve yaprak parcaciklariyla telegraph verir. Kendi dosyasi: AnakondaEntity + AnakondaModel + AnakondaRenderer + entity_config/anakonda.json */
public class AnakondaEntity extends TelegraphMob {
    public static final String ID = "anakonda";

    public AnakondaEntity(EntityType<? extends AnakondaEntity> type, Level level) {
        super(type, level, ID);
    }

    public static AttributeSupplier.Builder attributes() {
        EntityConfig c = EntityConfig.load(ID);
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, c.num("health", 24))
                .add(Attributes.MOVEMENT_SPEED, c.num("speed", 0.2))
                .add(Attributes.ATTACK_DAMAGE, c.num("damage", 5))
                .add(Attributes.FOLLOW_RANGE, c.num("follow_range", 24.0D));
    }

    @Override
    protected void telegraphEffect(ServerLevel l) {
        l.sendParticles(ParticleTypes.COMPOSTER, getX(), getY() + 0.1D, getZ(), 12, 0.6D, 0.1D, 0.6D, 0.02D);
        l.sendParticles(ParticleTypes.GLOW, getX(), getY() + 0.5D, getZ(), 3, 0.4D, 0.3D, 0.4D, 0.0D);
        this.playSound(SoundEvents.GRASS_STEP, 1.0F, 0.6F);
    }
}
