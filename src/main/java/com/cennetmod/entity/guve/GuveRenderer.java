package com.cennetmod.entity.guve;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GuveRenderer extends MobRenderer<GuveEntity, GuveModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/guve.png");

    public GuveRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GuveModel(ctx.bakeLayer(GuveModel.LAYER)), 0.1F);
    }

    @Override
    public ResourceLocation getTextureLocation(GuveEntity e) { return TEX; }
}
