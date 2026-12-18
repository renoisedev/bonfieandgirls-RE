package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class fV extends class_4185 {
   private boolean selected;
   private boolean primary;

   public void method_25354(class_1144 manager) {
      fW.click(manager, fW.isBack(this.method_25369()));
   }

   fV selected(boolean value) {
      this.selected = value;
      return this;
   }

   fV primary() {
      this.primary = true;
      return this;
   }

   protected void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      int var6 = this.method_46426();
      int var7 = this.method_46427();
      int var8 = this.method_25368();
      int var9 = this.method_25364();
      int var10 = this.selected ? -11194289 : (this.primary ? -11062701 : (var5 ? -13029306 : -14409423));
      ctx.method_25296(var6 + 1, var7 + 1, var6 + var8 - 1, var7 + var9 - 1, var10, this.selected ? -13097923 : var10);
      ctx.method_49601(var6, var7, var8, var9, !this.selected && !var5 ? (this.primary ? -5282419 : -12569009) : -28220);
      if (this.selected) {
         ctx.method_25294(var6 + 2, var7 + var9 - 2, var6 + var8 - 2, var7 + var9 - 1, -28220);
      }

      class_327 var11 = class_310.method_1551().field_1772;
      int var12 = Math.max(1, var8 - 6);
      int var13 = Math.min(var12, var11.method_27525(this.method_25369()));
      fW.text(
         ctx, this.method_25369(), var6 + (var8 - var13) / 2, var7 + (var9 - 8) / 2, var12, this.field_22763 ? (this.selected ? -10261 : -726025) : -8884602
      );
   }

   fV(class_2561 label, int x, int y, int w, int h, class_4241 action) {
      super(x, y, w, h, label, action, field_40754);
   }
}
