package com.cennetmod.entity.agorumcegi;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class AgOrumcegiRenderer extends MobRenderer<AgOrumcegiEntity, AgOrumcegiModel> {
    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/ag_orumcegi.png");

    public AgOrumcegiRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new AgOrumcegiModel(ctx.bakeLayer(AgOrumcegiModel.LAYER)), 0.2F);
    }

    @Override
    public ResourceLocation getTextureLocation(AgOrumcegiEntity e) { return TEX; }
}
