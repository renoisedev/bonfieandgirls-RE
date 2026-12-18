package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public class uF extends class_1352 {
   private final GirlEntity bonfie;

   public void method_6269() {
      this.bonfie.method_5942().method_6340();
      this.bonfie.method_6179(true);
   }

   public void method_6270() {
      this.bonfie.method_6179(false);
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public uF(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18407, class_4134.field_18405));
   }

   public boolean method_6264() {
      if (!this.bonfie.method_6181()) {
         return false;
      } else {
         return this.bonfie.method_5816() ? false : this.bonfie.method_24345();
      }
   }
}
