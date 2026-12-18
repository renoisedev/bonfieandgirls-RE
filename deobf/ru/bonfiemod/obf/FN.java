package ru.bonfiemod.obf;

import net.minecraft.class_238;

public final class FN {
   private static final double RADIUS = Math.max(3.52828775, Math.hypot(2.99348524, Math.max(1.12276372, 2.04928353)));

   private static class_238 includeAt(class_238 box, double x, double y, double z) {
      return Double.isFinite(x) && Double.isFinite(y) && Double.isFinite(z)
         ? box.method_991(new class_238(x - RADIUS, y - Math.max(0.08, 0.1678856), z - RADIUS, x + RADIUS, y + Math.max(3.68827783, 3.37158842), z + RADIUS))
         : box;
   }

   public static class_238 include(
      class_238 physical, double x, double y, double z, double renderX, double renderY, double renderZ, double previousX, double previousY, double previousZ
   ) {
      class_238 var19 = includeAt(physical, x, y, z);
      var19 = includeAt(var19, renderX, renderY, renderZ);
      return includeAt(var19, previousX, previousY, previousZ);
   }

   private FN() {
   }
}
