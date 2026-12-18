package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class BK {
   static final int BUDGET_PER_TICK = 60000;
   static final Map<UUID, BJ> JOBS = new HashMap<>();

   public static boolean isScanning(class_3222 player) {
      return JOBS.containsKey(player.method_5667());
   }

   static void finish(MinecraftServer server, class_3222 player, BJ job) {
      BL var3 = BL.get(server);
      BI var4 = var3.layoutOf(player);
      var4.replaceRooms(job.scanner.rooms(), job.scanner.floors());
      var4.setScanSummary(job.scanner.summary());
      var3.touch();
      int var5 = var4.rooms().size();
      if (var5 == 0) {
         player.method_7353(class_2561.method_43471("bonfie.home.scan.empty"), false);
      } else {
         player.method_7353(class_2561.method_43469("bonfie.home.scan.done", new Object[]{var5, var4.floors().size()}), false);
         b.homeMarked(player);
      }

      Ev.sendHomeLayout(player, job.girlId, var4);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(BK::tick);
   }

   static void tick(MinecraftServer server) {
      if (!JOBS.isEmpty()) {
         Iterator<java.util.Map.Entry<java.util.UUID, BJ>> var1 = JOBS.entrySet().iterator();

         while (var1.hasNext()) {
            Entry<java.util.UUID, BJ> var2 = (Entry)var1.next();
            class_3222 var3 = server.method_3760().method_14602((UUID)var2.getKey());
            if (var3 == null) {
               var1.remove();
            } else {
               BJ var4 = (BJ)var2.getValue();
               boolean var5 = var4.scanner.step(60000);
               int var6 = (int)(var4.scanner.progress() * 100.0F);
               if (!var5 && var6 / 10 != var4.lastReported) {
                  var4.lastReported = var6 / 10;
                  var3.method_7353(class_2561.method_43469("bonfie.home.scan.progress", new Object[]{var6}), true);
               }

               if (var5) {
                  var1.remove();
                  finish(server, var3, var4);
               }
            }
         }
      }
   }

   public static void cancel(class_3222 player) {
      JOBS.remove(player.method_5667());
   }

   public static void start(class_3222 player, class_2338 a, class_2338 b, int girlId) {
      if (player.method_37908() instanceof class_3218 var4) {
         JOBS.put(player.method_5667(), new BJ(new BT(var4, a, b, player.method_24515()), var4, girlId));
         BL var7 = BL.get(player.method_5682());
         BI var6 = var7.layoutOf(player);
         var6.setBounds(a, b, player.method_24515(), var4.method_27983());
         var7.touch();
         player.method_7353(class_2561.method_43471("bonfie.home.scan.started"), false);
      }
   }

   BK() {
   }
}
