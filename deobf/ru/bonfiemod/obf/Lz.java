package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.Before;
import net.minecraft.class_1269;
import net.minecraft.class_1303;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3708;

public final class Lz {
   private static final Map<UUID, Long> told = new HashMap<>();

   private Lz() {
   }

   private static void explain(class_1657 player, String key) {
      if (player instanceof class_3222 var2) {
         long var3 = var2.method_37908().method_8510();
         Long var5 = told.get(var2.method_5667());
         if (var5 == null || var3 - var5 >= 40L) {
            told.put(var2.method_5667(), var3);
            var2.method_7353(class_2561.method_43471(key), true);
         }
      }
   }

   public static void register() {
      ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
         if (LD.isInner(world)) {
            if (!(entity instanceof class_1657)) {
               if (!(entity instanceof class_1542)) {
                  if (!(entity instanceof class_1303)) {
                     entity.method_31472();
                  }
               }
            }
         }
      });
      PlayerBlockBreakEvents.BEFORE.register((Before)(world, player, pos, state, entity) -> {
         if (!LD.isInside(player)) {
            return true;
         } else {
            explain(player, "bonfie.inner.rule.no_break");
            return false;
         }
      });
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (!LD.isInside(player)) {
            return class_1269.field_5811;
         } else {
            class_1799 var4 = player.method_5998(hand);
            if (!(var4.method_7909() instanceof class_1747)) {
               return class_1269.field_5811;
            } else {
               class_2248 var5 = world.method_8320(hit.method_17777()).method_26204();
               if (var5 instanceof br) {
                  return class_1269.field_5811;
               } else if (!(var5 instanceof class_2281) && !(var5 instanceof class_3708)) {
                  explain(player, "bonfie.inner.rule.no_place");
                  return class_1269.field_5814;
               } else {
                  return class_1269.field_5811;
               }
            }
         }
      });
   }
}
