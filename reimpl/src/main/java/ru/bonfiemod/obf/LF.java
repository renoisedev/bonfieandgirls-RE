package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_5321;
import net.minecraft.class_5454;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import ru.bonfiemod.obf.CH;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.LA;
import ru.bonfiemod.obf.LD;
import ru.bonfiemod.obf.LE;
import ru.bonfiemod.obf.LG;
import ru.bonfiemod.obf.LH;
import ru.bonfiemod.obf.Lo;
import ru.bonfiemod.obf.Lr;
import ru.bonfiemod.obf.Ls;
import ru.bonfiemod.obf.Lt;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.tE;
import ru.bonfiemod.obf.tw;

public final class LF {
   static final Map<UUID, LE> holds = new HashMap<>();

   public static boolean enter(class_3222 player, GirlEntity girl, boolean force) {
      MinecraftServer var3 = player.method_5682();
      if (var3 == null) {
         return false;
      } else if (girl.isBeyondRepair()) {
         player.method_7353(class_2561.method_43469("bonfie.dimensions.sealed", new Object[]{girl.girlDisplayName()}), false);
         return false;
      } else if (!force && !girl.getDurabilityComponent().allowsInnerWorld()) {
         player.method_7353(class_2561.method_43469("bonfie.durability.too_healthy", new Object[]{girl.girlDisplayName(), 30}), false);
         return false;
      } else {
         class_243 var4 = girl.method_19538();
         class_5321<net.minecraft.class_1937> var5 = player.method_37908().method_27983();
         if (!LD.enter(player, girl)) {
            player.method_7353(class_2561.method_43471("bonfie.durability.no_world"), false);
            return false;
         } else {
            LH.get(var3).remember(player.method_5667(), new LG(var5, var4, girl.method_5667()));
            girl.setWaitingInPlace(true);
            girl.markInteraction();
            Lr.syncWithGirl(girl);
            say(girl, player, "enter");
            return true;
         }
      }
   }

   LF() {
   }

   static void tick(MinecraftServer server) {
      tickHolds(server);
      tickExit(server);
      tickRoomExists(server);
      Lo.tick(server);
      Lr.tick(server);
      Lt.tick(server);
      LA.tick(server);
      Ls.tick(server);
   }

   static void say(GirlEntity girlEntity, class_3222 class_32222, String string) {
        String callSite = ("bonfie.durability." + ((String)string) + "." + (ci.girlId(girlEntity)) + ".");
        String callSite2 = ("durability/" + ((String)string));
        String string2 = co.pick(girlEntity, (String)((Object)callSite2), new String[]{(((String)((Object)callSite)) + "1"), (((String)((Object)callSite)) + "2")});
        girlEntity.sayTo((class_1657)class_32222, string2, SpeechPriority.RESPONSE, (String)((Object)callSite2));
    }

   static void tickRoomExists(MinecraftServer server) {
      if (server.method_3780() % 40 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            if (LD.isInside(var2)) {
               LD.ensureBuiltFor((class_3218)var2.method_37908());
            }
         }
      }
   }

   static void damageWrench(class_3222 player) {
      if (!player.method_31549().field_7477) {
         for (class_1268 var4 : class_1268.values()) {
            class_1799 var5 = player.method_5998(var4);
            if (var5.method_31574(CH.WRENCH)) {
               var5.method_7956(1, player, p -> p.method_20236(var4));
               return;
            }
         }
      }
   }

   static void leave(MinecraftServer server, class_3222 player, LG back) {
      class_3218 var3 = server.method_3847(back.world());
      if (var3 == null) {
         var3 = server.method_30002();
      }

      FabricDimensions.teleport(player, var3, new class_5454(back.pos(), class_243.field_1353, player.method_36454(), player.method_36455()));
      release(server, back.girl());
   }

   static void tickHolds(MinecraftServer server) {
      if (!holds.isEmpty()) {
         holds.entrySet().removeIf(e -> {
            class_3222 var2 = server.method_3760().method_14602(e.getKey());
            if (var2 == null) {
               return true;
            } else {
               LE var3 = e.getValue();
               GirlEntity var4 = tE.findLoaded(server, var3.girl);
               if (var4 != null && var4.method_5805()) {
                  boolean var5 = var2.method_6115() && var2.method_5998(var3.hand).method_31574(CH.WRENCH);
                  if (!var5) {
                     surfaceRepair(var2, var4);
                     return true;
                  } else if (++var3.ticks < 60) {
                     return false;
                  } else {
                     var2.method_6021();
                     enter(var2, var4);
                     return true;
                  }
               } else {
                  return true;
               }
            }
         });
      }
   }

   static void surfaceRepair(class_3222 player, GirlEntity girl) {
      if (!girl.refuseRepair(player)) {
         tw var2 = girl.getDurabilityComponent();
         if (girl.getDurability() >= 100) {
            girl.sayTo(player, class_2561.method_43469("bonfie.durability.perfect", new Object[]{girl.girlDisplayName()}));
         } else if (!var2.allowsSurfaceRepair()) {
            player.method_7353(class_2561.method_43469(var2.surfaceRefusalKey(), new Object[]{girl.girlDisplayName()}), false);
         } else {
            int var3 = var2.repair(5);
            damageWrench(player);
            girl.markInteraction();
            girl.method_5783(class_3417.field_14559, 0.5F, 1.6F);
            girl.requestAction("nod_smile");
            player.method_7353(class_2561.method_43469("bonfie.durability.repaired", new Object[]{girl.girlDisplayName(), var3, girl.getDurability()}), true);
         }
      }
   }

   static void enter(class_3222 player, GirlEntity girl) {
      enter(player, girl, false);
   }

   static void tickExit(MinecraftServer server) {
      if (server.method_3780() % 10 == 0) {
         LH var1 = LH.get(server);

         for (class_3222 var3 : server.method_3760().method_14571()) {
            LG var4 = var1.forPlayer(var3.method_5667());
            if (!LD.isInside(var3)) {
               if (var4 != null) {
                  release(server, var4.girl());
                  var1.forget(var3.method_5667());
               }
            } else if (LD.inExitPortal(var3)) {
               if (var4 == null) {
                  leaveToSafeSpawn(server, var3);
               } else {
                  leave(server, var3, var4);
                  var1.forget(var3.method_5667());
               }
            }
         }
      }
   }

   static void release(MinecraftServer server, UUID girlId) {
      GirlEntity var2 = tE.findLoaded(server, girlId);
      if (var2 != null) {
         var2.setWaitingInPlace(false);
      }
   }

   public static void beginHold(class_1657 player, GirlEntity girl, class_1268 hand) {
      if (player instanceof class_3222 var3) {
         holds.put(var3.method_5667(), new LE(girl.method_5667(), hand));
      }
   }

   static void leaveToSafeSpawn(MinecraftServer server, class_3222 player) {
      class_3218 var2 = (class_3218)player.method_37908();
      GirlEntity var3 = Lr.findGirlOf(var2);
      class_3218 var4 = server.method_30002();
      FabricDimensions.teleport(
         player, var4, new class_5454(var4.method_43126().method_46558(), class_243.field_1353, player.method_36454(), player.method_36455())
      );
      if (var3 != null) {
         var3.setWaitingInPlace(false);
      }

      player.method_7353(class_2561.method_43471("bonfie.durability.return_recovered"), false);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(LF::tick);
   }
}
