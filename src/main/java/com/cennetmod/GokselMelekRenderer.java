package com.cennetmod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public class GokselMelekRenderer extends HumanoidMobRenderer<GokselMelekBoss, GokselMelekModel> {
    private static final ResourceLocation TEX_P1 = ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/goksel_melek_boss.png");
    private static final ResourceLocation TEX_P2 = ResourceLocation.fromNamespaceAndPath("cennetmod", "textures/entity/goksel_melek_boss_p2.png");

    public GokselMelekRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GokselMelekModel(ctx.bakeLayer(ModelLayers.PLAYER)), 1.05F);
    }

    @Override
    public ResourceLocation getTextureLocation(GokselMelekBoss e) {
        return e.getPhase() == 2 ? TEX_P2 : TEX_P1;
    }

    @Override
    protected void scale(GokselMelekBoss e, PoseStack pose, float partialTick) {
        pose.scale(1.75F, 1.75F, 1.75F);
        float bob = Mth.sin((e.tickCount + partialTick) * 0.12F) * 0.16F;
        pose.translate(0.0F, bob, 0.0F);
    }

    private static void quad(VertexConsumer vc, Matrix4f mat, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, int r, int g, int b, int a) {
        vc.addVertex(mat, x1, y1, z1).setColor(r, g, b, a);
        vc.addVertex(mat, x2, y2, z2).setColor(r, g, b, a);
        vc.addVertex(mat, x3, y3, z3).setColor(r, g, b, a);
        vc.addVertex(mat, x4, y4, z4).setColor(r, g, b, a);
        vc.addVertex(mat, x4, y4, z4).setColor(r, g, b, a);
        vc.addVertex(mat, x3, y3, z3).setColor(r, g, b, a);
        vc.addVertex(mat, x2, y2, z2).setColor(r, g, b, a);
        vc.addVertex(mat, x1, y1, z1).setColor(r, g, b, a);
    }

    @Override
    public void render(GokselMelekBoss e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buf, int light) {
        super.render(e, yaw, partialTick, pose, buf, light);

        float time = e.tickCount + partialTick;
        boolean p2 = e.getPhase() == 2;
        int anim = e.getAnimState();
        // Phase 1: Radiant Gold Seraphim | Phase 2: Void Amethyst Fallen Seraphim
        int r = p2 ? 175 : 255;
        int g = p2 ? 68 : 210;
        int b = p2 ? 255 : 75;
        int rCore = p2 ? 240 : 255;
        int gCore = p2 ? 185 : 250;
        int bCore = p2 ? 255 : 215;

        VertexConsumer vc = buf.getBuffer(RenderType.lightning());
        pose.pushPose();
        float bodyYaw = Mth.lerp(partialTick, e.yBodyRotO, e.yBodyRot);
        float bob = Mth.sin(time * 0.12F) * 0.22F;
        pose.translate(0.0F, 2.15F + bob, 0.0F);
        pose.mulPose(Axis.YP.rotationDegrees(180.0F - bodyYaw));

        // 1. 6 Katmanli Tuylu Serafim Kanatlari (+Z = sirtta, geriye acilan)
        float flap = Mth.sin(time * (p2 ? 0.24F : 0.14F)) * 13.0F;
        float wScale = (anim == GokselMelekBoss.ANIM_DOMAIN || anim == GokselMelekBoss.ANIM_PHASE2_BREAK) ? 1.32F : 1.0F;
        for (int pair = 0; pair < 3; pair++) {
            float yOff = 0.44F - pair * 0.40F;
            float baseDeg = 16.0F + pair * 17.0F;
            float len = (2.95F - pair * 0.34F) * wScale;
            for (int side : new int[]{-1, 1}) {
                pose.pushPose();
                pose.translate(side * 0.28F, yOff, 0.34F);
                pose.mulPose(Axis.YP.rotationDegrees(-side * (28.0F + flap * 0.65F)));
                pose.mulPose(Axis.ZP.rotationDegrees(side * (baseDeg + flap * 0.38F)));
                Matrix4f m = pose.last().pose();
                // Ana dis tuy katmani
                quad(vc, m, 0, 0.32F, 0, side * len, 0.84F, 0.24F, side * (len * 0.84F), -0.36F, 0.18F, 0, -0.20F, 0, r, g, b, 190);
                // Orta parlak tuy katmani
                quad(vc, m, 0, 0.16F, 0.03F, side * (len * 0.78F), 0.46F, 0.14F, side * (len * 0.62F), -0.20F, 0.08F, 0, -0.10F, 0.03F, rCore, gCore, bCore, 225);
                // Alt sivri uclu ikincil tuyler
                quad(vc, m, side * 0.35F, -0.10F, 0.04F, side * (len * 0.92F), 0.10F, 0.20F, side * (len * 0.72F), -0.58F, 0.16F, side * 0.20F, -0.34F, 0.04F, r, g, b, 150);
                pose.popPose();
            }
        }

        // 2. Cift Halkali Donen Goksel / Void Hale
        pose.pushPose();
        pose.translate(0.0F, 1.58F, 0.0F);
        pose.mulPose(Axis.YP.rotationDegrees(time * (p2 ? 4.8F : 2.4F)));
        Matrix4f hm = pose.last().pose();
        int segs = 16;
        for (int i = 0; i < segs; i++) {
            float a1 = (float)(i * Math.PI * 2 / segs), a2 = (float)((i + 1) * Math.PI * 2 / segs);
            quad(vc, hm, Mth.cos(a1)*0.58F,0,Mth.sin(a1)*0.58F, Mth.cos(a1)*0.80F,0,Mth.sin(a1)*0.80F, Mth.cos(a2)*0.80F,0,Mth.sin(a2)*0.80F, Mth.cos(a2)*0.58F,0,Mth.sin(a2)*0.58F, r, g, b, 220);
            if (i % 4 == 0) {
                quad(vc, hm, Mth.cos(a1)*0.80F,0,Mth.sin(a1)*0.80F, Mth.cos(a1)*1.18F,0.08F,Mth.sin(a1)*1.18F, Mth.cos(a2)*0.80F,0,Mth.sin(a2)*0.80F, Mth.cos(a1)*0.80F,-0.08F,Mth.sin(a1)*0.80F, rCore, gCore, bCore, 230);
            }
        }
        pose.popPose();

        // 3. Sag Elde Parlayan 3D Buyuk Isik / Void Kilici (-Z = onde)
        pose.pushPose();
        pose.translate(-0.74F, -0.10F, -0.45F);
        pose.mulPose(Axis.XP.rotationDegrees(anim == GokselMelekBoss.ANIM_BLINK_DASH ? -85.0F : -48.0F));
        Matrix4f sm = pose.last().pose();
        quad(vc, sm, -0.12F, 0, 0, 0.12F, 0, 0, 0.06F, 2.85F, 0, -0.06F, 2.85F, 0, r, g, b, 215);
        quad(vc, sm, -0.04F, 0, -0.01F, 0.04F, 0, -0.01F, 0.015F, 3.00F, -0.01F, -0.015F, 3.00F, -0.01F, rCore, gCore, bCore, 245);
        quad(vc, sm, -0.48F, 0.22F, 0, 0.48F, 0.22F, 0, 0.40F, 0.38F, 0, -0.40F, 0.38F, 0, p2?140:255, p2?50:215, p2?230:80, 230);
        pose.popPose();

        // 4. Buyu Yaparken Zeminde Donen 3D Yildiz Cemberi
        if (anim != GokselMelekBoss.ANIM_IDLE) {
            pose.pushPose();
            pose.translate(0.0F, -2.02F - bob, 0.0F);
            pose.mulPose(Axis.YP.rotationDegrees(-time * 3.0F));
            Matrix4f cm = pose.last().pose();
            float cr = 3.4F;
            for (int i = 0; i < 18; i++) {
                float a1 = (float)(i * Math.PI * 2 / 18), a2 = (float)((i + 1) * Math.PI * 2 / 18);
                quad(vc, cm, Mth.cos(a1)*cr,0,Mth.sin(a1)*cr, Mth.cos(a1)*(cr-0.24F),0,Mth.sin(a1)*(cr-0.24F), Mth.cos(a2)*(cr-0.24F),0,Mth.sin(a2)*(cr-0.24F), Mth.cos(a2)*cr,0,Mth.sin(a2)*cr, r, g, b, 190);
            }
            pose.popPose();
        }

        // 5. Boyut Yarigi & Faz 2 Ayna Kirilmasi (+Z = arkada)
        if (anim == GokselMelekBoss.ANIM_INTRO || anim == GokselMelekBoss.ANIM_PHASE2_BREAK) {
            pose.pushPose();
            pose.translate(0.0F, 0.0F, 0.90F);
            Matrix4f rm = pose.last().pose();
            float w = anim == GokselMelekBoss.ANIM_INTRO ? 0.85F + Mth.sin(time * 0.2F) * 0.16F : 1.65F;
            quad(vc, rm, 0, 3.6F, 0, w, 0, 0, 0, -2.8F, 0, -w, 0, 0, p2?190:70, p2?70:225, 255, 205);
            pose.popPose();
        }
        pose.popPose();
    }
}
