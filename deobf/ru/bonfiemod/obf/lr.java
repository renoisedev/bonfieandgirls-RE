package ru.bonfiemod.obf;

import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_5250;

public final class lr {
   public static final int GOLD = -10390;

   public static void crown(class_332 context, int x, int y, int size) {
      int var4 = Math.max(1, size / 9);
      String[] var5 = new String[]{"#...#...#", "##.###.##", ".#######.", ".#######.", ".#######.", "..#####.."};

      for (int var6 = 0; var6 < var5.length; var6++) {
         for (int var7 = 0; var7 < 9; var7++) {
            if (var5[var6].charAt(var7) == '#') {
               context.method_25294(x + var7 * var4, y + var6 * var4, x + (var7 + 1) * var4, y + (var6 + 1) * var4, var6 < 2 ? -4181 : -10390);
            }
         }
      }
   }

   private lr() {
   }

   public static class_2561 name(GirlEntity girl, class_2561 original) {
      return !girl.isLegendary() ? original : shimmer(original);
   }

   public static class_2561 shimmer(class_2561 original) {
      class_5250 var1 = class_2561.method_43473();
      int[] var2 = original.getString().codePoints().toArray();
      double var3 = dl.enabled(dk.UI_ANIMATIONS) ? class_156.method_658() / 650.0 : 0.0;

      for (int var5 = 0; var5 < var2.length; var5++) {
         float var6 = (float)(0.5 + 0.5 * Math.sin(var3 - var5 * 0.35));
         int var7 = kN.mix(-2714329, -3395, var6) & 16777215;
         var1.method_10852(class_2561.method_43470(new String(Character.toChars(var2[var5]))).method_27694(s -> s.method_36139(var7)));
      }

      return var1;
   }
}
