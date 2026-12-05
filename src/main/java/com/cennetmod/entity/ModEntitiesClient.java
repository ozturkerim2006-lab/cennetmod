package com.cennetmod.entity;

import com.cennetmod.entity.timsah.TimsahModel;
import com.cennetmod.entity.timsah.TimsahRenderer;
import com.cennetmod.entity.anakonda.AnakondaModel;
import com.cennetmod.entity.anakonda.AnakondaRenderer;
import com.cennetmod.entity.camurzipzipi.CamurZipzipiModel;
import com.cennetmod.entity.camurzipzipi.CamurZipzipiRenderer;
import com.cennetmod.entity.agorumcegi.AgOrumcegiModel;
import com.cennetmod.entity.agorumcegi.AgOrumcegiRenderer;
import com.cennetmod.entity.yayinbaligi.YayinBaligiModel;
import com.cennetmod.entity.yayinbaligi.YayinBaligiRenderer;
import com.cennetmod.entity.guve.GuveModel;
import com.cennetmod.entity.guve.GuveRenderer;
import com.cennetmod.entity.bataklikelit.BataklikElitModel;
import com.cennetmod.entity.bataklikelit.BataklikElitRenderer;
import com.cennetmod.entity.pegasus.PegasusModel;
import com.cennetmod.entity.pegasus.PegasusRenderer;
import net.minecraft.client.renderer.entity.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Yalniz istemci: renderer + model layer kaydi. */
@Mod.EventBusSubscriber(modid = "cennetmod", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ModEntitiesClient {
    private ModEntitiesClient() { }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(ModEntities.TIMSAH, TimsahRenderer::new);
        e.registerEntityRenderer(ModEntities.ANAKONDA, AnakondaRenderer::new);
        e.registerEntityRenderer(ModEntities.CAMUR_ZIPZIPI, CamurZipzipiRenderer::new);
        e.registerEntityRenderer(ModEntities.AG_ORUMCEGI, AgOrumcegiRenderer::new);
        e.registerEntityRenderer(ModEntities.YAYIN_BALIGI, YayinBaligiRenderer::new);
        e.registerEntityRenderer(ModEntities.GUVE, GuveRenderer::new);
        e.registerEntityRenderer(ModEntities.BATAKLIK_ELIT, BataklikElitRenderer::new);
        e.registerEntityRenderer(ModEntities.PEGASUS, PegasusRenderer::new);
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(TimsahModel.LAYER, TimsahModel::createBodyLayer);
        e.registerLayerDefinition(AnakondaModel.LAYER, AnakondaModel::createBodyLayer);
        e.registerLayerDefinition(CamurZipzipiModel.LAYER, CamurZipzipiModel::createBodyLayer);
        e.registerLayerDefinition(AgOrumcegiModel.LAYER, AgOrumcegiModel::createBodyLayer);
        e.registerLayerDefinition(YayinBaligiModel.LAYER, YayinBaligiModel::createBodyLayer);
        e.registerLayerDefinition(GuveModel.LAYER, GuveModel::createBodyLayer);
        e.registerLayerDefinition(BataklikElitModel.LAYER, BataklikElitModel::createBodyLayer);
        e.registerLayerDefinition(PegasusModel.LAYER, PegasusModel::createBodyLayer);
    }
}
