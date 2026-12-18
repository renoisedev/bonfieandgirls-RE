package ru.bonfiemod.obf;

import net.minecraft.class_243;

public final class IZ {
   private IZ() {
   }

   public static class_243 escape(class_243 position, class_243 threat, long individual, double variation) {
      class_243 var6 = position.method_1020(threat).method_18805(1.0, 0.0, 1.0);
      if (var6.method_1027() < 0.01) {
         var6 = new class_243(1.0, 0.0, 0.0);
      }

      double var7 = ((individual & 1023L) / 1023.0 - 0.5) * 1.65 + (variation - 0.5) * 0.25;
      var6 = var6.method_1029().method_1024((float)var7);
      return position.method_1019(var6.method_1021(12.0 + variation * 7.0)).method_1031(0.0, 3.0 + variation * 4.0, 0.0);
   }
}
