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
      return new hU(t, null, colorx, indentx, 10, headingx, false);
   }

   boolean isHeadingOrGap() {
      return this.heading || this.isGap();
   }

   private hU(class_5481 text, class_1860<?> recipe, int color, int indent, int height, boolean heading, boolean bulletMark) {
      this.text = textx;
      this.recipe = recipex;
      this.color = colorx;
      this.indent = indentx;
      this.height = heightx;
      this.heading = headingx;
      this.bulletMark = bulletMarkx;
   }

   static hU recipe(class_1860<?> r) {
      return new hU(null, r, 0, 0, 62, false, false);
   }

   static hU text(class_5481 t, int color, int indent, boolean heading, boolean bullet) {
      return new hU(t, null, colorx, indentx, 10, headingx, bullet);
   }
}
