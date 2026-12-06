package com.cennetmod.v12.adapter;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class BataklikAnakondasiEntity extends SwampCreatureBase {
    public BataklikAnakondasiEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 38.0D)
            .add(Attributes.ATTACK_DAMAGE, 7.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.27D)
            .add(Attributes.FOLLOW_RANGE, 28.0D);
    }

    @Override protected int getTelegraphDurationTicks() { return 26; }
    @Override protected int getRetreatDurationTicks() { return 170; }
    @Override protected SoundEvent getTelegraphSound() { return SoundEvents.SPIDER_STEP; }
    @Override protected boolean isPassiveToLight() { return false; }
}
