package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

final class IQ extends class_1352 {
   private final IS bear;

   IQ(IS bear) {
      this.bear = bearx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18407));
   }

   public boolean method_6266() {
      return this.method_6264() && this.bear.method_6065() == null;
   }

   public void method_6269() {
      this.bear.method_5942().method_6340();
   }

   public boolean method_6264() {
      return this.bear.restTicks > 0 || this.bear.fedTicks > 0;
   }

   public void method_6268() {
      this.bear.method_5942().method_6340();
   }
}
