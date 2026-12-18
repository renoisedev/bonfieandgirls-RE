package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1923;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3230;
import net.minecraft.class_5454;
import net.minecraft.server.MinecraftServer;

public final class Ey {
   private static final class_3230<class_1923> SUMMON = class_3230.method_20628("bonfie_summon", Comparator.comparingLong(class_1923::method_8324), 200);
   private static final int TICKET_LEVEL = 2;
   private static final List<Ex> pending = new ArrayList<>();
   private static final int TIMEOUT_TICKS = 100;

   public static boolean begin(class_3222 player, tD entry) {
      MinecraftServer var2 = player.method_5682();
      if (var2 == null) {
         return false;
      } else {
         class_3218 var3 = var2.method_3847(entry.world());
         if (var3 == null) {
            return false;
         } else {
            class_1923 var4 = new class_1923(entry.pos());
            var3.method_14178().method_17297(SUMMON, var4, 2, var4);
            pending.add(new Ex(player.method_5667(), entry.uuid(), entry.world(), var4));
            return true;
         }
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(Ey::tick);
   }

   public static void arrive(class_3222 player, GirlEntity girl) {
      girl.setFrozen(false);
      girl.method_24346(false);
      girl.method_6179(false);
      girl.method_5942().method_6340();
      GirlEntity var2 = girl;
      if (!(girl.method_37908() != player.method_37908() && player.method_37908() instanceof class_3218 var3)) {
         girl.method_20620(player.method_23317(), player.method_23318(), player.method_23321());
      } else if (FabricDimensions.teleport(girl, var3, new class_5454(player.method_19538(), class_243.field_1353, girl.method_36454(), girl.method_36455())) instanceof GirlEntity var5
         )
       {
         var2 = var5;
      }

      var2.sayTo(player, "bonfie.networking.39");
      var2.requestActionForced("wave");
   }

   private static void tick(MinecraftServer server) {
      if (!pending.isEmpty()) {
         Iterator var1 = pending.iterator();

         while (var1.hasNext()) {
            Ex var2 = (Ex)var1.next();
            class_3222 var3 = server.method_3760().method_14602(var2.player);
            if (var3 == null) {
               release(server, var2);
               var1.remove();
            } else {
               GirlEntity var4 = tE.findLoaded(server, var2.girl);
               if (var4 != null) {
                  arrive(var3, var4);
                  release(server, var2);
                  var1.remove();
               } else if (++var2.ticks >= 100) {
                  var3.method_7353(class_2561.method_43471("bonfie.remote.lost"), false);
                  tE.forget(server, var2.girl);
                  release(server, var2);
                  var1.remove();
               }
            }
         }
      }
   }

   private Ey() {
   }

   private static void release(MinecraftServer server, Ex p) {
      class_3218 var2 = server.method_3847(p.world);
      if (var2 != null) {
         var2.method_14178().method_17300(SUMMON, p.chunk, 2, p.chunk);
      }
   }
}
