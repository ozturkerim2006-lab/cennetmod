package com.cennetmod.v12.adapter;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class AgOrumcegiEntity extends SwampCreatureBase {
    public AgOrumcegiEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 16.0D)
            .add(Attributes.ATTACK_DAMAGE, 4.5D)
            .add(Attributes.MOVEMENT_SPEED, 0.32D)
            .add(Attributes.FOLLOW_RANGE, 18.0D);
    }

    @Override protected int getTelegraphDurationTicks() { return 18; }
    @Override protected int getRetreatDurationTicks() { return 120; }
    @Override protected SoundEvent getTelegraphSound() { return SoundEvents.SPIDER_AMBIENT; }
    @Override protected boolean isPassiveToLight() { return false; }
}
