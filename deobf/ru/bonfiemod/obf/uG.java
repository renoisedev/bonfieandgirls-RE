package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_243;
import net.minecraft.class_1352.class_4134;

public class uG extends class_1352 {
   private static final int SHIVER_EVERY = 50;
   private int timer;
   private final GirlEntity girl;

   public boolean method_38846() {
      return true;
   }

   public boolean method_6264() {
      return this.girl.isBrokenDown();
   }

   public boolean method_6266() {
      return this.girl.isBrokenDown();
   }

   public void method_6268() {
      this.girl.method_5942().method_6340();
      this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
      class_243 var1 = this.girl.method_18798();
      if (var1.field_1352 != 0.0 || var1.field_1350 != 0.0) {
         this.girl.method_18800(0.0, var1.field_1351, 0.0);
      }

      if (--this.timer <= 0) {
         this.timer = 50;
         this.girl.requestAction("shiver");
      }
   }

   public uG(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public void method_6269() {
      this.girl.method_5942().method_6340();
      this.timer = 0;
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }
}
