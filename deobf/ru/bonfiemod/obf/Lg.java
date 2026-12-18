package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.Before;
import net.minecraft.class_1269;
import net.minecraft.class_1303;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1747;
import net.minecraft.class_1755;
import net.minecraft.class_1778;
import net.minecraft.class_1786;
import net.minecraft.class_1792;
import net.minecraft.class_1794;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1820;
import net.minecraft.class_1821;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public final class Lg {
   private static final Map<UUID, Long> told = new HashMap<>();

   public static void register() {
      ServerEntityEvents.ENTITY_LOAD
         .register(
            (Load)(entity, world) -> {
               if (Lj.isBody(world)) {
                  if (!(entity instanceof class_1657)
                     && !(entity instanceof class_1542)
                     && !(entity instanceof class_1303)
                     && !(entity instanceof tW)
                     && !(entity instanceof tJ)) {
                     entity.method_31472();
                  }
               }
            }
         );
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(player, world, hand, entity, hitResult) -> {
         if (!(entity instanceof tW) && !(entity instanceof tJ)) {
            return class_1269.field_5811;
         } else {
            if (!world.field_9236 && player instanceof class_3222 var5) {
               explain(var5, "bonfie.body.nanobot.protected");
            }

            return class_1269.field_5814;
         }
      });
      PlayerBlockBreakEvents.BEFORE.register((Before)(world, player, pos, state, entity) -> {
         if (player instanceof class_3222 var5 && Lj.isInside(var5)) {
            explain(var5, "bonfie.body.rule.no_break");
            return false;
         } else {
            return true;
         }
      });
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (player instanceof class_3222 var4 && Lj.isInside(var4)) {
            class_1799 var5 = player.method_5998(hand);
            if (!changesBody(var5.method_7909())) {
               return class_1269.field_5811;
            } else if (world.method_8320(hit.method_17777()).method_26204() instanceof aO) {
               return class_1269.field_5811;
            } else {
               explain(var4, "bonfie.body.rule.no_place");
               return class_1269.field_5814;
            }
         } else {
            return class_1269.field_5811;
         }
      });
   }

   private static void explain(class_3222 player, String key) {
      long var2 = player.method_37908().method_8510();
      Long var4 = told.get(player.method_5667());
      if (var4 == null || var2 - var4 >= 40L) {
         told.put(player.method_5667(), var2);
         player.method_7353(class_2561.method_43471(key), true);
      }
   }

   private static boolean changesBody(class_1792 item) {
      return item instanceof class_1747
         || item instanceof class_1755
         || item instanceof class_1786
         || item instanceof class_1778
         || item instanceof class_1743
         || item instanceof class_1794
         || item instanceof class_1821
         || item instanceof class_1820
         || item == class_1802.field_20414;
   }

   private Lg() {
   }
}
