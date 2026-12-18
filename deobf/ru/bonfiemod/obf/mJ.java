package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_5250;

public final class mJ {
   private static class_2561 binding(String translationKey) {
      for (class_304 var4 : class_310.method_1551().field_1690.field_1839) {
         if (var4.method_1431().equals(translationKey)) {
            return var4.method_16007();
         }
      }

      return class_2561.method_43471(translationKey);
   }

   private mJ() {
   }

   public static class_5250 of(String key) {
      Object[] var1 = switch (key) {
         case "bonfie.guide.ride.k2" -> new Object[]{dw.runBoundKey()};
         case "bonfie.guide.ride.k3", "bonfie.guide.skelliga.mounted1" -> new Object[]{dw.bulletBoundKey()};
         case "bonfie.guide.ride.k4" -> new Object[]{dw.missileBoundKey()};
         case "bonfie.guide.ride.k5" -> new Object[]{binding("key.bonfie.ride_music"), binding("key.bonfie.ride_next_track")};
         case "bonfie.guide.ride.k6" -> new Object[]{binding("key.bonfie.ride_story")};
         case "bonfie.guide.ride.k7", "bonfie.guide.nyx.controls1" -> new Object[]{class_310.method_1551().field_1690.field_1903.method_16007()};
         case "bonfie.guide.nyx.breath_hold1" -> new Object[]{dw.bulletBoundKey(), dw.missileBoundKey()};
         case "bonfie.guide.nyx.controls2" -> new Object[]{oA.flightUpBoundKey(), oA.flightDownBoundKey(), oA.flightDescendBoundKey()};
         case "bonfie.guide.nyx.controls3" -> new Object[]{dw.runBoundKey()};
         case "bonfie.guide.nyx.dash1" -> new Object[]{oA.dashBoundKey()};
         case "bonfie.guide.contact.new_scenes" -> new Object[]{class_2561.method_43471("bonfie.request.fexa_scene1")};
         default -> new Object[0];
      };
      return class_2561.method_43469(key, var1);
   }
}
