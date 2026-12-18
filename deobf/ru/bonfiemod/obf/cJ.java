package ru.bonfiemod.obf;

import net.minecraft.class_310;
import net.minecraft.class_744;
import net.minecraft.class_746;

final class cJ extends class_744 {
   public void method_3129(boolean slowDown, float f) {
      this.field_3910 = false;
      this.field_3909 = false;
      this.field_3908 = false;
      this.field_3906 = false;
      this.field_3904 = false;
      this.field_3903 = false;
      this.field_3905 = 0.0F;
      this.field_3907 = 0.0F;
      class_746 var3 = class_310.method_1551().field_1724;
      if (var3 != null && cK.walkTarget != null && !cK.walkDone) {
         double var4 = cK.walkTarget.field_1352 - var3.method_23317();
         double var6 = cK.walkTarget.field_1350 - var3.method_23321();
         double var8 = Math.sqrt(var4 * var4 + var6 * var6);
         if (!(var8 < 1.0E-4)) {
            double var10 = var4 / var8;
            double var12 = var6 / var8;
            if (cK.dodgeTicks > 0) {
               double var14 = Math.toRadians(55.0 * cK.dodgeSide);
               double var16 = Math.sin(var14);
               double var18 = Math.cos(var14);
               double var20 = var10 * var18 - var12 * var16;
               var12 = var10 * var16 + var12 * var18;
               var10 = var20;
            }

            double var22 = Math.toRadians(var3.method_36454());
            double var23 = Math.sin(var22);
            double var24 = Math.cos(var22);
            float var25 = 0.5F;
            this.field_3907 = (float)(var25 * (var10 * var24 + var12 * var23));
            this.field_3905 = (float)(var25 * (-var10 * var23 + var12 * var24));
         }
      }
   }

   private cJ() {
   }
}
