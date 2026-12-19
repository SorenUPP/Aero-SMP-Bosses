package com.example.aerosmpbosses.shared.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;

/**
 * Ice spikes that burst out of the ground around a slam, ring after ring, then sink back.
 * Drawn from block models only: nothing is placed in the world.
 */
public class IceSpikes {
    private static final float[] RING_RADIUS = {1.1F, 2.4F, 3.7F};
    private static final int[] RING_SPIKES = {5, 9, 13};
    private static final float[] RING_HEIGHT = {2.2F, 1.6F, 1.1F};

    /**
     * Spikes around centre (relative to the golem), this many ticks after bursting out, gone by lasts.
     *
     * The outer rings come up later.
     * Shoot up in 2 ticks, stand, sink away before the slam ends.
     * Lean outwards, away from the point of impact.
     */
    public static void render(Vector3f centre, float age, float lasts, float scale, PoseStack poseStack,
                       MultiBufferSource buffer, int light) {
        rings(centre, age, lasts, scale, false, poseStack, buffer, light);
    }

    /** The same spikes turned dark red and black, for Harrow once he has turned. */
    public static void renderDark(Vector3f centre, float age, float lasts, float scale, PoseStack poseStack,
                           MultiBufferSource buffer, int light) {
        rings(centre, age, lasts, scale, true, poseStack, buffer, light);
    }

    private static void rings(Vector3f centre, float age, float lasts, float scale, boolean dark,
                              PoseStack poseStack, MultiBufferSource buffer, int light) {
        for (int ring = 0; ring < RING_RADIUS.length; ring++) {
            float local = age - ring * 1.5F;
            if (local <= 0.0F) {
                continue;
            }
            float grown = Mth.clamp(Math.min(local / 2.0F, (lasts - age) / 5.0F),
                    0.0F, 1.0F);
            if (grown <= 0.0F) {
                continue;
            }
            int spikes = Math.round(RING_SPIKES[ring] * scale);
            for (int i = 0; i < spikes; i++) {
                float angle = Mth.TWO_PI * i / spikes + ring * 0.7F;
                float vary = 0.75F + 0.5F * ((i * 7 + ring * 3) % 5) / 4.0F;
                BlockState ice = ((i + ring) % 3 == 0 ? Blocks.BLUE_ICE : Blocks.PACKED_ICE).defaultBlockState();

                if (dark) {
                    ice = ((i + ring) % 3 == 0 ? Blocks.NETHER_WART_BLOCK : Blocks.BLACKSTONE).defaultBlockState();
                }

                poseStack.pushPose();
                poseStack.translate(centre.x + Mth.cos(angle) * RING_RADIUS[ring] * scale, centre.y,
                        centre.z + Mth.sin(angle) * RING_RADIUS[ring] * scale);
                poseStack.mulPose(Axis.YP.rotation(-angle));
                poseStack.mulPose(Axis.ZP.rotationDegrees(-22.0F));
                poseStack.scale(scale, scale, scale);
                float height = RING_HEIGHT[ring] * vary * grown;
                spike(poseStack, buffer, light, ice, height);
                poseStack.popPose();
            }
        }
    }

    /**
     * Three stacked blocks, each thinner than the one below, give a pointed shape.
     *
     * Start a little under the ground.
     */
    private static void spike(PoseStack poseStack, MultiBufferSource buffer, int light, BlockState ice, float height) {
        float[] width = {0.42F, 0.28F, 0.14F};
        float[] share = {0.45F, 0.33F, 0.22F};
        float base = -0.15F;
        for (int i = 0; i < width.length; i++) {
            poseStack.pushPose();
            poseStack.translate(-width[i] / 2, base, -width[i] / 2);
            poseStack.scale(width[i], height * share[i], width[i]);
            Minecraft.getInstance().getBlockRenderer()
                    .renderSingleBlock(ice, poseStack, buffer, light, OverlayTexture.NO_OVERLAY);
            poseStack.popPose();
            base += height * share[i];
        }
    }
}
