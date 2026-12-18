package ru.bonfiemod.obf;

import net.minecraft.class_1860;
import net.minecraft.class_5481;

final class hU {
   final class_1860<?> recipe;
   final boolean heading;
   final class_5481 text;
   final int indent;
   final int color;
   final boolean bulletMark;
   final int height;

   boolean isGap() {
      return this.text == null && this.recipe == null;
   }

   static hU gap(int h) {
      return new hU(null, null, 0, 0, h, false, false);
   }

   static hU text(class_5481 t, int color, int indent, boolean heading) {
      return new hU(t, null, color, indent, 10, heading, false);
   }

   boolean isHeadingOrGap() {
      return this.heading || this.isGap();
   }

   hU(class_5481 text, class_1860<?> recipe, int color, int indent, int height, boolean heading, boolean bulletMark) {
      this.text = text;
      this.recipe = recipe;
      this.color = color;
      this.indent = indent;
      this.height = height;
      this.heading = heading;
      this.bulletMark = bulletMark;
   }

   static hU recipe(class_1860<?> r) {
      return new hU(null, r, 0, 0, 62, false, false);
   }

   static hU text(class_5481 t, int color, int indent, boolean heading, boolean bullet) {
      return new hU(t, null, color, indent, 10, heading, bullet);
   }
}
