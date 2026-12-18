package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mM extends na {
   private double dragY;
   private double dragX;
   private int dragFrom;
   private final int[] rightColor = new int[4];
   private static final int WIRES = 4;
   private final boolean[] linked = new boolean[4];

   @Override
   public boolean solved() {
      for (boolean var4 : this.linked) {
         if (!var4) {
            return false;
         }
      }

      return true;
   }

   @Override
   protected void reset() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < 4; var2++) {
         var1.add(var2);
      }

      Collections.shuffle(var1, this.random);

      for (int var3 = 0; var3 < 4; var3++) {
         this.rightColor[var3] = (Integer)var1.get(var3);
         this.linked[var3] = false;
      }

      this.dragFrom = -1;
      this.limitTicks = 1800;
   }

   private static void line(class_332 ctx, int x0, int y0, int x1, int y1, int color) {
      int var6 = Math.max(Math.abs(x1 - x0), Math.abs(y1 - y0));
      if (var6 > 0) {
         for (byte var7 = 0; var7 <= var6; var7 += 2) {
            int var8 = x0 + (x1 - x0) * var7 / var6;
            int var9 = y0 + (y1 - y0) * var7 / var6;
            ctx.method_25294(var8 - 1, var9 - 1, var8 + 1, var9 + 1, color);
         }
      }
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button) {
      if (this.dragFrom < 0) {
         return false;
      } else {
         this.dragX = mouseX;
         this.dragY = mouseY;
         return true;
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         for (int var6 = 0; var6 < 4; var6++) {
            if (!this.linked[var6] && this.inside(mouseX, mouseY, this.leftX() - 4, this.rowY(var6) - 6, 16, 12)) {
               this.dragFrom = var6;
               this.dragX = mouseX;
               this.dragY = mouseY;
               return true;
            }
         }

         return false;
      }
   }

   private int leftX() {
      return this.x + 14;
   }

   private int rightX() {
      return this.x + this.w - 22;
   }

   @Override
   public float progress() {
      int var1 = 0;

      for (boolean var5 : this.linked) {
         if (var5) {
            var1++;
         }
      }

      return var1 / 4.0F;
   }

   private int rowY(int i) {
      return this.y + 16 + i * ((this.h - 32) / 3);
   }

   public mM() {
      this.dragFrom = -1;
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.WIRING.hintKey());
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      if (this.dragFrom < 0) {
         return false;
      } else {
         for (int var6 = 0; var6 < 4; var6++) {
            if (this.inside(mouseX, mouseY, this.rightX() - 4, this.rowY(var6) - 6, 16, 12)) {
               if (this.rightColor[var6] == this.dragFrom) {
                  this.linked[this.dragFrom] = true;
               }
               break;
            }
         }

         this.dragFrom = -1;
         return true;
      }
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int[] var7 = new int[]{-9056349, -999573, -7225633, -3495955};

      for (int var8 = 0; var8 < 4; var8++) {
         ctx.method_25294(this.leftX() - 4, this.rowY(var8) - 5, this.leftX() + 10, this.rowY(var8) + 5, var7[var8]);
         ctx.method_25294(this.rightX() - 4, this.rowY(var8) - 5, this.rightX() + 10, this.rowY(var8) + 5, var7[this.rightColor[var8]]);
      }

      for (int var11 = 0; var11 < 4; var11++) {
         if (this.linked[var11]) {
            int var9 = 0;

            for (int var10 = 0; var10 < 4; var10++) {
               if (this.rightColor[var10] == var11) {
                  var9 = var10;
               }
            }

            line(ctx, this.leftX() + 10, this.rowY(var11), this.rightX() - 4, this.rowY(var9), var7[var11]);
         }
      }

      if (this.dragFrom >= 0) {
         line(ctx, this.leftX() + 10, this.rowY(this.dragFrom), (int)this.dragX, (int)this.dragY, kN.alpha(var7[this.dragFrom], 190));
      }
   }
}
