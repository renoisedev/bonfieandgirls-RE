package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.Arrays;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mO extends na {
   private static final int N = 3;
   private final int[] pipe = new int[9];
   private final boolean[] wet = new boolean[9];
   private int filled;

   private static int sideBetween(int from, int to) {
      int var2 = to % 3 - from % 3;
      int var3 = to / 3 - from / 3;
      if (var2 == 1) {
         return 2;
      } else if (var2 == -1) {
         return 8;
      } else {
         return var3 == 1 ? 4 : 1;
      }
   }

   @Override
   protected void reset() {
      int[] var1 = new int[9];
      if (this.random.nextBoolean()) {
         int var2 = 0;

         for (int var3 = 0; var2 < 3; var2++) {
            for (int var4 = 0; var4 < 3; var4++) {
               int var5 = var2 % 2 == 0 ? var4 : 2 - var4;
               var1[var3++] = var2 * 3 + var5;
            }
         }
      } else {
         int var6 = 0;

         for (int var9 = 0; var6 < 3; var6++) {
            for (int var12 = 0; var12 < 3; var12++) {
               int var15 = var6 % 2 == 0 ? var12 : 2 - var12;
               var1[var9++] = var15 * 3 + var6;
            }
         }
      }

      Arrays.fill(this.pipe, 0);
      this.pipe[var1[0]] = this.pipe[var1[0]] | 8;
      this.pipe[var1[var1.length - 1]] = this.pipe[var1[var1.length - 1]] | 2;

      for (int var7 = 0; var7 + 1 < var1.length; var7++) {
         int var10 = var1[var7];
         int var13 = var1[var7 + 1];
         int var16 = sideBetween(var10, var13);
         this.pipe[var10] = this.pipe[var10] | var16;
         this.pipe[var13] = this.pipe[var13] | opposite(var16);
      }

      for (int var8 = 0; var8 < this.pipe.length; var8++) {
         int var11 = this.random.nextInt(4);

         for (int var14 = 0; var14 < var11; var14++) {
            this.pipe[var8] = rotate(this.pipe[var8]);
         }
      }

      this.trace();
      this.limitTicks = 2400;
   }

   private int cellSize() {
      return Math.min((this.w - 12) / 3, (this.h - 12) / 3);
   }

   @Override
   public boolean solved() {
      return this.trace();
   }

   private int fieldX() {
      return this.x + (this.w - this.cellSize() * 3) / 2;
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.COOLING.hintKey());
   }

   private int fieldY() {
      return this.y + (this.h - this.cellSize() * 3) / 2;
   }

   private static int opposite(int side) {
      return side == 1 ? 4 : (side == 4 ? 1 : (side == 2 ? 8 : 2));
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         int var6 = this.cellSize();

         for (int var7 = 0; var7 < this.pipe.length; var7++) {
            int var8 = this.fieldX() + var7 % 3 * var6;
            int var9 = this.fieldY() + var7 / 3 * var6;
            if (this.inside(mouseX, mouseY, var8, var9, var6 - 2, var6 - 2)) {
               this.pipe[var7] = rotate(this.pipe[var7]);
               this.trace();
               return true;
            }
         }

         return false;
      }
   }

   private boolean trace() {
      Arrays.fill(this.wet, false);
      this.filled = 0;
      if ((this.pipe[0] & 8) == 0) {
         return false;
      } else {
         ArrayDeque var1 = new ArrayDeque();
         var1.add(0);
         this.wet[0] = true;
         this.filled = 1;
         boolean var2 = false;

         while (!var1.isEmpty()) {
            int var3 = (Integer)var1.poll();
            int var4 = var3 % 3;
            int var5 = var3 / 3;
            if (var3 == this.pipe.length - 1 && (this.pipe[var3] & 2) != 0) {
               var2 = true;
            }

            for (int var6 = 0; var6 < 4; var6++) {
               int var7 = 1 << var6;
               if ((this.pipe[var3] & var7) != 0) {
                  int var8 = var4 + (var6 == 1 ? 1 : (var6 == 3 ? -1 : 0));
                  int var9 = var5 + (var6 == 2 ? 1 : (var6 == 0 ? -1 : 0));
                  if (var8 >= 0 && var8 < 3 && var9 >= 0 && var9 < 3) {
                     int var10 = var9 * 3 + var8;
                     int var11 = 1 << (var6 + 2) % 4;
                     if (!this.wet[var10] && (this.pipe[var10] & var11) != 0) {
                        this.wet[var10] = true;
                        this.filled++;
                        var1.add(var10);
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   private static int rotate(int mask) {
      return (mask << 1 | mask >> 3) & 15;
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int var7 = this.cellSize();
      boolean var8 = this.trace();
      int var9 = -9056349;

      for (int var10 = 0; var10 < this.pipe.length; var10++) {
         int var11 = this.fieldX() + var10 % 3 * var7;
         int var12 = this.fieldY() + var10 / 3 * var7;
         boolean var13 = this.inside(mouseX, mouseY, var11, var12, var7 - 2, var7 - 2);
         int var14 = this.wet[var10] ? (var8 ? var9 : kN.mix(p.accent(), var9, 0.55F)) : kN.alpha(p.accent(), 150);
         this.cell(ctx, var11, var12, var7 - 2, var7 - 2, var14, var13, this.wet[var10]);
         int var15 = var11 + (var7 - 2) / 2;
         int var16 = var12 + (var7 - 2) / 2;
         ctx.method_25294(var15 - 2, var16 - 2, var15 + 2, var16 + 2, var14);
         if ((this.pipe[var10] & 1) != 0) {
            ctx.method_25294(var15 - 2, var12 + 2, var15 + 2, var16, var14);
         }

         if ((this.pipe[var10] & 2) != 0) {
            ctx.method_25294(var15, var16 - 2, var11 + var7 - 4, var16 + 2, var14);
         }

         if ((this.pipe[var10] & 4) != 0) {
            ctx.method_25294(var15 - 2, var16, var15 + 2, var12 + var7 - 4, var14);
         }

         if ((this.pipe[var10] & 8) != 0) {
            ctx.method_25294(var11 + 2, var16 - 2, var15, var16 + 2, var14);
         }
      }

      kN.glyph(ctx, kL.NEXT, this.fieldX() - 11, this.fieldY() + var7 / 2 - 4, 9, -6559550);
      kN.glyph(ctx, kL.NEXT, this.fieldX() + var7 * 3 + 2, this.fieldY() + var7 * 2 + var7 / 2 - 4, 9, -6559550);
   }

   @Override
   public float progress() {
      return this.trace() ? 1.0F : this.filled / 9.0F;
   }
}
