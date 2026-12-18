package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1308;
import net.minecraft.class_14;
import net.minecraft.class_1766;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2541;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3830;
import net.minecraft.class_7;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2353;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMineTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.home.HomeFocus;
import ru.bonfiemod.home.RoomStatus;

public final class xq {
   static final int ROOM_REACH = 64;
   static final int ROOM_ONLY_HEIGHT = 8;
   public static final int STATION_REACH = 48;
   public static final class_1799 AXE = new class_1799(class_1802.field_8556);
   public static final int STATION_HEIGHT = 20;
   public static final class_1799 PICKAXE = new class_1799(class_1802.field_8377);
   static final int ROOM_ONLY_REACH = 24;

   static void breakSingleIntoInventory(GirlEntity bonfie, class_2338 pos, class_1799 tool) {
      if (bonfie.method_37908() instanceof class_3218 var3) {
         class_2680 var8 = var3.method_8320(pos);
         if (!var8.method_26215()) {
            if (bonfie.silkTouchEnabled()) {
               class_1799 var5 = tool.method_7972();
               var5.method_7978(class_1893.field_9099, 1);
               tool = var5;
            } else if (bonfie.hasUniversalModule() && isOre(var8)) {
               class_1799 var9 = tool.method_7972();
               var9.method_7978(class_1893.field_9130, 3);
               tool = var9;
            }

            List var10 = class_2248.method_9609(var8, var3, pos, var3.method_8321(pos), bonfie, tool);
            var3.method_8651(pos, false, bonfie);

            for (class_1799 var7 : (Iterable<class_1799>)(var10)) {
               bonfie.addToInventoryOrDrop(var7);
               if (bonfie.hasLootModule()) {
                  bonfie.addToInventoryOrDrop(var7.method_7972());
               }
            }
         }
      }
   }

   public static boolean isHomeTerritory(GirlEntity girl, class_2338 pos) {
      BI var2 = BL.forOwner(girl);
      if (var2 != null && var2.isInWorld(girl.method_37908().method_27983()) && var2.coversColumn(pos)) {
         return true;
      } else {
         class_2338 var3 = girl.getHomePos().orElse(null);
         if (var3 == null) {
            return false;
         } else {
            int var4 = girl.getHomeRadius();
            return Math.abs(pos.method_10263() - var3.method_10263()) <= var4 && Math.abs(pos.method_10260() - var3.method_10260()) <= var4;
         }
      }
   }

   public static boolean clearObstacleToward(GirlEntity bonfie, class_2338 goal, double reach) {
      class_1937 var4 = bonfie.method_37908();
      double var5 = goal.method_10263() + 0.5 - bonfie.method_23317();
      double var7 = goal.method_10260() + 0.5 - bonfie.method_23321();
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      if (var9 < 0.5) {
         return false;
      } else {
         int var11 = bonfie.method_24515().method_10264();
         class_2339 var12 = new class_2339();
         class_2338 var13 = null;

         for (double var14 = 0.4; var14 <= Math.min(reach, var9); var14 += 0.25) {
            int var16 = class_3532.method_15357(bonfie.method_23317() + var5 / var9 * var14);
            int var17 = class_3532.method_15357(bonfie.method_23321() + var7 / var9 * var14);
            if (var13 == null || var13.method_10263() != var16 || var13.method_10260() != var17) {
               var13 = new class_2338(var16, var11, var17);

               for (int var18 = 0; var18 <= 2; var18++) {
                  var12.method_10103(var16, var11 + var18, var17);
                  class_2680 var19 = var4.method_8320(var12);
                  if (blocksWalking(var4, var12, var19)) {
                     if (var18 != 0 || isPathObstacle(var19)) {
                        if (isPathObstacle(var19) && !vJ.protectedByHome(bonfie, var12)) {
                           bonfie.method_6104(class_1268.field_5808);
                           breakIntoInventory(bonfie, var12.method_10062(), AXE);
                           return true;
                        } else {
                           return false;
                        }
                     }
                     break;
                  }
               }
            }
         }

         return false;
      }
   }

