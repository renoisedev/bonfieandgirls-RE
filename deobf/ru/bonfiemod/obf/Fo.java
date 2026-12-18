package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.StartSleeping;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.After;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1794;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.profile.PlayerAction;

public final class Fo {
   private static final int THROTTLE_TICKS = 600;
   private static final int MINE_DEPTH = 45;
   private static final double WITNESS_RANGE = 24.0;
   private static final Map<UUID, Map<PlayerAction, Long>> LAST = new HashMap<>();

   private static PlayerAction breakingIs(class_1937 world, class_2680 state, class_2338 pos) {
      class_2248 var3 = state.method_26204();
      if (xq.isOre(state)) {
         return PlayerAction.MINE;
      } else if (var3 instanceof class_2302) {
         return PlayerAction.FARM;
      } else {
         return pos.method_10264() < 45 && state.method_26212(world, pos) ? PlayerAction.MINE : null;
      }
   }

   private Fo() {
   }

   private static PlayerAction usingIs(class_1799 stack) {
      if (stack.method_7960()) {
         return null;
      } else if (stack.method_7909() instanceof class_1794) {
         return PlayerAction.FARM;
      } else if (stack.method_31574(class_1802.field_8324)
         || stack.method_31574(class_1802.field_8317)
         || stack.method_31574(class_1802.field_8179)
         || stack.method_31574(class_1802.field_8567)
         || stack.method_31574(class_1802.field_8309)) {
         return PlayerAction.FARM;
      } else {
         return stack.method_7909() instanceof class_1747 ? PlayerAction.BUILD : null;
      }
   }

   public static void onAdventure(GirlEntity girl) {
      if (girl.method_35057() instanceof class_1657 var1) {
         recordFor(girl, var1, PlayerAction.ADVENTURE);
      }
   }

   public static void record(class_1657 player, PlayerAction action) {
      if (player instanceof class_3222 var2) {
         if (var2.method_5682() != null) {
            if (ready(var2, action)) {
               if (var2.method_37908() instanceof class_3218 var3) {
                  for (GirlEntity var5 : var3.method_8390(
                     GirlEntity.class, var2.method_5829().method_1014(24.0), g -> g.method_5805() && g.method_6181() && g.method_6171(var2)
                  )) {
                     var5.getProfile().record(action);
                  }
               }
            }
         }
      }
   }

   public static void register() {
      PlayerBlockBreakEvents.AFTER.register((After)(world, player, pos, state, blockEntity) -> {
         if (!world.field_9236) {
            PlayerAction var5 = breakingIs(world, state, pos);
            if (var5 != null) {
               record(player, var5);
            }
         }
      });
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (!world.field_9236 && hand == class_1268.field_5808) {
            class_1799 var4 = player.method_5998(hand);
            PlayerAction var5 = usingIs(var4);
            if (var5 != null) {
               record(player, var5);
            }

            return class_1269.field_5811;
         } else {
            return class_1269.field_5811;
         }
      });
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(player, world, hand, entity, hitResult) -> {
         if (world.field_9236) {
            return class_1269.field_5811;
         } else {
            if (entity instanceof class_1569) {
               record(player, PlayerAction.COMBAT);
            }

            return class_1269.field_5811;
         }
      });
      EntitySleepEvents.START_SLEEPING.register((StartSleeping)(entity, pos) -> {
         if (entity instanceof class_3222 var2) {
            record(var2, PlayerAction.REST);
         }
      });
      ServerLivingEntityEvents.AFTER_DEATH.register((AfterDeath)(entity, source) -> {
         if (entity instanceof class_1569) {
            if (source.method_5529() instanceof class_3222 var2) {
               record(var2, PlayerAction.COMBAT);
            }
         }
      });
   }

   private static boolean ready(class_3222 player, PlayerAction action) {
      long var2 = player.method_5682().method_3780();
      Map var4 = LAST.computeIfAbsent(player.method_5667(), k -> new EnumMap<>(PlayerAction.class));
      Long var5 = (Long)var4.get(action);
      if (var5 != null && var2 - var5 < 600L) {
         return false;
      } else {
         var4.put(action, var2);
         return true;
      }
   }

   public static void onNewBiome(GirlEntity girl) {
      if (girl.method_35057() instanceof class_1657 var1) {
         recordFor(girl, var1, PlayerAction.EXPLORE);
      }
   }

   public static void forgetPlayer(UUID playerId) {
      LAST.remove(playerId);
   }

   public static void recordFor(GirlEntity girl, class_1657 player, PlayerAction action) {
      if (player instanceof class_3222 var3) {
         if (var3.method_5682() != null) {
            if (ready(var3, action)) {
               girl.getProfile().record(action);
            }
         }
      }
   }
}
