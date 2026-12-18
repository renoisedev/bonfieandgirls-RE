package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class wH extends class_1352 {
   private final GirlEntity girl;

   public wH(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
   }

   public void method_6268() {
      GV var1 = GW.snapshot(this.girl);
      if (var1 != null && var1.phase() == 0) {
         GW.approach(this.girl);
      } else {
         this.girl.method_5942().method_6340();
         this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
      }
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public boolean method_6264() {
      return GW.active(this.girl);
   }
}
