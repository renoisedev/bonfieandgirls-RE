package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

class iU extends class_4185 {
   private class_2561 hint;
   private long lastFrame = System.nanoTime();
   private final class_327 font;
   private boolean labelTipShown;
   private final iV pal;
   private boolean labelTip = true;
   private final class_1799 icon;
   private long pressedAt;
   private final boolean info;
   private boolean locked;
   private float hoverAmount;

   public void method_25354(class_1144 manager) {
      if (!this.info && this.field_22763) {
         kJ.play(manager, kN.glyphFor(this.icon) == kL.BACK || kN.glyphFor(this.icon) == kL.CLOSE);
      }
   }

   public void method_25306() {
      if (this.field_22763 && !this.info) {
         if (lv.press(this, () -> super.method_25306())) {
            this.pressedAt = class_156.method_658();
         }
      }
   }

   public void method_47400(class_7919 tooltip) {
      this.labelTip = false;
      super.method_47400(tooltip);
   }

   protected void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && !this.info && (this.method_49606() || this.method_25370());
      long var6 = System.nanoTime();
      float var8 = (float)(1.0 - Math.exp(-Math.min(0.1, (var6 - this.lastFrame) / 1.0E9) * 16.0));
      this.hoverAmount = this.hoverAmount + ((var5 ? 1 : 0) - this.hoverAmount) * var8;
      this.lastFrame = var6;
      int var9 = this.method_46426();
      int var10 = this.method_46427();
      int var11 = this.method_25368();
      int var12 = this.method_25364();
      float var13 = lv.pressAmount(this.pressedAt);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(var9 + var11 / 2.0F, var10 + var12 / 2.0F + var13, 0.0F);
      ctx.method_51448().method_22905(1.0F - var13 * 0.025F, 1.0F - var13 * 0.025F, 1.0F);
      ctx.method_51448().method_46416(-var9 - var11 / 2.0F, -var10 - var12 / 2.0F, 0.0F);
      kN.surface(ctx, var9, var10, var11, var12, this.pal, this.hoverAmount, this.info || !this.field_22763);
      boolean var14 = this.icon != null && !this.icon.method_7960();
      int var15 = Math.max(7, Math.min(var12 - 6, this.hint == null ? 11 : 15));
      int var16 = var9 + (var14 ? var15 + 15 : 9);
      int var17 = this.field_22763 && !this.info ? kN.mix(this.pal.label(), -1, this.hoverAmount) : this.pal.subtitle();
      if (var14) {
         if (var12 >= 23) {
            ctx.method_25294(var9 + 4, var10 + 4, var9 + var15 + 10, var10 + var12 - 4, kN.alpha(this.pal.accent(), (int)(14.0F + this.hoverAmount * 22.0F)));
         }

         kN.icon(
            ctx,
            this.icon,
            var9 + 7,
            var10 + (var12 - var15) / 2,
            var15,
            this.field_22763 ? kN.mix(this.pal.accent(), this.pal.title(), 0.18F + this.hoverAmount * 0.24F) : this.pal.subtitle()
         );
      }

      boolean var18 = this.hint != null && var12 >= 30;
      int var19 = var18 ? var10 + 6 : var10 + (var12 - 8) / 2;
      kN.text(ctx, this.font, this.method_25369(), var16, var19, var9 + var11 - var16 - 14, var17);
      this.syncLabelTip(var9 + var11 - var16 - 14);
      if (var18) {
         kN.text(ctx, this.font, this.hint, var16, var10 + var12 - 13, var9 + var11 - var16 - 14, this.pal.subtitle());
      }

      if (this.field_22763 && !this.info && var11 > 80) {
         kN.glyph(ctx, kL.NEXT, var9 + var11 - 10, var10 + (var12 - 5) / 2, 5, kN.mix(-11183253, this.pal.accent(), this.hoverAmount));
      }

      if (this.locked) {
         kN.glyph(ctx, kL.LOCK, var9 + var11 - 14, var10 + (var12 - 9) / 2, 9, -1664604);
      }

      ctx.method_51448().method_22909();
   }

   iU(class_327 font, int x, int y, int w, int h, class_2561 label, class_4241 onPress, class_1799 icon, iV pal, boolean info) {
      super(x, y, w, h, label, onPress, field_40754);
      this.font = fontx;
      this.icon = iconx;
      this.pal = palx == null ? iX.BONFIE_PALETTE : palx;
      this.info = infox;
   }

   private void syncLabelTip(int room) {
      if (this.labelTip) {
         boolean var2 = this.font.method_27525(this.method_25369()) > room / 0.8F;
         if (var2 != this.labelTipShown) {
            this.labelTipShown = var2;
            super.method_47400(var2 ? class_7919.method_47407(this.method_25369()) : null);
         }
      }
   }

   iU(class_327 font, int x, int y, int w, int h, class_2561 label, class_4241 onPress, class_1799 icon, iV pal) {
      this(fontx, x, y, w, h, label, onPress, iconx, palx, false);
   }

   iU(class_327 font, int x, int y, int w, int h, class_2561 label, class_4241 onPress, class_1799 icon) {
      this(fontx, x, y, w, h, label, onPress, iconx, iX.BONFIE_PALETTE);
   }
}
