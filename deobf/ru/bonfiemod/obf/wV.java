package ru.bonfiemod.obf;

import net.minecraft.class_3532;

public final class wV {
   private static final float MIN_STEP = 1.2F;
   public static final float HEAD_LEAD_DEGREES = 14.0F;
   private static final float EASE_FACTOR = 0.18F;

   public static float approachCourse(float current, float target, float maxStep) {
      float var3 = class_3532.method_15393(target - current);
      float var4 = Math.min(Math.abs(var3), Math.max(0.0F, maxStep));
      return class_3532.method_15393(current + Math.copySign(var4, var3));
   }

   public static boolean isAligned(float current, float target, float tolerance) {
      return Math.abs(class_3532.method_15393(target - current)) <= tolerance;
   }

   private wV() {
   }

   public static float approach(float current, float target, float maxStep) {
      float var3 = class_3532.method_15393(target - current);
      if (Math.abs(var3) <= 0.001F) {
         return class_3532.method_15393(target);
      } else {
         float var4 = Math.min(Math.abs(var3), class_3532.method_15363(Math.abs(var3) * 0.18F, 1.2F, maxStep));
         return class_3532.method_15393(current + Math.copySign(var4, var3));
      }
   }
}
