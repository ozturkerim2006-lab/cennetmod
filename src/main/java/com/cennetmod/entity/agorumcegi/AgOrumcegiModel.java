package com.cennetmod.entity.agorumcegi;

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

/** Obsidyen & Parlayan Mor Ametist Kristalli Orumcek 3D Modeli (64x64 UV). */
@OnlyIn(Dist.CLIENT)
public class AgOrumcegiModel extends EntityModel<AgOrumcegiEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "ag_orumcegi"), "main");
    private final ModelPart root, body, head;
    private final ModelPart[] legs;

    public AgOrumcegiModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.legs = new ModelPart[]{
            root.getChild("leg_l1"), root.getChild("leg_r2"),
            root.getChild("leg_l3"), root.getChild("leg_r4"),
            root.getChild("leg_l5"), root.getChild("leg_r6"),
            root.getChild("leg_l7"), root.getChild("leg_r8")
        };
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        // Zirhli govde + buyuk karin + sirtinda 3D mor ametist kristal dikenleri!
        PartDefinition b = p.addOrReplaceChild("body",
            CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3F, -2F, -4F, 6F, 4F, 8F)
                .texOffs(0, 14).addBox(-4F, -3.5F, 3F, 8F, 6F, 8F),
            PartPose.offset(0F, 19.5F, 0F));
        b.addOrReplaceChild("crystal_main",
            CubeListBuilder.create().texOffs(32, 16).addBox(-1.5F, -6F, -1.5F, 3F, 6F, 3F),
            PartPose.offsetAndRotation(0F, -3.5F, 6.5F, -0.35F, 0F, 0F));
        b.addOrReplaceChild("crystal_l",
            CubeListBuilder.create().texOffs(32, 16).addBox(-1F, -4.5F, -1F, 2F, 5F, 2F),
            PartPose.offsetAndRotation(-2.8F, -3.0F, 5.5F, -0.2F, 0F, -0.45F));
        b.addOrReplaceChild("crystal_r",
            CubeListBuilder.create().texOffs(32, 16).addBox(-1F, -4.5F, -1F, 2F, 5F, 2F),
            PartPose.offsetAndRotation(2.8F, -3.0F, 5.5F, -0.2F, 0F, 0.45F));

        // Kafa + kiskaclar
        p.addOrReplaceChild("head",
            CubeListBuilder.create()
                .texOffs(0, 30).addBox(-2.5F, -2F, -4F, 5F, 4F, 4F)
                .texOffs(32, 16).addBox(-2F, 0.5F, -5.5F, 1.2F, 2F, 2F)
                .texOffs(32, 16).addBox(0.8F, 0.5F, -5.5F, 1.2F, 2F, 2F),
            PartPose.offset(0F, 19.8F, -4F));

        // 8 Acili Zirhli Orumcek Bacagi
        float[] zPos = {-2.8F, -1.0F, 0.8F, 2.6F};
        float[] yAng = {0.55F, 0.20F, -0.20F, -0.55F};
        for (int i = 0; i < 4; i++) {
            String lName = "leg_l" + (i * 2 + 1);
            String rName = "leg_r" + (i * 2 + 2);
            p.addOrReplaceChild(lName,
                CubeListBuilder.create().texOffs(32, 0).addBox(-6F, -0.8F, -0.8F, 6F, 1.6F, 1.6F),
                PartPose.offsetAndRotation(-3F, 20F, zPos[i], 0F, -yAng[i], -0.68F));
            p.addOrReplaceChild(rName,
                CubeListBuilder.create().texOffs(32, 0).addBox(0F, -0.8F, -0.8F, 6F, 1.6F, 1.6F),
                PartPose.offsetAndRotation(3F, 20F, zPos[i], 0F, yAng[i], 0.68F));
        }
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(AgOrumcegiEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        body.xRot = (e.phase() == TelegraphMob.Phase.TELEGRAPH) ? -0.35F : 0.0F;
        float s = limbSwing * 0.8F;
        for (int i = 0; i < legs.length; i++) {
            float sign = (i % 2 == 0) ? -1F : 1F;
            legs[i].zRot = sign * (0.68F + (float) Math.cos(s + i * 0.9F) * 0.25F * limbSwingAmount);
        }
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
