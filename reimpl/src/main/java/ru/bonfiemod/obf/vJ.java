package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1821;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public final class vJ {
   public static final int BLACKLIST_TICKS = 6000;
   public static final class_1799 HOE = new class_1799(class_1802.field_8527);
   public static final class_1799 SHEARS = new class_1799(class_1802.field_8868);
   public static final class_1799 SHOVEL = new class_1799(class_1802.field_8250);

   public static void status(GirlEntity girl, Au status, int arg) {
      girl.getGatherSettings().setStatus(status, arg);
   }

   public static boolean bagFull(GirlEntity girl) {
      tm var1 = girl.getBonfieInventory();

      for (int var2 = 0; var2 < var1.method_5439(); var2++) {
         if (var1.method_5438(var2).method_7960()) {
            return false;
         }
      }

      return true;
   }

   public static boolean face(GirlEntity girl, class_2338 block) {
      return face(girl, block, 12.0F);
   }

   vJ() {
   }

   public static class_1799 toolFor(class_2680 state) {
      if (state.method_26164(class_3481.field_33713)) {
         return xq.AXE;
      } else if (state.method_26164(class_3481.field_33716)) {
         return SHOVEL;
      } else if (state.method_26164(class_3481.field_33714)) {
         return HOE;
      } else {
         return !state.method_26164(class_3481.field_15503) && !state.method_27852(class_2246.field_10343) && !state.method_26164(class_3481.field_15481)
            ? xq.PICKAXE
            : SHEARS;
      }
   }

   public static boolean canWork(GirlEntity girl, BonfieGatherTask task) {
      return !girl.isLyingInBed()
         && !girl.method_24345()
         && girl.method_5968() == null
         && girl.getMode() == BonfieMode.GATHER
         && girl.getGatherTask() == task
         && !girl.getGatherSettings().depositPending();
   }

   public static boolean count(GirlEntity girl, BonfieGatherTask task, int n) {
      Av var3 = cfg(girl);
      var3.addGathered(n);
      int var4 = var3.limit(task);
      if (var4 > 0 && var3.gathered() >= var4) {
         finish(girl, task);
         return true;
      } else {
         return false;
      }
   }

   public static class_2350 dirTo(GirlEntity girl, class_2338 pos) {
      double var2 = pos.method_10263() + 0.5 - girl.method_23317();
      double var4 = pos.method_10260() + 0.5 - girl.method_23321();
      return Math.abs(var2) > Math.abs(var4)
         ? (var2 > 0.0 ? class_2350.field_11034 : class_2350.field_11039)
         : (var4 > 0.0 ? class_2350.field_11035 : class_2350.field_11043);
   }

   public static boolean blockedByBag(GirlEntity girl) {
      if (!bagFull(girl)) {
         return false;
      } else {
         Av var1 = cfg(girl);
         if (var1.fullAction() == 0 && girl.getHomePos().isPresent()) {
            var1.setDepositPending(true);
            status(girl, Au.DEPOSITING, 0);
            return true;
         } else {
            status(girl, Au.BAG_FULL, 0);
            girl.speakToOwner(girl.getHomePos().isPresent() ? "bonfie.gather.bag_full" : "bonfie.gather.bag_full_no_home", 1800);
            return true;
         }
      }
   }

   public static int maxBelow(class_1799 tool) {
      return tool.method_7909() instanceof class_1821 ? 1 : 2;
   }

   public static int breakTicks(GirlEntity girl, class_2680 state, class_2338 pos) {
      float var3 = Math.max(0.0F, state.method_26214(girl.method_37908(), pos));
      int var4 = class_3532.method_15340(Math.round(4.0F + var3 * 3.5F), 5, 40);
      return xq.workTicks(girl, var4);
   }

   public static Av cfg(GirlEntity girl) {
      return girl.getGatherSettings();
   }

   public static boolean hasCargo(GirlEntity girl) {
      tm var1 = girl.getBonfieInventory();

      for (int var2 = 0; var2 < var1.method_5439(); var2++) {
         if (!var1.method_5438(var2).method_7960()) {
            return true;
         }
      }

      return false;
   }

   public static List<class_2338> workSpots(GirlEntity girl, class_2338 target, double reach, int max) {
      return workSpots(girl, target, reach, max, 2);
   }

   public static List<class_2338> workSpots(GirlEntity girl, class_2338 target, double reach, int max, int maxBelow) {
      ArrayList<net.minecraft.class_2338> var6 = new ArrayList();
      double var7 = girl.method_5751();
      class_2339 var9 = new class_2339();

      for (int var10 = -3; var10 <= 1; var10++) {
         for (int var11 = -2; var11 <= 2; var11++) {
            for (int var12 = -2; var12 <= 2; var12++) {
               if (var11 != 0 || var12 != 0) {
                  var9.method_10103(target.method_10263() + var11, target.method_10264() + var10, target.method_10260() + var12);
                  if (!(eyeDistSq(var9.method_10263() + 0.5, var9.method_10264() + var7, var9.method_10260() + 0.5, target) > (reach - 0.3) * (reach - 0.3))
                     && target.method_10264() >= var9.method_10264() - maxBelow
                     && xq.canStandAt(girl, var9)) {
                     var6.add(var9.method_10062());
                  }
               }
            }
         }
      }

      class_2338 var13 = girl.method_24515();
      var6.sort(
         Comparator.<class_2338>comparingInt(
               p -> Math.max(Math.abs(p.method_10263() - target.method_10263()), Math.abs(p.method_10260() - target.method_10260()))
            )
            .thenComparingDouble(
               p -> p.method_10262(var13)
                  + (Math.abs(p.method_10263() - target.method_10263()) + Math.abs(p.method_10260() - target.method_10260()) > 1 ? 2.0 : 0.0)
            )
      );
      return var6.size() > max ? new ArrayList<>(var6.subList(0, max)) : var6;
   }

   public static boolean tooDeep(GirlEntity girl, class_2338 target, class_1799 tool) {
      return target.method_10264() < class_3532.method_15357(girl.method_23318()) - maxBelow(tool);
   }

   static double eyeDistSq(double ex, double ey, double ez, class_2338 b) {
      double var7 = class_3532.method_15350(ex, b.method_10263(), b.method_10263() + 1.0);
      double var9 = class_3532.method_15350(ey, b.method_10264(), b.method_10264() + 1.0);
      double var11 = class_3532.method_15350(ez, b.method_10260(), b.method_10260() + 1.0);
      double var13 = ex - var7;
      double var15 = ey - var9;
      double var17 = ez - var11;
      return var13 * var13 + var15 * var15 + var17 * var17;
   }

   public static void finish(GirlEntity girl, BonfieGatherTask task) {
      Av var2 = cfg(girl);
      status(girl, Au.DONE, var2.gathered());
      boolean var3 = finishQuietly(girl);
      girl.speakToOwner(
         class_2561.method_43469(var3 ? "bonfie.gather.done_carry" : "bonfie.gather.done", new Object[]{var2.gathered(), task.getDisplayName()}), 0
      );
      girl.requestAction("nod_smile");
   }

   public static boolean canReach(GirlEntity girl, class_2338 block, double reach) {
      return eyeDistSq(girl.method_23317(), girl.method_23320(), girl.method_23321(), block) <= reach * reach
         && block.method_10264() >= class_3532.method_15357(girl.method_23318()) - 2;
   }

   public static class_243 centre(class_2338 pos) {
      return new class_243(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
   }

   public static boolean face(GirlEntity girl, class_2338 block, float tolerance) {
      double var3 = block.method_10263() + 0.5;
      double var5 = block.method_10260() + 0.5;
      if (girl.method_5942().method_6357()) {
         girl.method_5962().method_6239(girl.method_23317(), girl.method_23318(), girl.method_23321(), 0.0);
      }

      double var7 = var3 - girl.method_23317();
      double var9 = var5 - girl.method_23321();
      if (var7 * var7 + var9 * var9 < 0.04) {
         girl.method_5988().method_20248(var3, block.method_10264() + 0.5, var5);
         return true;
      } else {
         float var11 = (float)(class_3532.method_15349(var9, var7) * (180.0 / Math.PI)) - 90.0F;
         float var12 = class_3532.method_15388(girl.method_43078(), var11, 12.0F);
         girl.method_36456(var12);
         girl.method_5636(var12);
         girl.method_5847(var12);
         girl.requestSmoothTurnYaw(var11, 8.0F, 3);
         girl.method_5988().method_20248(var3, block.method_10264() + 0.5, var5);
         return wV.isAligned(var12, var11, tolerance);
      }
   }

   public static boolean finishQuietly(GirlEntity girl) {
      Av var1 = cfg(girl);
      girl.clearWorkState();
      girl.method_5942().method_6340();
      girl.setGatherTask(BonfieGatherTask.NONE);
      boolean var2 = var1.fullAction() == 0 && girl.getHomePos().isPresent() && hasCargo(girl);
      var1.setDepositPending(var2);
      return var2;
   }

   public static boolean breakable(GirlEntity girl, class_2338 pos, class_2680 st) {
      if (!st.method_26215() && (st.method_26227().method_15769() || !(st.method_26204() instanceof class_2404))) {
         if (st.method_26214(girl.method_37908(), pos) < 0.0F) {
            return false;
         } else {
            for (class_2350 var6 : class_2350.values()) {
               if (girl.method_37908().method_8316(pos.method_10093(var6)).method_15767(class_3486.field_15518)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean protectedByHome(GirlEntity girl, class_2338 pos) {
      return cfg(girl).protectHome() && xq.isHomeTerritory(girl, pos);
   }

   public static float faceTolerance(vx anim) {
      return anim.isPlaying() ? 40.0F : 12.0F;
   }

   public static boolean exposed(GirlEntity girl, class_2338 pos) {
      for (class_2350 var5 : class_2350.values()) {
         class_2338 var6 = pos.method_10093(var5);
         class_2680 var7 = girl.method_37908().method_8320(var6);
         if (var7.method_26215() || var7.method_45474() && var7.method_26227().method_15769()) {
            return true;
         }
      }

      return false;
   }
}
