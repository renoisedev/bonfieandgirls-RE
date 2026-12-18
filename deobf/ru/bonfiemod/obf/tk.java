package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;

public final class tk {
   private static void sendCompanionsHome(MinecraftServer server, class_3222 player) {
      for (class_3218 var3 : server.method_3738()) {
         for (GirlEntity var5 : var3.method_18198(class_5575.method_31795(GirlEntity.class), b -> b.method_5805() && b.method_6171(player))) {
            if (var5.sendHomeAndWait()) {
               var5.sayTo(player, "bonfie.home_guard.1");
            }
         }
      }
   }

   public static void register() {
      ServerLivingEntityEvents.AFTER_DEATH.register((AfterDeath)(entity, source) -> {
         if (entity instanceof class_3222 var2) {
            MinecraftServer var3 = var2.method_5682();
            if (var3 != null) {
               sendCompanionsHome(var3, var2);
            }
         }
      });
   }

   private tk() {
   }
}
