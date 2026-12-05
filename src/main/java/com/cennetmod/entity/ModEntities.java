package com.cennetmod.entity;

import com.cennetmod.entity.timsah.TimsahEntity;
import com.cennetmod.entity.anakonda.AnakondaEntity;
import com.cennetmod.entity.camurzipzipi.CamurZipzipiEntity;
import com.cennetmod.entity.agorumcegi.AgOrumcegiEntity;
import com.cennetmod.entity.yayinbaligi.YayinBaligiEntity;
import com.cennetmod.entity.guve.GuveEntity;
import com.cennetmod.entity.bataklikelit.BataklikElitEntity;
import com.cennetmod.entity.pegasus.PegasusEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

/**
 * Kendi kendine kayit olan merkez: CennetMod.java'ya DOKUNMAK GEREKMEZ (@Mod.EventBusSubscriber).
 * Her entity icin test spawn yumurtasi da kaydeder; ayrica /summon cennetmod:<id> calisir.
 */
@Mod.EventBusSubscriber(modid = "cennetmod", bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntities {
    public static EntityType<TimsahEntity> TIMSAH;
    public static EntityType<AnakondaEntity> ANAKONDA;
    public static EntityType<CamurZipzipiEntity> CAMUR_ZIPZIPI;
    public static EntityType<AgOrumcegiEntity> AG_ORUMCEGI;
    public static EntityType<YayinBaligiEntity> YAYIN_BALIGI;
    public static EntityType<GuveEntity> GUVE;
    public static EntityType<BataklikElitEntity> BATAKLIK_ELIT;
    public static EntityType<PegasusEntity> PEGASUS;

    public static Item TIMSAH_EGG;
    public static Item ANAKONDA_EGG;
    public static Item CAMUR_ZIPZIPI_EGG;
    public static Item AG_ORUMCEGI_EGG;
    public static Item YAYIN_BALIGI_EGG;
    public static Item GUVE_EGG;
    public static Item BATAKLIK_ELIT_EGG;
    public static Item PEGASUS_EGG;

    private ModEntities() { }

    private static ResourceLocation rl(String path) { return ResourceLocation.fromNamespaceAndPath("cennetmod", path); }

    @SubscribeEvent
    public static void register(RegisterEvent ev) {
        ev.register(Registries.ENTITY_TYPE, h -> {
            TIMSAH = EntityType.Builder.<TimsahEntity>of(TimsahEntity::new, MobCategory.MONSTER).sized(1.6F, 0.8F).clientTrackingRange(10).build("timsah");
            h.register(rl("timsah"), TIMSAH);
            ANAKONDA = EntityType.Builder.<AnakondaEntity>of(AnakondaEntity::new, MobCategory.MONSTER).sized(0.9F, 0.5F).clientTrackingRange(10).build("anakonda");
            h.register(rl("anakonda"), ANAKONDA);
            CAMUR_ZIPZIPI = EntityType.Builder.<CamurZipzipiEntity>of(CamurZipzipiEntity::new, MobCategory.CREATURE).sized(0.5F, 0.4F).clientTrackingRange(10).build("camur_zipzipi");
            h.register(rl("camur_zipzipi"), CAMUR_ZIPZIPI);
            AG_ORUMCEGI = EntityType.Builder.<AgOrumcegiEntity>of(AgOrumcegiEntity::new, MobCategory.MONSTER).sized(0.5F, 0.3F).clientTrackingRange(10).build("ag_orumcegi");
            h.register(rl("ag_orumcegi"), AG_ORUMCEGI);
            YAYIN_BALIGI = EntityType.Builder.<YayinBaligiEntity>of(YayinBaligiEntity::new, MobCategory.WATER_CREATURE).sized(1.4F, 0.7F).clientTrackingRange(10).build("yayin_baligi");
            h.register(rl("yayin_baligi"), YAYIN_BALIGI);
            GUVE = EntityType.Builder.<GuveEntity>of(GuveEntity::new, MobCategory.AMBIENT).sized(0.4F, 0.3F).clientTrackingRange(10).build("guve");
            h.register(rl("guve"), GUVE);
            BATAKLIK_ELIT = EntityType.Builder.<BataklikElitEntity>of(BataklikElitEntity::new, MobCategory.MONSTER).sized(1.4F, 2.6F).clientTrackingRange(10).build("bataklik_elit");
            h.register(rl("bataklik_elit"), BATAKLIK_ELIT);
            PEGASUS = EntityType.Builder.<PegasusEntity>of(PegasusEntity::new, MobCategory.MISC).sized(2.0F, 1.4F).clientTrackingRange(10).build("pegasus");
            h.register(rl("pegasus"), PEGASUS);
        });
        ev.register(Registries.ITEM, h -> {
            TIMSAH_EGG = new ForgeSpawnEggItem(() -> TIMSAH, 0x375532, 0x8fbf5a, new Item.Properties());
            h.register(rl("timsah_spawn_egg"), TIMSAH_EGG);
            ANAKONDA_EGG = new ForgeSpawnEggItem(() -> ANAKONDA, 0x465a2d, 0xc2b04a, new Item.Properties());
            h.register(rl("anakonda_spawn_egg"), ANAKONDA_EGG);
            CAMUR_ZIPZIPI_EGG = new ForgeSpawnEggItem(() -> CAMUR_ZIPZIPI, 0x5a5032, 0xb08f5a, new Item.Properties());
            h.register(rl("camur_zipzipi_spawn_egg"), CAMUR_ZIPZIPI_EGG);
            AG_ORUMCEGI_EGG = new ForgeSpawnEggItem(() -> AG_ORUMCEGI, 0x19191e, 0x6a5a8a, new Item.Properties());
            h.register(rl("ag_orumcegi_spawn_egg"), AG_ORUMCEGI_EGG);
            YAYIN_BALIGI_EGG = new ForgeSpawnEggItem(() -> YAYIN_BALIGI, 0x3c4650, 0x7fb0c8, new Item.Properties());
            h.register(rl("yayin_baligi_spawn_egg"), YAYIN_BALIGI_EGG);
            GUVE_EGG = new ForgeSpawnEggItem(() -> GUVE, 0xc8be96, 0xf0ebc8, new Item.Properties());
            h.register(rl("guve_spawn_egg"), GUVE_EGG);
            BATAKLIK_ELIT_EGG = new ForgeSpawnEggItem(() -> BATAKLIK_ELIT, 0x233228, 0x46a096, new Item.Properties());
            h.register(rl("bataklik_elit_spawn_egg"), BATAKLIK_ELIT_EGG);
            PEGASUS_EGG = new ForgeSpawnEggItem(() -> PEGASUS, 0xc8c8d7, 0x7896d2, new Item.Properties());
            h.register(rl("pegasus_spawn_egg"), PEGASUS_EGG);
        });
    }

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent e) {
        e.put(TIMSAH, TimsahEntity.attributes().build());
        e.put(ANAKONDA, AnakondaEntity.attributes().build());
        e.put(CAMUR_ZIPZIPI, CamurZipzipiEntity.attributes().build());
        e.put(AG_ORUMCEGI, AgOrumcegiEntity.attributes().build());
        e.put(YAYIN_BALIGI, YayinBaligiEntity.attributes().build());
        e.put(GUVE, GuveEntity.attributes().build());
        e.put(BATAKLIK_ELIT, BataklikElitEntity.attributes().build());
        e.put(PEGASUS, PegasusEntity.attributes().build());
    }

    @SubscribeEvent
    public static void spawnPlacements(SpawnPlacementRegisterEvent s) {
        s.register(TIMSAH, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (t, l, p, pos, r) -> true, SpawnPlacementRegisterEvent.Operation.OR);
        s.register(ANAKONDA, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (t, l, p, pos, r) -> true, SpawnPlacementRegisterEvent.Operation.OR);
        s.register(CAMUR_ZIPZIPI, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (t, l, p, pos, r) -> true, SpawnPlacementRegisterEvent.Operation.OR);
        s.register(YAYIN_BALIGI, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (t, l, p, pos, r) -> true, SpawnPlacementRegisterEvent.Operation.OR);
        s.register(GUVE, SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (t, l, p, pos, r) -> true, SpawnPlacementRegisterEvent.Operation.OR);
    }

    @SubscribeEvent
    public static void creativeTab(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            e.accept(TIMSAH_EGG);
            e.accept(ANAKONDA_EGG);
            e.accept(CAMUR_ZIPZIPI_EGG);
            e.accept(AG_ORUMCEGI_EGG);
            e.accept(YAYIN_BALIGI_EGG);
            e.accept(GUVE_EGG);
            e.accept(BATAKLIK_ELIT_EGG);
            e.accept(PEGASUS_EGG);
        }
    }
}
