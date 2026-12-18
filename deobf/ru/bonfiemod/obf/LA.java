package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class LA {
   private static final int LINES = 4;
   private static final double NEAR = 6.0;
   private static final Object[][] SIGHTS = new Object[][]{{"cooling", 49, 45}, {"post", 9, 21}, {"processor", 32, 32}, {"memory", 12, 48}, {"board", 48, 14}};
   private static final Map<UUID, Set<String>> TOLD = new HashMap<>();

   public static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            if (LD.isInside(var2)) {
               class_3218 var3 = (class_3218)var2.method_37908();
               Set var4 = TOLD.computeIfAbsent(var2.method_5667(), k -> new HashSet<>());

               for (Object[] var8 : SIGHTS) {
                  String var9 = (String)var8[0];
                  if (!var4.contains(var9)) {
                     double var10 = ((Integer)var8[1]).intValue() + 0.5 - var2.method_23317();
                     double var12 = ((Integer)var8[2]).intValue() + 0.5 - var2.method_23321();
                     if (!(var10 * var10 + var12 * var12 > 36.0)) {
                        var4.add(var9);
                        LC.say(var3, var2, sightKey(var9), 4, 1.0F);
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private LA() {
   }

   private static String sightKey(String name) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.inner.near.">(name);
   }
}
