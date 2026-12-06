package com.cennetmod.v12.renderer;

import com.cennetmod.v12.adapter.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "cennetmod", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CennetV12ClientSetup {
    private static ResourceLocation tex(String n) {
        return ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/" + n + ".png");
    }

    @SubscribeEvent
    public static void onLayers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(PegasusCarriageModel.LAYER, PegasusCarriageModel::createBodyLayer);
        e.registerLayerDefinition(SwampCreatureModel.LAYER, SwampCreatureModel::createBodyLayer);
    }

    private static <T extends SwampCreatureBase> MobRenderer<T, SwampCreatureModel<T>> swampRenderer(
            EntityRendererProvider.Context ctx, String texName, float sx, float sy, float sz) {
        return new MobRenderer<T, SwampCreatureModel<T>>(ctx, new SwampCreatureModel<>(ctx.bakeLayer(SwampCreatureModel.LAYER)), 0.55F * sx) {
            @Override public ResourceLocation getTextureLocation(T entity) { return tex(texName); }
            @Override protected void scale(T entity, PoseStack pose, float pt) { pose.scale(sx, sy, sz); }
        };
    }

    @SubscribeEvent
    public static void onRenderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(CennetV12Registry.PEGASUS_CARRIAGE, ctx ->
            new MobRenderer<PegasusCarriageEntity, PegasusCarriageModel>(ctx, new PegasusCarriageModel(ctx.bakeLayer(PegasusCarriageModel.LAYER)), 1.1F) {
                @Override public ResourceLocation getTextureLocation(PegasusCarriageEntity ent) { return tex("v12_pegasus_carriage"); }
            });
        e.registerEntityRenderer(CennetV12Registry.CAMUR_AVCISI,       ctx -> swampRenderer(ctx, "camur_avcisi",        1.0F, 1.55F, 1.0F));
        e.registerEntityRenderer(CennetV12Registry.BATAKLIK_KAYMANI,   ctx -> swampRenderer(ctx, "bataklik_kaymani",    1.3F, 0.72F, 1.65F));
        e.registerEntityRenderer(CennetV12Registry.BATAKLIK_ANAKONDASI,ctx -> swampRenderer(ctx, "bataklik_anakondasi", 0.7F, 0.50F, 2.20F));
        e.registerEntityRenderer(CennetV12Registry.CAMUR_ZIPLAGI,      ctx -> swampRenderer(ctx, "camur_ziplagi",       0.65F,0.65F, 0.65F));
        e.registerEntityRenderer(CennetV12Registry.AG_ORUMCEGI,        ctx -> swampRenderer(ctx, "ag_orumcegi",         0.55F,0.45F, 0.55F));
        e.registerEntityRenderer(CennetV12Registry.BATAKLIK_GUVESI,    ctx -> swampRenderer(ctx, "bataklik_guvesi",     0.50F,0.45F, 0.50F));
        e.registerEntityRenderer(CennetV12Registry.ZIFIRI_ELIT,        ctx -> swampRenderer(ctx, "zifiri_elit",         1.45F,2.20F, 1.45F));
    }
}
