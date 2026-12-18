/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_3532
 */
package ru.bonfiemod.obf;

import net.minecraft.class_3532;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;

public final class zT {
    public static final float MAX_STRENGTH = 2.0f;
    public static final float BASE_STRENGTH = 0.88f;

    public static float damageMultiplier(float f, int n, float f2) {
        if (f <= 0.0f || n <= 0) {
            return 0.0f;
        }
        float f3 = Math.min(class_3532.method_15363((float)f, (float)0.0f, (float)1.0f), class_3532.method_15363((float)((float)n / 100.0f), (float)0.0f, (float)1.0f));
        return (0.16f + 0.84f * f3) * (1.0f - 0.84f * class_3532.method_15363((float)(f2 / 10.0f), (float)0.0f, (float)1.0f));
    }

    public static float strength(FaceEmotion faceEmotion, int n, int n2, float f, int n3, float f2) {
        if (faceEmotion == FaceEmotion.SLEEP || f <= 0.0f || n3 <= 0) {
            return 0.0f;
        }
        float f3 = switch (faceEmotion) {
            default -> throw new IncompatibleClassChangeError();
            case NEUTRAL -> 0.0f;            case THOUGHTFUL -> 0.2f;            case SAD -> 0.28f;            case WINK, BLUSH -> 0.45f;            case HAPPY, PET -> 0.7f;            case FEAR, SURPRISE -> 0.8f;            case ANGRY, FLIRT, KISS -> 0.9f;            case LAUGH -> 1.05f;            case SLEEP -> 0.0f;            case EYE_ROLL -> 0.3f;            case SQUINT_STRONG -> 0.55f;            case SLY_GAZE -> 0.85f;        };
        float f4 = 0.88f + f3 * class_3532.method_15363((float)((float)n / 100.0f), (float)0.55f, (float)1.0f) + class_3532.method_15363((float)((float)n2 / 100.0f), (float)0.0f, (float)1.0f) * 0.22f;
        return class_3532.method_15363((float)f4, (float)0.0f, (float)2.0f) * zT.damageMultiplier(f, n3, f2);
    }

    public static boolean enabled(GirlEntity girlEntity) {
        return girlEntity.hasGlowingEyes() && girlEntity.method_5805() && !girlEntity.isAwaitingBoot() && !girlEntity.isLyingInBed() && girlEntity.getFaceEmotion() != FaceEmotion.SLEEP;
    }

    zT() {
    }
}
