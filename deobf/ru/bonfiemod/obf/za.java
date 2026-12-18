package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class za {
   private static final double[] BODY_X = new double[]{
      0.0,
      -0.19479,
      -0.66941,
      -1.25926,
      -1.79973,
      -2.1262,
      -1.90008,
      -0.51039,
      1.67117,
      4.17881,
      6.54671,
      8.30904,
      9.0,
      9.0,
      9.0,
      9.0,
      9.0,
      9.0,
      8.95795,
      8.83642,
      8.6423,
      8.38253,
      8.064,
      7.69363,
      7.27834,
      6.82502,
      6.34061,
      5.832,
      5.30611,
      4.76986,
      4.23014,
      3.69389,
      3.168,
      2.65939,
      2.17498,
      1.72166,
      1.30637,
      0.936,
      0.61747,
      0.3577,
      0.16358,
      0.04205,
      0.0
   };
   private static final double SCALE = 0.05578125;
   private static final double BODY_Y = 22.36808290957819;
   private static final double HEAD_Y = 36.0524229095782;
   private static final double HEAD_Z = 2.81749;
   private static final double BODY_Z = 1.7;

   public static double bodyX(double tick) {
      tick = class_3532.method_15350(tick, 0.0, BODY_X.length - 1);
      int var2 = (int)tick;
      int var3 = Math.min(var2 + 1, BODY_X.length - 1);
      return class_3532.method_16436(tick - var2, BODY_X[var2], BODY_X[var3]);
   }

   public static class_243 mouth(class_243 position, float bodyYaw, class_243 aim, double clipTick) {
      if (aim.method_1027() < 0.01) {
         aim = class_243.method_1030(0.0F, bodyYaw);
      }

      aim = aim.method_1029();
      double var5 = Math.toRadians(-(2.5 + bodyX(clipTick)));
      double var7 = 13.684340000000006;
      double var9 = 1.1174899999999999;
      double var11 = 22.36808290957819 + Math.cos(var5) * var7 - Math.sin(var5) * var9;
      double var13 = 1.7 + Math.sin(var5) * var7 + Math.cos(var5) * var9;
      double var15 = Math.toRadians(bodyYaw);
      class_243 var17 = position.method_1031(Math.sin(var15) * var13 * 0.05578125, var11 * 0.05578125, -Math.cos(var15) * var13 * 0.05578125);
      double var18 = Math.atan2(-aim.field_1352, -aim.field_1350);
      double var20 = Math.asin(class_3532.method_15350(aim.field_1351, -1.0, 1.0));
      double var22 = (1.05 * Math.cos(var20) + 4.1 * Math.sin(var20)) * 0.05578125;
      double var24 = (1.05 * Math.sin(var20) - 4.1 * Math.cos(var20)) * 0.05578125;
      return var17.method_1031(Math.sin(var18) * var24, var22, Math.cos(var18) * var24);
   }

   private za() {
   }
}
