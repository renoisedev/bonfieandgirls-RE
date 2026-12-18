package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

public final class lB {
   int h;
   int w = 150;
   iV pal;
   final class_4241 action;
   class_7919 tooltip;
   int x;
   int y;
   final class_2561 message;

   public lB tooltip(class_7919 tooltip) {
      this.tooltip = tooltip;
      return this;
   }

   public lB dimensions(int x, int y, int w, int h) {
      this.x = x;
      this.y = y;
      this.w = w;
      this.h = h;
      return this;
   }

   public lB palette(iV pal) {
      this.pal = pal;
      return this;
   }

   public lC build() {
      lC var1 = new lC(this.x, this.y, this.w, this.h, this.message, this.action, this.pal);
      if (this.tooltip != null) {
         var1.method_47400(this.tooltip);
      }

      return var1;
   }

   public lB width(int w) {
      this.w = w;
      return this;
   }

   lB(class_2561 message, class_4241 action) {
      this.h = 20;
      this.message = message;
      this.action = action;
   }

   public lB size(int w, int h) {
      this.w = w;
      this.h = h;
      return this;
   }

   public lB position(int x, int y) {
      this.x = x;
      this.y = y;
      return this;
   }
}
