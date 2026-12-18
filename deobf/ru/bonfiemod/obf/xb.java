package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public class xb extends class_1352 {
   private final GirlEntity girl;

   public boolean method_38846() {
      return true;
   }

   public boolean method_6266() {
      return this.girl.isHeldStill();
   }

   public boolean method_6264() {
      return this.girl.isHeldStill();
   }

   public xb(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407, class_4134.field_18408));
   }

   public void method_6269() {
      this.girl.enforceStandStillness();
   }

   public void method_6270() {
      this.girl.releaseStandStillness();
   }

   public void method_6268() {
      this.girl.enforceStandStillness();
   }
}
