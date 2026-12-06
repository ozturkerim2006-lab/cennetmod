package com.cennetmod.v12.renderer;

import com.cennetmod.v12.adapter.PegasusCarriageEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class PegasusCarriageModel extends HierarchicalModel<PegasusCarriageEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("cennetmod", "pegasus_carriage"), "main");

    private final ModelPart root, body, wheelFL, wheelFR, wheelRL, wheelRR, wingL, wingR, horseHead;

    public PegasusCarriageModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.wheelFL = this.body.getChild("wheel_fl");
        this.wheelFR = this.body.getChild("wheel_fr");
        this.wheelRL = this.body.getChild("wheel_rl");
        this.wheelRR = this.body.getChild("wheel_rr");
        this.wingL = this.body.getChild("wing_l");
        this.wingR = this.body.getChild("wing_r");
        this.horseHead = this.body.getChild("horse_head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition b = r.addOrReplaceChild("body",
            CubeListBuilder.create()
                .texOffs(0, 0).addBox(-11.0F, -10.0F, -14.0F, 22.0F, 8.0F, 26.0F)
                .texOffs(0, 14).addBox(-10.0F, -16.0F, 8.0F, 20.0F, 6.0F, 4.0F),
            PartPose.offset(0.0F, 18.0F, 0.0F));
        CubeListBuilder wheel = CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -6.0F, -6.0F, 3.0F, 12.0F, 12.0F);
        b.addOrReplaceChild("wheel_fl", wheel, PartPose.offset(-12.5F, 0.0F, -9.0F));
        b.addOrReplaceChild("wheel_fr", wheel, PartPose.offset(12.5F, 0.0F, -9.0F));
        b.addOrReplaceChild("wheel_rl", wheel, PartPose.offset(-12.5F, 0.0F, 9.0F));
        b.addOrReplaceChild("wheel_rr", wheel, PartPose.offset(12.5F, 0.0F, 9.0F));
        b.addOrReplaceChild("wing_l", CubeListBuilder.create().texOffs(12, 0).addBox(-18.0F, -2.0F, -6.0F, 18.0F, 2.0F, 14.0F), PartPose.offset(-11.0F, -11.0F, -2.0F));
        b.addOrReplaceChild("wing_r", CubeListBuilder.create().texOffs(12, 0).addBox(0.0F, -2.0F, -6.0F, 18.0F, 2.0F, 14.0F), PartPose.offset(11.0F, -11.0F, -2.0F));
        b.addOrReplaceChild("horse_head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -10.0F, -8.0F, 7.0F, 10.0F, 10.0F), PartPose.offset(0.0F, -10.0F, -15.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(PegasusCarriageEntity e, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.body.zRot = e.getBodyLeanDeg() * ((float) Math.PI / 180.0F);
        float w = e.getWheelAngleRad();
        float steer = e.getSteeringDeg() * ((float) Math.PI / 180.0F);
        this.wheelFL.xRot = w; this.wheelFL.yRot = steer;
        this.wheelFR.xRot = w; this.wheelFR.yRot = steer;
        this.wheelRL.xRot = w; this.wheelRR.xRot = w;
        float flap = Mth.sin(ageInTicks * (e.isMoving() ? 0.32F : 0.12F)) * (e.isMoving() ? 0.45F : 0.14F);
        this.wingL.zRot = 0.25F + flap;
        this.wingR.zRot = -0.25F - flap;
        this.horseHead.xRot = Mth.sin(ageInTicks * 0.1F) * 0.08F;
    }
}
