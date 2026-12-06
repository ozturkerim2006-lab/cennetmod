package com.cennetmod;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Yosunlu Bataklik Camur Golemi 3D Modeli (64x64 UV). */
public class CamurGolemModel extends HierarchicalModel<CamurYaratigi> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("cennetmod", "camur_golem"), "main");

    private final ModelPart root, head, body, armL, armR, legL, legR;

    public CamurGolemModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.armL = root.getChild("arm_l");
        this.armR = root.getChild("arm_r");
        this.legL = root.getChild("leg_l");
        this.legR = root.getChild("leg_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        r.addOrReplaceChild("head",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
            PartPose.offset(0.0F, -1.0F, -1.0F));
        r.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 16).addBox(-7.0F, 0.0F, -4.0F, 14.0F, 14.0F, 8.0F),
            PartPose.offset(0.0F, -2.0F, 0.0F));
        r.addOrReplaceChild("arm_r",
            CubeListBuilder.create().texOffs(32, 0).addBox(-6.0F, -2.0F, -3.0F, 6.0F, 16.0F, 6.0F),
            PartPose.offset(-7.0F, 0.0F, 0.0F));
        r.addOrReplaceChild("arm_l",
            CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, -2.0F, -3.0F, 6.0F, 16.0F, 6.0F),
            PartPose.offset(7.0F, 0.0F, 0.0F));
        r.addOrReplaceChild("leg_r",
            CubeListBuilder.create().texOffs(0, 40).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 12.0F, 6.0F),
            PartPose.offset(-3.5F, 12.0F, 0.0F));
        r.addOrReplaceChild("leg_l",
            CubeListBuilder.create().texOffs(0, 40).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 12.0F, 6.0F),
            PartPose.offset(3.5F, 12.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(CamurYaratigi e, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);
        float sw = Mth.cos(limbSwing * 0.6662F) * 0.9F * limbSwingAmount;
        this.legR.xRot = sw;
        this.legL.xRot = -sw;
        this.armR.xRot = -sw * 0.85F - 0.15F;
        this.armL.xRot = sw * 0.85F - 0.15F;
    }
}
