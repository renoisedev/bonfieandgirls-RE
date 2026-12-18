/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package ru.bonfiemod.obf;

import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ei;
import ru.bonfiemod.obf.em;
import ru.bonfiemod.obf.ep;
import ru.bonfiemod.obf.rW;

@Environment(value=EnvType.CLIENT)
public final class eh {
    static final double G_IN = 0.25;
    static final float[][][] SHAPES;
    static final float[][] HORNS;
    static final float[][] POINT;
    static final float NOD = 3.5f;
    static final double PHRASE_EYES = 16.0;
    static final double G_OUT = 0.35;
    static final int G_PEACE = 4;
    static final double G_HOLD = 0.75;
    static final float WRIST_BEAT = 6.0f;
    static final String[] LEFT;
    static final double EYES_TO = 15.25;
    static final double LOOK_PHRASE = 4.0;
    static final float[][] OPEN;
    static final String[] RIGHT;
    static final int G_OPEN = 1;
    static final int G_SOFT = 0;
    static final int G_FIST = 2;
    static final float BEAT_CURL = 7.0f;
    static final float[][] SOFT;
    static final int G_HORNS = 5;
    static final double LOOK_BLEND = 0.9;
    static final double HOLD_EYES = 1.5;
    static final float[][] FIST;
    static final int G_POINT = 3;
    static final float[][] PEACE;
    static final float[][] LOOKS;
    static final int GESTURE_ONE_IN = 3;
    static final double EYES_FROM = 13.5;

    static FaceEmotion[] moods(rW rW2) {
        FaceEmotion[] faceEmotionArray;
        switch (rW2) {
            case BLUE: 
            case ON_THE_FLOOR: 
            case ROCK_MY_BODY: {
                FaceEmotion[] faceEmotionArray2 = new FaceEmotion[3];
                faceEmotionArray2[0] = FaceEmotion.HAPPY;
                faceEmotionArray2[1] = FaceEmotion.LAUGH;
                faceEmotionArray = faceEmotionArray2;
                faceEmotionArray2[2] = FaceEmotion.HAPPY;
                break;
            }
            case ANGEL_OF_DARKNESS: {
                FaceEmotion[] faceEmotionArray3 = new FaceEmotion[3];
                faceEmotionArray3[0] = FaceEmotion.FLIRT;
                faceEmotionArray3[1] = FaceEmotion.THOUGHTFUL;
                faceEmotionArray = faceEmotionArray3;
                faceEmotionArray3[2] = FaceEmotion.FLIRT;
                break;
            }
            case TAKE_IT_OFF: {
                FaceEmotion[] faceEmotionArray4 = new FaceEmotion[3];
                faceEmotionArray4[0] = FaceEmotion.FLIRT;
                faceEmotionArray4[1] = FaceEmotion.HAPPY;
                faceEmotionArray = faceEmotionArray4;
                faceEmotionArray4[2] = FaceEmotion.FLIRT;
                break;
            }
            case WITHOUT_STOPPING: 
            case QUEEN_OF_THE_DANCE_FLOOR: 
            case DRUNK_BAR: {
                FaceEmotion[] faceEmotionArray5 = new FaceEmotion[3];
                faceEmotionArray5[0] = FaceEmotion.HAPPY;
                faceEmotionArray5[1] = FaceEmotion.LAUGH;
                faceEmotionArray = faceEmotionArray5;
                faceEmotionArray5[2] = FaceEmotion.HAPPY;
                break;
            }
            case TANGO: 
            case SCARLET_LOVE: 
            case QUEEN_OF_THE_NIGHT: {
                FaceEmotion[] faceEmotionArray6 = new FaceEmotion[3];
                faceEmotionArray6[0] = FaceEmotion.HAPPY;
                faceEmotionArray6[1] = FaceEmotion.THOUGHTFUL;
                faceEmotionArray = faceEmotionArray6;
                faceEmotionArray6[2] = FaceEmotion.HAPPY;
                break;
            }
            default: {
                FaceEmotion[] faceEmotionArray7 = new FaceEmotion[3];
                faceEmotionArray7[0] = FaceEmotion.HAPPY;
                faceEmotionArray7[1] = FaceEmotion.FLIRT;
                faceEmotionArray = faceEmotionArray7;
                faceEmotionArray7[2] = FaceEmotion.LAUGH;
            }
        }
        return faceEmotionArray;
    }

