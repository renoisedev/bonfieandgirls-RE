package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import net.minecraft.server.MinecraftServer;

public final class bU {
   private static final Map<MinecraftServer, bT> CACHE = new WeakHashMap<>();

   public static bT generate(long seed, long day) {
      Random var4 = new Random(seed ^ Long.rotateLeft(day * -7046029254386353131L, 23) ^ 370581064011L);
      ArrayList var5 = new ArrayList();

      for (bR var7 : bS.all()) {
         if (!var7.hidden()) {
            var5.add(var7);
         }
      }

      Collections.shuffle(var5, var4);
      LinkedHashMap var8 = new LinkedHashMap();

      for (int var9 = 0; var9 < Math.min(5, var5.size()); var9++) {
         var8.put(((bR)var5.get(var9)).id(), 15 + var4.nextInt(46));
      }

      return new bT(day, var8);
   }

   public static int discountedPrice(int base, int percent) {
      return Math.max(1, (base * (100 - Math.max(0, Math.min(60, percent))) + 99) / 100);
   }

   public static bT current(MinecraftServer server) {
      long var1 = Math.floorDiv(server.method_30002().method_8532(), 24000L);
      bT var3 = CACHE.get(server);
      if (var3 == null || var3.day() != var1) {
         var3 = generate(server.method_30002().method_8412(), var1);
         CACHE.put(server, var3);
      }

      return var3;
   }

   private bU() {
   }
}
