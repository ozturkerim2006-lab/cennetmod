package com.cennetmod.entity.pegasus;

import com.cennetmod.entity.common.EntityConfig;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Pegasus arabasi: gercek entity + mount. Surus server/client travel'inda, render callback'inde degil.
 * Kendi dosyasi: PegasusEntity + PegasusModel + PegasusRenderer + entity_config/pegasus.json
 * Tum sayilar BASLANGIC_VARSAYIMI; pegasus.json'dan degistirilir. Intro/geliş animasyonuna DOKUNMAZ.
 */
public class PegasusEntity extends Mob {
    public static final String ID = "pegasus";
    public enum AnimState { IDLE, DRIVE }

    private final EntityConfig cfg = EntityConfig.load(ID);

    // Istemci gorsel durumu (kayit edilmez, hareketten turetilir)
    public AnimState animState = AnimState.IDLE;
    public float leanDeg = 0.0F;
    public float steerDeg = 0.0F;
    public float wheelPhase = 0.0F; // kat edilen mesafe (blok), isaretli

    private Vec3 lastValidPos = Vec3.ZERO;
    private boolean lastValidInit = false;
    private int idleTicks = 0;

    public PegasusEntity(EntityType<? extends PegasusEntity> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder attributes() {
        EntityConfig c = EntityConfig.load(ID);
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, c.num("health", 40.0D))
                .add(Attributes.MOVEMENT_SPEED, c.num("speed", 0.30D))
                .add(Attributes.STEP_HEIGHT, c.num("step_height", 1.0D));
    }

    /** Bilet item'i bunu cagirir: oyuncunun onunde guvenli bir yere yeni arac koyar. */
    public static PegasusEntity summon(ServerLevel level, ServerPlayer player, EntityType<PegasusEntity> type) {
        PegasusEntity e = type.create(level);
        if (e == null) return null;
        Vec3 look = player.getLookAngle();
        double x = player.getX() + look.x * 3.0D;
        double z = player.getZ() + look.z * 3.0D;
        e.moveTo(x, player.getY(), z, player.getYRot(), 0.0F);
        level.addFreshEntity(e);
        return e;
    }

    // ---- Binme / yolcu ----
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player.isSecondaryUseActive()) return InteractionResult.PASS;
        if (!level().isClientSide) {
            return player.startRiding(this) ? InteractionResult.CONSUME : InteractionResult.PASS;
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return getPassengers().size() < cfg.integer("seats", 4);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        Entity first = getFirstPassenger();
        return first instanceof Player p ? p : null;
    }

    /** Koltuk: surucu = config seat_offset; diger yolcular arkaya dizilir. */
    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dims, float scale) {
        double[] seat = cfg.vec("seat_offset", 0.0D, -0.1D, 0.0D);
        int i = Math.max(0, getPassengers().indexOf(passenger));
        double side = (i % 2 == 0) ? 0.0D : ((i / 2 % 2 == 0) ? -0.4D : 0.4D);
        double back = i == 0 ? 0.0D : -0.7D * ((i + 1) / 2);
        return new Vec3(seat[0] + side, dims.height() + seat[1], seat[2] + back);
    }

    // ---- Surus (travel kalibi) ----
    private static float clamp1(float v) {
        if (Float.isNaN(v) || Float.isInfinite(v)) return 0.0F; // guvenli input dogrulamasi
        return Math.max(-1.0F, Math.min(1.0F, v));
    }

    @Override
    public void travel(Vec3 travelVector) {
        LivingEntity driver = getControllingPassenger();
        if (isVehicle() && driver != null && isAlive()) {
            setYRot(driver.getYRot());
            yRotO = getYRot();
            setXRot(driver.getXRot() * (float) cfg.num("passenger_pitch_factor", 0.5D));
            setRot(getYRot(), getXRot());
            yBodyRot = getYRot();
            yHeadRot = getYRot();

            float strafe = clamp1(driver.xxa) * (float) cfg.num("strafe_factor", 0.50D);
            float forward = clamp1(driver.zza);
            if (forward <= 0.0F) forward *= (float) cfg.num("reverse_factor", 0.25D);

            setSpeed((float) getAttributeValue(Attributes.MOVEMENT_SPEED));
            super.travel(new Vec3(strafe, travelVector.y, forward));
            calculateEntityAnimation(false);
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    public void tick() {
        super.tick();

        // Gorsel durum: kat edilen mesafe, lean, steering, IDLE/DRIVE (hem istemci hem sunucu, tick'te 1 kez)
        double dx = getX() - xo;
        double dz = getZ() - zo;
        double yaw = Math.toRadians(getYRot());
        double fwd = dx * -Math.sin(yaw) + dz * Math.cos(yaw);
        double lat = dx * Math.cos(yaw) + dz * Math.sin(yaw);
        double refSpeed = Math.max(0.01D, getAttributeValue(Attributes.MOVEMENT_SPEED));
        double clampDeg = cfg.num("body_lean_clamp_deg", 12.0D);
        leanDeg = (float) Math.max(-clampDeg, Math.min(clampDeg, -lat / refSpeed * clampDeg));
        steerDeg = Math.max(-30.0F, Math.min(30.0F, (getYRot() - yRotO) * 3.0F));
        wheelPhase += (float) (Math.signum(fwd) * Math.sqrt(dx * dx + dz * dz));
        animState = (getControllingPassenger() != null && dx * dx + dz * dz > 1.0E-4D) ? AnimState.DRIVE : AnimState.IDLE;

        if (level().isClientSide) return;

        // Sunucu: hiz dogrulamasi + reconciliation (cok hizli gelen konumu geri al)
        Vec3 pos = position();
        if (!lastValidInit) { lastValidPos = pos; lastValidInit = true; }
        double step = Math.sqrt((pos.x - lastValidPos.x) * (pos.x - lastValidPos.x) + (pos.z - lastValidPos.z) * (pos.z - lastValidPos.z));
        if (isVehicle() && step > cfg.num("max_step_per_tick", 1.0D)) {
            setPos(lastValidPos.x, lastValidPos.y, lastValidPos.z);
            setDeltaMovement(Vec3.ZERO);
            if (getControllingPassenger() instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundMoveVehiclePacket(this));
            }
        } else {
            lastValidPos = pos;
        }

        // Yolcusuz kalirsa config suresi sonunda despawn (chunk/entity sismesini onler)
        if (!isVehicle()) {
            if (++idleTicks > cfg.integer("idle_despawn_seconds", 300) * 20) discard();
        } else {
            idleTicks = 0;
        }
    }

    @Override public boolean removeWhenFarAway(double distance) { return !isVehicle() && distance > 128.0D * 128.0D; }
    @Override public boolean isPushable() { return false; }
}
