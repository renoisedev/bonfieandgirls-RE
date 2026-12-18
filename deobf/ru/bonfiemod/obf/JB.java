package ru.bonfiemod.obf;

import net.minecraft.class_2350;

record JB(int ox, int oz, class_2350 front) {
   static class_2350 toward(int fromX, int fromZ, int toX, int toZ) {
      int var4 = toX - fromX;
      int var5 = toZ - fromZ;
      if (Math.abs(var4) >= Math.abs(var5)) {
         return var4 >= 0 ? class_2350.field_11034 : class_2350.field_11039;
      } else {
         return var5 >= 0 ? class_2350.field_11035 : class_2350.field_11043;
      }
   }

   class_2350 back() {
      return this.front.method_10153();
   }

   int x(int u, int v) {
      return this.ox + this.across().method_10148() * u + this.back().method_10148() * v;
   }

   int z(int u, int v) {
      return this.oz + this.across().method_10165() * u + this.back().method_10165() * v;
   }

   class_2350 across() {
      return this.front.method_10170();
   }
}
