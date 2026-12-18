package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

public final class kM {
   private int h;
   private final class_2561 label;
   private int y;
   private int w = 150;
   private int x;
   private final class_327 font;
   private final class_4241 action;
   private final int entityId;

   public kM dimensions(int x, int y, int w, int h) {
      this.x = xx;
      this.y = yx;
      this.w = wx;
      this.h = hx;
      return this;
   }

   kM(class_327 font, int entityId, class_2561 label, class_4241 action) {
      this.h = 20;
      this.font = fontx;
      this.entityId = entityIdx;
      this.label = labelx;
      this.action = actionx;
   }

   public class_4185 build() {
      return new iU(this.font, this.x, this.y, this.w, this.h, this.label, this.action, null, iX.paletteFor(iX.companionVariant(this.entityId)));
   }
}
