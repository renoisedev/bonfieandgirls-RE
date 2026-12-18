package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_243;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;

public final class EC extends class_1352 {
   private final GirlEntity girl;
   private static final double ARRIVED_SQ = 0.7224999999999999;

   public void method_6268() {
      class_3222 var1 = this.girl.getNovelPartner();
      class_243 var2 = this.girl.getNovelTarget();
      if (var1 != null && var2 != null) {
         double var3 = var2.field_1352 - this.girl.method_23317();
         double var5 = var2.field_1350 - this.girl.method_23321();
         if (var3 * var3 + var5 * var5 > 0.7224999999999999) {
            if (this.girl.method_5942().method_6357() || this.girl.field_6012 % 10 == 0) {
               this.girl.method_5942().method_6337(var2.field_1352, var2.field_1351, var2.field_1350, 0.85);
            }
         } else {
            this.girl.method_5942().method_6340();
            this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
            this.girl.faceBodyToward(var1.method_23317(), var1.method_23321(), 12.0F);
         }

         this.girl.method_5988().method_6230(var1.method_23317(), var1.method_23320(), var1.method_23321(), 25.0F, 25.0F);
      }
   }

   public EC(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406, class_4134.field_18407, class_4134.field_18408));
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6269() {
      this.girl.method_5942().method_6340();
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }

   public boolean method_6264() {
      return this.girl.isInNovelScene() && this.girl.getNovelPartner() != null && this.girl.getNovelTarget() != null;
   }
}
