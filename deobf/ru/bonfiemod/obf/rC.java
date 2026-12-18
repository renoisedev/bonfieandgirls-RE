package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class rC {
   private static final int FLOOR_SEARCH = 3;
   private static final double[][] SPOTS = new double[][]{{0.0, 0.0}, {-3.4, 1.1}, {-1.6, 2.5}, {2.6, 1.7}};
   private static final Map<UUID, rA> ACTIVE = new HashMap<>();
   private static final List<rB> PENDING = new ArrayList<>();
   private static final double STAGE_DISTANCE = 6.5;
   public static final double GATHER_RADIUS = 30.0;

   public static boolean playing(GirlEntity girl) {
      for (rA var2 : ACTIVE.values()) {
         if (!var2.isOver() && var2.has(girl)) {
            return true;
         }
      }

      return false;
   }

   static void sayLater(class_3222 player, GirlEntity[] girls, String event) {
      if (player.method_5682() != null) {
         long var3 = player.method_5682().method_3780();
         int[] var5 = new int[]{0, 1, 2, 3};

         for (int var6 = 0; var6 < var5.length; var6++) {
            GirlEntity var7 = girls[var5[var6]];
            PENDING.add(new rB(var3 + 20L + var6 * 50L, player, var7, say(var7, event)));
         }
      }
   }

   public static void register() {
      ry.register();
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (!ACTIVE.isEmpty()) {
            Iterator var1 = ACTIVE.entrySet().iterator();

            while (var1.hasNext()) {
               rA var2 = (rA)((Entry)var1.next()).getValue();
               if (var2.owner().method_37908() instanceof class_3218 var3) {
                  var2.tick(var3);
               } else {
                  var2.finish(true);
               }

               if (var2.isOver()) {
                  var1.remove();
               }
            }
         }

         if (!PENDING.isEmpty()) {
            long var5 = server.method_3780();
            PENDING.removeIf(p -> {
               if (p.due > var5) {
                  return false;
               } else {
                  if (!p.girl.method_31481() && !p.player.method_31481()) {
                     p.girl.sayTo(p.player, p.key);
                  }

                  return true;
               }
            });
         }
      });
   }

   static String say(GirlEntity girl, String event) {
      int var2 = role(girl);
      int var3 = 0;

      for (int var4 = 0; var4 < rz.SAY_EVENTS.length; var4++) {
         if (rz.SAY_EVENTS[var4].equals(event)) {
            var3 = var4;
         }
      }

      return rz.SAY[Math.max(0, var2)][var3];
   }

   public static int role(GirlEntity girl) {
      String var1 = girl.girlAssetId();

      for (int var2 = 0; var2 < rz.GIRLS.length; var2++) {
         if (rz.GIRLS[var2].equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static class_243 floor(GirlEntity probe, class_243 at, int y0) {
      for (int var3 = 0; var3 <= 6; var3++) {
         int var4 = (var3 % 2 == 0 ? 1 : -1) * ((var3 + 1) / 2);
         class_2338 var5 = class_2338.method_49637(at.field_1352, y0 + var4, at.field_1350);
         if (xq.canStandAt(probe, var5)) {
            return new class_243(var5.method_10263() + 0.5, var5.method_10264(), var5.method_10260() + 0.5);
         }
      }

      return null;
   }

   private rC() {
   }

   public static boolean busy(class_3222 player) {
      rA var1 = ACTIVE.get(player.method_5667());
      return var1 != null && !var1.isOver();
   }

   private static class_243[] stage(class_3218 world, class_1657 player, GirlEntity probe, float yaw) {
      class_243 var4 = class_243.method_1030(0.0F, yaw);
      class_243 var5 = new class_243(-var4.field_1350, 0.0, var4.field_1352);
      class_243 var6 = player.method_19538().method_1019(var4.method_1021(6.5));
      class_243 var7 = player.method_33571();
      class_243[] var8 = new class_243[SPOTS.length];

      for (int var9 = 0; var9 < SPOTS.length; var9++) {
         class_243 var10 = var6.method_1019(var5.method_1021(SPOTS[var9][0])).method_1019(var4.method_1021(SPOTS[var9][1]));
         class_243 var11 = floor(probe, var10, player.method_31478());
         if (var11 == null) {
            return null;
         }

         class_243 var12 = var11.method_1031(0.0, 1.4, 0.0);
         if (world.method_17742(new class_3959(var7, var12, class_3960.field_17558, class_242.field_1348, player)).method_17783() != class_240.field_1333) {
            return null;
         }

         var8[var9] = var11;
      }

      return var8;
   }

   public static void start(class_3222 player, GirlEntity asker) {
      if (player.method_37908() instanceof class_3218 var2 && asker.method_37908() == var2) {
         if (!busy(player)) {
            GirlEntity[] var10 = new GirlEntity[rz.GIRLS.length];

            for (GirlEntity var5 : var2.method_8390(GirlEntity.class, player.method_5829().method_1014(30.0), g -> g.method_5805() && g.method_6171(player))) {
               int var6 = role(var5);
               if (var6 >= 0 && !(var5.method_5858(player) > 900.0) && (var10[var6] == null || var5.method_5858(player) < var10[var6].method_5858(player))) {
                  var10[var6] = var5;
               }
            }

            for (GirlEntity var7 : var10) {
               if (var7 == null) {
                  asker.sayTo(player, say(asker, "missing"));
                  return;
               }
            }

            if (tM.playerInScene(player, null)) {
               asker.sayTo(player, say(asker, "busy"));
            } else {
               for (GirlEntity var20 : var10) {
                  if (tM.sceneBusy(var20, player)
                     || var20.method_6113()
                     || var20.isLyingInBed()
                     || var20.isPoweredOff()
                     || var20.isAwaitingBoot()
                     || playing(var20)) {
                     asker.sayTo(player, say(asker, "busy"));
                     return;
                  }
               }

               float var13 = player.method_36454();
               class_243[] var16 = null;
               float var19 = 0.0F;

               for (int var21 = 0; var21 < 8 && var16 == null; var21++) {
                  float var8 = var13 + (var21 == 0 ? 0.0F : (var21 + 1) / 2 * 45.0F * (var21 % 2 == 1 ? 1 : -1));
                  var16 = stage(var2, player, var10[0], var8);
                  var19 = class_3532.method_15393(var8 + 180.0F);
               }

               if (var16 == null) {
                  asker.sayTo(player, say(asker, "room"));
               } else {
                  rA var22 = new rA(player, var10, var16, var19, var2.method_8510());
                  ACTIVE.put(player.method_5667(), var22);
                  var10[0].sayTo(player, say(var10[0], "start"));
                  int[] var23 = new int[var10.length];

                  for (int var9 = 0; var9 < var10.length; var9++) {
                     var23[var9] = var10[var9].method_5628();
                  }

                  Ev.sendConcertBegin(player, var23, var16, var19);
               }
            }
         }
      }
   }

   public static void stop(class_3222 player) {
      rA var1 = ACTIVE.remove(player.method_5667());
      if (var1 != null) {
         var1.finish(true);
      }
   }
}
