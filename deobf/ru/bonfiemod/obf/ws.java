package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public final class ws extends class_1352 {
   private final xY girl;

   public boolean method_6266() {
      return this.method_6264();
   }

   public ws(xY girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18407, class_4134.field_18406));
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6264() {
      return this.girl.isNyxBreathing() && !this.girl.hasRider() && this.girl.isCombatPoseReady();
   }

   public void method_6268() {
      this.girl.method_5942().method_6340();
      this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
      this.girl.method_5930(0.0F);
      this.girl.method_5938(0.0F);
      this.girl.method_18800(0.0, this.girl.method_18798().field_1351, 0.0);
   }

   public void method_6269() {
      this.method_6268();
   }
}
