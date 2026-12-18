package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_124;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class ko extends class_4185 implements kk {
   private long departedAt;
   private long lastFrame = System.nanoTime();
   static final int INLAY = -1737873079;
   private static final int TEXT = -1;
   private final long appearedAt = class_156.method_658();
   private long pressedAt;
   private final boolean left;
   private static final float TEXT_SCALE = 1.18F;
   private final kL glyph;
   static final int ACCENT = -31052;
   static final int FILL_HOVER = -595975351;
   static final int FILL = -1206514918;
   static final int BORDER = -387425388;
   private boolean future;
   private int order;
   private float hoverAmount;

   public void method_25354(class_1144 manager) {
      kJ.play(manager, this.glyph == kL.CLOSE);
   }

   ko(int x, int y, int w, int h, class_2561 label, kL glyph, boolean left, class_4241 action) {
      super(x, y, w, h, label, action, field_40754);
      this.glyph = glyphx;
      this.left = leftx;
   }

   private int faded(int color) {
      float var2 = this.appearance() * kp.introProgress(this.order);
      return Math.max(4, Math.round((color >>> 24) * var2)) << 24 | color & 16777215;
   }

   @Override
   public void setIntroOrder(int order) {
      this.order = orderx;
   }

   private float appearance() {
      long var1 = class_156.method_658();
      float var3 = Math.min(1.0F, (float)(var1 - (this.departedAt == 0L ? this.appearedAt : this.departedAt)) / 240.0F);
      var3 = var3 * var3 * (3.0F - 2.0F * var3);
      return this.departedAt == 0L ? var3 : 1.0F - var3;
   }

   public void method_48579(class_332 context, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      float var6 = kp.introProgress(this.order);
      if (!(var6 <= 0.0F) || this.departedAt != 0L) {
         long var7 = System.nanoTime();
         float var9 = (float)(1.0 - Math.exp(-Math.min(0.1, (var7 - this.lastFrame) / 1.0E9) * 14.0));
         this.lastFrame = var7;
         this.hoverAmount = this.hoverAmount + ((var5 ? 1.0F : 0.0F) - this.hoverAmount) * var9;
         int var10 = this.faded(kN.mix(-1206514918, -595975351, this.hoverAmount));
         int var11 = this.method_46426();
         int var12 = this.method_46427();
         float var13 = lv.pressAmount(this.pressedAt);
         context.method_51448().method_22903();
         context.method_51448().method_46416((this.left ? -18 : 18) * (1.0F - this.appearance()) + (this.left ? -80 : 80) * (1.0F - var6), 0.0F, 0.0F);
         context.method_51448().method_46416(var11 + this.field_22758 / 2.0F, var12 + this.field_22759 / 2.0F + var13, 0.0F);
         context.method_51448().method_22905(1.0F - var13 * 0.025F, 1.0F - var13 * 0.025F, 1.0F);
         context.method_51448().method_46416(-var11 - this.field_22758 / 2.0F, -var12 - this.field_22759 / 2.0F, 0.0F);
         context.method_51741(() -> {
            for (int var5x = 0; var5x < this.field_22759; var5x++) {
               int var6x = Math.abs(this.field_22759 / 2 - var5x) / 3;
               int var7x = this.left ? var11 : var11 + var6x;
               int var8 = this.left ? var11 + this.field_22758 - var6x : var11 + this.field_22758;
               context.method_25294(var7x, var12 + var5x, var8, var12 + var5x + 1, var10);
               if (var5x == 0 || var5x == this.field_22759 - 1) {
                  context.method_25294(var7x + 2, var12 + var5x, var8 - 2, var12 + var5x + 1, this.faded(-387425388));
               }

               context.method_25294(this.left ? var7x : var8 - 1, var12 + var5x, this.left ? var7x + 1 : var8, var12 + var5x + 1, this.faded(-387425388));
            }

            int var9x = this.left ? var11 + 3 : var11 + this.field_22758 - 4;
            context.method_25294(var9x, var12 + 4, var9x + 1, var12 + this.field_22759 - 4, this.faded(kN.mix(-387425388, -31052, this.hoverAmount)));
            int var10x = this.left ? var11 + 28 : var11 + 10;
            int var11x = this.left ? var11 + this.field_22758 - 10 : var11 + this.field_22758 - 28;
            context.method_25294(var10x, var12 + 3, var11x, var12 + 4, this.faded(-1737873079));
            int var12x = this.left ? var11 + this.field_22758 - 13 : var11 + 12;
            context.method_25294(var12x - 2, var12 + 2, var12x + 3, var12 + 3, this.faded(-387425388));
            context.method_25294(var12x - 1, var12 + 1, var12x + 2, var12 + 4, this.faded(-387425388));
         });
         class_327 var14 = class_310.method_1551().field_1772;
         int var15 = this.left ? var11 + 10 : var11 + this.field_22758 - 20;
         kN.glyph(context, this.glyph, var15, var12 + (this.field_22759 - 10) / 2, 10, this.faded(kN.mix(-31052, -1, this.hoverAmount * 0.55F)));
         int var16 = var11 + this.field_22758 / 2 + (this.left ? 7 : -7);
         context.method_51448().method_22903();
         context.method_51448().method_46416(var16, var12 + this.field_22759 / 2.0F - this.hoverAmount * 1.5F, 0.0F);
         float var17 = Math.min(
            1.18F, (this.field_22758 - 38.0F) / Math.max(1, var14.method_27525(this.method_25369().method_27661().method_27692(class_124.field_1067)))
         );
         context.method_51448().method_22905(var17, var17, 1.0F);
         context.method_27534(
            var14,
            this.method_25369().method_27661().method_27692(class_124.field_1067),
            0,
            this.future ? -7 : -4,
            this.faded(this.future ? -4874068 : (var5 ? -3848 : -1))
         );
         context.method_51448().method_22909();
         if (this.future) {
            context.method_27534(var14, class_2561.method_43471("bonfie.title.future"), var16, var12 + this.field_22759 / 2 + 4, this.faded(-14229));
         }

         context.method_51448().method_22909();
      }
   }

   public void method_25306() {
      if (this.field_22763 && lv.press(this, () -> super.method_25306())) {
         this.pressedAt = class_156.method_658();
      }
   }

   static void frame(class_332 context, int x, int y, int w, int h, float hover) {
      int var6 = kN.mix(-387425388, -31052, hover * 0.45F);
      context.method_25294(x, y, x + w, y + 1, var6);
      context.method_25294(x, y + h - 1, x + w, y + h, var6);
      context.method_25294(x, y, x + 1, y + h, var6);
      context.method_25294(x + w - 1, y, x + w, y + h, var6);
      context.method_25294(x + 5, y + 3, x + w - 5, y + 4, -1737873079);
   }
}
