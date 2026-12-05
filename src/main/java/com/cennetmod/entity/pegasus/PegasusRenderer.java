package com.cennetmod.entity.pegasus;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class PegasusRenderer extends MobRenderer<PegasusEntity, PegasusModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/pegasus.png");

    public PegasusRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PegasusModel(ctx.bakeLayer(PegasusModel.LAYER)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(PegasusEntity e) { return TEX; }
}