   public static int workTicks(GirlEntity bonfie, int baseTicks) {
      float var2 = Ed.getWorkEfficiencyMultiplier(bonfie);
      var2 *= bonfie.getSoftware().workFactor() * bonfie.legendaryMultiplier();
      if (bonfie instanceof xY var3 && var3.getVariant() == CompanionVariant.TANGLE) {
         var2 *= 1.18F;
      }

      if (bonfie.hasUniversalModule()
         && (
            bonfie.getMode() == BonfieMode.CARETAKER
               || bonfie.getMode() == BonfieMode.GATHER && (bonfie.getGatherTask() == BonfieGatherTask.MINE || bonfie.getGatherTask() == BonfieGatherTask.DIG)
         )) {
         var2 *= 1.35F;
      }

      return Math.max(bonfie.isLegendary() ? 2 : 4, Math.round(baseTicks / var2));
   }

   static boolean isPathObstacle(class_2680 st) {
      return isClearableObstacle(st) || st.method_26204() instanceof class_3830 || st.method_27852(class_2246.field_10343);
   }

   public static boolean isClearableObstacle(class_2680 state) {
      return state.method_26215()
         ? false
         : state.method_26164(class_3481.field_15503)
            || state.method_26164(class_3481.field_44471)
            || state.method_26164(class_3481.field_20339)
            || state.method_26164(class_3481.field_15462)
            || state.method_26204() instanceof class_2541;
   }

   static boolean isFreeLanding(class_1308 mob, class_2338 pos) {
      if (!canStandAt(mob, pos)) {
         return false;
      } else {
         class_2338 var2 = pos.method_10059(mob.method_24515());
         return mob.method_37908().method_8587(mob, mob.method_5829().method_996(var2));
      }
   }

   public static String roomKeyFor(GirlEntity girl, RoomStatus status) {
      return roomCentreNear(girl, status) == null ? null : status.nameKey();
   }

   public static boolean canStandAt(class_1308 mob, class_2338 pos) {
      class_1937 var2 = mob.method_37908();
      class_7 var3 = class_14.method_23476(var2, pos.method_25503());
      if (var3 != class_7.field_12 && var3 != class_7.field_4) {
         if (var3 != class_7.field_19) {
            return false;
         }

         if (isHeadroom(var2, pos.method_10074())) {
            return false;
         }
      }

      int var4 = class_3532.method_15386(mob.method_17682());

      for (int var5 = 1; var5 < var4; var5++) {
         if (!isHeadroom(var2, pos.method_10086(var5))) {
            return false;
         }
      }

      return true;
   }

   public static int stationHeight(GirlEntity girl, RoomStatus status) {
      return focusOf(girl) == HomeFocus.ROOMS && roomCentreNear(girl, status) != null ? 8 : 20;
   }

   static class_2338 better(class_1308 mob, class_2338 candidate, class_2338 best) {
      if (!canStandAt(mob, candidate)) {
         return best;
      } else if (best == null) {
         return candidate.method_10062();
      } else {
         double var3 = mob.method_24515().method_10262(candidate);
         return var3 < mob.method_24515().method_10262(best) ? candidate.method_10062() : best;
      }
   }

   public static int cooldownLeft(GirlEntity bonfie, int until) {
      return Math.max(0, until - bonfie.field_6012);
   }

   public static boolean isOre(class_2680 state) {
      return state.method_26164(class_3481.field_29193)
         || state.method_26164(class_3481.field_28988)
         || state.method_26164(class_3481.field_23062)
         || state.method_26164(class_3481.field_28989)
         || state.method_26164(class_3481.field_28990)
         || state.method_26164(class_3481.field_28991)
         || state.method_26164(class_3481.field_29195)
         || state.method_26164(class_3481.field_29194);
   }

   public static class_2338 searchCentre(GirlEntity girl, RoomStatus status, class_2338 fallback) {
      class_2338 var3 = roomCentreNear(girl, status);
      return var3 == null ? fallback : var3;
   }

