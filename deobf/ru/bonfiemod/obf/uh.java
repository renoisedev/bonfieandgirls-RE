package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_3218;
import net.minecraft.class_5321;

public final class uh {
   private static final long MIN_SKIP = 20L;
   private static final Map<class_5321<class_1937>, Long> LAST_TIME = new HashMap<>();

   public static void register() {
      ServerTickEvents.END_WORLD_TICK.register(uh::tick);
   }

   private static void tick(class_3218 world) {
      long var1 = world.method_8532();
      Long var3 = LAST_TIME.put(world.method_27983(), var1);
      if (var3 != null) {
         long var4 = var1 - var3 - 1L;
         if (var4 >= 20L) {
            for (class_1297 var7 : world.method_27909()) {
               if (var7 instanceof GirlEntity var8 && !var8.method_31481()) {
                  var8.onTimeSkipped(var4);
               }
            }
         }
      }
   }

   private uh() {
   }
}
