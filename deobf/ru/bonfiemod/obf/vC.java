package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_11;
import net.minecraft.class_1408;
import net.minecraft.class_2338;
import net.minecraft.class_3532;

public final class vC {
   private int nullPaths;
   private class_2338 target;
   private int stall;
   private List<class_2338> spots = List.of();
   private int maxBelow = 2;
   private int ticks;
   private double best;
   private boolean partial;
   private int spotIdx;
   private boolean pathed;

   public void begin(GirlEntity girl, class_2338 target, double reach, int maxBelow) {
      this.maxBelow = maxBelowx;
      this.target = targetx.method_10062();
      this.spots = vJ.workSpots(girl, targetx, reach, 6, maxBelowx);
      this.spotIdx = 0;
      this.ticks = 0;
      this.stall = 0;
      this.nullPaths = 0;
      this.best = Double.MAX_VALUE;
      this.pathed = false;
      this.partial = false;
   }

   public vI tick(GirlEntity girl, double reach, int timeout, double speed) {
      if (this.target == null) {
         return vI.FAILED;
      } else {
         boolean var7 = this.target.equals(girl.method_24515().method_10074());
         if (!var7
            && vJ.canReach(girl, this.target, reach)
            && girl.method_24828()
            && this.closeEnough(girl, this.target)
            && this.target.method_10264() >= class_3532.method_15357(girl.method_23318()) - this.maxBelow) {
            girl.method_5942().method_6340();
            return vI.ARRIVED;
         } else if (++this.ticks > timeout) {
            return vI.FAILED;
         } else {
            class_2338 var8 = this.goal();
            if (this.spotIdx < this.spots.size()
               && this.pathed
               && girl.method_5942().method_6357()
               && girl.method_24828()
               && girl.method_5649(var8.method_10263() + 0.5, girl.method_23318(), var8.method_10260() + 0.5) < 0.36) {
               this.spotIdx++;
               this.stall = 0;
               this.best = Double.MAX_VALUE;
               this.pathed = false;
               var8 = this.goal();
            }

            double var9 = girl.method_5649(var8.method_10263() + 0.5, var8.method_10264(), var8.method_10260() + 0.5);
            if (var9 < this.best - 0.2) {
               this.best = var9;
               this.stall = 0;
            } else {
               this.stall++;
            }

            if ((this.stall == 25 || this.stall == 50) && xq.clearObstacleAhead(girl, vJ.dirTo(girl, var8))) {
               this.stall = 0;
            }

            if (this.ticks % 5 == 0 && (this.partial || this.stall >= 8) && girl.method_24828() && xq.clearObstacleToward(girl, var8, 1.8)) {
               this.stall = 0;
               this.best = Double.MAX_VALUE;
               this.pathed = false;
               girl.method_5942().method_6340();
               return vI.MOVING;
            } else {
               if (this.stall >= 70) {
                  if (this.spotIdx >= this.spots.size()) {
                     return vI.FAILED;
                  }

                  this.spotIdx++;
                  this.stall = 0;
                  this.best = Double.MAX_VALUE;
                  this.pathed = false;
                  girl.method_5942().method_6340();
               }

               class_1408 var11 = girl.method_5942();
               if (!this.pathed || var11.method_6357() || this.ticks % 40 == 0) {
                  if (!girl.method_24828() && !girl.method_5799()) {
                     return vI.MOVING;
                  }

                  class_11 var12 = var11.method_6348(var8, 0);
                  if (var12 == null) {
                     if (++this.nullPaths > 8) {
                        if (this.spotIdx >= this.spots.size()) {
                           return vI.FAILED;
                        }

                        this.spotIdx++;
                        this.nullPaths = 0;
                        this.pathed = false;
                     }

                     return vI.MOVING;
                  }

                  if (!var12.method_21655() && this.spotIdx < this.spots.size() - 1 && !this.pathed) {
                     this.spotIdx++;
                     return vI.MOVING;
                  }

                  var11.method_6334(var12, speed);
                  this.partial = !var12.method_21655();
                  this.pathed = true;
               }

               return vI.MOVING;
            }
         }
      }
   }

   public void clear() {
      this.target = null;
      this.spots = List.of();
   }

   private class_2338 goal() {
      return this.spotIdx < this.spots.size() ? this.spots.get(this.spotIdx) : this.target;
   }

   public void begin(GirlEntity girl, class_2338 target, double reach) {
      this.begin(girl, targetx, reach, 2);
   }

   private boolean closeEnough(GirlEntity girl, class_2338 target) {
      double var3 = girl.method_23317() - (targetx.method_10263() + 0.5);
      double var5 = girl.method_23321() - (targetx.method_10260() + 0.5);
      if (var3 * var3 + var5 * var5 <= 3.0625) {
         return true;
      } else {
         for (int var7 = this.spotIdx; var7 < this.spots.size(); var7++) {
            class_2338 var8 = this.spots.get(var7);
            if (Math.abs(var8.method_10263() - targetx.method_10263()) <= 1 && Math.abs(var8.method_10260() - targetx.method_10260()) <= 1) {
               return false;
            }
         }

         return true;
      }
   }

   public class_2338 target() {
      return this.target;
   }
}
