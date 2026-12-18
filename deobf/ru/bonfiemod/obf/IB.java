package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2488;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3481;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;
import net.minecraft.server.MinecraftServer;

public final class IB {
   private static boolean loaded;

   public static void force(MinecraftServer server, String girl, Iz weather) {
      Ir var3 = Ir.get(server);
      Iq var4 = var3.space(girl);
      if (var4 != null && weather != null) {
         long var5 = server.method_30002().method_8510();
         long var7 = var4.settings.cycleMinutes() * 1200L;
         var4.forcedUntil = var5 + var7;
         if (var4.settings.cycling()) {
            var4.weatherUntil = var5 + var7;
         }

         var4.weather = weather;
         var3.method_80();
         changed(server, girl);
      }
   }

   private static Jt pick(class_5819 random, Jt old, int y) {
      Jt[] var3 = Jt.values();
      int[] var4 = new int[var3.length];
      int var5 = 0;

      for (int var6 = 0; var6 < var3.length; var6++) {
         Jt var7 = var3[var6];
         if (var7 != old) {
            int var8 = switch (var7) {
               case COAL -> 30;
               case COPPER, IRON -> 22;
               case GOLD -> 9;
               case REDSTONE -> y < 20 ? 9 : 3;
               case LAPIS -> 7;
               case DIAMOND -> y < 10 ? 16 : 6;
               case EMERALD -> 12;
               case PRISMATITE -> y < 0 ? 4 : 1;
            };
            var4[var6] = var8;
            var5 += var8;
         }
      }

      int var9 = random.method_43048(var5);

      for (int var10 = 0; var10 < var3.length; var10++) {
         var9 -= var4[var10];
         if (var9 < 0) {
            return var3[var10];
         }
      }

      return Jt.COAL;
   }

   private static boolean occupied(class_3218 world, class_2338 pos) {
      return !world.method_8390(class_1309.class, new class_238(pos), e -> true).isEmpty();
   }

   private static void tickOres(class_3218 world, Ir state, Iq space, long now) {
      if (!space.regrowth.isEmpty() && space.settings.on(Ib.ORE_REGROWTH)) {
         boolean var5 = false;
         Iterator var6 = space.regrowth.iterator();

         while (var6.hasNext()) {
            Ip var7 = (Ip)var6.next();
            if (var7.due() <= now) {
               class_2338 var8 = Ir.unpack(var7.pos());
               if (world.method_8393(var8.method_10263() >> 4, var8.method_10260() >> 4)) {
                  class_2680 var9 = world.method_8320(var8);
                  Jt var10 = Jt.byName(var7.ore());
                  if (var10 != null && (var9.method_26215() || Ju.oreHost(var9)) && !occupied(world, var8)) {
                     class_2680 var11 = var8.method_10264() < 0 ? class_2246.field_28888.method_9564() : class_2246.field_10340.method_9564();
                     world.method_8652(var8, var10.in(var11), 3);
                  }

                  var6.remove();
                  var5 = true;
               }
            }
         }

         if (var5) {
            state.method_80();
         }
      }
   }

   private static void tickWeather(MinecraftServer server, Ir state, Iq space, long now) {
      if (space != null) {
         Ik var5 = space.settings;
         Iz var6 = space.weather;
         if (now >= space.forcedUntil) {
            if (!var5.cycling()) {
               var6 = var5.fixedWeather();
            } else if (now >= space.weatherUntil || !var5.inCycle(space.weather)) {
               var6 = pick(server.method_30002().method_8409(), var5, space.weather);
               space.weatherUntil = now + var5.cycleMinutes() * 1200L;
               state.method_80();
            }

            if (var6 != space.weather) {
               space.weather = var6;
               state.method_80();
               changed(server, space.girl);
            }
         }
      }
   }

   static void reset() {
      loaded = false;
      HY.clear();
   }

   static int weight(Iz w) {
      return w.rain > 0.0F ? 1 : 3;
   }

   static void oreMined(class_1937 world, class_2338 pos, class_2680 state) {
      Jt var3 = Jt.of(state);
      if (var3 != null && world.method_8503() != null) {
         Ir var4 = Ir.get(world.method_8503());
         Iq var5 = var4.space(In.girlOf(world));
         if (var5 != null) {
            String var6 = null;

            for (Ip var8 : var5.regrowth) {
               if (Ir.unpack(var8.pos()).method_19455(pos) <= 2) {
                  var6 = var8.ore();
                  break;
               }
            }

            if (var6 == null) {
               var6 = pick(world.method_8409(), var3, pos.method_10264()).name();
            }

            long var9 = world.method_8503().method_30002().method_8510() + 3600L + world.method_8409().method_43048(6000);
            var5.regrowth.removeIf(r -> r.pos() == pos.method_10063());
            if (var5.regrowth.size() < 4096) {
               var5.regrowth.add(new Ip(pos.method_10063(), var6, var9));
            }

            var4.method_80();
         }
      }
   }

