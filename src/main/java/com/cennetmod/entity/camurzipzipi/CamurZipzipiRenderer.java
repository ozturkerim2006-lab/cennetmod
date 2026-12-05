package com.cennetmod.entity.camurzipzipi;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CamurZipzipiRenderer extends MobRenderer<CamurZipzipiEntity, CamurZipzipiModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/camur_zipzipi.png");

    public CamurZipzipiRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new CamurZipzipiModel(ctx.bakeLayer(CamurZipzipiModel.LAYER)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(CamurZipzipiEntity e) { return TEX; }
}
