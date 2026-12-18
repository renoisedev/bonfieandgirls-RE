package ru.bonfiemod.obf;

import net.minecraft.class_2487;
import net.minecraft.class_2499;

public final class tC {
   public static final double BASE = 100.0;
   public static final String NBT_VERSION = "BonfieHealthBalance";
   public static final double FEXA_NETHERITE_BONUS = 25.0;
   private static final int VERSION = 1;
   public static final double FEXA_DIAMOND_BONUS = 15.0;
   public static final double SOFTWARE_BONUS = 12.5;
   public static final double UNIVERSAL_MODULE_BONUS = 15.0;
   public static final int CELESTIA_STATURE_BONUS = 50;

   public static class_2487 prepareRead(class_2487 source) {
      if (source.method_10550("BonfieHealthBalance") < 1 && source.method_10573("Attributes", 9)) {
         class_2487 var1 = source.method_10553();
         class_2499 var2 = var1.method_10554("Attributes", 10);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            class_2487 var4 = var2.method_10602(var3);
            String var5 = var4.method_10558("Name");
            if ("minecraft:generic.max_health".equals(var5) || "generic.max_health".equals(var5) || "generic.maxHealth".equals(var5)) {
               if (var4.method_10573("Base", 99)) {
                  var4.method_10549("Base", var4.method_10574("Base") * 0.5);
               }

               class_2499 var6 = var4.method_10554("Modifiers", 10);

               for (int var7 = 0; var7 < var6.size(); var7++) {
                  class_2487 var8 = var6.method_10602(var7);
                  if (var8.method_10550("Operation") == 0 && var8.method_10573("Amount", 99)) {
                     var8.method_10549("Amount", var8.method_10574("Amount") * 0.5);
                  }
               }
            }
         }

         if (var1.method_10573("Health", 99)) {
            var1.method_10548("Health", var1.method_10583("Health") * 0.5F);
         }

         writeVersion(var1);
         return var1;
      } else {
         return source;
      }
   }

   private tC() {
   }

   public static double base(String girlId) {
      return switch (girlId) {
         case "nyx", "vilma" -> 200.0;
         case "skelliga" -> 250.0;
         case "siera" -> 175.0;
         case "kaboom" -> 75.0;
         default -> 100.0;
      };
   }

   public static void writeVersion(class_2487 nbt) {
      nbt.method_10569("BonfieHealthBalance", 1);
   }
}
