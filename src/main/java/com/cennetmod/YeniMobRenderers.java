package com.cennetmod;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "cennetmod", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class YeniMobRenderers {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CamurGolemModel.LAYER, CamurGolemModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(CennetMod.CAMUR_YARATIGI.get(), ctx ->
            new MobRenderer<CamurYaratigi, CamurGolemModel>(ctx, new CamurGolemModel(ctx.bakeLayer(CamurGolemModel.LAYER)), 0.75F) {
                @Override public ResourceLocation getTextureLocation(CamurYaratigi e) {
                    return ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/camur_yaratigi_mob.png");
                }
                @Override protected void scale(CamurYaratigi e, PoseStack pose, float pt) {
                    pose.scale(1.22F, 1.22F, 1.22F);
                }
            });
        event.registerEntityRenderer(CennetMod.AGAC_GOZU.get(), ctx ->
            new HumanoidMobRenderer<AgacGozu, HumanoidModel<AgacGozu>>(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.5F) {
                @Override public ResourceLocation getTextureLocation(AgacGozu e) {
                    return ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/agac_gozu_mob.png");
                }
            });
        event.registerEntityRenderer(CennetMod.SIYAH_FIGUR.get(), ctx ->
            new HumanoidMobRenderer<SiyahFigur, HumanoidModel<SiyahFigur>>(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.55F) {
                @Override public ResourceLocation getTextureLocation(SiyahFigur e) {
                    return ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/siyah_figur_mob.png");
                }
            });
        event.registerEntityRenderer(CennetMod.GOKSEL_MELEK.get(), GokselMelekRenderer::new);
    }
}
