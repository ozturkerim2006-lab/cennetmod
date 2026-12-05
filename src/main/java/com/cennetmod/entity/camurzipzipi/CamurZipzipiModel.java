package com.cennetmod.entity.camurzipzipi;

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
public class CamurZipzipiModel extends EntityModel<CamurZipzipiEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "camur_zipzipi"), "main");
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart legFl;
    private final ModelPart legFr;
    private final ModelPart legBl;
    private final ModelPart legBr;
    private final ModelPart[] legs;

    public CamurZipzipiModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.legFl = root.getChild("leg_fl");
        this.legFr = root.getChild("leg_fr");
        this.legBl = root.getChild("leg_bl");
        this.legBr = root.getChild("leg_br");
        this.legs = new ModelPart[]{this.legFl, this.legFr, this.legBl, this.legBr};
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0,0).addBox(-3F, -2F, -4F, 6F, 4F, 8F), PartPose.offset(0F, 21F, 0F));
        p.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0,12).addBox(-2.5F, -2F, -3F, 5F, 4F, 3F), PartPose.offset(0F, 20F, -4F));
        p.addOrReplaceChild("leg_fl", CubeListBuilder.create().texOffs(24,0).addBox(-1F, 0F, -1F, 2F, 3F, 2F), PartPose.offset(-3F, 21F, -3F));
        p.addOrReplaceChild("leg_fr", CubeListBuilder.create().texOffs(24,0).addBox(-1F, 0F, -1F, 2F, 3F, 2F), PartPose.offset(3F, 21F, -3F));
        p.addOrReplaceChild("leg_bl", CubeListBuilder.create().texOffs(24,6).addBox(-1F, 0F, -1F, 2F, 3F, 4F), PartPose.offset(-3F, 21F, 3F));
        p.addOrReplaceChild("leg_br", CubeListBuilder.create().texOffs(24,6).addBox(-1F, 0F, -1F, 2F, 3F, 4F), PartPose.offset(3F, 21F, 3F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(CamurZipzipiEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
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