    eh() {
    }

    public static FaceEmotion emotion(GirlEntity girlEntity) {
        if (!ei.isActive() || !ep.active(girlEntity)) {
            return null;
        }
        em em2 = ep.currentPlan();
        rW rW2 = ei.song();
        if (em2 == null || em2.song != rW2) {
            return null;
        }
        double d = rW2.beatAt(ei.songMsPrecise());
        if (d < em2.first - 1.0) {
            return FaceEmotion.HAPPY;
        }
        if (d > em2.end) {
            return d < em2.end + 2.0 ? FaceEmotion.PET : eh.finaleEmotion(rW2);
        }
        if (eh.isClosingEyes(em2, d)) {
            return FaceEmotion.PET;
        }
        double d2 = eh.comboWeight(rW2, d);
        if (d2 > 0.5) {
            return eh.comboEmotion(rW2, eh.comboKindAt(rW2, d));
        }
        int n = eh.hash((long)Math.floor(d / 8.0), rW2.ordinal() * 17 + 1);
        FaceEmotion[] faceEmotionArray = eh.moods(rW2);
        return faceEmotionArray[Math.floorMod(n, faceEmotionArray.length)];
    }

    static float[] look(rW rW2, long l) {
        if (l < 0L) {
            return LOOKS[0];
        }
        int n = eh.hash(l, rW2.ordinal() * 31 + 7);
        if ((l & 1L) == 0L && (n & 3) != 0) {
            return LOOKS[0];
        }
        return LOOKS[1 + Math.floorMod(n >> 2, LOOKS.length - 1)];
    }

    static float[][] mix(float[][] fArray, float[][] fArray2, double d) {
        float[][] fArray3 = new float[fArray.length][3];
        for (int i = 0; i < fArray.length; ++i) {
            for (int j = 0; j < 3; ++j) {
                fArray3[i][j] = (float)((double)fArray[i][j] + (double)(fArray2[i][j] - fArray[i][j]) * d);
            }
        }
        return fArray3;
    }

    static FaceEmotion comboEmotion(rW rW2, int n) {
        if (rW2.isCelestiaExclusive()) {
            return n == 1 ? FaceEmotion.HAPPY : FaceEmotion.LAUGH;
        }
        if (rW2 == rW.ANGEL_OF_DARKNESS || rW2 == rW.TAKE_IT_OFF) {
            return FaceEmotion.FLIRT;
        }
        return n == 1 ? FaceEmotion.FLIRT : FaceEmotion.LAUGH;
    }

    static boolean isClosingEyes(em em2, double d) {
        int n = eh.upper(em2.beat, d) - 1;
        if (n >= 0 && em2.hold[n] >= 1.5 && d > em2.beat[n] + 0.3 && d < em2.beat[n] + em2.hold[n]) {
            return true;
        }
        double d2 = d - Math.floor(d / 16.0) * 16.0;
        long l = (long)Math.floor(d / 16.0);
        return d2 >= 13.5 && d2 < 15.25 && (eh.hash(l, em2.song.ordinal() + 91) & 1) == 0;
    }

    static int hash(long l, int n) {
        long l2 = l * -7046029254386353131L + (long)n * -4417276706812531889L;
        l2 ^= l2 >>> 31;
        l2 *= -4658895280553007687L;
        l2 ^= l2 >>> 29;
        return (int)(l2 & Integer.MAX_VALUE);
    }

