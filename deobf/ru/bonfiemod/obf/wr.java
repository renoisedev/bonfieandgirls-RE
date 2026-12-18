package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public class wr extends class_1352 {
   private final GirlEntity girl;

   public void method_6268() {
      if (this.girl.method_6113()) {
         this.girl.method_5942().method_6340();
      }
   }

   public wr(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407));
   }

   public boolean method_6264() {
      return this.active();
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6266() {
      return this.active();
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }

   private boolean active() {
      return this.girl.method_6113() || this.girl.getNightSleep().isGoingHome();
   }
}
