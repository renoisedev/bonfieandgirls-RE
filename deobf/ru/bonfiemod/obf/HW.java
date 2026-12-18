package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.class_1271;
import net.minecraft.class_1304;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class HW {
   private static final int POLL = 20;
   private static final Map<UUID, Map<String, Long>> FOOD_NEXT = new HashMap<>();
   private static final long FOOD_COOLDOWN = 6000L;
   private static final Map<UUID, Set<String>> SEEN = new HashMap<>();
   private static final float RABBIT_SADNESS = 5.0F;
   private static final double RANGE = 12.0;

   private static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            String var3 = gearTopic(var2);
            if (var3 != null) {
               GirlEntity var4 = nearestGirl(var2);
               if (var4 != null && var4.mayDisturb(var2)) {
                  Set var5 = SEEN.computeIfAbsent(var4.method_5667(), k -> new HashSet<>());
                  if (!var5.contains(var3) && Ix.itemReaction(var4, var2, var3)) {
                     var5.add(var3);
                  }
               }
            }
         }
      }
   }

   private static void ate(class_3222 player, String topic) {
      GirlEntity var2 = nearestGirl(player);
      if (var2 != null && var2.mayDisturb(player)) {
         Map var3 = FOOD_NEXT.computeIfAbsent(var2.method_5667(), k -> new HashMap<>());
         long var4 = player.method_5682().method_30002().method_8510();
         Long var6 = (Long)var3.get(topic);
         if (var6 == null || var4 >= var6) {
            if (Ix.itemReaction(var2, player, topic)) {
               var3.put(topic, var4 + 6000L);
               if ("food.rabbit".equals(topic) && "bonfie".equals(ci.girlId(var2))) {
                  Ed.decayMood(var2, 5.0F);
                  var2.updateFaceFromMood();
               }
            }
         }
      }
   }

   private HW() {
   }

   public static String topicOf(class_1792 item) {
      if (item == Jo.VIRTUAL_SWORD) {
         return "item.sword";
      } else if (item == Jo.VIRTUAL_PICKAXE || item == Jo.VIRTUAL_AXE || item == Jo.VIRTUAL_SHOVEL || item == Jo.VIRTUAL_HOE) {
         return "item.tool";
      } else if (item == Jo.VIRTUAL_HELMET || item == Jo.VIRTUAL_CHESTPLATE || item == Jo.VIRTUAL_LEGGINGS || item == Jo.VIRTUAL_BOOTS) {
         return "item.armor";
      } else if (item == Jo.PRISMATITE_INGOT || item == Jo.PRISM_SHARD) {
         return "item.ingot";
      } else if (item == VirtualFauna.CLOUD_STEP_CHARM) {
         return "item.charm";
      } else if (item == VirtualFauna.COOKED_DUCK || item == VirtualFauna.COOKED_CRAB || item == VirtualFauna.COOKED_SHRIMP) {
         return "food.cooked";
      } else if (item == VirtualFauna.RAW_DUCK || item == VirtualFauna.RAW_CRAB || item == VirtualFauna.RAW_SHRIMP || item == VirtualFauna.RAW_SHIMMER_SALMON) {
         return "food.raw";
      } else if (item == VirtualFauna.COOKED_SHIMMER_SALMON) {
         return "food.salmon";
      } else if (item == KA.PEAR) {
         return "food.pear";
      } else if (item == KA.GOLDEN_PEAR) {
         return "food.golden_pear";
      } else {
         return item != VirtualFauna.RAW_ROSE_RABBIT && item != VirtualFauna.COOKED_ROSE_RABBIT ? null : "food.rabbit";
      }
   }

   private static GirlEntity nearestGirl(class_3222 player) {
      GirlEntity var1 = null;
      double var2 = Double.MAX_VALUE;

      for (GirlEntity var5 : player.method_51469()
         .method_8390(GirlEntity.class, player.method_5829().method_1014(12.0), g -> g.method_5805() && player.method_5667().equals(g.method_6139()))) {
         double var6 = var5.method_5858(player);
         if (var6 < var2) {
            var2 = var6;
            var1 = var5;
         }
      }

      return var1;
   }

   private static String gearTopic(class_3222 player) {
      for (class_1304 var4 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         if ("item.armor".equals(topicOf(player.method_6118(var4).method_7909()))) {
            return "item.armor";
         }
      }

      String var5 = topicOf(player.method_6047().method_7909());
      return var5 != null && var5.startsWith("item.") ? var5 : null;
   }

   static void register() {
      ServerTickEvents.END_SERVER_TICK.register(HW::tick);
      UseItemCallback.EVENT
         .register(
            (UseItemCallback)(player, world, hand) -> {
               class_1799 var3 = player.method_5998(hand);
               if (!world.field_9236
                  && player instanceof class_3222 var4
                  && var3.method_7909().method_19264() != null
                  && player.method_7332(var3.method_7909().method_19264().method_19233())) {
                  String var5 = topicOf(var3.method_7909());
                  if (var5 != null && var5.startsWith("food.")) {
                     ate(var4, var5);
                  }
               }

               return class_1271.method_22430(var3);
            }
         );
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         SEEN.clear();
         FOOD_NEXT.clear();
      });
   }
}
