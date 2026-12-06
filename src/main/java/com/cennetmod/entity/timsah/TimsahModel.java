package com.cennetmod.entity.timsah;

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

@OnlyIn(Dist.CLIENT)
public class TimsahModel extends EntityModel<TimsahEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "timsah"), "main");
    private final ModelPart root, body, head, tail;
    private final ModelPart[] legs;

    public TimsahModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.tail = root.getChild("tail");
        this.legs = new ModelPart[]{root.getChild("leg_fl"), root.getChild("leg_fr"), root.getChild("leg_bl"), root.getChild("leg_br")};
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body",
            CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5F, -3F, -12F, 10F, 6F, 24F)
                .texOffs(0, 0).addBox(-3F, -4.5F, -9F, 2F, 1.5F, 18F)  // sirt pul cikintisi
                .texOffs(0, 0).addBox(1F, -4.5F, -9F, 2F, 1.5F, 18F),
            PartPose.offset(0F, 19F, 0F));
        p.addOrReplaceChild("head",
            CubeListBuilder.create()
                .texOffs(0, 30).addBox(-4F, -2.5F, -6F, 8F, 4F, 6F)
                .texOffs(0, 30).addBox(-3F, -1.5F, -13F, 6F, 3F, 7F), // uzun timsah cenesi
            PartPose.offset(0F, 20F, -12F));
        p.addOrReplaceChild("tail",
            CubeListBuilder.create()
                .texOffs(0, 42).addBox(-3F, -2F, 0F, 6F, 4F, 14F)
                .texOffs(0, 42).addBox(-1F, -3.5F, 2F, 2F, 1.5F, 11F),
            PartPose.offset(0F, 20F, 12F));
        p.addOrReplaceChild("leg_fl", CubeListBuilder.create().texOffs(40, 30).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F), PartPose.offset(-6F, 19F, -8F));
        p.addOrReplaceChild("leg_fr", CubeListBuilder.create().texOffs(40, 30).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F), PartPose.offset(6F, 19F, -8F));
        p.addOrReplaceChild("leg_bl", CubeListBuilder.create().texOffs(40, 30).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F), PartPose.offset(-6F, 19F, 8F));
        p.addOrReplaceChild("leg_br", CubeListBuilder.create().texOffs(40, 30).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F), PartPose.offset(6F, 19F, 8F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(TimsahEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        body.xRot = (e.phase() == TelegraphMob.Phase.TELEGRAPH) ? -0.35F : 0.0F;
        float s = limbSwing * 0.6662F;
        for (int i = 0; i < legs.length; i++) {
            legs[i].xRot = (float) Math.cos(s + (i % 2) * Math.PI) * 1.1F * limbSwingAmount;
        }
        tail.yRot = (float) Math.sin(age * 0.12F) * 0.35F;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
