package com.cennetmod.entity.bataklikelit;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class BataklikElitRenderer extends MobRenderer<BataklikElitEntity, BataklikElitModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/bataklik_elit.png");

    public BataklikElitRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new BataklikElitModel(ctx.bakeLayer(BataklikElitModel.LAYER)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(BataklikElitEntity e) { return TEX; }
}
