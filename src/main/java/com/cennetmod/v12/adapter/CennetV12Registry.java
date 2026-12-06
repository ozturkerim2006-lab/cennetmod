package com.cennetmod.v12.adapter;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(modid = "cennetmod", bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CennetV12Registry {
    public static EntityType<PegasusCarriageEntity> PEGASUS_CARRIAGE;
    public static EntityType<CamurAvcisiEntity> CAMUR_AVCISI;
    public static EntityType<BataklikKaymaniEntity> BATAKLIK_KAYMANI;
    public static EntityType<BataklikAnakondasiEntity> BATAKLIK_ANAKONDASI;
    public static EntityType<CamurZiplagiEntity> CAMUR_ZIPLAGI;
    public static EntityType<AgOrumcegiEntity> AG_ORUMCEGI;
    public static EntityType<BataklikGuvesiEntity> BATAKLIK_GUVESI;
    public static EntityType<ZifiriElitEntity> ZIFIRI_ELIT;

    public static Item PEGASUS_EGG, CAMUR_AVCISI_EGG, KAYMAN_EGG, ANAKONDA_EGG, ZIPLAK_EGG, AG_ORUMCEGI_EGG, GUVE_EGG, ELIT_EGG;

    private static ResourceLocation rl(String p) { return ResourceLocation.fromNamespaceAndPath("cennetmod", p); }

    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.ENTITY_TYPES, h -> {
            PEGASUS_CARRIAGE = EntityType.Builder.of(PegasusCarriageEntity::new, MobCategory.CREATURE).sized(1.6F, 1.5F).build("pegasus_carriage");
            CAMUR_AVCISI = EntityType.Builder.of(CamurAvcisiEntity::new, MobCategory.MONSTER).sized(0.85F, 1.7F).build("camur_avcisi");
            BATAKLIK_KAYMANI = EntityType.Builder.of(BataklikKaymaniEntity::new, MobCategory.MONSTER).sized(1.3F, 0.75F).build("bataklik_kaymani");
            BATAKLIK_ANAKONDASI = EntityType.Builder.of(BataklikAnakondasiEntity::new, MobCategory.MONSTER).sized(1.1F, 0.55F).build("bataklik_anakondasi");
            CAMUR_ZIPLAGI = EntityType.Builder.of(CamurZiplagiEntity::new, MobCategory.MONSTER).sized(0.65F, 0.65F).build("camur_ziplagi");
            AG_ORUMCEGI = EntityType.Builder.of(AgOrumcegiEntity::new, MobCategory.MONSTER).sized(0.55F, 0.45F).build("v12_ag_orumcegi");
            BATAKLIK_GUVESI = EntityType.Builder.of(BataklikGuvesiEntity::new, MobCategory.AMBIENT).sized(0.5F, 0.5F).build("bataklik_guvesi");
            ZIFIRI_ELIT = EntityType.Builder.of(ZifiriElitEntity::new, MobCategory.MONSTER).sized(1.3F, 2.8F).build("zifiri_elit");

            h.register(rl("pegasus_carriage"), PEGASUS_CARRIAGE);
            h.register(rl("camur_avcisi"), CAMUR_AVCISI);
            h.register(rl("bataklik_kaymani"), BATAKLIK_KAYMANI);
            h.register(rl("bataklik_anakondasi"), BATAKLIK_ANAKONDASI);
            h.register(rl("camur_ziplagi"), CAMUR_ZIPLAGI);
            h.register(rl("v12_ag_orumcegi"), AG_ORUMCEGI);
            h.register(rl("bataklik_guvesi"), BATAKLIK_GUVESI);
            h.register(rl("zifiri_elit"), ZIFIRI_ELIT);
        });

        event.register(ForgeRegistries.Keys.ITEMS, h -> {
            PEGASUS_EGG      = new ForgeSpawnEggItem(() -> PEGASUS_CARRIAGE,    0xECE8DE, 0xDAB244, new Item.Properties());
            CAMUR_AVCISI_EGG = new ForgeSpawnEggItem(() -> CAMUR_AVCISI,        0x2E261E, 0xAFFF5A, new Item.Properties());
            KAYMAN_EGG       = new ForgeSpawnEggItem(() -> BATAKLIK_KAYMANI,    0x243826, 0xF0C83C, new Item.Properties());
            ANAKONDA_EGG     = new ForgeSpawnEggItem(() -> BATAKLIK_ANAKONDASI, 0x202E22, 0xEB8232, new Item.Properties());
            ZIPLAK_EGG       = new ForgeSpawnEggItem(() -> CAMUR_ZIPLAGI,       0x3E3226, 0xFFE678, new Item.Properties());
            AG_ORUMCEGI_EGG  = new ForgeSpawnEggItem(() -> AG_ORUMCEGI,         0x1A181E, 0xDC3C5A, new Item.Properties());
            GUVE_EGG         = new ForgeSpawnEggItem(() -> BATAKLIK_GUVESI,     0x343042, 0x73E1D2, new Item.Properties());
            ELIT_EGG         = new ForgeSpawnEggItem(() -> ZIFIRI_ELIT,         0x141820, 0x5FFFDC, new Item.Properties());

            h.register(rl("pegasus_carriage_spawn_egg"), PEGASUS_EGG);
            h.register(rl("camur_avcisi_spawn_egg"), CAMUR_AVCISI_EGG);
            h.register(rl("bataklik_kaymani_spawn_egg"), KAYMAN_EGG);
            h.register(rl("bataklik_anakondasi_spawn_egg"), ANAKONDA_EGG);
            h.register(rl("camur_ziplagi_spawn_egg"), ZIPLAK_EGG);
            h.register(rl("v12_ag_orumcegi_spawn_egg"), AG_ORUMCEGI_EGG);
            h.register(rl("bataklik_guvesi_spawn_egg"), GUVE_EGG);
            h.register(rl("zifiri_elit_spawn_egg"), ELIT_EGG);
        });
    }

    @SubscribeEvent
    public static void onAttributes(EntityAttributeCreationEvent e) {
        e.put(PEGASUS_CARRIAGE, PegasusCarriageEntity.createAttributes().build());
        e.put(CAMUR_AVCISI, CamurAvcisiEntity.createAttributes().build());
        e.put(BATAKLIK_KAYMANI, BataklikKaymaniEntity.createAttributes().build());
        e.put(BATAKLIK_ANAKONDASI, BataklikAnakondasiEntity.createAttributes().build());
        e.put(CAMUR_ZIPLAGI, CamurZiplagiEntity.createAttributes().build());
        e.put(AG_ORUMCEGI, AgOrumcegiEntity.createAttributes().build());
        e.put(BATAKLIK_GUVESI, BataklikGuvesiEntity.createAttributes().build());
        e.put(ZIFIRI_ELIT, ZifiriElitEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onTabs(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            e.accept(PEGASUS_EGG);
            e.accept(CAMUR_AVCISI_EGG);
            e.accept(KAYMAN_EGG);
            e.accept(ANAKONDA_EGG);
            e.accept(ZIPLAK_EGG);
            e.accept(AG_ORUMCEGI_EGG);
            e.accept(GUVE_EGG);
            e.accept(ELIT_EGG);
        }
    }
}
