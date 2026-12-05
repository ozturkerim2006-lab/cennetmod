package com.cennetmod.entity.yayinbaligi;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class YayinBaligiRenderer extends MobRenderer<YayinBaligiEntity, YayinBaligiModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/yayin_baligi.png");

    public YayinBaligiRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new YayinBaligiModel(ctx.bakeLayer(YayinBaligiModel.LAYER)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(YayinBaligiEntity e) { return TEX; }
}
