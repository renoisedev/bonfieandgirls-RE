package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1542;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class Lt {
   private static final int ANY_GAP = 200;
   private static final int LITTER = 0;
   private static final int ANY = 4;
   private static final int STEP_GAP = 1200;
   private static final int LINES = 2;
   private static final int PARTS = 3;
   private static final Map<UUID, long[]> WHEN = new HashMap<>();
   private static final int LITTER_GAP = 900;
   private static final int BOARD = 1;
   private static final int RAM = 2;

   private static String mannerKey(String kind) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.inner.manners.">(kind);
   }

   public static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            if (LD.isInside(var2)) {
               class_3218 var3 = (class_3218)var2.method_37908();
               long var4 = var3.method_8510();
               long[] var6 = WHEN.computeIfAbsent(var2.method_5667(), k -> new long[]{-9999L, -9999L, -9999L, -9999L, -9999L});
               if (var4 - var6[4] >= 200L) {
                  class_2680 var7 = var3.method_8320(var2.method_24515().method_10074());
                  if (var7.method_27852(bs.RAM_STICK)) {
                     if (var4 - var6[2] >= 1200L) {
                        scold(var3, var2, "ram", var4, var6, 2);
                        continue;
                     }
                  } else if (var7.method_27852(bs.MOTHERBOARD_BLOCK)) {
                     if (var4 - var6[1] >= 1200L) {
                        scold(var3, var2, "board", var4, var6, 1);
                        continue;
                     }
                  } else if ((var7.method_27852(bs.TRANSISTOR) || var7.method_27852(bs.CAPACITOR)) && var4 - var6[3] >= 1200L) {
                     scold(var3, var2, "parts", var4, var6, 3);
                     continue;
                  }

                  if (var4 - var6[0] >= 900L && hasLitter(var3, var2)) {
                     scold(var3, var2, "litter", var4, var6, 0);
                  }
               }
            }
         }
      }
   }

   private Lt() {
   }

   private static void scold(class_3218 world, class_3222 player, String kind, long now, long[] when, int slot) {
      when[slot] = now;
      when[4] = now;
      LC.say(world, player, mannerKey(kind), 2, 0.7F);
   }

   private static boolean hasLitter(class_3218 world, class_3222 player) {
      class_238 var2 = player.method_5829().method_1009(12.0, 4.0, 12.0);
      return !world.method_8390(class_1542.class, var2, e -> true).isEmpty();
   }
}