   public static void changed(MinecraftServer server, String girl) {
      Iq var2 = Ir.get(server).space(girl);
      if (var2 != null) {
         HY.put(girl, var2.settings, var2.weather, server.method_30002().method_8510());
         class_3218 var3 = server.method_3847(In.keyFor(girl));
         if (var3 != null) {
            HZ.sendStateToWorld(var3);
         }
      }
   }

   static Iz pick(class_5819 random, Ik s, Iz current) {
      if (s.inCycle(Iz.CLEAR) && current != Iz.CLEAR && random.method_43048(2) == 0) {
         return Iz.CLEAR;
      } else {
         ArrayList var3 = new ArrayList();
         int var4 = 0;

         for (Iz var8 : Iz.values()) {
            if (s.inCycle(var8) && (var8 != current || Integer.bitCount(s.cycleMask()) == 1)) {
               var3.add(var8);
               var4 += weight(var8);
            }
         }

         if (var3.isEmpty()) {
            return Iz.CLEAR;
         } else {
            int var9 = random.method_43048(var4);

            for (Iz var11 : var3) {
               var9 -= weight(var11);
               if (var9 < 0) {
                  return var11;
               }
            }

            return (Iz)var3.get(0);
         }
      }
   }

   static boolean isLeafy(class_2680 state) {
      return state.method_26164(class_3481.field_15503);
   }

   static void tick(MinecraftServer server) {
      Ir var1 = Ir.get(server);
      long var2 = server.method_30002().method_8510();
      if (!loaded) {
         loaded = true;

         for (String var7 : bs.GIRLS) {
            Iq var8 = var1.space(var7);
            if (var8 != null) {
               HY.put(var7, var8.settings, var8.weather, var2);
            }
         }
      }

      if (server.method_3780() % 20 == 0) {
         for (String var15 : bs.GIRLS) {
            tickWeather(server, var1, var1.space(var15), var2);
         }
      }

      for (class_5321 var12 : In.keys()) {
         class_3218 var14 = server.method_3847(var12);
         if (var14 != null && !var14.method_18456().isEmpty()) {
            Iq var16 = var1.space(In.girlOf(var14));
            if (var16 != null) {
               if (server.method_3780() % 5 == 0) {
                  tickSeason(var14, var16);
               }

               if (server.method_3780() % 100 == 0) {
                  tickOres(var14, var1, var16, var2);
               }

               if (server.method_3780() % 100 == 50) {
                  HT.tick(var14);
               }

               if (server.method_3780() % 40 == 20) {
                  Ij.tick(var14);
               }
            }
         }
      }
   }

   private static void tickSeason(class_3218 world, Iq space) {
      boolean var2 = space.settings.winter();
      class_5819 var3 = world.method_8409();
      class_2339 var4 = new class_2339();

      for (class_3222 var6 : world.method_18456()) {
         int var7 = 0;

         for (int var8 = var2 ? 10 : 30; var7 < var8; var7++) {
            int var9 = var6.method_31477() + var3.method_43048(81) - 40;
            int var10 = var6.method_31479() + var3.method_43048(81) - 40;
            if (In.inside(var9, var10, 0.0) && world.method_8393(var9 >> 4, var10 >> 4)) {
               class_2338 var11 = world.method_8598(class_2903.field_13197, var4.method_10103(var9, 0, var10));
               class_2680 var12 = world.method_8320(var11);
               if (var2) {
                  class_2680 var13 = world.method_8320(var11.method_10074());
                  if (var13.method_26227().method_15769()) {
                     if (var12.method_26215() || var12.method_27852(class_2246.field_10479) || var12.method_27852(class_2246.field_10112)) {
                        class_2680 var14 = class_2246.field_10477.method_9564();
                        if (var14.method_26184(world, var11)) {
                           world.method_8652(var11, var14, 3);
                        }
                     } else if (var12.method_27852(class_2246.field_10477)
                        && (Integer)var12.method_11654(class_2488.field_11518) < 2
                        && var3.method_43048(8) == 0) {
                        world.method_8652(var11, (class_2680)var12.method_11657(class_2488.field_11518, 2), 3);
                     }
                  }
               } else if (var12.method_27852(class_2246.field_10477)
                  && var11.method_10264() < 128
                  && !world.method_8320(var11.method_10074()).method_27852(class_2246.field_10491)) {
                  world.method_8652(var11, class_2246.field_10124.method_9564(), 3);
               }
            }
         }
      }
   }

   private IB() {
   }
}
