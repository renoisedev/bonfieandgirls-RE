package ru.bonfiemod.obf;

import net.minecraft.class_156;

public final class lk {
   public static final long ENERGY_PHASE = 1170L;

   public static float flicker(long phase) {
      long var2 = time(phase);
      float var4 = 0.6F + 0.25F * (float)Math.sin(var2 / 90.0) + 0.15F * (float)Math.sin(var2 / 37.0);
      if (var2 / 70L % 13L == 0L || jolt(var2)) {
         var4 = 0.12F;
      }

      return Math.max(0.0F, Math.min(1.0F, var4));
   }

   private lk() {
   }

   public static int dy(long phase) {
      long var2 = time(phase);
      boolean var4 = jolt(var2);
      return Math.round((float)Math.cos(var2 * (var4 ? 0.17 : 0.039)) * (var4 ? 2.6F : 0.7F) * 0.6F);
   }

   private static boolean jolt(long t) {
      return t % 2300L < 140L;
   }

   private static long time(long phase) {
      return class_156.method_658() + phase;
   }

   public static int dx(long phase) {
      long var2 = time(phase);
      boolean var4 = jolt(var2);
      return Math.round((float)Math.sin(var2 * (var4 ? 0.21 : 0.047)) * (var4 ? 2.6F : 0.7F));
   }
}