    static boolean rocky(rW rW2) {
        return rW2 == rW.BAD_BOY || rW2 == rW.ROCK_MY_BODY || rW2 == rW.MONEY_ON_THE_DASH;
    }

    static double comboWeight(rW rW2, double d) {
        for (int i = 0; i < rW2.comboCount(); ++i) {
            double d2 = d - rW2.beatAt(rW2.comboStartMs(i));
            if (!(d2 >= 0.0) || !(d2 < 8.0)) continue;
            return eh.smooth(Math.min(d2, 8.0 - d2) / 0.75);
        }
        return 0.0;
    }

    static {
        RIGHT = new String[]{"bone6", "bone7", "bone8", "bone9", "bone10", "bone11", "bone12", "bone13"};
        LEFT = new String[]{"bone20", "bone21", "bone26", "bone27", "bone24", "bone25", "bone22", "bone23"};
        SOFT = eh.shape(new float[][]{{0.0f, 0.0f, 24.0f}, {0.0f, 0.0f, 38.0f}, {0.0f, 4.0f, 22.0f}, {0.0f, 0.0f, 36.0f}, {0.0f, -4.0f, 26.0f}, {0.0f, 0.0f, 40.0f}, {0.0f, -8.0f, 16.0f}, {0.0f, -12.0f, 0.0f}});
        OPEN = eh.shape(new float[][]{{0.0f, 0.0f, 42.0f}, {0.0f, 0.0f, 64.0f}, {0.0f, 9.0f, 42.0f}, {0.0f, 0.0f, 64.0f}, {0.0f, -9.0f, 42.0f}, {0.0f, 0.0f, 64.0f}, {0.0f, -14.0f, 34.0f}, {0.0f, -24.0f, 0.0f}});
        FIST = eh.shape(new float[][]{{0.0f, 0.0f, -42.0f}, {0.0f, 0.0f, -20.0f}, {0.0f, 0.0f, -42.0f}, {0.0f, 0.0f, -20.0f}, {0.0f, 0.0f, -42.0f}, {0.0f, 0.0f, -20.0f}, {0.0f, 10.0f, -22.0f}, {0.0f, -22.0f, 0.0f}});
        POINT = eh.with(FIST, 4, new float[]{0.0f, 0.0f, 42.0f}, new float[]{0.0f, 0.0f, 64.0f});
        PEACE = eh.with(eh.with(FIST, 4, new float[]{0.0f, -13.0f, 44.0f}, new float[]{0.0f, 0.0f, 64.0f}), 0, new float[]{0.0f, 13.0f, 44.0f}, new float[]{0.0f, 0.0f, 64.0f});
        HORNS = eh.with(eh.with(FIST, 4, new float[]{0.0f, -9.0f, 42.0f}, new float[]{0.0f, 0.0f, 64.0f}), 2, new float[]{0.0f, 9.0f, 42.0f}, new float[]{0.0f, 0.0f, 64.0f});
        SHAPES = new float[][][]{SOFT, OPEN, FIST, POINT, PEACE, HORNS};
        LOOKS = new float[][]{{0.0f, 0.0f, 0.0f}, {-4.0f, 16.0f, 6.0f}, {-4.0f, -16.0f, -6.0f}, {-9.0f, 0.0f, 0.0f}, {3.0f, 10.0f, -9.0f}, {3.0f, -10.0f, 9.0f}, {-6.0f, 20.0f, 0.0f}, {-6.0f, -20.0f, 0.0f}};
    }

    static float[][] with(float[][] fArray, int n, float[] fArray2, float[] fArray3) {
        float[][] fArrayArray = new float[fArray.length][];
        for (int i = 0; i < fArray.length; ++i) {
            fArrayArray[i] = (float[])fArray[i].clone();
        }
        fArrayArray[n] = (float[])fArray2.clone();
        fArrayArray[n + 1] = (float[])fArray3.clone();
        return fArrayArray;
    }

