package com.example.aerosmpbosses.spiderqueen.client;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

/** The animations from spider_queen.bbmodel. */
final class SpiderQueenAnimations {
    /** Her stance: legs bent, body slowly sinking and rising. */
    static final AnimationDefinition IDLE = AnimationDefinition.Builder.withLength(2.5F).looping()
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.posVec(0F, -2F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(10F, -30F, 12F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-17.8512F, -26.3619F, 28.5272F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(10F, -30F, 12F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(10F, 30F, -12F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-17.8512F, 26.3619F, -28.5272F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(10F, 30F, -12F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -10F, 10F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-2.613F, -9.656F, 25.2207F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, -10F, 10F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 10F, -10F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-2.613F, 9.656F, -25.2207F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 10F, -10F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 5F, 10F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(1.2971F, 4.8291F, 25.0547F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 5F, 10F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -5F, -10F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(1.2971F, -4.8291F, -25.0547F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, -5F, -10F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-2.5F, 30F, 10F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(12.1568F, 27.7425F, 29.8427F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-2.5F, 30F, 10F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-2.5F, -30F, -10F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(12.1568F, -27.7425F, -29.8427F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-2.5F, -30F, -10F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg12", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -65F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, -75F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -65F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg22", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 67.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 73.75F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 65F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg32", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -62.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, -75F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -62.5F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg42", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 62.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 75F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 62.5F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg52", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -62.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, -75F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -62.5F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg62", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 62.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 75F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 62.5F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg72", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -62.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, -77.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -62.5F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("leg82", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 62.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 77.5F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 62.5F),
                            AnimationChannel.Interpolations.LINEAR)))
            .build();

    private SpiderQueenAnimations() {
    }
}
