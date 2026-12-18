package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDamage;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.After;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.Before;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1755;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_7923;
import net.minecraft.class_8111;

public final class Ii {
   private static boolean allowsDamage(class_3222 player, class_1282 source) {
      if (!source.method_49708(class_8111.field_42345)
         && !source.method_49708(class_8111.field_42342)
         && !source.method_49708(class_8111.field_42346)
         && !source.method_49708(class_8111.field_42340)) {
         class_1297 var2 = source.method_5529();
         if (var2 instanceof class_1569) {
            return false;
         } else {
            return var2 instanceof class_1657 var3 && var3 != player ? HY.allows(player.method_37908(), Ib.ALLOW_PVP) : true;
         }
      } else {
         return false;
      }
   }

   public static void register() {
      PlayerBlockBreakEvents.BEFORE.register((Before)(world, player, pos, state, blockEntity) -> {
         if (!In.isVirtual(world)) {
            return true;
         } else if (Id.isStructure(pos) || state.method_27852(HS.PORTAL) || state.method_27852(HS.TERMINAL)) {
            refuse(player, "bonfie.virtual.rule.portal");
            return false;
         } else if (player.method_7337()) {
            return true;
         } else if (HY.allows(world, Ib.ALLOW_BREAK)) {
            return true;
         } else {
            refuse(player, "bonfie.virtual.rule.no_break");
            return false;
         }
      });
      PlayerBlockBreakEvents.AFTER
         .register(
            (After)(world, player, pos, state, blockEntity) -> {
               if (In.isVirtual(world) && !world.field_9236 && HY.allows(world, Ib.ORE_REGROWTH)) {
                  IB.oreMined(world, pos, state);
                  if (player instanceof class_3222 var5 && class_7923.field_41175.method_10221(state.method_26204()).method_12832().endsWith("_ore")) {
                     Ix.oreMined(var5);
                  }
               }

               if (In.isVirtual(world)
                  && !world.field_9236
                  && player instanceof class_3222 var6
                  && class_7923.field_41175.method_10221(state.method_26204()).method_12832().endsWith("_ore")) {
                  b.virtualOre(var6, state);
               }
            }
         );
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (!In.isVirtual(world) || player.method_7337()) {
            return class_1269.field_5811;
         } else if (HY.allows(world, Ib.ALLOW_PLACE)) {
            return class_1269.field_5811;
         } else {
            class_1799 var4 = player.method_5998(hand);
            if (!(var4.method_7909() instanceof class_1747) && !(var4.method_7909() instanceof class_1755)) {
               return class_1269.field_5811;
            } else {
               if (!world.field_9236) {
                  refuse(player, "bonfie.virtual.rule.no_place");
               }

               return class_1269.field_5814;
            }
         }
      });
      ServerLivingEntityEvents.ALLOW_DAMAGE
         .register(
            (AllowDamage)(entity, source, amount) -> !(entity instanceof class_3222 var3 && In.isVirtual(var3.method_37908()) && !allowsDamage(var3, source))
         );
   }

   private static void refuse(class_1657 player, String key) {
      player.method_7353(class_2561.method_43471(key), true);
   }

   public static boolean keepInventory(class_1937 world) {
      return In.isVirtual(world) && HY.allows(world, Ib.KEEP_INVENTORY);
   }

   private Ii() {
   }
}