   static boolean isHeadroom(class_1937 world, class_2338 pos) {
      return class_14.method_23476(world, pos.method_25503()).method_11() >= 0.0F;
   }

   public static boolean clearObstacleAhead(GirlEntity bonfie, class_2350 dir) {
      class_2338 var2 = bonfie.method_24515();

      for (class_2338 var6 : new class_2338[]{var2.method_10093(dir), var2.method_10084().method_10093(dir)}) {
         class_2680 var7 = bonfie.method_37908().method_8320(var6);
         if (isClearableObstacle(var7)) {
            breakIntoInventory(bonfie, var6, AXE);
            return true;
         }
      }

      return false;
   }

   xq() {
   }

   public static class_2338 nearestBlockEntity(class_1937 world, class_2338 centre, class_2338 from, int radius, int height, Predicate<class_2586> match) {
      class_2338 var6 = null;
      double var7 = Double.MAX_VALUE;

      for (class_2338 var10 : blockEntities(world, centre, radius, height, match)) {
         double var11 = var10.method_10262(from);
         if (var11 < var7) {
            var7 = var11;
            var6 = var10;
         }
      }

      return var6;
   }

   static class_2338 roomCentreNear(GirlEntity girl, RoomStatus status) {
      if (focusOf(girl) == HomeFocus.STATIONS) {
         return null;
      } else {
         class_2338 var2 = girl.roomCentre(status);
         if (var2 == null) {
            return null;
         } else {
            return var2.method_10262(girl.method_24515()) <= 4096.0 ? var2 : null;
         }
      }
   }

   public static class_2338 standingSpotNear(class_1308 mob, class_2338 target) {
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2350 var6 : class_2353.field_11062) {
         var2 = better(mob, target.method_10093(var6), var2);
      }

