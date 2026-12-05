package com.cennetmod.entity.yayinbaligi;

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
public class YayinBaligiModel extends EntityModel<YayinBaligiEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "yayin_baligi"), "main");
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart whiskerL;
    private final ModelPart whiskerR;

    public YayinBaligiModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.tail = root.getChild("tail");
        this.whiskerL = root.getChild("whisker_l");
        this.whiskerR = root.getChild("whisker_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0,0).addBox(-3F, -3F, -8F, 6F, 6F, 16F), PartPose.offset(0F, 18F, 0F));
        p.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0,24).addBox(-3.5F, -2.5F, -5F, 7F, 5F, 5F), PartPose.offset(0F, 18F, -8F));
        p.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0,36).addBox(-0.5F, -4F, 0F, 1F, 8F, 8F), PartPose.offset(0F, 18F, 8F));
        p.addOrReplaceChild("whisker_l", CubeListBuilder.create().texOffs(30,24).addBox(-0.5F, 0F, -3F, 1F, 1F, 4F), PartPose.offset(-3F, 19F, -12F));
        p.addOrReplaceChild("whisker_r", CubeListBuilder.create().texOffs(30,24).addBox(-0.5F, 0F, -3F, 1F, 1F, 4F), PartPose.offset(3F, 19F, -12F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(YayinBaligiEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        if (e.phase() == TelegraphMob.Phase.TELEGRAPH) { body.xRot = -0.45F; } else { body.xRot = 0.0F; }
        tail.yRot = (float) Math.sin(age * 0.3F) * 0.5F;
        whiskerL.yRot = (float) Math.sin(age * 0.2F) * 0.3F;
        whiskerR.yRot = -(float) Math.sin(age * 0.2F) * 0.3F;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
