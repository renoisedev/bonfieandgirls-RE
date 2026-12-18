package ru.bonfiemod.obf;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.minecraft.class_4185.class_4241;

final class ia extends class_4185 {
   private final iV palette;
   private long lastFrame = System.nanoTime();
   private float hoverAmount;
   private final boolean forward;

   private ia(int x, int y, boolean forward, class_4241 action, iV palette) {
      super(x, y, 17, 15, class_2561.method_43470(forwardx ? ">" : "<"), action, field_40754);
      this.forward = forwardx;
      this.palette = palettex;
   }

   protected void method_48579(class_332 ctx, int mouseX, int mouseY, float delta) {
      boolean var5 = this.field_22763 && (this.method_49606() || this.method_25370());
      long var6 = System.nanoTime();
      float var8 = (float)(1.0 - Math.exp(-Math.min(0.1, (var6 - this.lastFrame) / 1.0E9) * 16.0));
      this.hoverAmount = this.hoverAmount + ((var5 ? 1.0F : 0.0F) - this.hoverAmount) * var8;
      this.lastFrame = var6;
      kN.surface(ctx, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), this.palette, this.hoverAmount, !this.field_22763);
      kN.glyph(
         ctx,
         this.forward ? kL.NEXT : kL.BACK,
         this.method_46426() + 5,
         this.method_46427() + 5,
         5,
         this.field_22763 ? kN.mix(this.palette.accent(), this.palette.title(), this.hoverAmount) : this.palette.subtitle()
      );
   }

   public void method_25354(class_1144 manager) {
      if (this.field_22763) {
         kJ.play(manager, !this.forward);
      }
   }
}
