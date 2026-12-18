package ru.bonfiemod.obf;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;

public final class KZ {
   private static final int REMOTE_PERIOD = 20;
   private static final Set<class_1299<?>> BOSSES = collectBosses();

   public static boolean evaluateRemote(MinecraftServer server, La e, class_3222 player) {
      KP var3 = KT.byAssetId(e.assetId, e.wishId);
      if (var3 == null) {
         return false;
      } else if (var3.kind() == KN.BRING || var3.target() == KO.BOSS || var3.target() == KO.RIDE_MUSIC) {
         return false;
      } else if (!KY.allMet(KY.conditions(var3, probeOf(server, e, player)))) {
         return false;
      } else {
         e.remoteDone = true;
         Lb.get(server).put(e);
         return true;
      }
   }

   private static void notifyGirls(class_1309 victim) {
      if (victim.method_37908() instanceof class_3218 var2) {
         MinecraftServer var3 = var2.method_8503();

         for (class_3218 var5 : var3.method_3738()) {
            for (GirlEntity var7 : var5.method_18198(class_5575.method_31795(GirlEntity.class), g -> g.method_5805() && g.getWishes().hasActiveWish())) {
               var7.getWishes().onDefeated(victim);
            }
         }
      }
   }

   public static KX probeOf(MinecraftServer server, La e, class_1657 player) {
      class_3218 var3 = e.homeWorldKey() == null ? null : server.method_3847(e.homeWorldKey());
      KW var4 = KY.layoutHome(server, e.owner);
      return new KX(
         null,
         player,
         e.home,
         var3,
         e.rideTicks,
         e.state == KQ.FULFILLED.ordinal() || e.remoteDone,
         var4 == null ? null : var4.centre(),
         var4 == null ? null : var4.world()
      );
   }

   private static void markLedgerBoss(class_1309 victim) {
      if (victim.method_37908() instanceof class_3218 var1) {
         MinecraftServer var9 = var1.method_8503();
         Lb var3 = Lb.get(var9);

         for (class_3222 var5 : var9.method_3760().method_14571()) {
            if (var5.method_37908() == victim.method_37908() && !(var5.method_5858(victim) > 4096.0)) {
               for (La var7 : var3.ofOwner(var5.method_5667())) {
                  if (var7.state == KQ.ACTIVE.ordinal() && !var7.remoteDone && findGirl(var9, var7.girl) == null) {
                     KP var8 = KT.byAssetId(var7.assetId, var7.wishId);
                     if (var8 != null && var8.boss() == victim.method_5864()) {
                        var7.remoteDone = true;
                        var3.put(var7);
                        var5.method_7353(class_2561.method_43469("bonfie.quest.remote_done", new Object[]{var7.name()}), true);
                     }
                  }
               }
            }
         }
      }
   }

   private static Set<class_1299<?>> collectBosses() {
      HashSet var0 = new HashSet();

      for (List var2 : KT.all()) {
         for (KP var4 : var2) {
            if (var4.boss() != null) {
               var0.add(var4.boss());
            }
         }
      }

      return Set.copyOf(var0);
   }

   public static GirlEntity findGirl(MinecraftServer server, UUID id) {
      for (class_3218 var3 : server.method_3738()) {
         if (var3.method_14190(id) instanceof GirlEntity var4 && var4.method_5805()) {
            return var4;
         }
      }

      return null;
   }

   private KZ() {
   }

   public static void register() {
      ServerLivingEntityEvents.AFTER_DEATH.register((AfterDeath)(entity, source) -> {
         if (BOSSES.contains(entity.method_5864())) {
            notifyGirls(entity);
            markLedgerBoss(entity);
         }
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (server.method_3780() % 20 == 0) {
            checkRemote(server);
         }
      });
   }

   private static void checkRemote(MinecraftServer server) {
      Lb var1 = Lb.get(server);

      for (class_3222 var3 : server.method_3760().method_14571()) {
         for (La var5 : var1.ofOwner(var3.method_5667())) {
            if (var5.state == KQ.ACTIVE.ordinal() && !var5.remoteDone && findGirl(server, var5.girl) == null && evaluateRemote(server, var5, var3)) {
               var3.method_7353(class_2561.method_43469("bonfie.quest.remote_done", new Object[]{var5.name()}), true);
            }
         }
      }
   }
}
