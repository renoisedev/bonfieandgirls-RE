package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_4241;

public final class lB {
   private int h;
   private int w = 150;
   private iV pal;
   private final class_4241 action;
   private class_7919 tooltip;
   private int x;
   private int y;
   private final class_2561 message;

   public lB tooltip(class_7919 tooltip) {
      this.tooltip = tooltipx;
      return this;
   }

   public lB dimensions(int x, int y, int w, int h) {
      this.x = xx;
      this.y = yx;
      this.w = wx;
      this.h = hx;
      return this;
   }

   public lB palette(iV pal) {
      this.pal = palx;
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
      this.w = wx;
      return this;
   }

   private lB(class_2561 message, class_4241 action) {
      this.h = 20;
      this.message = messagex;
      this.action = actionx;
   }

   public lB size(int w, int h) {
      this.w = wx;
      this.h = hx;
      return this;
   }

   public lB position(int x, int y) {
      this.x = xx;
      this.y = yx;
      return this;
   }
}
