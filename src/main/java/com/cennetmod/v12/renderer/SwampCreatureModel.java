package com.cennetmod.v12.renderer;

import com.cennetmod.v12.adapter.SwampCreatureBase;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class SwampCreatureModel<T extends SwampCreatureBase> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("cennetmod", "swamp_creature_v12"), "main");

    private final ModelPart root, body, head, tail, fl, fr, rl, rr;

    public SwampCreatureModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.tail = this.body.getChild("tail");
        this.fl = this.body.getChild("limb_fl");
        this.fr = this.body.getChild("limb_fr");
        this.rl = this.body.getChild("limb_rl");
        this.rr = this.body.getChild("limb_rr");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition b = r.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -4.0F, -7.0F, 10.0F, 8.0F, 14.0F),
            PartPose.offset(0.0F, 16.0F, 0.0F));
        b.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 6).addBox(-4.0F, -3.5F, -7.0F, 8.0F, 7.0F, 7.0F), PartPose.offset(0.0F, -1.0F, -7.0F));
        b.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(12, 10).addBox(-2.5F, -2.0F, 0.0F, 5.0F, 4.0F, 12.0F), PartPose.offset(0.0F, 0.5F, 7.0F));
        CubeListBuilder leg = CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 8.0F, 3.0F);
        b.addOrReplaceChild("limb_fl", leg, PartPose.offset(-4.0F, 0.0F, -5.0F));
        b.addOrReplaceChild("limb_fr", leg, PartPose.offset(4.0F, 0.0F, -5.0F));
        b.addOrReplaceChild("limb_rl", leg, PartPose.offset(-4.0F, 0.0F, 5.0F));
        b.addOrReplaceChild("limb_rr", leg, PartPose.offset(4.0F, 0.0F, 5.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(T e, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);
        this.tail.yRot = Mth.sin(ageInTicks * 0.25F + limbSwing * 0.6F) * 0.35F;
        float swing = Mth.cos(limbSwing * 0.6662F) * 1.1F * limbSwingAmount;
        this.fl.xRot = swing; this.rr.xRot = swing;
        this.fr.xRot = -swing; this.rl.xRot = -swing;
    }
}
