package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_342;

final class jU extends class_342 {
   private jU(class_327 renderer, int x, int y, int w, int h, class_2561 placeholder) {
      super(renderer, x, y, w, h, placeholder);
   }

   private void place(int x, int y, int w) {
      this.method_46421(x);
      this.method_46419(y);
      this.field_22758 = Math.max(40, w);
   }
}
