package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mU extends na {
   private int rows;
   private int wrongFlash;
   private int cols;
   private static final int ROUNDS = 4;
   private int round;
   private int odd;

   @Override
   public void tick() {
      super.tick();
      if (this.wrongFlash > 0) {
         this.wrongFlash--;
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         for (int var6 = 0; var6 < this.cols * this.rows; var6++) {
            if (this.inside(mouseX, mouseY, this.cellX(var6), this.cellY(var6), this.cellW() - 2, this.cellH() - 2)) {
               if (var6 == this.odd) {
                  this.round++;
                  if (this.round < 4) {
                     this.newRound();
                  }
               } else {
                  this.wrongFlash = 8;
               }

               return true;
            }
         }

         return false;
      }
   }

   private int cellW() {
      return (this.w - 10) / this.cols;
   }

   @Override
   public boolean solved() {
      return this.round >= 4;
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.VISION.hintKey());
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      if (!this.solved()) {
         int var7 = p.accent();
         float var8 = 0.45F - this.round * 0.09F;
         int var9 = kN.mix(var7, -1, var8);

         for (int var10 = 0; var10 < this.cols * this.rows; var10++) {
            int var11 = this.cellX(var10);
            int var12 = this.cellY(var10);
            int var13 = this.cellW() - 2;
            int var14 = this.cellH() - 2;
            int var15 = Math.max(5, Math.min(var13, var14) - 6);
            int var16 = var10 == this.odd ? var9 : var7;
            if (this.wrongFlash > 0 && var10 != this.odd) {
               var16 = kN.mix(var16, -886653, 0.35F);
            }

            kN.glyph(ctx, kL.GRID, var11 + (var13 - var15) / 2, var12 + (var14 - var15) / 2, var15, var16);
         }
      }
   }

   @Override
   public float progress() {
      return this.round / 4.0F;
   }

   private int cellX(int i) {
      return this.x + 5 + i % this.cols * this.cellW();
   }

   private int cellY(int i) {
      return this.y + 5 + i / this.cols * this.cellH();
   }

   private void newRound() {
      this.cols = 4 + this.round;
      this.rows = 3 + this.round / 2;
      this.odd = this.random.nextInt(this.cols * this.rows);
   }

   private int cellH() {
      return (this.h - 10) / this.rows;
   }

   @Override
   protected void reset() {
      this.round = 0;
      this.limitTicks = 1600;
      this.newRound();
   }
}
