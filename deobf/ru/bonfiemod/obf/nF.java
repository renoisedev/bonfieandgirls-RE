package ru.bonfiemod.obf;

import net.minecraft.class_156;
import net.minecraft.class_332;

public final class nF {
   public static final int RED = -4189154;
   public static final int DARK = -10876144;
   public static final int HOT = -46518;

   private nF() {
   }

   public static int shake(int tier, int salt) {
      if (tier < 2) {
         return 0;
      } else {
         long var2 = class_156.method_658();
         double var4 = tier >= 3 ? 1.4 : 0.6;
         return (int)Math.round(Math.sin(var2 / (tier >= 3 ? 23.0 : 61.0) + salt * 1.7) * var4 * (0.5 + 0.5 * Math.sin(var2 / 310.0 + salt)));
      }
   }

   public static int pulseColor(int tier, float fraction) {
      long var2 = class_156.method_658();
      double var4 = tier >= 3 ? 140.0 : (tier == 2 ? 260.0 : 520.0);
      float var6 = (float)(0.5 + 0.5 * Math.sin(var2 / var4));
      int var7 = kN.mix(-10876144, -4189154, Math.min(1.0F, fraction * 1.4F));
      return kN.mix(var7, -46518, var6 * (0.15F + 0.45F * fraction));
   }

   public static void draw(class_332 ctx, int x, int y, int w, int h, float fraction, int tier) {
      fraction = Math.max(0.0F, Math.min(1.0F, fraction));
      int var7 = shake(tier, 0);
      int var8 = shake(tier, 3) / 2;
      x += var7;
      y += var8;
      long var9 = class_156.method_658();
      int var11 = pulseColor(tier, fraction);
      if (fraction >= 0.9F) {
         float var12 = (float)Math.max(0.0, Math.sin(var9 / 95.0));
         kN.outline(ctx, x - 1, y - 1, w + 2, h + 2, kN.alpha(-46518, (int)(40.0F + var12 * 150.0F)));
      }

      ctx.method_25294(x, y, x + w, y + h, -14808563);
      int var20 = Math.round(w * fraction);
      if (var20 > 0) {
         ctx.method_25294(x, y, x + var20, y + h, kN.mix(var11, -16121082, 0.3F));
         ctx.method_25294(x, y, x + var20, y + 1, var11);
         int var13 = Math.max(3, w / 6);
         int var14 = (int)(var9 / (tier >= 3 ? 4L : 9L) % (var20 + var13)) - var13;
         int var15 = Math.max(0, var14);
         int var16 = Math.min(var20, var14 + var13);
         if (var16 > var15) {
            ctx.method_25294(x + var15, y, x + var16, y + h, kN.alpha(-20304, 70));
         }

         ctx.method_25294(x + var20 - 1, y, x + var20, y + h, kN.mix(var11, -1, 0.35F));
      }

      for (int var24 : new int[]{35, 70}) {
         ctx.method_25294(x + w * var24 / 100, y, x + w * var24 / 100 + 1, y + h, -1727200506);
      }
   }
}
