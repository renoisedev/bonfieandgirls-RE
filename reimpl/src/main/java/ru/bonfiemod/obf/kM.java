package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

public final class kM {
   int h;
   final class_2561 label;
   int y;
   int w = 150;
   int x;
   final class_327 font;
   final class_4241 action;
   final int entityId;

   public kM dimensions(int x, int y, int w, int h) {
      this.x = x;
      this.y = y;
      this.w = w;
      this.h = h;
      return this;
   }

   kM(class_327 font, int entityId, class_2561 label, class_4241 action) {
      this.h = 20;
      this.font = font;
      this.entityId = entityId;
      this.label = label;
      this.action = action;
   }

   public class_4185 build() {
      return new iU(this.font, this.x, this.y, this.w, this.h, this.label, this.action, null, iX.paletteFor(iX.companionVariant(this.entityId)));
   }
}
