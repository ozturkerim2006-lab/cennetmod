package com.cennetmod.entity.guve;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GuveModel extends EntityModel<GuveEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "guve"), "main");
    private final ModelPart root;
    private final ModelPart wingL;
    private final ModelPart wingR;

    public GuveModel(ModelPart root) {
        this.root = root;
        this.wingL = root.getChild("wing_l");
        this.wingR = root.getChild("wing_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -1F, -3F, 2F, 2F, 6F), PartPose.offset(0F, 20F, 0F));
        p.addOrReplaceChild("wing_l", CubeListBuilder.create().texOffs(0, 10).addBox(0F, 0F, -3F, 8F, 1F, 6F), PartPose.offset(1F, 19F, 0F));
        p.addOrReplaceChild("wing_r", CubeListBuilder.create().texOffs(0, 18).addBox(-8F, 0F, -3F, 8F, 1F, 6F), PartPose.offset(-1F, 19F, 0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public void setupAnim(GuveEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        float flap = (float) Math.sin(age * 1.4F) * 0.8F; // frekans veri dosyasina tasinabilir
        wingL.zRot = flap;
        wingR.zRot = -flap;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
