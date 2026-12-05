package com.cennetmod.entity.common;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.util.RandomSource;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Veri dosyasindan okunan entity ayarlari. Once config/cennetmod/entity/<id>.json (varsa), sonra jar icindeki varsayilan. */
public final class EntityConfig {
    private static final Map<String, EntityConfig> CACHE = new ConcurrentHashMap<>();
    private final JsonObject json;

    private EntityConfig(JsonObject json) { this.json = json; }

    public static EntityConfig load(String id) {
        return CACHE.computeIfAbsent(id, k -> {
            try {
                Path override = FMLPaths.CONFIGDIR.get().resolve("cennetmod/entity/" + k + ".json");
                if (Files.exists(override)) {
                    return new EntityConfig(JsonParser.parseString(Files.readString(override)).getAsJsonObject());
                }
            } catch (Exception ignored) { }
            try (InputStream in = EntityConfig.class.getResourceAsStream("/data/cennetmod/entity_config/" + k + ".json")) {
                if (in != null) {
                    return new EntityConfig(JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject());
                }
            } catch (Exception ignored) { }
            return new EntityConfig(new JsonObject());
        });
    }

    public double num(String key, double def) {
        JsonElement e = json.get(key);
        return (e != null && e.isJsonPrimitive()) ? e.getAsDouble() : def;
    }

    public int integer(String key, int def) { return (int) Math.round(num(key, def)); }

    public double[] range(String key, double lo, double hi) {
        JsonElement e = json.get(key);
        if (e != null && e.isJsonArray() && e.getAsJsonArray().size() == 2) {
            return new double[]{e.getAsJsonArray().get(0).getAsDouble(), e.getAsJsonArray().get(1).getAsDouble()};
        }
        return new double[]{lo, hi};
    }

    public double roll(String key, double lo, double hi, RandomSource r) {
        double[] a = range(key, lo, hi);
        return a[0] + r.nextDouble() * (a[1] - a[0]);
    }

    public double[] vec(String key, double... def) {
        JsonElement e = json.get(key);
        if (e != null && e.isJsonArray() && e.getAsJsonArray().size() == def.length) {
            double[] out = new double[def.length];
            for (int i = 0; i < def.length; i++) out[i] = e.getAsJsonArray().get(i).getAsDouble();
            return out;
        }
        return def;
    }
}
