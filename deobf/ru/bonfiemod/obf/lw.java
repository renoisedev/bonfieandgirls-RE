package ru.bonfiemod.obf;

import net.minecraft.class_1109;
import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3417;

public final class lw {
   private float severity;
   private boolean burst;
   private long nextCrackle;

   public float offsetX() {
      return this.burst ? (float)Math.sin(class_156.method_658() * 0.13) * (1.0F + this.severity * 2.0F) : 0.0F;
   }

   public void render(class_332 ctx, int x, int y, int w, int h) {
      if (this.severity != 0.0F) {
         long var6 = class_156.method_658();
         float var8 = 0.5F + 0.5F * (float)Math.sin(var6 / 310.0);
         int var9 = kN.alpha(-824189, (int)(65.0F + var8 * 70.0F));
         ctx.method_25294(x + 1, y + 5, x + 2, y + Math.min(28, h - 5), var9);
         ctx.method_25294(x + w - 2, y + h - 28, x + w - 1, y + h - 5, var9);
         ctx.method_25294(x + 6, y + 1, x + 23, y + 2, var9);
         ctx.method_25294(x + w - 24, y + h - 2, x + w - 6, y + h - 1, var9);

         for (int var10 = 0; var10 < 3; var10++) {
            int var11 = y + 8 + var10 * 7;
            ctx.method_25294(x + 3 + var10 * 2, var11, x + 10 + var10 * 2, var11 + 1, 2003843401);
         }

         if (this.burst) {
            for (int var13 = 0; var13 < 3; var13++) {
               int var14 = y + 5 + (int)((var6 / 23L + var13 * 43) % Math.max(1, h - 10));
               int var12 = x + (var13 % 2 == 0 ? 3 : w - 31);
               ctx.method_25294(var12, var14, var12 + 28, var14 + 1, var13 % 2 == 0 ? -2006066484 : -2005122459);
            }
         }
      }
   }

   public void update(int integrity) {
      if (!dl.enabled(dk.UI_DAMAGE)) {
         this.severity = 0.0F;
         this.burst = false;
      } else {
         long var2 = class_156.method_658();
         this.severity = tT.limited(integrity) ? (30 - Math.max(0, integrity)) / 30.0F : 0.0F;
         this.burst = this.severity > 0.0F && (float)(var2 % 3700L) < 80.0F + this.severity * 100.0F;
         if (this.severity == 0.0F) {
            this.nextCrackle = var2 + 1400L;
         } else {
            if (this.nextCrackle == 0L) {
               this.nextCrackle = var2 + 1400L;
            }

            if (var2 >= this.nextCrackle) {
               this.nextCrackle = var2 + 7000L + (int)((1.0F - this.severity) * 4000.0F);
               class_310.method_1551()
                  .method_1483()
                  .method_4873(class_1109.method_4757(class_3417.field_19199, 0.85F + this.severity * 0.2F, 0.07F + this.severity * 0.08F));
            }
         }
      }
   }

   public float offsetY() {
      return this.burst ? (float)Math.cos(class_156.method_658() * 0.11) * this.severity : 0.0F;
   }
}
