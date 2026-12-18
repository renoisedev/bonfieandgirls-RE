package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

final class fU {
   private int height;
   private final class_4241 action;
   private int width = 100;
   private int y;
   private int x;
   private class_7919 tooltip;
   private final class_2561 text;

   fU(class_2561 text, class_4241 action) {
      this.height = 18;
      this.text = textx;
      this.action = actionx;
   }

   fV build() {
      fV var1 = new fV(this.text, this.x, this.y, this.width, this.height, this.action);
      if (this.tooltip != null) {
         var1.method_47400(this.tooltip);
      }

      return var1;
   }

   fU tooltip(class_7919 tooltip) {
      this.tooltip = tooltipx;
      return this;
   }

   fU dimensions(int x, int y, int width, int height) {
      this.x = xx;
      this.y = yx;
      this.width = widthx;
      this.height = heightx;
      return this;
   }
}
