package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_2561.class_2562;

public final class Co {
   private static boolean registered;
   private static final Map<String, Cf> ITEMS = new LinkedHashMap<>();

   public static void register() {
      if (!registered) {
         registered = true;

         for (String var1 : uo.girls()) {
            Cf var2 = (Cf)class_2378.method_10230(
               class_7923.field_41178,
               new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","abilities_">(var1)),
               new Cf(var1)
            );
            ITEMS.put(var1, var2);
         }

         ItemGroupEvents.modifyEntriesEvent(CH.PARTS_KEY).register((ModifyEntries)entries -> ITEMS.forEach((girl, item) -> {
            if (uo.available(girl)) {
               entries.method_45421(item);
            }
         }));
      }
   }

   public static class_1799 bound(GirlEntity girl) {
      class_1792 var1 = get(girl.girlAssetId());
      if (var1 != null && girl.method_6139() != null) {
         class_1799 var2 = new class_1799(var1);
         var2.method_7948().method_25927("Girl", girl.method_5667());
         var2.method_7948().method_25927("Owner", girl.method_6139());
         var2.method_7948().method_10582("GirlName", class_2562.method_10867(girl.girlDisplayName()));
         return var2;
      } else {
         return class_1799.field_8037;
      }
   }

   private Co() {
   }

   public static class_1792 get(String girl) {
      return ITEMS.get(girl);
   }
}
