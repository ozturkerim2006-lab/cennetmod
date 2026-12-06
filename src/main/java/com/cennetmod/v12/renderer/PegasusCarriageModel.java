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
    private final ModelPart legFL, legFR, legBL, legBR;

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
        this.legFL = this.body.getChild("horse_leg_fl");
        this.legFR = this.body.getChild("horse_leg_fr");
        this.legBL = this.body.getChild("horse_leg_bl");
        this.legBR = this.body.getChild("horse_leg_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition b = r.addOrReplaceChild("body",
            CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10F, -10F, -2F, 20F, 10F, 24F)
                .texOffs(0, 102).addBox(-8F, -13F, 12F, 16F, 5F, 8F)
                .texOffs(0, 38).addBox(-11F, -26F, -3F, 22F, 4F, 26F)
                .texOffs(0, 38).addBox(-8F, -29F, 1F, 16F, 3F, 18F)
                .texOffs(96, 72).addBox(-2F, -32F, 8F, 4F, 3F, 4F)
                .texOffs(96, 72).addBox(-10F, -22F, -2F, 2F, 12F, 2F)
                .texOffs(96, 72).addBox(8F, -22F, -2F, 2F, 12F, 2F)
                .texOffs(96, 72).addBox(-10F, -22F, 20F, 2F, 12F, 2F)
                .texOffs(96, 72).addBox(8F, -22F, 20F, 2F, 12F, 2F)
                .texOffs(96, 102).addBox(-11.5F, -21F, -3.5F, 2F, 4F, 2F)
                .texOffs(96, 102).addBox(9.5F, -21F, -3.5F, 2F, 4F, 2F)
                .texOffs(96, 102).addBox(-11.5F, -21F, 21.5F, 2F, 4F, 2F)
                .texOffs(96, 102).addBox(9.5F, -21F, 21.5F, 2F, 4F, 2F)
                .texOffs(96, 72).addBox(-6F, -6F, -22F, 1.5F, 1.5F, 20F)
                .texOffs(96, 72).addBox(4.5F, -6F, -22F, 1.5F, 1.5F, 20F)
                .texOffs(0, 72).addBox(-5F, -12F, -34F, 10F, 10F, 18F)
                .texOffs(90, 0).addBox(-1.5F, -10F, -16F, 3F, 11F, 3F),
            PartPose.offset(0.0F, 18.0F, 0.0F));

        CubeListBuilder wheel = CubeListBuilder.create().texOffs(60, 96).addBox(-1.0F, -6.0F, -6.0F, 2.0F, 12.0F, 12.0F);
        b.addOrReplaceChild("wheel_fl", wheel, PartPose.offset(-11.5F, 0.0F, 2.0F));
        b.addOrReplaceChild("wheel_fr", wheel, PartPose.offset(11.5F, 0.0F, 2.0F));
        b.addOrReplaceChild("wheel_rl", wheel, PartPose.offset(-11.5F, 0.0F, 18.0F));
        b.addOrReplaceChild("wheel_rr", wheel, PartPose.offset(11.5F, 0.0F, 18.0F));

        b.addOrReplaceChild("wing_l",
            CubeListBuilder.create().texOffs(90, 0).addBox(0F, -1F, -4F, 16F, 2F, 10F).texOffs(90, 14).addBox(14F, -1.5F, -3F, 10F, 1.5F, 8F),
            PartPose.offsetAndRotation(5.0F, -11.0F, -27.0F, 0.12F, -0.25F, -0.35F));
        b.addOrReplaceChild("wing_r",
            CubeListBuilder.create().texOffs(90, 0).addBox(-16F, -1F, -4F, 16F, 2F, 10F).texOffs(90, 14).addBox(-24F, -1.5F, -3F, 10F, 1.5F, 8F),
            PartPose.offsetAndRotation(-5.0F, -11.0F, -27.0F, 0.12F, 0.25F, 0.35F));

        b.addOrReplaceChild("horse_head",
            CubeListBuilder.create()
                .texOffs(60, 72).addBox(-3F, -12F, -4F, 6F, 12F, 6F)
                .texOffs(60, 72).addBox(-3F, -15F, -10F, 6F, 5F, 8F)
                .texOffs(90, 0).addBox(-1F, -15F, 1.5F, 2F, 12F, 2.5F),
            PartPose.offsetAndRotation(0.0F, -10.0F, -32.0F, 0.32F, 0.0F, 0.0F));

        CubeListBuilder hLeg = CubeListBuilder.create().texOffs(92, 40).addBox(-1.5F, 0F, -1.5F, 3F, 12F, 3F);
        b.addOrReplaceChild("horse_leg_fl", hLeg, PartPose.offset(3.2F, -4.0F, -31.0F));
        b.addOrReplaceChild("horse_leg_fr", hLeg, PartPose.offset(-3.2F, -4.0F, -31.0F));
        b.addOrReplaceChild("horse_leg_bl", hLeg, PartPose.offset(3.2F, -4.0F, -19.0F));
        b.addOrReplaceChild("horse_leg_br", hLeg, PartPose.offset(-3.2F, -4.0F, -19.0F));

        return LayerDefinition.create(mesh, 128, 128);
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
        boolean mov = e.isMoving();
        float trot = mov ? Mth.sin(ageInTicks * 0.48F) * 0.55F : Mth.sin(ageInTicks * 0.08F) * 0.05F;
        this.legFL.xRot = trot;  this.legBR.xRot = trot;
        this.legFR.xRot = -trot; this.legBL.xRot = -trot;
        float flap = Mth.sin(ageInTicks * (mov ? 0.34F : 0.12F)) * (mov ? 0.48F : 0.15F);
        this.wingL.zRot = -0.35F - flap;
        this.wingR.zRot = 0.35F + flap;
        this.horseHead.xRot = 0.32F + Mth.sin(ageInTicks * 0.12F) * 0.09F;
    }
}