    static int comboKindAt(rW rW2, double d) {
        for (int i = 0; i < rW2.comboCount(); ++i) {
            double d2 = d - rW2.beatAt(rW2.comboStartMs(i));
            if (!(d2 >= 0.0) || !(d2 < 8.0)) continue;
            return rW2.comboKind(i);
        }
        return 0;
    }

    static int[] finaleGestures(rW rW2) {
        int[] nArray;
        switch (rW2) {
            case BLUE: 
            case ON_THE_FLOOR: {
                int[] nArray2 = new int[2];
                nArray2[0] = 4;
                nArray = nArray2;
                nArray2[1] = 1;
                break;
            }
            case BAD_BOY: 
            case ROCK_MY_BODY: {
                int[] nArray3 = new int[2];
                nArray3[0] = 5;
                nArray = nArray3;
                nArray3[1] = 2;
                break;
            }
            case MONEY_ON_THE_DASH: {
                int[] nArray4 = new int[2];
                nArray4[0] = 3;
                nArray = nArray4;
                nArray4[1] = 0;
                break;
            }
            case WITHOUT_STOPPING: {
                int[] nArray5 = new int[2];
                nArray5[0] = 2;
                nArray = nArray5;
                nArray5[1] = 1;
                break;
            }
            case QUEEN_OF_THE_DANCE_FLOOR: {
                int[] nArray6 = new int[2];
                nArray6[0] = 1;
                nArray = nArray6;
                nArray6[1] = 3;
                break;
            }
            case TANGO: 
            case SCARLET_LOVE: 
            case QUEEN_OF_THE_NIGHT: {
                int[] nArray7 = new int[2];
                nArray7[0] = 0;
                nArray = nArray7;
                nArray7[1] = 1;
                break;
            }
            case DRUNK_BAR: {
                int[] nArray8 = new int[2];
                nArray8[0] = 1;
                nArray = nArray8;
                nArray8[1] = 4;
                break;
            }
            default: {
                int[] nArray9 = new int[2];
                nArray9[0] = 0;
                nArray = nArray9;
                nArray9[1] = 1;
            }
        }
        return nArray;
    }

    static float[] finaleLook(rW rW2) {
        float[] fArray;
        switch (rW2) {
            case BLUE: 
            case ON_THE_FLOOR: {
                float[] fArray2 = new float[3];
                fArray2[0] = -6.0f;
                fArray2[1] = 0.0f;
                fArray = fArray2;
                fArray2[2] = 8.0f;
                break;
            }
            case BAD_BOY: 
            case ROCK_MY_BODY: {
                float[] fArray3 = new float[3];
                fArray3[0] = -8.0f;
                fArray3[1] = -10.0f;
                fArray = fArray3;
                fArray3[2] = 0.0f;
                break;
            }
            case ANGEL_OF_DARKNESS: {
                float[] fArray4 = new float[3];
                fArray4[0] = 5.0f;
                fArray4[1] = 12.0f;
                fArray = fArray4;
                fArray4[2] = -8.0f;
                break;
            }
            case TAKE_IT_OFF: {
                float[] fArray5 = new float[3];
                fArray5[0] = 2.0f;
                fArray5[1] = 14.0f;
                fArray = fArray5;
                fArray5[2] = 10.0f;
                break;
            }
            case WITHOUT_STOPPING: {
                float[] fArray6 = new float[3];
                fArray6[0] = -5.0f;
                fArray6[1] = 4.0f;
                fArray = fArray6;
                fArray6[2] = 0.0f;
                break;
            }
            case QUEEN_OF_THE_DANCE_FLOOR: {
                float[] fArray7 = new float[3];
                fArray7[0] = -5.0f;
                fArray7[1] = -5.0f;
                fArray = fArray7;
                fArray7[2] = 0.0f;
                break;
            }
            case TANGO: {
                float[] fArray8 = new float[3];
                fArray8[0] = -2.0f;
                fArray8[1] = -10.0f;
                fArray = fArray8;
                fArray8[2] = 0.0f;
                break;
            }
            case SCARLET_LOVE: {
                float[] fArray9 = new float[3];
                fArray9[0] = -3.0f;
                fArray9[1] = 6.0f;
                fArray = fArray9;
                fArray9[2] = -2.0f;
                break;
            }
            case QUEEN_OF_THE_NIGHT: {
                float[] fArray10 = new float[3];
                fArray10[0] = -4.0f;
                fArray10[1] = -8.0f;
                fArray = fArray10;
                fArray10[2] = 0.0f;
                break;
            }
            case DRUNK_BAR: {
                float[] fArray11 = new float[3];
                fArray11[0] = -4.0f;
                fArray11[1] = 7.0f;
                fArray = fArray11;
                fArray11[2] = 2.0f;
                break;
            }
            default: {
                float[] fArray12 = new float[3];
                fArray12[0] = -4.0f;
                fArray12[1] = 8.0f;
                fArray = fArray12;
                fArray12[2] = 4.0f;
            }
        }
        return fArray;
    }

