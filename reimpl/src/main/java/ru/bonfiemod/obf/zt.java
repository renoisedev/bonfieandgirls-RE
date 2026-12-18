package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class zt {
   static final Map<String, RawAnimation> HOLD_LOOPS = new HashMap<>();
   public static final String OPEN = "open";
   public static final int[] LENGTH_TICKS = new int[]{44, 48, 40, 36, 68, 80};
   public static final String HOLD = "hold";
   public static final int[][] EXTRA_LENGTH_TICKS = new int[][]{{130, 78}};
   public static final String[] EXTRA_GIRLS = new String[]{"ballora"};
   public static final String[] ACTS = new String[]{"peek", "cheeks", "brow", "rattle", "cascade", "full"};
   public static final String[][] EXTRA_ACTS = new String[][]{{"wait", "scary"}};
   public static final String[] PIN_ACTS = new String[]{"peek", "cheeks", "brow", "cascade", "full"};
   public static final String[] COVERS_MOUTH = new String[]{"cheeks", "rattle", "cascade", "full", "wait", "scary", "open", "close"};
   public static final String[] GIRLS = new String[]{"ffoxy", "lolbit", "ballora", "ffreddy", "eliza", "enni"};
   static final Map<String, RawAnimation> PIN_LOOPS = new HashMap<>();
   public static final String CLOSE = "close";

   public static <T extends GeoAnimatable> AnimationController<T> clips(AnimationController<T> animationController) {
        for (String string : GIRLS) {
            for (String string2 : zt.actsOf(string)) {
                animationController.triggerableAnim((String)((Object)(((String)string) + "_" + (string2))), RawAnimation.begin().thenPlay((String)((Object)("animation.sister_face." + ((String)string) + "_" + (string2)))));
            }
            for (String string2 : new String[]{OPEN, CLOSE}) {
                animationController.triggerableAnim((String)((Object)(((String)string) + "_" + (string2))), RawAnimation.begin().thenPlay((String)((Object)("animation.sister_face." + ((String)string) + "_" + (string2)))));
            }
            for (String string2 : PIN_ACTS) {
                for (String string3 : new String[]{"_in", "_out"}) {
                    animationController.triggerableAnim((String)((Object)(((String)string) + "_" + (string2) + (string3))), RawAnimation.begin().thenPlay((String)((Object)("animation.sister_face." + ((String)string) + "_" + (string2) + (string3)))));
                }
            }
        }
        return animationController;
    }

   public static RawAnimation holdLoop(String girl) {
      return HOLD_LOOPS.computeIfAbsent(
         girl,
         g -> RawAnimation.begin()
            .thenLoop("animation.sister_face." + (g) + "_hold")
      );
   }

   zt() {
   }

   public static RawAnimation pinLoop(String string, String string3) {
        return PIN_LOOPS.computeIfAbsent((String)((Object)(((String)string) + "_" + (string3))), string2 -> RawAnimation.begin().thenLoop((String)((Object)("animation.sister_face." + ((String)string2) + (zt.hasPinPeak(string3) ? "_pin" : "")))));
    }

   public static String[] actsOf(String girl) {
      for (int var1 = 0; var1 < EXTRA_GIRLS.length; var1++) {
         if (EXTRA_GIRLS[var1].equals(girl)) {
            String[] var2 = Arrays.copyOf(ACTS, ACTS.length + EXTRA_ACTS[var1].length);
            System.arraycopy(EXTRA_ACTS[var1], 0, var2, ACTS.length, EXTRA_ACTS[var1].length);
            return var2;
         }
      }

      return ACTS;
   }

   public static boolean hasPinPeak(String act) {
      for (String var4 : PIN_ACTS) {
         if (var4.equals(act)) {
            return true;
         }
      }

      return false;
   }

   public static int lengthTicks(String girl, String act) {
      for (int var2 = 0; var2 < ACTS.length; var2++) {
         if (ACTS[var2].equals(act)) {
            return LENGTH_TICKS[var2];
         }
      }

      for (int var4 = 0; var4 < EXTRA_GIRLS.length; var4++) {
         if (EXTRA_GIRLS[var4].equals(girl)) {
            for (int var3 = 0; var3 < EXTRA_ACTS[var4].length; var3++) {
               if (EXTRA_ACTS[var4][var3].equals(act)) {
                  return EXTRA_LENGTH_TICKS[var4][var3];
               }
            }
         }
      }

      return -1;
   }
}
