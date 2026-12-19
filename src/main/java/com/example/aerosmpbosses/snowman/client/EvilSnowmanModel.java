package com.example.aerosmpbosses.snowman.client;

import com.example.aerosmpbosses.AeroSmpBosses;
import com.example.aerosmpbosses.shared.client.QuadPart;
import com.example.aerosmpbosses.snowman.entity.EvilSnowman;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;

/** The model from evilsnowman.bbmodel. */
public class EvilSnowmanModel extends EntityModel<EvilSnowman> {
    private final QuadPart head;
    private final QuadPart body;
    private final QuadPart base;
    private final QuadPart rightArm;
    private final QuadPart leftArm;

    EvilSnowmanModel(ResourceManager resources) {
        try (Reader reader = resources.openAsReader(ResourceLocation.fromNamespaceAndPath(AeroSmpBosses.MODID,
                "mesh/snowman/evilsnowman.json"))) {
            JsonObject json = GsonHelper.parse(reader);
            this.head = QuadPart.read(json.getAsJsonObject("head"));
            this.body = QuadPart.read(json.getAsJsonObject("body"));
            this.base = QuadPart.read(json.getAsJsonObject("base"));
            this.rightArm = QuadPart.read(json.getAsJsonObject("right_arm"));
            this.leftArm = QuadPart.read(json.getAsJsonObject("left_arm"));
        } catch (IOException e) {
            throw new UncheckedIOException("Missing Evil Snowman geometry", e);
        }
    }

    @Override
    public void setupAnim(EvilSnowman snowman, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;

        float sway = Mth.cos(limbSwing * 0.66F) * 0.4F * limbSwingAmount;
        // His right arm comes up and round as he throws
        float toss = Mth.sin(Mth.sqrt(this.attackTime) * Mth.PI);
        this.rightArm.yRot = sway - 1.3F * toss;
        this.rightArm.zRot = 0.7F * toss;
        this.leftArm.yRot = sway;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int light, int overlay, int color) {
        for (QuadPart part : new QuadPart[]{this.base, this.body, this.head, this.rightArm, this.leftArm}) {
            part.render(poseStack, consumer, light, overlay, color);
        }
    }
}