    static double frac(double d) {
        return d - Math.floor(d);
    }

    static double finale(em em2, double d) {
        return eh.smooth((d - em2.end) / 1.5);
    }

    static int comboGesture(rW rW2, int n) {
        if (rW2.isCelestiaExclusive()) {
            return switch (rW2) {
                case WITHOUT_STOPPING -> {                    if (n == 0) {
                        yield 2;
                    }
                    yield 1;
                }
                case QUEEN_OF_THE_DANCE_FLOOR -> {                    if (n == 1) {
                        yield 3;
                    }
                    yield 1;
                }
                case TANGO, SCARLET_LOVE -> 0;                case QUEEN_OF_THE_NIGHT -> {                    if (n == 1) {
                        yield 1;
                    }
                    yield 0;
                }
                default -> n == 1 ? 4 : 1;
            };
        }
        if (n == 0) {
            return 1;
        }
        if (n == 1) {
            return eh.rocky(rW2) ? 5 : 4;
        }
        return 3;
    }

    static void headAndWrists(rW rW2, em em2, double d, float[] fArray) {
        double d2 = 1.0 - eh.finale(em2, d);
        double d3 = eh.comboWeight(rW2, d);
        double d4 = Math.floor(d / 4.0);
        float[] fArray2 = eh.look(rW2, (long)d4 - 1L);
        float[] fArray3 = eh.look(rW2, (long)d4);
        double d5 = eh.smooth((d - d4 * 4.0) / 0.9);
        float[] fArray4 = eh.finaleLook(rW2);
        double d6 = eh.finale(em2, d);
        double d7 = 3.5 * (1.0 + d3) * (0.5 + 0.5 * Math.cos(Math.PI * 2 * eh.frac(d))) * d2;
        for (int i = 0; i < 3; ++i) {
            double d8 = (double)fArray2[i] + (double)(fArray3[i] - fArray2[i]) * d5;
            d8 = d8 * d2 + (double)fArray4[i] * d6;
            int n = 8 + i;
            fArray[n] = fArray[n] + (float)d8;
        }
        fArray[8] = fArray[8] + (float)d7;
        double d9 = Math.floor(d) % 2.0 == 0.0 ? 1.0 : 0.6;
        double d10 = 6.0 * d9 * (0.5 + 0.5 * Math.cos(Math.PI * 2 * eh.frac(d))) * d2;
        fArray[19] = fArray[19] - (float)d10;
        fArray[28] = fArray[28] + (float)d10;
    }

