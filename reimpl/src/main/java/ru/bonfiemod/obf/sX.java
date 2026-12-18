package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Unload;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_5321;
import net.minecraft.class_7924;

public final class sX {
   static final Map<class_1657, Integer> LAST_DAMAGE = new WeakHashMap<>();
   static final Set<GirlEntity> BONFIES = new HashSet<>();
   public static final class_5321<class_1937> PARADISE = class_5321.method_29179(class_7924.field_41223, new class_2960("bonfie", "paradise"));
   static final Map<class_1657, Map<class_1291, Integer>> ADMIN_TESTS = new WeakHashMap<>();

   public static void tickPlayer(class_3222 player) {
      if (player.method_5805() && !player.method_7325()) {
         if (!isAdminTest(player, sS.SOUL_PEACE)) {
            if (isPeacefulWorld(player.method_37908().method_27983())) {
               player.method_6092(new class_1293(sS.SOUL_PEACE, 220, 0, true, false, true));
            } else {
               player.method_6016(sS.SOUL_PEACE);
            }
         }

         if (!isAdminTest(player, sS.HEARTH_KEEPER)) {
            if (isAtBonfieHome(player)) {
               player.method_6092(new class_1293(sS.HEARTH_KEEPER, 200, 0, true, false, true));
            } else {
               player.method_6016(sS.HEARTH_KEEPER);
            }
         }
      }
   }

   public static void onDamaged(class_1657 player) {
      LAST_DAMAGE.put(player, player.field_6012);
   }

   public static boolean canFeelPeace(class_1657 player) {
      return isPeacefulWorld(player.method_37908().method_27983()) || isAdminTest(player, sS.SOUL_PEACE);
   }

   public static void startAdminTest(class_3222 player, class_1291 effect) {
      if (player.method_5687(2) && (effect == sS.RELAXED || effect == sS.SOUL_PEACE || effect == sS.HEARTH_KEEPER)) {
         if (effect != sS.RELAXED) {
            ADMIN_TESTS.computeIfAbsent(player, ignored -> new HashMap<>()).put(effect, player.field_6012 + 1200);
         }

         player.method_6092(new class_1293(effect, 1200, 0, false, false, true));
         player.method_7353(class_2561.method_43469("bonfie.admin.effects.test_started", new Object[]{effect.method_5560()}), false);
      }
   }

   public static boolean isAtBonfieHome(class_1657 player) {
      return player instanceof class_3222 var1 && HV.bonfieWith(var1) ? true : player.method_5682() != null && sO.get(player.method_5682()).contains(player);
   }

   static boolean isAdminTest(class_1657 player, class_1291 effect) {
      Map<net.minecraft.class_1291, java.lang.Integer> var2 = ADMIN_TESTS.get(player);
      if (var2 == null) {
         return false;
      } else {
         Integer var3 = (Integer)var2.get(effect);
         if (var3 != null && player.field_6012 < var3 && player.method_6059(effect) && player.method_5687(2)) {
            return true;
         } else {
            var2.remove(effect);
            if (var2.isEmpty()) {
               ADMIN_TESTS.remove(player);
            }

            return false;
         }
      }
   }

   public static boolean isResting(class_1657 player) {
      int var1 = Math.max(player.method_6117(), player.method_6083());
      return player.field_6012 - Math.max(var1, LAST_DAMAGE.getOrDefault(player, 0)) >= 200;
   }

   public static void register() {
      ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
         if (entity instanceof GirlEntity var2 && entity.method_5864() == tU.BONFIE) {
            BONFIES.add(var2);
            sO.get(world.method_8503()).remember(var2);
         }
      });
      ServerEntityEvents.ENTITY_UNLOAD.register((Unload)(entity, world) -> {
         BONFIES.remove(entity);
         if (entity.method_5864() == tU.BONFIE && entity.method_35049() != null && entity.method_35049().method_31486()) {
            sO.get(world.method_8503()).forget(entity.method_5667());
         }
      });
      ServerLivingEntityEvents.AFTER_DEATH.register((AfterDeath)(entity, source) -> {
         if (entity.method_5864() == tU.BONFIE && entity.method_5682() != null) {
            sO.get(entity.method_5682()).forget(entity.method_5667());
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         BONFIES.clear();
         LAST_DAMAGE.clear();
         ADMIN_TESTS.clear();
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (server.method_3780() % 20 == 0) {
            for (GirlEntity var2 : BONFIES) {
               sO.get(server).remember(var2);
            }

            for (class_3222 var4 : server.method_3760().method_14571()) {
               tickPlayer(var4);
            }
         }
      });
   }

   public static boolean hasHomeComfort(class_1657 player) {
      return player.method_6059(sS.HEARTH_KEEPER) && (isAtBonfieHome(player) || isAdminTest(player, sS.HEARTH_KEEPER));
   }

   public static boolean isPeacefulWorld(class_5321<class_1937> world) {
      return PARADISE.equals(world) || In.isVirtual(world);
   }

   public static float exhaustionMultiplier(class_1657 player) {
      float var1 = player.method_6059(sS.RELAXED) ? 0.7F : 1.0F;
      if (player.method_6059(sS.SOUL_PEACE) && canFeelPeace(player)) {
         var1 = Math.min(var1, 0.75F);
      }

      if (hasHomeComfort(player)) {
         var1 = Math.min(var1, 0.8F);
      }

      return var1;
   }

   sX() {
   }
}
