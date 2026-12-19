package com.example.aerosmpbosses.spiderqueen.client;

import com.example.aerosmpbosses.spiderqueen.entity.SpiderQueen;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** The model from spider_queen.bbmodel: a long swollen back and four jointed legs a side. */
public class SpiderQueenModel extends HierarchicalModel<SpiderQueen> {
    private static final int LEG_PAIRS = 4;

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart sac;
    /** Front to back. */
    private final ModelPart[] rightLegs = new ModelPart[LEG_PAIRS];
    private final ModelPart[] leftLegs = new ModelPart[LEG_PAIRS];
    private final Vector3f animationCache = new Vector3f();
    /** How far all of her is reared back, in radians. */
    private float rear;

    public SpiderQueenModel() {
        this.root = build().bakeRoot();
        this.head = this.root.getChild("head");
        this.sac = this.root.getChild("body").getChild("sac");
        ModelPart legs = this.root.getChild("Legs");
        for (int i = 0; i < LEG_PAIRS; i++) {
            // Numbered from the back: odd on her right, even on her left
            this.rightLegs[i] = legs.getChild("leg" + (2 * (LEG_PAIRS - i) - 1));
            this.leftLegs[i] = legs.getChild("leg" + (2 * (LEG_PAIRS - i)));
        }
    }

    private static LayerDefinition build() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();

