package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1799;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;

public final class tQ {
   public static final int EXTRA_SLOTS = 18;
   public static final int SPARKS = 4;
   private static final UUID[] IDS = new UUID[]{
      UUID.fromString("643b33aa-4f20-42b4-a500-0d0e230ec101"),
      UUID.fromString("643b33aa-4f20-42b4-a500-0d0e230ec102"),
      UUID.fromString("643b33aa-4f20-42b4-a500-0d0e230ec103")
   };
   public static final double AURA_RANGE = 8.0;
   public static final int AURA = 2;
   private static final class_1320[] ATTRIBUTES = new class_1320[]{class_5134.field_23716, class_5134.field_23721, class_5134.field_23724};
   public static final int GLINT = 1;
   public static final int ALL_EFFECTS = 7;

   public static void tick(GirlEntity girl) {
      syncAttributes(girl);
      if (girl.isLegendary() && girl.field_6012 % 20 == 0 && girl.method_37908() instanceof class_3218 var1) {
         for (class_3222 var3 : var1.method_18456()) {
            if (var3.method_5805() && !(var3.method_5858(girl) > 64.0)) {
               var3.method_6092(new class_1293(class_1294.field_5907, 60, 0, true, false, true));
               var3.method_6092(new class_1293(class_1294.field_5910, 60, 0, true, false, true));
            }
         }
      }
   }

   public static void syncAttributes(GirlEntity girl) {
      for (int var1 = 0; var1 < ATTRIBUTES.length; var1++) {
         class_1324 var2 = girl.method_5996(ATTRIBUTES[var1]);
         if (var2 != null) {
            class_1322 var3 = var2.method_6199(IDS[var1]);
            if (girl.isLegendary() && var3 == null) {
               var2.method_26837(new class_1322(IDS[var1], "legendary_upgrade", 1.0, class_1323.field_6331));
            } else if (!girl.isLegendary() && var3 != null) {
               var2.method_6200(IDS[var1]);
            }
         }
      }

      if (girl.method_6032() > girl.method_6063()) {
         girl.method_6033(girl.method_6063());
      }
   }

   private tQ() {
   }

   public static void releaseExtraSlots(GirlEntity girl) {
      tm var1 = girl.getBonfieInventory();
      int var2 = var1.isExpanded() ? 54 : 27;

      for (int var3 = var2; var3 < var2 + 18; var3++) {
         class_1799 var4 = var1.method_5438(var3);
         if (!var4.method_7960()) {
            var1.method_5447(var3, class_1799.field_8037);
            girl.addToInventoryOrDrop(var4);
         }
      }
   }
}
