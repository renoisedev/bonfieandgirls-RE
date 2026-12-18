package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_3218;
import net.minecraft.class_3222;

public final class sM {
   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            if (var2.method_6059(CI.HAPPINESS) && var2.method_37908() instanceof class_3218 var3) {
               CA.spawnHearts(var3, var2);
            }
         }
      });
   }

   private sM() {
   }
}
