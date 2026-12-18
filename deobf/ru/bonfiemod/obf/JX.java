package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2350;

record JX(class_2338 origin, class_2350 front) {
   class_2350 across() {
      return this.front.method_10170();
   }

   static class_2350 toward(int fromX, int fromZ, int toX, int toZ) {
      int var4 = toX - fromX;
      int var5 = toZ - fromZ;
      if (Math.abs(var4) >= Math.abs(var5)) {
         return var4 >= 0 ? class_2350.field_11034 : class_2350.field_11039;
      } else {
         return var5 >= 0 ? class_2350.field_11035 : class_2350.field_11043;
      }
   }

   class_2338 at(int u, int y, int v) {
      return this.origin.method_10079(this.across(), u).method_10079(this.front.method_10153(), v).method_10086(y);
   }
}
