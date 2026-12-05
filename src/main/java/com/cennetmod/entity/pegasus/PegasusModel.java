package com.cennetmod.entity.pegasus;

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

/** Kemikler: root, body, wheel_fl, wheel_fr, wheel_rl, wheel_rr, steering, suspension, driver_seat. */
@OnlyIn(Dist.CLIENT)
public class PegasusModel extends EntityModel<PegasusEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "pegasus"), "main");
    private static final float WHEEL_RADIUS = 0.375F; // blok (6 birim)

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart steering;
    private final ModelPart suspension;
    private final ModelPart wheelFl;
    private final ModelPart wheelFr;
    private final ModelPart wheelRl;
    private final ModelPart wheelRr;
    private final ModelPart driverSeat;

    public PegasusModel(ModelPart meshRoot) {
        this.root = meshRoot.getChild("root");
        this.body = root.getChild("body");
        this.suspension = root.getChild("suspension");
        this.driverSeat = root.getChild("driver_seat");
        this.steering = root.getChild("steering");
        this.wheelFl = steering.getChild("wheel_fl");
        this.wheelFr = steering.getChild("wheel_fr");
        this.wheelRl = root.getChild("wheel_rl");
        this.wheelRr = root.getChild("wheel_rr");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        r.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-12F, -10F, -20F, 24F, 10F, 40F), PartPose.offset(0F, -10F, 0F));
        r.addOrReplaceChild("suspension", CubeListBuilder.create().texOffs(0, 52).addBox(-10F, -2F, -18F, 20F, 2F, 36F), PartPose.offset(0F, -8F, 0F));
        r.addOrReplaceChild("driver_seat", CubeListBuilder.create().texOffs(0, 90).addBox(-5F, -6F, -3F, 10F, 6F, 6F), PartPose.offset(0F, -20F, -8F));
        PartDefinition st = r.addOrReplaceChild("steering", CubeListBuilder.create().texOffs(64, 90).addBox(-12F, -1F, -1F, 24F, 2F, 2F), PartPose.offset(0F, -6F, -16F));
        st.addOrReplaceChild("wheel_fl", CubeListBuilder.create().texOffs(64, 0).addBox(-1F, -6F, -6F, 2F, 12F, 12F), PartPose.offset(-14F, 0F, 0F));
        st.addOrReplaceChild("wheel_fr", CubeListBuilder.create().texOffs(64, 24).addBox(-1F, -6F, -6F, 2F, 12F, 12F), PartPose.offset(14F, 0F, 0F));
        r.addOrReplaceChild("wheel_rl", CubeListBuilder.create().texOffs(64, 48).addBox(-1F, -6F, -6F, 2F, 12F, 12F), PartPose.offset(-14F, -6F, 16F));
        r.addOrReplaceChild("wheel_rr", CubeListBuilder.create().texOffs(96, 0).addBox(-1F, -6F, -6F, 2F, 12F, 12F), PartPose.offset(14F, -6F, 16F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(PegasusEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        float wheelRot = e.wheelPhase / WHEEL_RADIUS;           // teker donusu = kat edilen mesafe
        wheelFl.xRot = wheelRot; wheelFr.xRot = wheelRot;
        wheelRl.xRot = wheelRot; wheelRr.xRot = wheelRot;
        float steer = e.steerDeg * ((float) Math.PI / 180.0F);  // on teker steering = yaw
        steering.yRot = steer;
        body.zRot = e.leanDeg * ((float) Math.PI / 180.0F);     // govde lean = yanal hiz
        // IDLE: yavas suspension salinimi; DRIVE: hiza bagli titresim
        float amp = e.animState == PegasusEntity.AnimState.DRIVE ? 0.4F : 0.15F;
        float freq = e.animState == PegasusEntity.AnimState.DRIVE ? 0.8F : 0.1F;
        suspension.y = -8F + (float) Math.sin(age * freq) * amp;
        driverSeat.y = -20F + (float) Math.sin(age * freq) * amp;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
