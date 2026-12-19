package com.example.aerosmpbosses.snowman.client;

import com.example.aerosmpbosses.AeroSmpBosses;
import com.example.aerosmpbosses.snowman.entity.EvilSnowman;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** His own model, drawn half as big again as built. */
public class EvilSnowmanRenderer extends MobRenderer<EvilSnowman, EvilSnowmanModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(AeroSmpBosses.MODID, "textures/entity/snowman/evilsnowman.png");
    private static final float SIZE = 1.5F;

    public EvilSnowmanRenderer(EntityRendererProvider.Context context) {
        super(context, new EvilSnowmanModel(context.getResourceManager()), 0.5F * SIZE);
    }

    @Override
    protected void scale(EvilSnowman snowman, PoseStack poseStack, float partialTick) {
        poseStack.scale(SIZE, SIZE, SIZE);
    }

    @Override
    public ResourceLocation getTextureLocation(EvilSnowman snowman) {
        return TEXTURE;
    }
}
