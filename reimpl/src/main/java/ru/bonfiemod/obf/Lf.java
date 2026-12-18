package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;

public final class Lf {
   public static final int LIMIT_PER_KIND = 10;
   static final Map<class_2960, Long> NEXT_REFRESH = new ConcurrentHashMap<>();
   public static final long REFRESH_MILLIS = 60000L;

   public static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         LinkedHashSet<net.minecraft.class_3218> var1 = new LinkedHashSet();

         for (class_3222 var3 : server.method_3760().method_14571()) {
            if (Lj.isInside(var3)) {
               var1.add((class_3218)var3.method_37908());
            }
         }

         long var7 = System.currentTimeMillis();

         for (class_3218 var5 : var1) {
            class_2960 var6 = var5.method_27983().method_29177();
            if (var7 >= NEXT_REFRESH.getOrDefault(var6, 0L)) {
               replaceSwarm(var5);
               NEXT_REFRESH.put(var6, var7 + 60000L);
            }
         }
      }
   }

   static void replaceSwarm(class_3218 world) {
      ArrayList<net.minecraft.class_1297> var1 = new ArrayList();

      for (class_1297 var3 : world.method_27909()) {
         if (var3 instanceof tW || var3 instanceof tJ) {
            var1.add(var3);
         }
      }

      var1.forEach(class_1297::method_31472);
      class_5819 var5 = world.method_8409();
      int var6 = 6 + var5.method_43048(5);
      int var4 = 6 + var5.method_43048(5);
      spawnFlying(world, var6);
      spawnGround(world, var4);
   }

   static void spawnFlying(class_3218 world, int wanted) {
      class_5819 var2 = world.method_8409();
      int var3 = 0;

      for (int var4 = 0; var4 < wanted * 24 && var3 < wanted; var4++) {
         int var5 = var2.method_43048(Lj.FLOOR_LEVELS.length);
         int var6 = -48 + Lj.FLOOR_LEVELS[var5] + 2 + var2.method_43048(4);
         int var7 = 2 + var2.method_43048(30);
         int var8 = 3 + var2.method_43048(57);
         class_2338 var9 = new class_2338(var7, var6, var8);
         if (world.method_8320(var9).method_26215() && world.method_8320(var9.method_10084()).method_26215()) {
            tW var10 = (tW)tU.NANO_BOT.method_5883(world);
            if (var10 == null) {
               return;
            }

            var10.method_5808(var7 + 0.5, var6 + 0.25, var8 + 0.5, var2.method_43057() * 360.0F, 0.0F);
            world.method_8649(var10);
            var3++;
         }
      }
   }

   static void spawnGround(class_3218 world, int wanted) {
      class_5819 var2 = world.method_8409();
      int var3 = 0;

      for (int var4 = 0; var4 < wanted * 32 && var3 < wanted; var4++) {
         int var5 = var2.method_43048(Lj.FLOOR_LEVELS.length);
         int var6 = -48 + Lj.FLOOR_LEVELS[var5];
         int var7 = 2 + var2.method_43048(30);
         int var8 = 3 + var2.method_43048(57);
         class_2338 var9 = new class_2338(var7, var6, var8);
         if (world.method_8320(var9).method_26215()
            && world.method_8320(var9.method_10084()).method_26215()
            && world.method_8320(var9.method_10074()).method_26212(world, var9.method_10074())) {
            tJ var10 = (tJ)tU.GROUND_NANO_BOT.method_5883(world);
            if (var10 == null) {
               return;
            }

            var10.method_5808(var7 + 0.5, var6, var8 + 0.5, var2.method_43057() * 360.0F, 0.0F);
            world.method_8649(var10);
            var3++;
         }
      }
   }

   Lf() {
   }
}
