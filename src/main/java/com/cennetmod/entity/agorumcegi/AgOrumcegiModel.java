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

/** Ozgun, sifirdan kuboid modeli. 16 birim = 1 blok. */
@OnlyIn(Dist.CLIENT)
public class AgOrumcegiModel extends EntityModel<AgOrumcegiEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "ag_orumcegi"), "main");
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart legL1;
    private final ModelPart legR2;
    private final ModelPart legL3;
    private final ModelPart legR4;
    private final ModelPart legL5;
    private final ModelPart legR6;
    private final ModelPart legL7;
    private final ModelPart legR8;
    private final ModelPart[] legs;

    public AgOrumcegiModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.legL1 = root.getChild("leg_l1");
        this.legR2 = root.getChild("leg_r2");
        this.legL3 = root.getChild("leg_l3");
        this.legR4 = root.getChild("leg_r4");
        this.legL5 = root.getChild("leg_l5");
        this.legR6 = root.getChild("leg_r6");
        this.legL7 = root.getChild("leg_l7");
        this.legR8 = root.getChild("leg_r8");
        this.legs = new ModelPart[]{this.legL1, this.legR2, this.legL3, this.legR4, this.legL5, this.legR6, this.legL7, this.legR8};
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0,0).addBox(-2F, -1.5F, -3F, 4F, 3F, 6F), PartPose.offset(0F, 21F, 0F));
        p.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0,10).addBox(-1.5F, -1F, -2F, 3F, 2F, 2F), PartPose.offset(0F, 21F, -3F));
        p.addOrReplaceChild("leg_l1", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(-2F, 21.5F, -2F));
        p.addOrReplaceChild("leg_r2", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(2F, 21.5F, -2F));
        p.addOrReplaceChild("leg_l3", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(-2F, 21.5F, -0.7F));
        p.addOrReplaceChild("leg_r4", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(2F, 21.5F, -0.7F));
        p.addOrReplaceChild("leg_l5", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(-2F, 21.5F, 0.7F));
        p.addOrReplaceChild("leg_r6", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(2F, 21.5F, 0.7F));
        p.addOrReplaceChild("leg_l7", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(-2F, 21.5F, 2F));
        p.addOrReplaceChild("leg_r8", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F), PartPose.offset(2F, 21.5F, 2F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(AgOrumcegiEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        if (e.phase() == TelegraphMob.Phase.TELEGRAPH) { body.xRot = -0.45F; } else { body.xRot = 0.0F; }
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
