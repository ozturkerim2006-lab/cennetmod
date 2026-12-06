package com.cennetmod.v12.adapter;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class CamurAvcisiEntity extends SwampCreatureBase {
    public CamurAvcisiEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 34.0D)
            .add(Attributes.ATTACK_DAMAGE, 6.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.26D)
            .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override protected int getTelegraphDurationTicks() { return 20; }
    @Override protected int getRetreatDurationTicks() { return 140; }
    @Override protected SoundEvent getTelegraphSound() { return SoundEvents.MUD_STEP; }
    @Override protected boolean isPassiveToLight() { return false; }
}
