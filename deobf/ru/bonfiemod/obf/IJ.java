package ru.bonfiemod.obf;

public final class IJ {
   public static final double STANCE = 0.7;

   public static double phasePerLimbUnit(boolean crab) {
      return 70.37167544041137 / (8.0 * (crab ? 1.3 : 0.95));
   }

   private IJ() {
   }

   private static double clamp(double value) {
      return Math.max(-1.0, Math.min(1.0, value));
   }

   public static II sample(boolean crab, int side, int index, double radians, float movement) {
      double var6 = Math.max(0.0F, Math.min(1.0F, movement));
      double var8 = radians / (Math.PI * 2) + index % 2 * 0.5 + (side > 0 ? 0.0 : 0.5);
      var8 -= Math.floor(var8);
      boolean var10 = var8 < 0.7;
      double var15 = crab ? 1.3 : 0.95;
      double var11;
      double var13;
      if (var10) {
         var11 = var15 * (2.0 * var8 / 0.7 - 1.0) * var6;
         var13 = 0.0;
      } else {
         double var17 = (var8 - 0.7) / 0.30000000000000004;
         double var19 = var17 * var17 * (3.0 - 2.0 * var17);
         var11 = var15 * (1.0 - 2.0 * var19) * var6;
         var13 = Math.pow(Math.sin(Math.PI * var17), 2.0) * var6 * (crab ? 0.8 : 0.55);
      }

      double var40 = crab ? 6.0 - side * var11 : 3.2;
      double var41 = crab ? (index - 1.5) * 0.24 : var11 + (index - 1) * 0.3;
      double var21 = Math.hypot(var40, var41);
      double var23 = (crab ? 3.2 : 2.2) - var13;
      double var25 = crab ? 3.5 : 2.0;
      double var27 = crab ? 4.5 : 2.4;
      double var29 = Math.max(Math.abs(var25 - var27) + 1.0E-6, Math.min(var25 + var27 - 1.0E-6, Math.hypot(var21, var23)));
      double var31 = Math.atan2(var21, var23);
      double var33 = Math.acos(clamp((var25 * var25 + var29 * var29 - var27 * var27) / (2.0 * var25 * var29)));
      double var35 = Math.PI - Math.acos(clamp((var25 * var25 + var27 * var27 - var29 * var29) / (2.0 * var25 * var27)));
      float var37 = (float)(-side * (var31 + var33));
      float var38 = (float)(side * var35);
      return new II((float)Math.atan2(-side * var41, var40), var37, var38, -var37 - var38, var10);
   }
}
