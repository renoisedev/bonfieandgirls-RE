package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_1352.class_4134;

public class wB extends class_1352 {
   private final GirlEntity girl;

   public boolean method_6266() {
      return this.girl.isInPrelude();
   }

   public boolean method_38846() {
      return true;
   }

   public wB(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407, class_4134.field_18408));
   }

   public void method_6269() {
      this.girl.method_5942().method_6340();
   }

   public void method_6268() {
      this.girl.method_5942().method_6340();
      GK var1 = this.girl.getPrelude();
      class_1657 var2 = var1 == null ? null : var1.player(this.girl.method_5682());
      if (var2 != null) {
         float var3 = (float)Math.toDegrees(Math.atan2(var2.method_23321() - this.girl.method_23321(), var2.method_23317() - this.girl.method_23317())) - 90.0F;
         this.girl.method_36456(var3);
         this.girl.method_5636(var3);
         this.girl.method_5988().method_6230(var2.method_23317(), var2.method_23320(), var2.method_23321(), 30.0F, 30.0F);
      }
   }

   public boolean method_6264() {
      return this.girl.isInPrelude();
   }
}
