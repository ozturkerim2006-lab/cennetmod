package com.cennetmod.entity.pegasus;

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

/** Kanatli Beyaz Pegasus Ati + Altin-Mor Kraliyet Arabasi 3D Modeli (128x128 UV). */
@OnlyIn(Dist.CLIENT)
public class PegasusModel extends EntityModel<PegasusEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("cennetmod", "pegasus"), "main");
    private static final float WHEEL_RADIUS = 0.375F;

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart steering;
    private final ModelPart suspension;
    private final ModelPart wheelFl, wheelFr, wheelRl, wheelRr;
    private final ModelPart driverSeat;
    private final ModelPart horseHead, wingL, wingR;
    private final ModelPart horseLegFL, horseLegFR, horseLegBL, horseLegBR;

    public PegasusModel(ModelPart meshRoot) {
        this.root = meshRoot.getChild("root");
        this.body = root.getChild("body");
        this.suspension = root.getChild("suspension");
        this.driverSeat = root.getChild("driver_seat");
        this.steering = root.getChild("steering");
        this.wheelFl = steering.getChild("wheel_fl");
        this.wheelFr = steering.getChild("wheel_fr");
        this.wheelRl = root.getChild("wheel_rl");
        this.wheelRr = root.getChild("wheel_rr");
        this.horseHead = body.getChild("horse_head");
        this.wingL = body.getChild("wing_l");
        this.wingR = body.getChild("wing_r");
        this.horseLegFL = body.getChild("horse_leg_fl");
        this.horseLegFR = body.getChild("horse_leg_fr");
        this.horseLegBL = body.getChild("horse_leg_bl");
        this.horseLegBR = body.getChild("horse_leg_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));

        // 1. Kraliyet Mor-Altin Araba Govdesi + Kubbeli Tavan + 4 Sutun + Fenerler + On At Govdesi
        PartDefinition b = r.addOrReplaceChild("body",
            CubeListBuilder.create()
                // Araba alt govde (mor-altin kabin)
                .texOffs(0, 0).addBox(-10F, -10F, -2F, 20F, 10F, 24F)
                // Arka ve on duvar panelleri
                .texOffs(0, 38).addBox(-11F, -26F, -3F, 22F, 4F, 26F)  // altin kubbe tabani
                .texOffs(0, 38).addBox(-8F, -29F, 1F, 16F, 3F, 18F)    // ust kubbe
                .texOffs(96, 72).addBox(-2F, -32F, 8F, 4F, 3F, 4F)     // altin alem
                // 4 Altin kose sutunu
                .texOffs(96, 72).addBox(-10F, -22F, -2F, 2F, 12F, 2F)
                .texOffs(96, 72).addBox(8F, -22F, -2F, 2F, 12F, 2F)
                .texOffs(96, 72).addBox(-10F, -22F, 20F, 2F, 12F, 2F)
                .texOffs(96, 72).addBox(8F, -22F, 20F, 2F, 12F, 2F)
                // 4 Parlayan kose feneri
                .texOffs(96, 102).addBox(-11.5F, -21F, -3.5F, 2F, 4F, 2F)
                .texOffs(96, 102).addBox(9.5F, -21F, -3.5F, 2F, 4F, 2F)
                .texOffs(96, 102).addBox(-11.5F, -21F, 21.5F, 2F, 4F, 2F)
                .texOffs(96, 102).addBox(9.5F, -21F, 21.5F, 2F, 4F, 2F)
                // Altin kosum cubuklari (araba -> at baglantisi)
                .texOffs(96, 72).addBox(-6F, -6F, -22F, 1.5F, 1.5F, 20F)
                .texOffs(96, 72).addBox(4.5F, -6F, -22F, 1.5F, 1.5F, 20F)
                // Beyaz Pegasus Ati Govdesi (onde)
                .texOffs(0, 72).addBox(-5F, -12F, -34F, 10F, 10F, 18F)
                // At kuyrugu
                .texOffs(90, 0).addBox(-1.5F, -10F, -16F, 3F, 11F, 3F),
            PartPose.offset(0F, -8F, 0F));

        // At boynu + basi + altin yele + kulaklar
        b.addOrReplaceChild("horse_head",
            CubeListBuilder.create()
                .texOffs(60, 72).addBox(-3F, -12F, -4F, 6F, 12F, 6F)     // boyun
                .texOffs(60, 72).addBox(-3F, -15F, -10F, 6F, 5F, 8F)     // bas & burun
                .texOffs(90, 0).addBox(-1F, -15F, 1.5F, 2F, 12F, 2.5F)   // altin yele
                .texOffs(60, 72).addBox(-2.8F, -18F, -4F, 1.5F, 3F, 1.5F)// sag kulak
                .texOffs(60, 72).addBox(1.3F, -18F, -4F, 1.5F, 3F, 1.5F),// sol kulak
            PartPose.offsetAndRotation(0F, -10F, -32F, 0.32F, 0F, 0F));

        // Pegasus Tuylu Kanatlar (sol & sag)
        b.addOrReplaceChild("wing_l",
            CubeListBuilder.create()
                .texOffs(90, 0).addBox(0F, -1F, -4F, 16F, 2F, 10F)
                .texOffs(90, 14).addBox(14F, -1.5F, -3F, 10F, 1.5F, 8F),
            PartPose.offsetAndRotation(5F, -11F, -27F, 0.12F, -0.25F, -0.35F));
        b.addOrReplaceChild("wing_r",
            CubeListBuilder.create()
                .texOffs(90, 0).addBox(-16F, -1F, -4F, 16F, 2F, 10F)
                .texOffs(90, 14).addBox(-24F, -1.5F, -3F, 10F, 1.5F, 8F),
            PartPose.offsetAndRotation(-5F, -11F, -27F, 0.12F, 0.25F, 0.35F));

        // Pegasus At Bacaklari (4 hareketli bacak)
        CubeListBuilder hLeg = CubeListBuilder.create().texOffs(92, 40).addBox(-1.5F, 0F, -1.5F, 3F, 12F, 3F);
        b.addOrReplaceChild("horse_leg_fl", hLeg, PartPose.offset(3.2F, -4F, -31F));
        b.addOrReplaceChild("horse_leg_fr", hLeg, PartPose.offset(-3.2F, -4F, -31F));
        b.addOrReplaceChild("horse_leg_bl", hLeg, PartPose.offset(3.2F, -4F, -19F));
        b.addOrReplaceChild("horse_leg_br", hLeg, PartPose.offset(-3.2F, -4F, -19F));

        // 2. Suspansiyon, Kadife Koltuk ve 4 Altin Parmakli Tekerlek
        r.addOrReplaceChild("suspension",
            CubeListBuilder.create().texOffs(96, 72).addBox(-9F, -2F, 0F, 18F, 2F, 20F),
            PartPose.offset(0F, -7F, 0F));
        r.addOrReplaceChild("driver_seat",
            CubeListBuilder.create().texOffs(0, 102).addBox(-7F, -5F, -3F, 14F, 5F, 8F),
            PartPose.offset(0F, -18F, 10F));
        PartDefinition st = r.addOrReplaceChild("steering",
            CubeListBuilder.create().texOffs(96, 72).addBox(-11F, -1F, -1F, 22F, 2F, 2F),
            PartPose.offset(0F, -6F, 2F));

        CubeListBuilder wheel = CubeListBuilder.create().texOffs(60, 96).addBox(-1F, -6F, -6F, 2F, 12F, 12F);
        st.addOrReplaceChild("wheel_fl", wheel, PartPose.offset(-11.5F, 0F, 0F));
        st.addOrReplaceChild("wheel_fr", wheel, PartPose.offset(11.5F, 0F, 0F));
        r.addOrReplaceChild("wheel_rl", wheel, PartPose.offset(-11.5F, -6F, 18F));
        r.addOrReplaceChild("wheel_rr", wheel, PartPose.offset(11.5F, -6F, 18F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(PegasusEntity e, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch) {
        float wheelRot = e.wheelPhase / WHEEL_RADIUS;
        wheelFl.xRot = wheelRot; wheelFr.xRot = wheelRot;
        wheelRl.xRot = wheelRot; wheelRr.xRot = wheelRot;
        float steer = e.steerDeg * ((float) Math.PI / 180.0F);
        steering.yRot = steer;
        body.zRot = e.leanDeg * ((float) Math.PI / 180.0F);

        boolean driving = e.animState == PegasusEntity.AnimState.DRIVE;
        float amp = driving ? 0.35F : 0.12F;
        float freq = driving ? 0.65F : 0.10F;
        suspension.y = -7F + Mth.sin(age * freq) * amp;
        driverSeat.y = -18F + Mth.sin(age * freq) * amp;

        // At bacaklari kosu & kanat cirpma animasyonu
        float trot = driving ? Mth.sin(age * 0.48F) * 0.55F : Mth.sin(age * 0.08F) * 0.05F;
        horseLegFL.xRot = trot;  horseLegBR.xRot = trot;
        horseLegFR.xRot = -trot; horseLegBL.xRot = -trot;
        horseHead.xRot = 0.32F + Mth.sin(age * (driving ? 0.32F : 0.09F)) * 0.10F;
        float flap = Mth.sin(age * (driving ? 0.34F : 0.12F)) * (driving ? 0.50F : 0.16F);
        wingL.zRot = -0.35F - flap;
        wingR.zRot = 0.35F + flap;
    }

    @Override
    public void renderToBuffer(PoseStack ps, VertexConsumer vc, int light, int overlay, int color) {
        root.render(ps, vc, light, overlay, color);
    }
}
