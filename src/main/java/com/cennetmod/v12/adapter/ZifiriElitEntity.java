package com.cennetmod.v12.adapter;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class ZifiriElitEntity extends SwampCreatureBase {
    public ZifiriElitEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 160.0D)
            .add(Attributes.ATTACK_DAMAGE, 11.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.29D)
            .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override protected int getTelegraphDurationTicks() { return 28; }
    @Override protected int getRetreatDurationTicks() { return 80; }
    @Override protected SoundEvent getTelegraphSound() { return SoundEvents.WARDEN_HEARTBEAT; }
    @Override protected boolean isPassiveToLight() { return false; }

    private boolean phase2 = false;
    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (!phase2 && this.getHealth() <= this.getMaxHealth() * 0.5F) {
            phase2 = true;
            this.phaseWindowTicks = 80; // 4 sn faz gecis acikligi (3-5 sn)
            this.playSound(SoundEvents.WARDEN_ROAR, 1.4F, 0.75F);
        }
        if (phaseWindowTicks > 0) {
            phaseWindowTicks--;
            this.getNavigation().stop();
        }
    }
}
