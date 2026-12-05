package com.cennetmod.entity.bataklikelit;

import com.cennetmod.entity.common.TelegraphMob;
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

/** Ozgun, sifirdan kuboid modeli. 16 birim = 1 blok. */
@OnlyIn(Dist.CLIENT)
public class BataklikElitModel extends EntityModel<BataklikElitEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "bataklik_elit"), "main");
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart armL;
    private final ModelPart armR;
    private final ModelPart legL;
    private final ModelPart legR;
    private final ModelPart[] legs;

    public BataklikElitModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.armL = root.getChild("arm_l");
        this.armR = root.getChild("arm_r");
        this.legL = root.getChild("leg_l");
        this.legR = root.getChild("leg_r");
        this.legs = new ModelPart[]{this.legL, this.legR};
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0,0).addBox(-6F, -14F, -4F, 12F, 14F, 8F), PartPose.offset(0F, 12F, 0F));
        p.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0,22).addBox(-4F, -8F, -4F, 8F, 8F, 8F), PartPose.offset(0F, -2F, 0F));
        p.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(40,0).addBox(-2F, 0F, -2F, 4F, 14F, 4F), PartPose.offset(-8F, -2F, 0F));
        p.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(40,0).addBox(-2F, 0F, -2F, 4F, 14F, 4F), PartPose.offset(8F, -2F, 0F));
        p.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(0,40).addBox(-2.5F, 0F, -2.5F, 5F, 12F, 5F), PartPose.offset(-3F, 12F, 0F));
        p.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(0,40).addBox(-2.5F, 0F, -2.5F, 5F, 12F, 5F), PartPose.offset(3F, 12F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(BataklikElitEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        if (e.phase() == TelegraphMob.Phase.TELEGRAPH) { body.xRot = -0.35F; armL.xRot = -2.2F; armR.xRot = -2.2F; }
        else { body.xRot = 0.0F; armL.xRot = (float) Math.cos(limbSwing * 0.6662F) * limbSwingAmount; armR.xRot = -(float) Math.cos(limbSwing * 0.6662F) * limbSwingAmount; }
        float s = limbSwing * 0.6662F;
        for (int i = 0; i < legs.length; i++) {
            legs[i].xRot = (float) Math.cos(s + (i % 2) * Math.PI) * 1.2F * limbSwingAmount;
        }
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
