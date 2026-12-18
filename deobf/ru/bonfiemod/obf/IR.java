package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

final class IR extends class_1352 {
   private final IS bear;

   IR(IS bear) {
      this.bear = bearx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18407));
   }

   public boolean method_6264() {
      return this.bear.sitting && !this.bear.method_5782();
   }

   public void method_6268() {
      this.bear.method_5942().method_6340();
   }

   public void method_6269() {
      this.bear.method_5942().method_6340();
   }
}
