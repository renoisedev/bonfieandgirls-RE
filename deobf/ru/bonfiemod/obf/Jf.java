package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

final class Jf extends class_1352 {
   private final Jg snail;

   public boolean method_6264() {
      return this.snail.hiddenTicks > 0;
   }

   Jf(Jg snail) {
      this.snail = snailx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6269() {
      this.snail.method_5942().method_6340();
   }

   public void method_6268() {
      this.snail.method_5942().method_6340();
   }
}
