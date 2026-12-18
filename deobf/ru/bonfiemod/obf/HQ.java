package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.class_1269;
import net.minecraft.class_2246;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2588;
import net.minecraft.class_2621;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5281;
import net.minecraft.class_5819;

public final class HQ {
   public static final long REFILL_TICKS = 24000L;

   public static HP kindOf(class_2586 be) {
      if (!(be instanceof class_2621 var1 && var1.method_5797() != null)) {
         return null;
      } else {
         return var1.method_5797().method_10851() instanceof class_2588 var2 ? HP.byKey(var2.method_11022()) : null;
      }
   }

   static void refill(class_3218 world, class_2338 pos, class_2621 chest, HP kind) {
      Ir var4 = Ir.get(world.method_8503());
      Iq var5 = var4.space(In.girlOf(world));
      if (var5 != null) {
         long var6 = world.method_8503().method_30002().method_8510();
         Long var8 = var5.chests.get(pos.method_10063());
         if (var8 == null) {
            var5.chests.put(pos.method_10063(), var6 + 24000L);
            var4.method_80();
         } else if (var6 >= var8) {
            chest.method_11285(kind.loot, world.method_8409().method_43055());
            var5.chests.put(pos.method_10063(), var6 + 24000L);
            var4.method_80();
         }
      }
   }

   private HQ() {
   }

   public static void place(class_5281 world, class_2338 pos, class_2350 facing, HP kind, class_5819 random) {
      world.method_8652(pos, (class_2680)class_2246.field_10034.method_9564().method_11657(class_2281.field_10768, facing), 2);
      if (world.method_8321(pos) instanceof class_2621 var5) {
         var5.method_11285(kind.loot, random.method_43055());
         var5.method_17488(class_2561.method_43471(kind.nameKey));
      }
   }

   static void register() {
      UseBlockCallback.EVENT.register((UseBlockCallback)(player, world, hand, hit) -> {
         if (world instanceof class_3218 var4 && In.isVirtual(world)) {
            class_2338 var5 = hit.method_17777();
            class_2586 var6 = world.method_8321(var5);
            HP var7 = kindOf(var6);
            if (var7 != null && player instanceof class_3222 var8) {
               b.virtualChest(var8);
            }

            if (var7 != null) {
               refill(var4, var5, (class_2621)var6, var7);
            }

            return class_1269.field_5811;
         } else {
            return class_1269.field_5811;
         }
      });
   }
}
