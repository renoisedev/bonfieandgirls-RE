package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class uw extends class_1352 {
   private final GirlEntity girl;

   public boolean method_6264() {
      return Gn.active(this.girl);
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6268() {
      if (Gn.preparing(this.girl)) {
         Gn.approach(this.girl);
      } else {
         Gn.hold(this.girl);
      }
   }

   public boolean method_38846() {
      return true;
   }

   public uw(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }
}
