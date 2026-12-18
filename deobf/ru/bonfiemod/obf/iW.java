package ru.bonfiemod.obf;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_357;

class iW extends class_357 {
   private final DoubleConsumer onChange;
   private final DoubleFunction<class_2561> label;
   private final class_327 font;
   private final class_1799 icon;
   private final iV pal;

   protected void method_25344() {
      if (this.onChange != null) {
         this.onChange.accept(this.field_22753);
      }
   }

   public void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      int var6 = this.method_46426();
      int var7 = this.method_46427();
      int var8 = this.method_25368();
      int var9 = this.method_25364();
      kN.surface(ctx, var6, var7, var8, var9, this.pal, var5 ? 0.85F : 0.0F, !this.field_22763);
      int var10 = var7 + var9 - 4;
      int var11 = var6 + 4 + (int)((var8 - 8) * this.field_22753);
      ctx.method_25294(var6 + 4, var10, var6 + var8 - 4, var10 + 2, -15855592);
      ctx.method_25294(var6 + 4, var10, var11, var10 + 2, this.pal.accent());
      ctx.method_25294(var11 - 2, var10 - 1, var11 + 2, var10 + 3, this.pal.title());
      int var12 = Math.max(7, Math.min(10, var9 - 7));
      kN.icon(ctx, this.icon, var6 + 7, var7 + Math.max(2, (var9 - var12 - 3) / 2), var12, this.pal.accent());
      kN.text(
         ctx,
         this.font,
         this.method_25369(),
         var6 + 23,
         var7 + Math.max(1, (var9 - 12) / 2),
         var8 - 30,
         this.field_22763 ? this.pal.label() : this.pal.subtitle()
      );
   }

   iW(class_327 font, int x, int y, int w, int h, class_1799 icon, iV pal, double value, DoubleFunction<class_2561> label, DoubleConsumer onChange) {
      super(x, y, w, h, class_2561.method_43473(), value);
      this.font = fontx;
      this.icon = iconx;
      this.pal = palx == null ? iX.BONFIE_PALETTE : palx;
      this.label = labelx;
      this.onChange = onChangex;
      this.method_25346();
   }

   protected void method_25346() {
      if (this.label != null) {
         this.method_25355(this.label.apply(this.field_22753));
      }
   }
}
