package ru.bonfiemod.obf;

import net.minecraft.class_2561;

enum jY {
   RECTANGLE("bonfie.system.paint.tool.rectangle"),
   FILLED_RECTANGLE("bonfie.system.paint.tool.filled_rectangle"),
   ERASER("bonfie.system.paint.tool.eraser"),
   LINE("bonfie.system.paint.tool.line"),
   PENCIL("bonfie.system.paint.tool.pencil"),
   ELLIPSE("bonfie.system.paint.tool.ellipse"),
   EYEDROPPER("bonfie.system.paint.tool.eyedropper"),
   FILL("bonfie.system.paint.tool.fill");
   final String titleKey;
   // $VF: synthetic field
   private static final jY[] $VALUES = $values();

   class_2561 title() {
      return class_2561.method_43471(this.titleKey);
   }

   private jY(String var3) {
      this.titleKey = var3;
   }

   boolean isShape() {
      return this == LINE || this == RECTANGLE || this == FILLED_RECTANGLE || this == ELLIPSE;
   }
}
