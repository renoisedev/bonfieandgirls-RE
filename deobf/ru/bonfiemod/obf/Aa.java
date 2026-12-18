package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public final class Aa {
   private static final double RADIUS = 14.0;
   private static final Map<GirlEntity, Integer> NEXT = new WeakHashMap<>();
   private static final int COOLDOWN = 1200;

   private Aa() {
   }

   public static void onContact(class_3222 player, GirlEntity touched) {
      if (touched != null && player != null && !touched.method_37908().field_9236) {
         class_238 var2 = touched.method_5829().method_1009(14.0, 8.0, 14.0);

         for (GirlEntity var5 : touched.method_37908()
            .method_8390(
               GirlEntity.class,
               var2,
               girl -> girl != touched && girl.method_5805() && girl.method_6171(player) && girl.allowsJealousy() && girl.jealousLines() != null
            )) {
            String[] var6 = var5.jealousLines();
            if (var6 != null && var6.length != 0 && var5.method_6057(player)) {
               int var7 = NEXT.getOrDefault(var5, 0);
               if (var5.field_6012 >= var7) {
                  NEXT.put(var5, var5.field_6012 + 1200);
                  var5.sayTo(player, class_2561.method_43471(var6[var5.method_6051().method_43048(var6.length)]));
               }
            }
         }
      }
   }
}
