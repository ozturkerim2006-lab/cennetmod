package com.cennetmod.v12.adapter;

import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class PegasusCarriageEntity extends Mob {
    public static final float BASE_SPEED = 0.30F;
    public static final float STRAFE_MULT = 0.50F;
    public static final float REVERSE_MULT = 0.25F;
    public static final float LEAN_CLAMP_DEG = 12.0F;
    public static final float PITCH_TRANSFER = 0.50F;

    private float bodyLeanDeg = 0.0F;
    private float wheelAngleRad = 0.0F;
    private float steeringDeg = 0.0F;

    public PegasusCarriageEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 60.0D)
            .add(Attributes.MOVEMENT_SPEED, BASE_SPEED)
            .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            if (this.getPassengers().size() < 2) {
                player.startRiding(this);
                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        Entity first = this.getFirstPassenger();
        return first instanceof LivingEntity le ? le : null;
    }

    @Override
    public boolean causeFallDamage(float dist, float mult, DamageSource src) {
        return false;
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction callback) {
        if (this.hasPassenger(passenger)) {
            boolean driver = (passenger == this.getFirstPassenger());
            double yOff = this.getBbHeight() + (driver ? -0.10D : 0.0D);
            double zOff = driver ? 0.0D : -0.85D;
            float rad = this.getYRot() * ((float) Math.PI / 180.0F);
            double ox = -Mth.sin(rad) * zOff;
            double oz = Mth.cos(rad) * zOff;
            callback.accept(passenger, this.getX() + ox, this.getY() + yOff, this.getZ() + oz);
        }
    }

    @Override
    public void travel(Vec3 travelVector) {
        LivingEntity ctrl = this.getControllingPassenger();
        if (this.isAlive() && ctrl instanceof Player p) {
            float x = Mth.clamp(p.xxa, -1.0F, 1.0F);
            float z = Mth.clamp(p.zza, -1.0F, 1.0F);
            float strafe = x * STRAFE_MULT;
            float forward = (z <= 0.0F) ? (z * REVERSE_MULT) : z;

            this.setYRot(p.getYRot());
            this.yRotO = this.getYRot();
            this.setXRot(p.getXRot() * PITCH_TRANSFER);
            this.setRot(this.getYRot(), this.getXRot());
            this.yBodyRot = this.getYRot();
            this.yHeadRot = this.yBodyRot;

            this.steeringDeg = Mth.clamp(x * 24.0F, -24.0F, 24.0F);
            this.bodyLeanDeg = Mth.lerp(0.25F, this.bodyLeanDeg, Mth.clamp(-x * LEAN_CLAMP_DEG, -LEAN_CLAMP_DEG, LEAN_CLAMP_DEG));
            this.setSpeed(BASE_SPEED);
            super.travel(new Vec3(strafe, travelVector.y, forward));

            double dist = this.getDeltaMovement().horizontalDistance();
            this.wheelAngleRad += (float) (dist / 0.45D);
            return;
        }
        this.steeringDeg = Mth.lerp(0.2F, this.steeringDeg, 0.0F);
        this.bodyLeanDeg = Mth.lerp(0.2F, this.bodyLeanDeg, 0.0F);
        super.travel(travelVector);
    }

    public float getBodyLeanDeg() { return bodyLeanDeg; }
    public float getWheelAngleRad() { return wheelAngleRad; }
    public float getSteeringDeg() { return steeringDeg; }
    public boolean isMoving() { return getDeltaMovement().horizontalDistanceSqr() > 1.0E-4; }
}
