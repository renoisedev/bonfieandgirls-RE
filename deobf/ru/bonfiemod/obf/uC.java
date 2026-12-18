package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3709;
import net.minecraft.class_3721;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;

public class uC extends class_1352 {
   private static final double REACH_SQ = 6.0;
   private class_2338 bell;
   private final GirlEntity bonfie;
   private static final int RESCAN_COOLDOWN = 100;
   private static final int DONE_COOLDOWN = 1200;
   private static final int APPROACH_TIMEOUT = 300;
   private int approachTicks;
   private static final int SCAN_HEIGHT = 3;
   private static final int SCAN_RADIUS = 7;
   private static final String[] BELL_LINES = new String[]{
      "bonfie.bell_ring_goal.1", "bonfie.bell_ring_goal.2", "bonfie.bell_ring_goal.3", "bonfie.bell_ring_goal.4", "bonfie.bell_ring_goal.5"
   };
   private int rescanCooldown;

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isDancing()
         && this.bonfie.method_5968() == null
         && this.bonfie.isWanderLife();
   }

   public void method_6269() {
      this.approachTicks = 0;
   }

   public void method_6268() {
      if (this.bell != null) {
         this.approachTicks++;
         this.bonfie.method_5988().method_20248(this.bell.method_10263() + 0.5, this.bell.method_10264() + 0.5, this.bell.method_10260() + 0.5);
         if (this.bonfie.method_5649(this.bell.method_10263() + 0.5, this.bell.method_10264() + 0.5, this.bell.method_10260() + 0.5) > 6.0) {
            if (this.bonfie.method_5942().method_6357()) {
               this.bonfie.method_5942().method_6337(this.bell.method_10263() + 0.5, this.bell.method_10264(), this.bell.method_10260() + 0.5, 0.9);
            }
         } else {
            this.bonfie.method_5942().method_6340();
            this.ringBell();
            this.bonfie.getAttentionMemory().note(uv.token("bell", this.bell));
            this.bell = null;
            this.rescanCooldown = 1200;
         }
      }
   }

   private class_2338 findBell() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();

      for (int var6 = -7; var6 <= 7; var6++) {
         for (int var7 = -7; var7 <= 7; var7++) {
            for (int var8 = -3; var8 <= 3; var8++) {
               var5.method_10103(var1.method_10263() + var6, var1.method_10264() + var8, var1.method_10260() + var7);
               if (this.bonfie.method_37908().method_8320(var5).method_26204() instanceof class_3709) {
                  class_2338 var9 = var5.method_10062();
                  if (this.bonfie.getAttentionMemory().isFresh(uv.token("bell", var9))) {
                     double var10 = var1.method_10262(var9);
                     if (var10 < var3) {
                        var3 = var10;
                        var2 = var9;
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   public boolean method_6264() {
      if (this.rescanCooldown > 0) {
         this.rescanCooldown--;
         return false;
      } else if (!this.isActive()) {
         return false;
      } else {
         this.bell = this.findBell();
         if (this.bell == null) {
            this.rescanCooldown = 100;
            return false;
         } else if (this.bonfie.method_6051().method_43048(3) != 0) {
            this.rescanCooldown = 100;
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.bell = null;
      this.rescanCooldown = 100;
   }

   public uC(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private void ringBell() {
      this.bonfie.requestAction("punch_attack");
      class_2350 var1 = class_2350.method_10150(this.bonfie.method_36454());
      if (this.bonfie.method_37908().method_8321(this.bell) instanceof class_3721 var2) {
         var2.method_17031(var1);
      }

      this.bonfie.speakToOwner(BELL_LINES[this.bonfie.method_6051().method_43048(BELL_LINES.length)], 600);
   }

   public boolean method_6266() {
      return this.isActive()
         && this.bell != null
         && this.approachTicks < 300
         && this.bonfie.method_37908().method_8320(this.bell).method_26204() instanceof class_3709;
   }
}
