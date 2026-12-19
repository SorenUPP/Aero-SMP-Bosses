package com.example.aerosmpbosses.spiderqueen.client;

import com.example.aerosmpbosses.spiderqueen.entity.SpiderQueen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Her own model and skin, drawn half as big again as built. */
public class SpiderQueenRenderer extends MobRenderer<SpiderQueen, SpiderQueenModel> {
    private static final ResourceLocation TEXTURE = Mesh.texture("spider_queen");
    private static final float SIZE = 1.5F;

    public SpiderQueenRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderQueenModel(), 1.6F);
    }

    @Override
    protected void scale(SpiderQueen queen, PoseStack poseStack, float partialTick) {
        poseStack.scale(SIZE, SIZE, SIZE);
    }

    /** A spider dies on its back. */
    @Override
    protected float getFlipDegrees(SpiderQueen queen) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(SpiderQueen queen) {
        return TEXTURE;
    }
}
