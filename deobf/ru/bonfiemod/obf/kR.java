package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class kR extends class_4185 {
   private float hover;
   private long frame = System.nanoTime();
   private final int accent;
   private final boolean primary;
   private final boolean selected;
   private final class_327 font;

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      long var5 = System.nanoTime();
      float var7 = Math.min(0.1F, (float)(var5 - this.frame) / 1.0E9F);
      this.frame = var5;
      float var8 = !this.method_49606() && !this.method_25370() ? 0.0F : 1.0F;
      this.hover = ez.animated() ? class_3532.method_16439(1.0F - (float)Math.exp(-var7 * 16.0F), this.hover, var8) : var8;
      int var9 = this.method_46426();
      int var10 = this.method_46427();
      int var11 = this.method_25368();
      int var12 = this.method_25364();
      ctx.method_25294(var9, var10, var9 + var11, var10 + var12, this.primary ? this.accent : -15262160);
      if (this.hover > 0.0F) {
         ctx.method_25294(var9, var10, var9 + var11, var10 + var12, ez.alpha(this.primary ? -1 : this.accent, 0.13F * this.hover));
      }

      ez.outline(ctx, var9, var10, var11, var12, !this.selected && !this.method_25370() ? ez.alpha(this.accent, 0.2F + 0.5F * this.hover) : this.accent);
      if (this.selected) {
         ctx.method_25294(var9 + 1, var10 + var12 - 2, var9 + var11 - 1, var10 + var12 - 1, this.accent);
      }

      ez.centered(
         ctx,
         this.font,
         this.method_25369(),
         var9 + var11 / 2.0F,
         var10 + (var12 - 8) / 2.0F,
         var11 - 16,
         1.0F,
         this.primary ? -15984860 : (this.selected ? this.accent : -788993)
      );
   }

   kR(class_327 font, int x, int y, int w, int h, class_2561 label, class_4241 action, int accent, boolean primary, boolean selected) {
      super(x, y, w, h, label, action, field_40754);
      this.font = fontx;
      this.accent = accentx;
      this.primary = primaryx;
      this.selected = selectedx;
   }
}
