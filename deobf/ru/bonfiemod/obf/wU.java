package ru.bonfiemod.obf;

import net.minecraft.class_1335;
import net.minecraft.class_3532;

public final class wU extends class_1335 {
   private static final float CAPTURE_MARGIN = 2.0F;
   private static final float COURSE_MAX_STEP = 11.0F;
   private static final float GENTLE_ERROR_DEG = 30.0F;
   private static final float SHARP_ERROR_DEG = 90.0F;
   private final GirlEntity girl;

   private float errorStep(float error) {
      if (error <= 30.0F) {
         return 11.0F;
      } else if (error >= 90.0F) {
         return 90.0F;
      } else {
         float var2 = (error - 30.0F) / 60.0F;
         return 11.0F + var2 * 79.0F;
      }
   }

   private float allowedStep(float from, float to) {
      float var3 = Math.abs(class_3532.method_15393(to - from));
      return Math.max(11.0F, Math.max(this.errorStep(var3), this.captureStep()));
   }

   public wU(GirlEntity girl) {
      super(girlx);
      this.girl = girlx;
   }

   private float captureStep() {
      double var1 = this.girl.method_23317() - this.girl.field_6014;
      double var3 = this.girl.method_23321() - this.girl.field_5969;
      double var5 = Math.sqrt(var1 * var1 + var3 * var3);
      if (var5 < 1.0E-4) {
         return 0.0F;
      } else {
         double var7 = this.field_6370 - this.girl.method_23317();
         double var9 = this.field_6367 - this.girl.method_23321();
         double var11 = Math.sqrt(var7 * var7 + var9 * var9);
         return var11 < 0.001 ? 0.0F : (float)Math.toDegrees(2.0 * var5 / var11);
      }
   }

   protected float method_6238(float from, float to, float max) {
      return this.girl.usesSmoothTurning() && !this.girl.isSmoothTurnLocked()
         ? wV.approachCourse(from, to, Math.min(max, this.allowedStep(from, to)))
         : super.method_6238(from, to, max);
   }
}
