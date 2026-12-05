package com.cennetmod.core.swamp;

import java.util.*;

public final class SwampEventBudget {
    public static final int MAX_FEAR_EVENTS_PER_PLAYER = 1;
    public static final int MAX_ELITES_PER_REGION = 1;

    private final Map<UUID, Integer> activeFearByPlayer = new HashMap<>();
    private final Map<UUID, Long> webCooldownUntilTick = new HashMap<>();
    private final Map<String, Integer> activeElitesByRegion = new HashMap<>();

    public boolean tryStartFearEvent(UUID playerId) {
        int cur = activeFearByPlayer.getOrDefault(playerId, 0);
        if (cur >= MAX_FEAR_EVENTS_PER_PLAYER) return false;
        activeFearByPlayer.put(playerId, cur + 1);
        return true;
    }

    public void endFearEvent(UUID playerId) {
        int cur = activeFearByPlayer.getOrDefault(playerId, 0);
        if (cur <= 1) activeFearByPlayer.remove(playerId);
        else activeFearByPlayer.put(playerId, cur - 1);
    }

    public boolean canTriggerWebEvent(UUID playerId, long gameTick) {
        return gameTick >= webCooldownUntilTick.getOrDefault(playerId, 0L);
    }

    public void setWebCooldown(UUID playerId, long gameTick, int cooldownSeconds) {
        int clamped = Math.max(20, Math.min(45, cooldownSeconds));
        webCooldownUntilTick.put(playerId, gameTick + clamped * 20L);
    }

    public boolean trySpawnRegionalElite(String regionKey) {
        int cur = activeElitesByRegion.getOrDefault(regionKey, 0);
        if (cur >= MAX_ELITES_PER_REGION) return false;
        activeElitesByRegion.put(regionKey, cur + 1);
        return true;
    }

    public void releaseRegionalElite(String regionKey) {
        int cur = activeElitesByRegion.getOrDefault(regionKey, 0);
        if (cur <= 1) activeElitesByRegion.remove(regionKey);
        else activeElitesByRegion.put(regionKey, cur - 1);
    }
}
