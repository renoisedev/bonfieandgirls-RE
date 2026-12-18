package ru.bonfiemod.obf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2320;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class wz extends class_1352 {
   private static final double REACH_SQ = 11.559999999999999;
   private static final int APPROACH_TIMEOUT = 280;
   private static final int MIN_GROUND = 9;
   private int repathTimer;
   private int totalTicks;
   private class_2248 small1;
   private int planted;
   private static final class_2248[] SMALL = new class_2248[]{
      class_2246.field_10449,
      class_2246.field_10182,
      class_2246.field_10086,
      class_2246.field_10226,
      class_2246.field_10573,
      class_2246.field_10270,
      class_2246.field_10048,
      class_2246.field_10156,
      class_2246.field_10315,
      class_2246.field_10554,
      class_2246.field_9995,
      class_2246.field_10548
   };
   private static final class_2248[] TALL = new class_2248[]{class_2246.field_10583, class_2246.field_10378, class_2246.field_10430, class_2246.field_10003};
   private static final int MIN_RADIUS = 2;
   private int approachTicks;
   private static final int EMPTY_COOLDOWN = 1200;
   private static final int TOTAL_TIMEOUT = 4800;
   private int cooldown;
   private static final int MAX_RADIUS = 4;
   private static final int DONE_COOLDOWN = 14400;
   private int delay;
   private class_2338 center;
   private static final int REPATH_INTERVAL = 10;
   private final GirlEntity girl;
   private class_2248 small2;
   private static final int PLANT_DELAY = 7;
   private static final int PATCH_SEARCH_R = 16;
   private class_2248 tall;
   private final Deque<class_2338> queue = new ArrayDeque<>();
   private static final int CHANCE = 3;

   private void pickPalette() {
      this.small1 = SMALL[this.girl.method_6051().method_43048(SMALL.length)];

      do {
         this.small2 = SMALL[this.girl.method_6051().method_43048(SMALL.length)];
      } while (this.small2 == this.small1);

      this.tall = TALL[this.girl.method_6051().method_43048(TALL.length)];
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.queue.clear();
      this.center = null;
      this.cooldown = 14400;
   }

   private static boolean fits(wy shape, int r, int dx, int dz) {
      int var4 = Math.abs(dx);
      int var5 = Math.abs(dz);

      return switch (shape) {
         case SQUARE -> true;
         case DIAMOND -> var4 + var5 <= r;
         case TRIANGLE -> var4 <= (dz + r) / 2;
         case OCTAGON -> var4 + var5 <= r * 3 / 2;
         case CIRCLE -> dx * dx + dz * dz <= r * r + r;
         case RING -> {
            int var6 = dx * dx + dz * dz;
            yield var6 <= r * r + r && var6 > (r - 1) * (r - 1);
         }
      };
   }

   private void buildQueue(wy shape, int radius) {
      this.queue.clear();
      class_1937 var3 = this.girl.method_37908();

      for (int[] var5 : cells(shape, radius)) {
         class_2338 var6 = this.center.method_10069(var5[0], 0, var5[1]);
         if (plantable(var3, var6)) {
            this.queue.addLast(var6);
         }
      }
   }

   private boolean isActive() {
      if (!this.girl.getFreeWill().isEnabled()) {
         return false;
      } else if (this.girl.method_24345()
         || this.girl.isLyingInBed()
         || this.girl.isDancing()
         || this.girl.hasRider()
         || this.girl.isHeldStill()
         || this.girl.method_5968() != null) {
         return false;
      } else if (this.girl.method_6113() || this.girl.getNightSleep().isBusy()) {
         return false;
      } else if (this.girl.getFreeWill().isWalkingHome()) {
         return false;
      } else {
         BonfieMode var1 = this.girl.getMode();
         if (var1 != BonfieMode.REST && var1 != BonfieMode.WANDER) {
            return false;
         } else if (!this.girl.isHomeInThisWorld()) {
            return false;
         } else {
            class_2338 var2 = this.girl.getHomePos().orElse(null);
            return var2 != null && var2.method_19771(this.girl.method_24515(), this.girl.getHomeRadius());
         }
      }
   }

   public wz(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      class_2338 var1 = this.queue.peekFirst();
      if (var1 != null) {
         this.totalTicks++;
         class_243 var2 = class_243.method_24953(var1);
         this.girl.method_5988().method_20248(var2.field_1352, var2.field_1351, var2.field_1350);
         if (this.girl.method_5707(var2) > 11.559999999999999) {
            this.approachTicks++;
            if (--this.repathTimer <= 0) {
               this.repathTimer = 10;
               class_2338 var3 = xq.standingSpotNear(this.girl, var1);
               class_243 var4 = var3 != null ? class_243.method_24953(var3) : var2;
               if (!this.girl.method_5942().method_6337(var4.field_1352, var4.field_1351, var4.field_1350, 0.75)) {
                  this.queue.pollFirst();
                  this.approachTicks = 0;
               }
            }
         } else {
            this.approachTicks = 0;
            this.girl.method_5942().method_6340();
            if (++this.delay >= 7) {
               this.delay = 0;
               this.plant(this.queue.pollFirst());
            }
         }
      }
   }

   private static boolean plantable(class_1937 world, class_2338 pos) {
      class_2680 var2 = world.method_8320(pos);
      boolean var3 = var2.method_26215()
         || var2.method_27852(class_2246.field_10479)
         || var2.method_27852(class_2246.field_10112)
         || var2.method_27852(class_2246.field_10214)
         || var2.method_27852(class_2246.field_10313);
      return !var3 ? false : class_2246.field_10449.method_9564().method_26184(world, pos);
   }

   private class_2338 groundAt(class_2338 near) {
      class_1937 var2 = this.girl.method_37908();

      for (int var3 = 2; var3 >= -2; var3--) {
         class_2338 var4 = near.method_10069(0, var3, 0);
         if (plantable(var2, var4)) {
            return var4;
         }
      }

      return null;
   }

   private void plant(class_2338 pos) {
      if (pos != null) {
         class_1937 var2 = this.girl.method_37908();
         if (plantable(var2, pos)) {
            class_2248 var3 = this.flowerFor(pos);
            if (var3.method_9564().method_26204() instanceof class_2320) {
               if (!var2.method_8320(pos.method_10084()).method_26215()) {
                  var2.method_8652(pos, this.small1.method_9564(), 3);
               } else {
                  class_2320.method_10021(var2, var3.method_9564(), pos, 3);
               }
            } else {
               var2.method_8652(pos, var3.method_9564(), 3);
            }

            var2.method_8396(null, pos, class_3417.field_14653, class_3419.field_15245, 0.7F, 1.0F + this.girl.method_6051().method_43057() * 0.2F);
            if (++this.planted % 3 == 1) {
               this.girl.requestAction("pickup_item");
            }
         }
      }
   }

   private class_2248 flowerFor(class_2338 pos) {
      int var2 = pos.method_10263() - this.center.method_10263();
      int var3 = pos.method_10260() - this.center.method_10260();
      if (Math.floorMod(var2, 3) == 0 && Math.floorMod(var3, 3) == 0) {
         return this.tall;
      } else {
         return Math.floorMod(var2 + var3, 2) == 0 ? this.small1 : this.small2;
      }
   }

   private class_2338 findPatch(class_2338 home, wy shape, int radius) {
      class_1937 var4 = this.girl.method_37908();
      int var5 = Math.min(this.girl.getHomeRadius(), 16);

      for (int var6 = 0; var6 < 24; var6++) {
         int var7 = this.girl.method_6051().method_43048(var5 * 2 + 1) - var5;
         int var8 = this.girl.method_6051().method_43048(var5 * 2 + 1) - var5;
         class_2338 var9 = this.groundAt(home.method_10069(var7, 0, var8));
         if (var9 != null && home.method_19771(var9, this.girl.getHomeRadius()) && !wE.underRoof(var4, var9)) {
            int var10 = 0;

            for (int[] var12 : cells(shape, radius)) {
               if (plantable(var4, var9.method_10069(var12[0], 0, var12[1]))) {
                  var10++;
               }
            }

            if (var10 >= 9) {
               return var9;
            }
         }
      }

      return null;
   }

   public static List<int[]> cells(wy shape, int r) {
      ArrayList var2 = new ArrayList();

      for (int var3 = -r; var3 <= r; var3++) {
         for (int var4 = -r; var4 <= r; var4++) {
            if (fits(shape, r, var3, var4)) {
               var2.add(new int[]{var3, var4});
            }
         }
      }

      return var2;
   }

   public boolean method_6266() {
      return this.isActive() && !this.queue.isEmpty() && this.totalTicks < 4800 && this.approachTicks < 280;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.totalTicks = 0;
      this.repathTimer = 0;
      this.delay = 0;
      this.planted = 0;
      this.girl.getFreeWill().say("flowerbed", SpeechPriority.REACTION);
   }

   public boolean method_6264() {
      if (this.cooldown > 0) {
         this.cooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else if (this.girl.method_6051().method_43048(3) != 0) {
         this.cooldown = 1200;
         return false;
      } else {
         class_2338 var1 = this.girl.getHomePos().orElse(null);
         if (var1 == null) {
            this.cooldown = 1200;
            return false;
         } else {
            var1 = xq.searchCentre(this.girl, RoomStatus.GARDEN, var1);
            int var2 = 2 + this.girl.method_6051().method_43048(3);
            wy var3 = wy.values()[this.girl.method_6051().method_43048(wy.values().length)];
            this.center = this.findPatch(var1, var3, var2);
            if (this.center == null) {
               this.cooldown = 1200;
               return false;
            } else {
               this.pickPalette();
               this.buildQueue(var3, var2);
               if (this.queue.isEmpty()) {
                  this.center = null;
                  this.cooldown = 1200;
                  return false;
               } else {
                  return true;
               }
            }
         }
      }
   }
}
