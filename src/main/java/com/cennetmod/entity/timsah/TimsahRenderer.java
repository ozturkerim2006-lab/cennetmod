package com.cennetmod.entity.timsah;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class TimsahRenderer extends MobRenderer<TimsahEntity, TimsahModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/timsah.png");

    public TimsahRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new TimsahModel(ctx.bakeLayer(TimsahModel.LAYER)), 0.9F);
    }

    @Override
    public ResourceLocation getTextureLocation(TimsahEntity e) { return TEX; }
}
