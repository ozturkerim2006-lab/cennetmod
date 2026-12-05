package com.cennetmod.entity.anakonda;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class AnakondaRenderer extends MobRenderer<AnakondaEntity, AnakondaModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/anakonda.png");

    public AnakondaRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new AnakondaModel(ctx.bakeLayer(AnakondaModel.LAYER)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(AnakondaEntity e) { return TEX; }
}
