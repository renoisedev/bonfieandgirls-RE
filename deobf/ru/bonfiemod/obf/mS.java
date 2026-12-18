package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mS extends na {
   private static final int ROWS = 3;
   private static final int COLS = 4;
   private final boolean[] matched;
   private final int[] symbol = new int[12];
   private int closeAt;
   private int firstOpen;
   private int secondOpen;

   @Override
   public boolean solved() {
      for (boolean var4 : this.matched) {
         if (!var4) {
            return false;
         }
      }

      return true;
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.MEMORY.hintKey());
   }

   private int cellH() {
      return (this.h - 10) / 3;
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      kL[] var7 = new kL[]{kL.HEART, kL.STAR, kL.BOLT, kL.EYE, kL.KEY, kL.DIAMOND};

      for (int var8 = 0; var8 < this.symbol.length; var8++) {
         int var9 = this.cellX(var8);
         int var10 = this.cellY(var8);
         int var11 = this.cellW() - 3;
         int var12 = this.cellH() - 3;
         boolean var13 = this.matched[var8] || var8 == this.firstOpen || var8 == this.secondOpen;
         boolean var14 = this.inside(mouseX, mouseY, var9, var10, var11, var12);
         this.cell(ctx, var9, var10, var11, var12, this.matched[var8] ? -9056349 : p.accent(), var14, var13);
         if (var13) {
            int var15 = Math.min(var11, var12) - 8;
            kN.glyph(ctx, var7[this.symbol[var8]], var9 + (var11 - var15) / 2, var10 + (var12 - var15) / 2, var15, this.matched[var8] ? -15853035 : -15986664);
         }
      }
   }

   @Override
   public float progress() {
      int var1 = 0;

      for (boolean var5 : this.matched) {
         if (var5) {
            var1++;
         }
      }

      return (float)var1 / this.matched.length;
   }

   public mS() {
      this.matched = new boolean[12];
      this.firstOpen = -1;
      this.secondOpen = -1;
   }

   private int cellW() {
      return (this.w - 10) / 4;
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0 && this.closeAt <= 0) {
         for (int var6 = 0; var6 < this.symbol.length; var6++) {
            if (!this.matched[var6]
               && var6 != this.firstOpen
               && this.inside(mouseX, mouseY, this.cellX(var6), this.cellY(var6), this.cellW() - 3, this.cellH() - 3)) {
               if (this.firstOpen < 0) {
                  this.firstOpen = var6;
               } else {
                  this.secondOpen = var6;
                  if (this.symbol[this.firstOpen] == this.symbol[var6]) {
                     this.matched[this.firstOpen] = this.matched[var6] = true;
                     this.firstOpen = this.secondOpen = -1;
                  } else {
                     this.closeAt = this.age + 10;
                  }
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.closeAt > 0 && this.age >= this.closeAt) {
         this.firstOpen = this.secondOpen = -1;
         this.closeAt = 0;
      }
   }

   @Override
   protected void reset() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < 6; var2++) {
         var1.add(var2);
         var1.add(var2);
      }

      Collections.shuffle(var1, this.random);

      for (int var3 = 0; var3 < this.symbol.length; var3++) {
         this.symbol[var3] = (Integer)var1.get(var3);
         this.matched[var3] = false;
      }

      this.firstOpen = this.secondOpen = -1;
      this.closeAt = 0;
      this.limitTicks = 1400;
   }

   private int cellX(int i) {
      return this.x + 5 + i % 4 * this.cellW();
   }

   private int cellY(int i) {
      return this.y + 5 + i / 4 * this.cellH();
   }
}
