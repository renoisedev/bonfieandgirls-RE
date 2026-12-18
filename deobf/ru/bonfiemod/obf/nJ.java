package ru.bonfiemod.obf;

public final class nJ {
   private nJ() {
   }

   public static nI at(int width, int height, float maxHealth, float health, float retainedHealth, float absorption) {
      return at(width, height, maxHealth, health, retainedHealth, absorption, false);
   }

   public static nI at(int width, int height, boolean airVisible) {
      return at(width, height, 20.0F, 20.0F, 20.0F, 0.0F, airVisible);
   }

   public static nI at(int width, int height, float maxHealth, float health, float retainedHealth, float absorption, boolean airVisible) {
      short var7 = 182;
      byte var8 = 29;
      byte var9 = 8;
      int var10 = width - var9 - var7;
      int var11 = width / 2;
      int var12 = height - 29;
      if (overlaps(var10, var7, var11 - 91, var11 - 10)) {
         float var13 = Math.max(maxHealth, Math.max(health, retainedHealth));
         int var14 = Math.max(1, (int)Math.ceil((var13 + Math.ceil(Math.max(0.0F, absorption))) / 20.0));
         int var15 = Math.max(12 - var14, 3);
         var12 = Math.min(var12, height - 39 - (var14 - 1) * var15 - 10);
      }

      if (overlaps(var10, var7, var11 + 10, var11 + 91)) {
         var12 = Math.min(var12, height - 39 - (airVisible ? 10 : 0));
      }

      boolean var16 = var10 >= var11 + 120 + var9;
      int var17 = var16 ? height - var9 - var8 : Math.max(var9, var12 - var9 - var8);
      return new nI(var10, var17, var7, var8, var12);
   }

   private static boolean overlaps(int x, int width, int left, int right) {
      return x < right && x + width > left;
   }
}
