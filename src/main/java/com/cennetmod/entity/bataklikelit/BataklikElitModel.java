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
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

/** Boynuzlu Yosunlu Agac-Bataklik Eliti 3D Modeli (64x64 UV). */
@OnlyIn(Dist.CLIENT)
public class BataklikElitModel extends EntityModel<BataklikElitEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "bataklik_elit"), "main");
    private final ModelPart root, body, head, armL, armR, legL, legR;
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
        // Genis kabuk govde + yosunlu omuz cikintilari
        p.addOrReplaceChild("body",
            CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6F, -14F, -4F, 12F, 14F, 8F)
                .texOffs(32, 32).addBox(-8F, -15F, -3F, 4F, 5F, 6F)
                .texOffs(32, 32).addBox(4F, -15F, -3F, 4F, 5F, 6F),
            PartPose.offset(0F, 12F, 0F));
        // Kafa + dallanan agac boynuzlari
        PartDefinition hd = p.addOrReplaceChild("head",
            CubeListBuilder.create().texOffs(0, 22).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
            PartPose.offset(0F, -2F, -1F));
        hd.addOrReplaceChild("antler_l",
            CubeListBuilder.create()
                .texOffs(32, 32).addBox(0F, -10F, -1F, 2F, 10F, 2F)
                .texOffs(32, 32).addBox(2F, -8F, -1F, 4F, 2F, 2F)
                .texOffs(32, 32).addBox(4F, -13F, -1F, 2F, 6F, 2F),
            PartPose.offsetAndRotation(3F, -7F, 0F, -0.15F, 0F, 0.35F));
        hd.addOrReplaceChild("antler_r",
            CubeListBuilder.create()
                .texOffs(32, 32).addBox(-2F, -10F, -1F, 2F, 10F, 2F)
                .texOffs(32, 32).addBox(-6F, -8F, -1F, 4F, 2F, 2F)
                .texOffs(32, 32).addBox(-6F, -13F, -1F, 2F, 6F, 2F),
            PartPose.offsetAndRotation(-3F, -7F, 0F, -0.15F, 0F, -0.35F));

        // Kalin kabuk kollar + pence cikintilari
        p.addOrReplaceChild("arm_l",
            CubeListBuilder.create()
                .texOffs(40, 0).addBox(-2.5F, -1F, -2.5F, 5F, 15F, 5F)
                .texOffs(32, 32).addBox(-3F, 12F, -3F, 2F, 4F, 2F),
            PartPose.offset(-8.5F, -2F, 0F));
        p.addOrReplaceChild("arm_r",
            CubeListBuilder.create()
                .texOffs(40, 0).addBox(-2.5F, -1F, -2.5F, 5F, 15F, 5F)
                .texOffs(32, 32).addBox(1F, 12F, -3F, 2F, 4F, 2F),
            PartPose.offset(8.5F, -2F, 0F));
        p.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(0, 40).addBox(-2.5F, 0F, -2.5F, 5F, 12F, 5F), PartPose.offset(-3.5F, 12F, 0F));
        p.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(0, 40).addBox(-2.5F, 0F, -2.5F, 5F, 12F, 5F), PartPose.offset(3.5F, 12F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(BataklikElitEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        head.xRot = headPitch * ((float) Math.PI / 180.0F);
        if (e.phase() == TelegraphMob.Phase.TELEGRAPH) {
            body.xRot = -0.32F; armL.xRot = -2.25F; armR.xRot = -2.25F;
        } else {
            body.xRot = 0.08F + Mth.sin(age * 0.08F) * 0.04F;
            armL.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount - 0.15F;
            armR.xRot = -Mth.cos(limbSwing * 0.6662F) * limbSwingAmount - 0.15F;
        }
        float s = limbSwing * 0.6662F;
        for (int i = 0; i < legs.length; i++) {
            legs[i].xRot = (float) Math.cos(s + (i % 2) * Math.PI) * 1.1F * limbSwingAmount;
        }
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
