package com.cennetmod.entity.anakonda;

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
public class AnakondaModel extends EntityModel<AnakondaEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "anakonda"), "main");
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart seg1;
    private final ModelPart seg2;
    private final ModelPart seg3;
    private final ModelPart seg4;
    private final ModelPart head;

    public AnakondaModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.seg1 = root.getChild("seg1");
        this.seg2 = root.getChild("seg2");
        this.seg3 = root.getChild("seg3");
        this.seg4 = root.getChild("seg4");
        this.head = root.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0,0).addBox(-3F, -3F, -8F, 6F, 6F, 16F), PartPose.offset(0F, 21F, 0F));
        p.addOrReplaceChild("seg1", CubeListBuilder.create().texOffs(0,24).addBox(-2.5F, -2.5F, 0F, 5F, 5F, 10F), PartPose.offset(0F, 21F, 8F));
        p.addOrReplaceChild("seg2", CubeListBuilder.create().texOffs(0,40).addBox(-2F, -2F, 0F, 4F, 4F, 10F), PartPose.offset(0F, 21.5F, 18F));
        p.addOrReplaceChild("seg3", CubeListBuilder.create().texOffs(30,24).addBox(-1.5F, -1.5F, 0F, 3F, 3F, 10F), PartPose.offset(0F, 22F, 28F));
        p.addOrReplaceChild("seg4", CubeListBuilder.create().texOffs(30,38).addBox(-1F, -1F, 0F, 2F, 2F, 10F), PartPose.offset(0F, 22.5F, 38F));
        p.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0,52).addBox(-2.5F, -2F, -5F, 5F, 4F, 5F), PartPose.offset(0F, 20F, -8F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(AnakondaEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        if (e.phase() == TelegraphMob.Phase.TELEGRAPH) { body.xRot = -0.5F; } else { body.xRot = 0.0F; }
        float[] ph = {0.0F, 0.8F, 1.6F, 2.4F};
        ModelPart[] seg = {seg1, seg2, seg3, seg4};
        for (int i = 0; i < seg.length; i++) { seg[i].yRot = (float) Math.sin(age * 0.15F + ph[i]) * 0.4F; }
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