    static void fingers(rW rW2, em em2, double d, Map<String, float[][]> map) {
        float[][] fArray = (float[][])SOFT.clone();
        float[][] fArray2 = (float[][])SOFT.clone();
        int n = eh.upper(em2.beat, d + 0.25) - 1;
        for (int i = Math.max(0, n - 3); i <= n; ++i) {
            boolean bl;
            int n2 = eh.stepGesture(rW2, em2, i);
            if (n2 == 0) continue;
            double d2 = em2.beat[i] + 0.75 + Math.max(0.0, em2.hold[i]);
            double d3 = eh.smooth((d - (em2.beat[i] - 0.25)) / 0.25) * (1.0 - eh.smooth((d - d2) / 0.35));
            if (d3 <= 0.0) continue;
            boolean bl2 = em2.kind[i] == 3;
            boolean bl3 = bl2 || em2.mirror[i];
            boolean bl4 = bl = bl2 || !em2.mirror[i];
            if (bl3) {
                fArray = eh.mix(fArray, SHAPES[n2], d3);
            }
            if (!bl) continue;
            fArray2 = eh.mix(fArray2, SHAPES[n2], d3);
        }
        double d4 = eh.comboWeight(rW2, d);
        if (d4 > 0.0) {
            float[][] fArray3 = SHAPES[eh.comboGesture(rW2, eh.comboKindAt(rW2, d))];
            fArray = eh.mix(fArray, fArray3, d4);
            fArray2 = eh.mix(fArray2, fArray3, d4);
        }
        double d5 = 1.0 - eh.finale(em2, d);
        float f = (float)(7.0 * (0.5 + 0.5 * Math.cos(Math.PI * 2 * eh.frac(d))) * d5);
        double d6 = eh.finale(em2, d);
        if (d6 > 0.0) {
            int[] nArray = eh.finaleGestures(rW2);
            fArray = eh.mix(fArray, SHAPES[nArray[0]], d6);
            fArray2 = eh.mix(fArray2, SHAPES[nArray[1]], d6);
        }
        for (int i = 0; i < RIGHT.length; ++i) {
            float f2 = i % 2 == 1 && i < 6 ? -f : 0.0f;
            map.put(RIGHT[i], new float[][]{{fArray[i][0], fArray[i][1], fArray[i][2] + f2}, null, null});
            map.put(LEFT[i], new float[][]{{fArray2[i][0], -fArray2[i][1], -(fArray2[i][2] + f2)}, null, null});
        }
    }

    static double smooth(double d) {
        d = Math.max(0.0, Math.min(1.0, d));
        return d * d * (3.0 - 2.0 * d);
    }

    static int stepGesture(rW rW2, em em2, int n) {
        int n2 = eh.hash(n, rW2.ordinal() * 131 + 3);
        if (Math.floorMod(n2, 3) != 0) {
            return 0;
        }
        int n3 = n2 >>> 8 & 1;
        return switch (em2.kind[n]) {
            case 2 -> {
                if (n3 == 0) {
                    yield 3;
                }
                yield 1;
            }
            case 3 -> 2;
            case 1 -> {
                if (n3 == 0) {
                    yield 2;
                }
                yield 0;
            }
            default -> n3 == 0 ? 1 : (eh.rocky(rW2) ? 5 : 4);
        };
    }

    static int upper(double[] dArray, double d) {
        int n = 0;
        int n2 = dArray.length;
        while (n < n2) {
            int n3 = n + n2 >>> 1;
            if (dArray[n3] <= d) {
                n = n3 + 1;
                continue;
            }
            n2 = n3;
        }
        return n;
    }

    static float[][] shape(float[][] fArray) {
        return fArray;
    }

    static FaceEmotion finaleEmotion(rW rW2) {
        return switch (rW2) {
            case BLUE, ON_THE_FLOOR, ROCK_MY_BODY -> FaceEmotion.LAUGH;            case WITHOUT_STOPPING, QUEEN_OF_THE_DANCE_FLOOR, DRUNK_BAR -> FaceEmotion.LAUGH;            case TANGO, SCARLET_LOVE, QUEEN_OF_THE_NIGHT -> FaceEmotion.HAPPY;            default -> FaceEmotion.FLIRT;
        };
    }
}
