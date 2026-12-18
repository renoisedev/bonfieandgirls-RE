package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2320;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2420;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public class vA extends class_1352 {
   private int rescanCooldown;
   private static final int SEARCH_HEIGHT = 4;
   private class_2338 current;
   private boolean complained;
   private static final String[] PICK_LINES = new String[]{
      "bonfie.gather_flowers_goal.1",
      "bonfie.gather_flowers_goal.2",
      "bonfie.gather_flowers_goal.3",
      "bonfie.gather_flowers_goal.4",
      "bonfie.gather_flowers_goal.5"
   };
   private static final int RESCAN_COOLDOWN = 100;
   private int stuckTicks;
   private int pickTicks;
   private static final double REACH_SQ = 6.0;
   private int pickedCount;
   private static final String[] NOTHING_LINES = new String[]{"bonfie.gather_flowers_goal.6", "bonfie.gather_flowers_goal.7"};
   private static final int APPROACH_TIMEOUT = 240;
   private int approachTicks;
   private double lastZ;
   private static final int SEARCH_RADIUS = 24;
   private double lastX;
   private static final int PICK_TICKS = 6;
   private final GirlEntity bonfie;

   private void nextPlant() {
      this.current = this.findPlant();
      if (this.current == null) {
         if (!this.complained) {
            this.complained = true;
            this.bonfie.speakToOwner(NOTHING_LINES[this.bonfie.method_6051().method_43048(NOTHING_LINES.length)], 1200);
         }
      } else {
         this.pickTicks = xq.workTicks(this.bonfie, 6);
      }
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.current = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
   }

   private class_2338 findPlant() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();

      for (int var6 = -24; var6 <= 24; var6++) {
         for (int var7 = -24; var7 <= 24; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
               var5.method_10103(var1.method_10263() + var6, var1.method_10264() + var8, var1.method_10260() + var7);
               if (this.isPickable(this.bonfie.method_37908().method_8320(var5))) {
                  double var9 = var1.method_10262(var5);
                  if (var9 < var3) {
                     var3 = var9;
                     var2 = var5.method_10062();
                  }
               }
            }
         }
      }

      return var2;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.pickedCount = 0;
      this.complained = false;
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else {
         this.current = this.findPlant();
         if (this.current == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
            return false;
         } else {
            this.pickTicks = xq.workTicks(this.bonfie, 6);
            return true;
         }
      }
   }

   public vA(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private boolean isPickable(class_2680 state) {
      if (state.method_26215()) {
         return false;
      } else {
         return !state.method_26164(class_3481.field_15480) && !state.method_26164(class_3481.field_20338) && !state.method_26164(class_3481.field_20339)
            ? state.method_26204() instanceof class_2420
            : true;
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.current != null;
   }

   public void method_6268() {
      if (this.current != null) {
         class_2680 var1 = this.bonfie.method_37908().method_8320(this.current);
         if (!this.isPickable(var1)) {
            this.nextPlant();
         } else {
            this.bonfie.method_5988().method_20248(this.current.method_10263() + 0.5, this.current.method_10264() + 0.5, this.current.method_10260() + 0.5);
            if (this.bonfie.method_5649(this.current.method_10263() + 0.5, this.current.method_10264() + 0.5, this.current.method_10260() + 0.5) > 6.0) {
               this.bonfie.setWorkAnim((byte)0);
               if (++this.approachTicks > 240) {
                  this.current = null;
               } else {
                  if (this.bonfie.method_5942().method_6357()) {
                     this.bonfie
                        .method_5942()
                        .method_6337(this.current.method_10263() + 0.5, this.current.method_10264(), this.current.method_10260() + 0.5, 1.0);
                  }

                  this.clearIfStuck();
               }
            } else {
               this.stuckTicks = 0;
               this.approachTicks = 0;
               this.bonfie.method_5942().method_6340();
               this.bonfie.setWorkAnim((byte)4);
               if (--this.pickTicks <= 0) {
                  this.pickTicks = xq.workTicks(this.bonfie, 6);
                  if (var1.method_26204() instanceof class_2320) {
                     xq.breakIntoInventory(this.bonfie, this.current.method_10084(), xq.AXE);
                  }

                  xq.breakIntoInventory(this.bonfie, this.current, xq.AXE);
                  this.pickedCount++;
                  if (this.pickedCount % 8 == 0) {
                     this.bonfie.speakToOwner(PICK_LINES[this.bonfie.method_6051().method_43048(PICK_LINES.length)], 500);
                  }

                  this.nextPlant();
               }
            }
         }
      }
   }

   private boolean isActive() {
      return !(this.bonfie instanceof xY)
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.FLOWERS;
   }

   private void clearIfStuck() {
      double var1 = Math.hypot(this.bonfie.method_23317() - this.lastX, this.bonfie.method_23321() - this.lastZ);
      this.lastX = this.bonfie.method_23317();
      this.lastZ = this.bonfie.method_23321();
      if (var1 > 0.02) {
         this.stuckTicks = 0;
      } else if (++this.stuckTicks >= 12) {
         this.stuckTicks = 0;
         double var3 = this.current.method_10263() + 0.5 - this.bonfie.method_23317();
         double var5 = this.current.method_10260() + 0.5 - this.bonfie.method_23321();
         class_2350 var7 = Math.abs(var3) > Math.abs(var5)
            ? (var3 > 0.0 ? class_2350.field_11034 : class_2350.field_11039)
            : (var5 > 0.0 ? class_2350.field_11035 : class_2350.field_11043);
         xq.clearObstacleAhead(this.bonfie, var7);
      }
   }
}