      if (var2 != null) {
         return var2;
      } else {
         for (class_2350 var10 : class_2353.field_11062) {
            for (class_2350 var8 : class_2353.field_11062) {
               if (var10.method_10166() != var8.method_10166()) {
                  var2 = better(mob, target.method_10093(var10).method_10093(var8), var2);
               }
            }
         }

         return var2;
      }
   }

   public static int stationReach(GirlEntity girl, RoomStatus status) {
      return focusOf(girl) == HomeFocus.ROOMS && roomCentreNear(girl, status) != null ? 24 : 48;
   }

   static boolean blocksWalking(class_1937 world, class_2338 p, class_2680 st) {
      if (st.method_26215()) {
         return false;
      } else {
         return !(st.method_26204() instanceof class_3830) && !st.method_27852(class_2246.field_10343) ? !st.method_26220(world, p).method_1110() : true;
      }
   }

   public static void breakIntoInventory(GirlEntity bonfie, class_2338 pos, class_1799 tool) {
      class_2680 var3 = bonfie.method_37908().method_8320(pos);
      breakSingleIntoInventory(bonfie, pos, tool);
      if (bonfie.isLegendary()
         && bonfie.getMode() == BonfieMode.GATHER
         && (bonfie.getGatherTask() == BonfieGatherTask.MINE || bonfie.getGatherTask() == BonfieGatherTask.DIG)
         && !var3.method_31709()
         && !(var3.method_26214(bonfie.method_37908(), pos) < 0.0F)
         && tool.method_7909() instanceof class_1766) {
         if (!var3.method_26215()) {
            if (isOre(var3)) {
               if (bonfie.getGatherTask() != BonfieGatherTask.MINE || bonfie.getMineTask() != BonfieMineTask.TUNNEL) {
                  int var4 = bonfie.method_24515().method_10264();
                  int var5 = 0;
                  ArrayDeque<net.minecraft.class_2338> var6 = new ArrayDeque();
                  HashSet<net.minecraft.class_2338> var7 = new HashSet();
                  var7.add(pos);

                  for (class_2350 var11 : class_2350.values()) {
                     var6.add(pos.method_10093(var11));
                  }

                  while (!var6.isEmpty() && var5 < 3) {
                     class_2338 var14 = (class_2338)var6.removeFirst();
                     if (var7.add(var14) && var14.method_10264() >= var4) {
                        class_2680 var15 = bonfie.method_37908().method_8320(var14);
                        if (var15.method_27852(var3.method_26204()) && !var15.method_31709() && !(var15.method_26214(bonfie.method_37908(), var14) < 0.0F)) {
                           breakSingleIntoInventory(bonfie, var14, tool);
                           var5++;

                           for (class_2350 var13 : class_2350.values()) {
                              var6.add(var14.method_10093(var13));
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static HomeFocus focusOf(GirlEntity girl) {
      BI var1 = BL.forOwner(girl);
      return var1 == null ? HomeFocus.ALL : var1.focus();
   }

   public static int cooldownUntil(GirlEntity bonfie, int ticks) {
      return bonfie.field_6012 + Math.max(0, ticks);
   }

   public static class_2338 landingSpotNear(class_1308 mob, class_2338 center, int radius) {
      if (isFreeLanding(mob, center)) {
         return center.method_10062();
      } else {
         for (int var3 = 1; var3 <= radius; var3++) {
            for (int var4 = -var3; var4 <= var3; var4++) {
               for (int var5 = -var3; var5 <= var3; var5++) {
                  if (Math.abs(var4) == var3 || Math.abs(var5) == var3) {
                     for (int var6 = -2; var6 <= 2; var6++) {
                        class_2338 var7 = center.method_10069(var4, var6, var5);
                        if (isFreeLanding(mob, var7)) {
                           return var7.method_10062();
                        }
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   public static class_2338 nearestBlock(class_1937 world, class_2338 centre, int radius, int height, Predicate<class_2680> match) {
      class_2339 var5 = new class_2339();

      for (int var6 = 0; var6 <= radius; var6++) {
         class_2338 var7 = null;
         double var8 = Double.MAX_VALUE;

         for (int var10 = -var6; var10 <= var6; var10++) {
            for (int var11 = -var6; var11 <= var6; var11++) {
               if (Math.max(Math.abs(var10), Math.abs(var11)) == var6) {
                  for (int var12 = -height; var12 <= height; var12++) {
                     var5.method_10103(centre.method_10263() + var10, centre.method_10264() + var12, centre.method_10260() + var11);
                     if (world.method_8393(var5.method_10263() >> 4, var5.method_10260() >> 4) && match.test(world.method_8320(var5))) {
                        double var13 = var10 * var10 + var12 * var12 + var11 * var11;
                        if (var13 < var8) {
                           var8 = var13;
                           var7 = var5.method_10062();
                        }
                     }
                  }
               }
            }
         }

         if (var7 != null) {
            return var7;
         }
      }

      return null;
   }

   public static List<class_2338> blockEntities(class_1937 world, class_2338 centre, int radius, int height, Predicate<class_2586> match) {
      ArrayList<net.minecraft.class_2338> var5 = new ArrayList();
      int var6 = centre.method_10264() - height;
      int var7 = centre.method_10264() + height;

      for (int var8 = centre.method_10263() - radius >> 4; var8 <= centre.method_10263() + radius >> 4; var8++) {
         for (int var9 = centre.method_10260() - radius >> 4; var9 <= centre.method_10260() + radius >> 4; var9++) {
            if (world.method_8393(var8, var9)) {
               for (Entry<net.minecraft.class_2338, net.minecraft.class_2586> var11 : world.method_8497(var8, var9).method_12214().entrySet()) {
                  class_2338 var12 = (class_2338)var11.getKey();
                  if (var12.method_10264() >= var6
                     && var12.method_10264() <= var7
                     && Math.abs(var12.method_10263() - centre.method_10263()) <= radius
                     && Math.abs(var12.method_10260() - centre.method_10260()) <= radius
                     && match.test((class_2586)var11.getValue())) {
                     var5.add(var12.method_10062());
                  }
               }
            }
         }
      }

      return var5;
   }
}
