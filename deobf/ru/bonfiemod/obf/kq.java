package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_357;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

final class kq extends class_357 {
   private final DirectTouchPart part;
   private final iV palette;

   private int percent() {
      return (int)Math.round(0.0 + this.field_22753 * 200.0);
   }

   protected void method_25346() {
      class_5250 var1 = kr.touchText(class_2561.method_43471(this.part.translationKey()), this.palette.title())
         .method_27661()
         .method_27694(style -> style.method_10982(true));
      this.method_25355(kr.touchText(class_2561.method_43469("bonfie.touch.parts.row", new Object[]{var1, this.percent()}), this.palette.label()));
   }

   private kq(int x, int y, int width, int height, DirectTouchPart part, iV palette) {
      super(x, y, width, height, class_2561.method_43473(), (cI.getTouchPart(partx.name()) - 0) / 200.0);
      this.part = partx;
      this.palette = palettex;
      this.method_25346();
   }

   protected void method_25344() {
      cI.setTouchPart(this.part.name(), this.percent());
   }
}
