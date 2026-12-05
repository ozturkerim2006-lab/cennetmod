package com.cennetmod.entity.bataklikelit;

import net.minecraft.world.entity.Entity;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Bolge basina en fazla 1 aktif elit. Bolge = 32x32 chunk (BASLANGIC_VARSAYIMI). */
public final class EliteRegionLimiter {
    private static final Map<String, UUID> ACTIVE = new ConcurrentHashMap<>();

    private EliteRegionLimiter() { }

    private static String key(Entity e) {
        return e.level().dimension().location() + ":" + (e.blockPosition().getX() >> 9) + ":" + (e.blockPosition().getZ() >> 9);
    }

    public static boolean tryClaim(Entity e) {
        UUID prev = ACTIVE.putIfAbsent(key(e), e.getUUID());
        return prev == null || prev.equals(e.getUUID());
    }

    public static void release(Entity e) {
        ACTIVE.remove(key(e), e.getUUID());
    }
}