        PartDefinition body = parts.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 20).addBox(-4.0F, -5.0F, -9.0F, 8.0F, 8.0F, 12.0F),
                PartPose.offset(0.0F, 15.0F, 0.0F));
        PartDefinition sac = body.addOrReplaceChild("sac",
                CubeListBuilder.create().texOffs(10, 50).addBox(-6.0F, -6.0F, -7.0F, 12.0F, 10.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 10.0F, 0.1309F, 0.0F, 0.0F));
        PartDefinition sac2 = sac.addOrReplaceChild("sac2",
                CubeListBuilder.create().texOffs(10, 50).addBox(-6.1F, -5.2F, -1.0F, 12.2F, 10.2F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -3.0F, 0.1309F, 0.0F, 0.0F));
        PartDefinition sac3 = sac2.addOrReplaceChild("sac3",
                CubeListBuilder.create().texOffs(8, 48).addBox(-6.2F, -5.4F, 2.0F, 12.4F, 10.4F, 6.0F),
                PartPose.rotation(0.1309F, 0.0F, 0.0F));
        PartDefinition sac4 = sac3.addOrReplaceChild("sac4", CubeListBuilder.create(),
                PartPose.rotation(0.1309F, 0.0F, 0.0F));
        sac4.addOrReplaceChild("sac4_r1",
                CubeListBuilder.create().texOffs(8, 48).addBox(-6.3F, -5.6F, 0.0F, 12.6F, 10.6F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 6.0F, 0.0873F, 0.0F, 0.0F));

        parts.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(36, 4).addBox(-3.5F, -5.5F, -13.5F, 7.0F, 7.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -2.0F, 0.1309F, 0.0F, 0.0F));

        PartDefinition legs = parts.addOrReplaceChild("Legs", CubeListBuilder.create(),
                PartPose.offset(0.0F, 15.0F, 0.0F));
        rightLeg(legs, 1, 4.0F, -3.0F, -2.0F);
        leftLeg(legs, 2, 2.0F, -1.0F, 0.0F);
        rightLeg(legs, 3, 1.0F, -3.0F, -2.0F);
        leftLeg(legs, 4, 1.0F, -3.0F, -2.0F);
        rightLeg(legs, 5, -2.0F, -3.0F, -2.0F);
        leftLeg(legs, 6, -2.0F, -3.0F, -2.0F);
        rightLeg(legs, 7, -5.0F, -3.0F, -2.0F);
        leftLeg(legs, 8, -5.0F, -3.0F, -2.0F);
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A thigh out to her right and the shin hinged at its end. */
    private static void rightLeg(PartDefinition legs, int number, float z, float thighZ, float kneeZ) {
        PartDefinition leg = legs.addOrReplaceChild("leg" + number,
                CubeListBuilder.create().texOffs(27, 0).addBox(-8.0F, -1.0F, thighZ, 9.0F, 2.0F, 2.0F),
                PartPose.offset(-4.0F, 0.0F, z));
        leg.addOrReplaceChild("leg" + number + "2",
                CubeListBuilder.create().texOffs(23, 0).addBox(-12.0F, -1.1F, -1.1F, 12.0F, 2.1F, 2.2F),
                PartPose.offset(-7.0F, 0.0F, kneeZ));
    }

    private static void leftLeg(PartDefinition legs, int number, float z, float thighZ, float kneeZ) {
        PartDefinition leg = legs.addOrReplaceChild("leg" + number,
                CubeListBuilder.create().texOffs(27, 0).addBox(-1.0F, -1.0F, thighZ, 9.0F, 2.0F, 2.0F),
                PartPose.offset(4.0F, 0.0F, z));
        leg.addOrReplaceChild("leg" + number + "2",
                CubeListBuilder.create().texOffs(23, 0).addBox(0.0F, -1.1F, -1.1F, 12.0F, 2.1F, 2.2F),
                PartPose.offset(7.0F, 0.0F, kneeZ));
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(SpiderQueen queen, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        KeyframeAnimations.animate(this, SpiderQueenAnimations.IDLE, (long) (ageInTicks * 50.0F), 1.0F,
                this.animationCache);

        float partialTick = ageInTicks - queen.tickCount;
        // Which way the legs step: backwards while she draws back facing her prey
        Vec3 motion = queen.getDeltaMovement();
        float heading = motion.x * -Mth.sin(queen.yBodyRot * Mth.DEG_TO_RAD)
                + motion.z * Mth.cos(queen.yBodyRot * Mth.DEG_TO_RAD) < -0.02 ? -1.0F : 1.0F;
        // Rises to the spit and snaps down after it
        float aim = queen.aiming() > 0 ? Mth.clamp((20 - queen.aiming() + partialTick) / 14.0F, 0.0F, 1.0F) : 0.0F;
        float brood = queen.brooding() > 0
                ? Mth.sin(Mth.PI * Mth.clamp((15 - queen.brooding() + partialTick) / 15.0F, 0.0F, 1.0F)) : 0.0F;

        float look = headPitch * Mth.DEG_TO_RAD - 0.35F * aim;
        this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot += look;
        this.rear = Math.min(0.0F, look) * 0.4F;
        this.sac.xRot += 0.3F * aim - 0.2F * brood;

        for (int i = 0; i < LEG_PAIRS; i++) {
            for (int side = -1; side <= 1; side += 2) {
                // side is -1 for her right, as in the game's models
                ModelPart leg = side < 0 ? this.rightLegs[i] : this.leftLegs[i];
                float phase = limbSwing * 0.9F * heading + ((i + (side < 0 ? 0 : 1)) % 2) * Mth.PI;
                float swing = Mth.cos(phase) * 0.17F * limbSwingAmount;
                float lift = Math.max(0.0F, -Mth.sin(phase)) * 0.35F * limbSwingAmount;
                leg.yRot += side * swing;
                leg.zRot -= side * (lift + (i == 0 ? 0.6F * aim : 0.0F));
            }
        }
    }

    /** Reared back a little as she spits. */
    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int light, int overlay, int color) {
        poseStack.pushPose();
        poseStack.translate(0.0F, 14 / 16.0F, 0.0F);
        poseStack.mulPose(Axis.XP.rotation(this.rear));
        poseStack.translate(0.0F, -14 / 16.0F, 0.0F);
        super.renderToBuffer(poseStack, consumer, light, overlay, color);
        poseStack.popPose();
    }
}
