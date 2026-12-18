package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents.Modify;
import net.minecraft.class_1792;
import net.minecraft.class_221;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_44;
import net.minecraft.class_55;
import net.minecraft.class_7923;
import net.minecraft.class_83;
import net.minecraft.class_1792.class_1793;

public final class Cs {
   public static final Map<String, class_1792> ALL = create();

   private Cs() {
   }

   public static void registerDrops() {
      LootTableEvents.MODIFY
         .register(
            (Modify)(resources, manager, id, table, source) -> {
               if (source.isBuiltin() && "minecraft".equals(id.method_12836())) {
                  String var6 = id.method_12832();

                  String var5 = switch (var6) {
                     case "entities/rabbit" -> "rabbit";
                     case "entities/fox" -> "fox";
                     case "entities/wolf" -> "wolf";
                     case "entities/cat" -> "cat";
                     case "entities/chicken" -> "chicken";
                     default -> null;
                  };
                  if (var5 != null) {
                     table.method_336(
                        class_55.method_347()
                           .method_352(class_44.method_32448(1.0F))
                           .method_356(class_221.method_939())
                           .method_351(
                              class_83.method_428(
                                 new class_2960(
                                    "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","girl_materials/">(var5)
                                 )
                              )
                           )
                     );
                  }
               }
            }
         );
   }

   private static Map<String, class_1792> create() {
      LinkedHashMap var0 = new LinkedHashMap();

      for (String var4 : new String[]{
         "rabbit_ears",
         "rabbit_tail",
         "fox_ears",
         "fox_tail",
         "wolf_ears",
         "wolf_tail",
         "cat_ears",
         "cat_tail",
         "chicken_beak",
         "chicken_crest",
         "bear_ears",
         "bear_tail",
         "puppet_mask",
         "heart_sensor",
         "golden_bear_ears",
         "eye_lamps",
         "malo_skull_mask",
         "tiger_ears",
         "tiger_tail"
      }) {
         var0.put(var4, (class_1792)class_2378.method_10230(class_7923.field_41178, new class_2960("bonfie", var4), new class_1792(new class_1793())));
      }

      return Collections.unmodifiableMap(var0);
   }
}
