package ru.bonfiemod.obf;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_744;
import net.minecraft.class_746;

final class cY extends class_744 {
   final class_744 inner;
   GirlEntity girl;

   public void method_3129(boolean slowDown, float f) {
      this.inner.method_3129(slowDown, f);
      this.field_3910 = this.field_3909 = this.field_3908 = this.field_3906 = false;
      this.field_3904 = false;
      this.field_3905 = 0.0F;
      this.field_3907 = 0.0F;
      this.field_3903 = false;
      class_746 var3 = class_310.method_1551().field_1724;
      if (this.girl != null && var3 != null) {
         byte var4 = this.girl.getLapPhase();
         if (var4 == 4) {
            this.field_3903 = this.inner.field_3903;
         }

         if (var4 == 2) {
            class_243 var5 = tP.spot(this.girl);
            double var6 = var5.field_1352 - var3.method_23317();
            double var8 = var5.field_1350 - var3.method_23321();
            double var10 = Math.hypot(var6, var8);
            if (!(var10 < 0.03)) {
               double var12 = Math.min(0.6, var10 * 1.4 + 0.05);
               double var14 = var6 / var10 * var12;
               double var16 = var8 / var10 * var12;
               double var18 = Math.toRadians(var3.method_36454());
               this.field_3907 = (float)(var14 * Math.cos(var18) + var16 * Math.sin(var18));
               this.field_3905 = (float)(-var14 * Math.sin(var18) + var16 * Math.cos(var18));
            }
         }
      }
   }

   cY(class_744 inner) {
      this.inner = innerx;
   }
}
