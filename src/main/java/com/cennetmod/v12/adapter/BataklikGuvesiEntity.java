package com.cennetmod.v12.adapter;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class BataklikGuvesiEntity extends SwampCreatureBase {
    public BataklikGuvesiEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 12.0D)
            .add(Attributes.ATTACK_DAMAGE, 1.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.28D)
            .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override protected int getTelegraphDurationTicks() { return 16; }
    @Override protected int getRetreatDurationTicks() { return 100; }
    @Override protected SoundEvent getTelegraphSound() { return SoundEvents.AMETHYST_BLOCK_CHIME; }
    @Override protected boolean isPassiveToLight() { return true; }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        net.minecraft.world.entity.player.Player p = this.level().getNearestPlayer(this, 14.0);
        if (p != null) {
            boolean hasLight = p.getMainHandItem().getItem() instanceof com.cennetmod.ZifiriMesale
                || p.getOffhandItem().getItem() instanceof com.cennetmod.ZifiriMesale;
            if (hasLight && this.distanceToSqr(p) > 36.0) {
                this.getNavigation().moveTo(p, 1.0D);
            } else if (!hasLight && this.distanceToSqr(p) < 100.0) {
                net.minecraft.world.phys.Vec3 away = this.position().subtract(p.position()).normalize().scale(6.0);
                this.getNavigation().moveTo(getX() + away.x, getY(), getZ() + away.z, 1.15D);
            }
        }
    }
}
