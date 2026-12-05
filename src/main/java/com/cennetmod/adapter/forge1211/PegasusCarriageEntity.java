package com.cennetmod.adapter.forge1211;

import com.cennetmod.core.mount.PegasusKinematicsCore;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class PegasusCarriageEntity extends Mob {
    private float bodyLeanDeg = 0.0F;
    private float wheelRotationRad = 0.0F;
    private float steeringYawDeg = 0.0F;

    public PegasusCarriageEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 40.0D)
            .add(Attributes.MOVEMENT_SPEED, PegasusKinematicsCore.BASE_SPEED);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide && this.getPassengers().size() < 2) {
            player.startRiding(this);
            return InteractionResult.CONSUME;
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        Entity first = this.getFirstPassenger();
        return first instanceof LivingEntity le ? le : null;
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction callback) {
        if (this.hasPassenger(passenger)) {
            boolean isDriver = (passenger == this.getFirstPassenger());
            double yOff = this.getBbHeight() + (isDriver ? -0.1D : 0.0D);
            double zLocal = isDriver ? 0.0D : -0.85D;
            float rad = this.getYRot() * ((float) Math.PI / 180.0F);
            double ox = -Mth.sin(rad) * zLocal;
            double oz = Mth.cos(rad) * zLocal;
            callback.accept(passenger, this.getX() + ox, this.getY() + yOff, this.getZ() + oz);
        }
    }

    @Override
    public void travel(Vec3 travelVector) {
        LivingEntity driver = this.getControllingPassenger();
        if (this.isAlive() && driver instanceof Player player) {
            PegasusKinematicsCore.DriveResult dr = PegasusKinematicsCore.compute(player.xxa, player.zza, player.getXRot());
            this.setYRot(player.getYRot());
            this.yRotO = this.getYRot();
            this.setXRot(dr.pitchDeg());
            this.setRot(this.getYRot(), this.getXRot());
            this.yBodyRot = this.getYRot();
            this.yHeadRot = this.yBodyRot;

            this.steeringYawDeg = dr.steeringYawDeg();
            this.bodyLeanDeg = dr.bodyLeanDeg();
            this.setSpeed(PegasusKinematicsCore.BASE_SPEED);
            super.travel(new Vec3(dr.strafe(), travelVector.y, dr.forward()));

            double horizDist = this.getDeltaMovement().horizontalDistance();
            this.wheelRotationRad += (float) (horizDist / 0.45D);
            return;
        }
        this.bodyLeanDeg = Mth.lerp(0.15F, this.bodyLeanDeg, 0.0F);
        super.travel(travelVector);
    }

    public float getBodyLeanDeg() { return bodyLeanDeg; }
    public float getWheelRotationRad() { return wheelRotationRad; }
    public float getSteeringYawDeg() { return steeringYawDeg; }
    public boolean isDriving() { return getControllingPassenger() != null && getDeltaMovement().horizontalDistanceSqr() > 1.0E-4; }
}
