package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

public class lC extends class_4185 {
   private final iV pal;
   private float hover;
   private long lastFrame = System.nanoTime();

   protected void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      long var6 = System.nanoTime();
      float var8 = (float)(1.0 - Math.exp(-Math.min(0.1, (var6 - this.lastFrame) / 1.0E9) * 16.0));
      this.hover = this.hover + ((var5 ? 1 : 0) - this.hover) * var8;
      this.lastFrame = var6;
      int var9 = this.method_46426();
      int var10 = this.method_46427();
      int var11 = this.method_25368();
      int var12 = this.method_25364();
      kN.surface(ctx, var9, var10, var11, var12, this.pal, this.hover, !this.field_22763);
      ctx.method_25294(
         var9 + 1,
         var10 + var12 - 2,
         var9 + var11 - 1,
         var10 + var12 - 1,
         kN.alpha(this.pal.accent(), this.field_22763 ? (int)(45.0F + this.hover * 150.0F) : 25)
      );
      class_327 var13 = class_310.method_1551().field_1772;
      int var14 = var11 - 10;
      int var15 = Math.min(var14, var13.method_27525(this.method_25369()));
      int var16 = this.field_22763 ? kN.mix(this.pal.label(), -1, this.hover) : this.pal.subtitle();
      kN.text(ctx, var13, this.method_25369(), var9 + (var11 - var15) / 2, var10 + (var12 - 8) / 2, var14, var16);
   }

   public static lB of(class_2561 message, class_4241 action) {
      return new lB(message, action);
   }

   protected lC(int x, int y, int w, int h, class_2561 message, class_4241 action, iV pal) {
      super(x, y, w, h, message, action, field_40754);
      this.pal = palx == null ? iX.BONFIE_PALETTE : palx;
   }
}
