package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class xh extends class_1352 {
   private final GirlEntity girl;

   public void method_6269() {
      this.girl.method_5942().method_6340();
   }

   public boolean method_6266() {
      return this.girl.isWaitingInPlace();
   }

   public xh(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18407));
   }

   public void method_6268() {
      this.girl.method_5942().method_6340();
   }

   public boolean method_6264() {
      return this.girl.isWaitingInPlace();
   }
}
