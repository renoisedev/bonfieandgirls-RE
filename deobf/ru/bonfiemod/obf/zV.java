package ru.bonfiemod.obf;

import java.util.Locale;
import net.minecraft.class_243;

public final class zV {
   public static final int KISS = 96;
   public static final int FLIRT = 74;
   private static final float MAX_VISUAL_SCALE = 1.3F;
   public static final int DARK = 92;
   public static final int SUN = 10;
   public static final int FRAME_COUNT = 8;
   private static final int CONSTRICT_PER_TICK = 2;
   private static final int STARTLE_OPEN_PER_TICK = 5;
   public static final int GIFT = 88;
   public static final int LINE_SCARY = 92;
   private static final int RECOVER_PER_TICK = 1;
   public static final int LINE_FUNNY = 78;
   private static final float MIN_VISUAL_SCALE = 0.4F;
   public static final float BASE_VISUAL_SCALE = 1.0F;
   public static final int DEFAULT = 56;
   private static final double SUN_ZENITH_SIN = 0.82;
   public static final int MAX = 100;
   public static final int DANGER = 100;
   public static final int THOUGHT = 44;
   private static final double SUN_VIEW_COS = 0.72;
   public static final int SURPRISE = 94;
   public static final int ANGER = 26;
   public static final int LINE_LOVING = 90;
   public static final int LINE_SAD = 34;
   private static final double SUN_HORIZON_SIN = 0.03;
   public static final int CONTACT = 82;
   public static final int MIN = 0;

   public static int ambientTarget(int light) {
      return 56 + 36 * (15 - clampLight(light)) / 15;
   }

   public static int frame(int dilation) {
      return Math.round(clamp(dilation) * 7 / 100.0F);
   }

   public static class_243 sunDirection(float skyAngleRadians) {
      double var1 = Math.cos(skyAngleRadians);
      return !(var1 <= 0.03) && !(var1 >= 0.82) ? new class_243(-Math.sin(skyAngleRadians), var1, 0.0) : null;
   }

   public static int step(int current, int target) {
      current = clamp(current);
      target = clamp(target);
      if (target < current) {
         return Math.max(target, current - 2);
      } else {
         int var2 = target >= 94 ? 5 : 2;
         return Math.min(target, current + var2);
      }
   }

   public static boolean sunInView(float skyAngleRadians, class_243 look) {
      class_243 var2 = sunDirection(skyAngleRadians);
      if (var2 != null && look != null) {
         double var3 = look.method_1033();
         return var3 < 1.0E-4 ? false : look.method_1021(1.0 / var3).method_1026(var2) > 0.72;
      } else {
         return false;
      }
   }

   public static int forMoodDelta(float moodDelta) {
      if (moodDelta >= 4.0F) {
         return 90;
      } else if (moodDelta >= 2.0F) {
         return 78;
      } else {
         return moodDelta <= -3.0F ? 34 : 0;
      }
   }

   public static float visualScale(int dilation, float minimumScale) {
      int var2 = clamp(dilation);
      if (var2 <= 56) {
         float var5 = var2 / 56.0F;
         float var4 = Math.max(0.1F, Math.min(1.0F, minimumScale));
         return var4 + (1.0F - var4) * var5;
      } else {
         float var3 = (var2 - 56) / 44.0F;
         return 1.0F + 0.29999995F * var3;
      }
   }

   public static float visualScale(int dilation) {
      return visualScale(dilation, 0.4F);
   }

   private static int clampLight(int light) {
      return Math.max(0, Math.min(15, light));
   }

   public static int target(int ambientLight, int focusedLight, boolean looksAtSun, boolean startled, boolean danger, int feeling) {
      if (danger) {
         return 100;
      } else if (startled) {
         return 94;
      } else if (feeling > 0) {
         return clamp(feeling);
      } else if (looksAtSun) {
         return 10;
      } else {
         int var6 = ambientTarget(ambientLight);
         int var7 = clampLight(focusedLight);
         if (var7 >= 10) {
            var6 = Math.min(var6, Math.max(10, 46 - var7 * 2));
         }

         return clamp(var6);
      }
   }

   public static int clamp(int value) {
      return Math.max(0, Math.min(100, value));
   }

   public static int forDialogueCategory(String category) {
      if (category == null) {
         return 0;
      } else {
         String var1 = category.toLowerCase(Locale.ROOT);
         if (var1.endsWith("flirt") || var1.endsWith("closeness") || var1.endsWith("compliments") || var1.endsWith("promises")) {
            return 90;
         } else if (var1.endsWith("jokes") || var1.endsWith("teasing") || var1.endsWith("mischief") || var1.endsWith("fails")) {
            return 78;
         } else if (var1.endsWith("hunt") || var1.endsWith("trail")) {
            return 92;
         } else {
            return !var1.endsWith("secrets") && !var1.endsWith("night") ? 0 : 78;
         }
      }
   }

   private zV() {
   }
}
