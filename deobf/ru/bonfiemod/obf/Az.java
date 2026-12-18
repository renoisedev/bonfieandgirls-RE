package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_2350.class_2353;

public final class Az {
   private static final int WALK_TICKS = 200;
   private double bestDistSq;
   private int walkStart;
   private class_243 spot;
   private static final double SPOT_NEAR = 1.6;
   private static final int NEAR_TICKS = 40;
   private int progressAge;
   private class_2338 station;
   private int nearStart = -1;
   private static final int WALK_STALL_TICKS = 30;
   private static final double SPOT_SNAP = 0.1;
   private int loopStart;

   public Az() {
      this.walkStart = -1;
      this.loopStart = -1;
   }

   public void idle(GirlEntity girl) {
      byte var2 = girl.getWorkAnim();
      if (var2 >= 24 || var2 == 6) {
         girl.setWorkAnim((byte)0);
      }

      girl.setCookHeld(class_1799.field_8037);
      this.loopStart = -1;
   }

   public void work(GirlEntity girl, int kind, class_1799 prop) {
      if (Ay.clip(girl.bodyId(), kind) == null) {
         girl.setWorkAnim((byte)6);
      } else {
         if (this.loopStart < 0) {
            this.loopStart = girl.field_6012;
         }

         girl.setWorkAnim((byte)(24 + kind));
         class_1799 var4 = prop.method_7960() ? defaultProp(kind) : prop;
         girl.setCookHeld(!var4.method_7960() && Ay.propShown(kind, girl.field_6012 - this.loopStart) ? var4 : class_1799.field_8037);
         if (this.station != null) {
            face(girl, this.station);
         }
      }
   }

   public void reset() {
      this.station = null;
      this.spot = null;
      this.nearStart = -1;
      this.walkStart = -1;
      this.loopStart = -1;
   }

   private static void face(GirlEntity girl, class_2338 station) {
      float var2 = yawTo(girl, stationx);
      girl.method_36456(var2);
      girl.method_5636(var2);
      girl.method_5847(var2);
      girl.method_5942().method_6340();
   }

   private static class_243 pickSpot(GirlEntity girl, class_2338 station) {
      class_243 var2 = null;
      double var3 = Double.MAX_VALUE;
      int var5 = girl.method_24515().method_10264();

      for (class_2350 var7 : class_2353.field_11062) {
         class_2338 var8 = new class_2338(stationx.method_10263() + var7.method_10148(), var5, stationx.method_10260() + var7.method_10165());
         if (Math.abs(stationx.method_10264() - var5) <= 2 && xq.canStandAt(girl, var8)) {
            class_243 var9 = class_243.method_24955(var8).method_1031(-var7.method_10148() * 0.18, 0.0, -var7.method_10165() * 0.18);
            double var10 = var9.method_1028(girl.method_23317(), var9.field_1351, girl.method_23321());
            if (var10 < var3) {
               var3 = var10;
               var2 = var9;
            }
         }
      }

      return var2;
   }

   public boolean arrive(GirlEntity girl, class_2338 station) {
      if (!stationx.equals(this.station)) {
         this.station = stationx.method_10062();
         this.spot = pickSpot(girl, stationx);
         this.nearStart = -1;
         this.walkStart = -1;
         this.loopStart = -1;
      }

      if (this.spot != null) {
         double var3 = this.spot.field_1352 - girl.method_23317();
         double var5 = this.spot.field_1350 - girl.method_23321();
         double var7 = var3 * var3 + var5 * var5;
         boolean var9 = Math.abs(this.spot.field_1351 - girl.method_23318()) <= 0.6;
         if (var9 && !(var7 > 2.5600000000000005)) {
            if (var7 > 0.010000000000000002) {
               if (this.nearStart < 0) {
                  this.nearStart = girl.field_6012;
               }

               if (girl.field_6012 - this.nearStart < 40) {
                  girl.method_5942().method_6340();
                  girl.method_5962().method_6239(this.spot.field_1352, this.spot.field_1351, this.spot.field_1350, 0.5);
                  girl.setWorkAnim((byte)0);
                  girl.setCookHeld(class_1799.field_8037);
                  return false;
               }

               this.spot = null;
            } else {
               girl.method_5808(this.spot.field_1352, girl.method_23318(), this.spot.field_1350, yawTo(girl, stationx), 0.0F);
               this.spot = null;
            }
         } else {
            if (this.walkStart < 0) {
               this.walkStart = girl.field_6012;
               this.progressAge = girl.field_6012;
               this.bestDistSq = Double.MAX_VALUE;
            }

            double var10 = girl.method_5707(this.spot);
            if (var10 < this.bestDistSq - 0.02) {
               this.bestDistSq = var10;
               this.progressAge = girl.field_6012;
            }

            if (girl.field_6012 - this.walkStart < 200 && girl.field_6012 - this.progressAge <= 30) {
               if (girl.method_5942().method_6357() || girl.field_6012 % 20 == 0) {
                  girl.method_5942().method_6337(this.spot.field_1352, this.spot.field_1351, this.spot.field_1350, 0.8);
               }

               girl.setWorkAnim((byte)0);
               girl.setCookHeld(class_1799.field_8037);
               return false;
            }

            this.spot = null;
         }

         halt(girl);
      }

      face(girl, stationx);
      return true;
   }

   public boolean beat(GirlEntity girl, int kind) {
      if (this.loopStart >= 0 && girl.getWorkAnim() == 24 + kind) {
         int var3 = Math.floorMod(girl.field_6012 - this.loopStart, Ay.TICKS[kind]);

         for (int var7 : Ay.BEATS[kind]) {
            if (var7 == var3) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean hasBeats(int kind) {
      return Ay.BEATS[kind].length > 0;
   }

   public static class_1799 defaultProp(int kind) {
      String var1 = Ay.PROP[kind];
      return var1.isEmpty() ? class_1799.field_8037 : new class_1799((class_1935)class_7923.field_41178.method_10223(new class_2960("minecraft", var1)));
   }

   public int loopTicks(GirlEntity girl) {
      return this.loopStart < 0 ? 0 : girl.field_6012 - this.loopStart;
   }

   private static float yawTo(GirlEntity girl, class_2338 station) {
      double var2 = stationx.method_10263() + 0.5 - girl.method_23317();
      double var4 = stationx.method_10260() + 0.5 - girl.method_23321();
      return (float)(Math.toDegrees(Math.atan2(var4, var2)) - 90.0);
   }

   private static void halt(GirlEntity girl) {
      girl.method_5942().method_6340();
      girl.method_5962().method_6239(girl.method_23317(), girl.method_23318(), girl.method_23321(), 0.0);
      girl.method_5930(0.0F);
      girl.method_5938(0.0F);
      girl.method_18800(0.0, girl.method_18798().field_1351, 0.0);
   }
}
