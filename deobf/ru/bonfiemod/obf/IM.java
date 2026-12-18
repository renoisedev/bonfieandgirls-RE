package ru.bonfiemod.obf;

public final class IM {
   public static final double LOWER_LENGTH = 4.2;
   public static final double UPPER_LENGTH = 6.1;
   public static final double STANCE = 0.68;
   public static final double STRIDE = 5.0;
   public static final float PHASE_PER_LIMB_UNIT = 1.7090265F;
   private static final double[] OFFSETS = new double[]{0.75, 0.25, 0.5, 0.0};

   public static IL sample(double radians, float movement, float resting) {
      float var4 = Math.max(0.0F, Math.min(1.0F, movement));
      float var5 = Math.max(0.0F, Math.min(1.0F, resting));
      float var6 = -1.5F * var4 * (1.0F - var5) - 4.8F * var5;
      return new IL(
         var6, leg(radians, var4, var6, var5, 0), leg(radians, var4, var6, var5, 1), leg(radians, var4, var6, var5, 2), leg(radians, var4, var6, var5, 3)
      );
   }

   private static float eyelid(double phase) {
      if (phase < 0.0 || phase >= 6.5) {
         return 0.0F;
      } else if (phase < 2.0) {
         return smooth((float)(phase / 2.0));
      } else {
         return phase < 3.0 ? 1.0F : 1.0F - smooth((float)((phase - 3.0) / 3.5));
      }
   }

   private static IK leg(double radians, float weight, float rootY, float rest, int index) {
      double var6 = radians / (Math.PI * 2) + OFFSETS[index];
      var6 -= Math.floor(var6);
      boolean var12 = var6 < 0.68;
      double var8;
      double var10;
      if (var12) {
         var8 = weight * 5.0 * (2.0 * var6 / 0.68 - 1.0);
         var10 = 0.0;
      } else {
         double var13 = (var6 - 0.68) / 0.31999999999999995;
         double var15 = var13 * var13 * (3.0 - 2.0 * var13);
         var8 = weight * 5.0 * (1.0 - 2.0 * var15);
         var10 = weight * 2.4 * Math.pow(Math.sin(Math.PI * var13), 2.0);
      }

      var8 = var8 * (1.0F - rest) + (index < 2 ? -5 : 4) * rest;
      var10 *= 1.0F - rest;
      if (rest >= 0.99999F) {
         var12 = true;
      }

      double var30 = 10.3 + rootY - var10;
      double var31 = Math.max(Math.abs(1.8999999999999995) + 1.0E-6, Math.min(10.299999000000001, Math.hypot(var30, var8)));
      double var17 = Math.atan2(var8, var30);
      double var19 = Math.acos(clamp((37.209999999999994 + var31 * var31 - 17.64) / (12.2 * var31), -1.0, 1.0));
      double var21 = Math.PI - Math.acos(clamp((54.849999999999994 - var31 * var31) / 51.24, -1.0, 1.0));
      double var23 = index < 2 ? -1.0 : 1.0;
      float var25 = (float)(var17 - var23 * var19);
      float var26 = (float)(var23 * var21);
      return new IK(var25, var26, -var25 - var26, var12);
   }

   private static double clamp(double value, double low, double high) {
      return Math.max(low, Math.min(high, value));
   }

   public static IL sample(double radians, float movement) {
      return sample(radians, movement, 0.0F);
   }

   private static float smooth(float t) {
      return t * t * (3.0F - 2.0F * t);
   }

   private IM() {
   }

   public static float blink(double age, int individual) {
      int var3 = individual * 31;
      int var4 = 126 + Math.floorMod(var3, 61);
      double var5 = (age + Math.floorMod(var3 * 17, var4)) % var4;
      float var7 = eyelid(var5);
      return Math.floorMod(var3, 5) == 0 ? Math.max(var7, eyelid(var5 - 10.0)) : var7;
   }
}
