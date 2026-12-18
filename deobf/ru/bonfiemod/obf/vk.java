package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class vk extends class_1352 {
   private class_2338 fire;
   private static final String[] DONE_LINES = new String[]{"bonfie.extinguish_fire_goal.5", "bonfie.extinguish_fire_goal.6", "bonfie.extinguish_fire_goal.7"};
   private final GirlEntity bonfie;
   private static final int SEARCH_RADIUS = 40;
   private static final int SCAN_BUDGET = 60000;
   private static final double REACH_SQ = 25.0;
   private boolean announced;
   private int approachTicks;
   private static final int WORK_RADIUS = 4;
   private int rescanCooldown;
   private static final int APPROACH_TIMEOUT = 200;
   private static final int RESCAN_COOLDOWN = 40;
   private static final int SEARCH_HEIGHT = 5;
   private static final String[] START_LINES = new String[]{
      "bonfie.extinguish_fire_goal.1", "bonfie.extinguish_fire_goal.2", "bonfie.extinguish_fire_goal.3", "bonfie.extinguish_fire_goal.4"
   };

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (this.rescanCooldown > 0) {
         this.rescanCooldown--;
         return false;
      } else {
         this.fire = this.findNearestFire();
         if (this.fire == null) {
            this.rescanCooldown = 40;
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.fire = null;
      this.rescanCooldown = 40;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.announced = false;
   }

   private boolean isFire(class_2338 pos) {
      class_2248 var2 = this.bonfie.method_37908().method_8320(pos).method_26204();
      return var2 == class_2246.field_10036 || var2 == class_2246.field_22089;
   }

   private void extinguishAround(class_2338 center) {
      if (this.bonfie.method_37908() instanceof class_3218 var2) {
         boolean var6 = false;

         for (class_2338 var5 : class_2338.method_10097(center.method_10069(-4, -4, -4), center.method_10069(4, 4, 4))) {
            if (this.isFire(var5)) {
               var2.method_8650(var5, false);
               var2.method_14199(
                  class_2398.field_11237, var5.method_10263() + 0.5, var5.method_10264() + 0.5, var5.method_10260() + 0.5, 3, 0.2, 0.2, 0.2, 0.01
               );
               var6 = true;
            }
         }

         if (var6) {
            var2.method_8396(null, center, class_3417.field_15102, class_3419.field_15245, 0.9F, 1.0F);
         }
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.fire != null;
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && !this.bonfie.isHeldStill()
         && this.bonfie.method_5968() == null
         && (this.bonfie.getMode() == BonfieMode.WANDER || this.bonfie.getMode() == BonfieMode.CARETAKER);
   }

   private class_2338 findNearestFire() {
      class_2338 var1 = this.bonfie.method_24515();
      int var2 = 0;

      for (int var3 = 1; var3 <= 40; var3++) {
         for (int var4 = -var3; var4 <= var3; var4++) {
            for (int var5 = -var3; var5 <= var3; var5++) {
               if (Math.max(Math.abs(var4), Math.abs(var5)) == var3) {
                  for (int var6 = -5; var6 <= 5; var6++) {
                     if (++var2 > 60000) {
                        return null;
                     }

                     class_2338 var7 = var1.method_10069(var4, var6, var5);
                     if (this.isFire(var7)) {
                        return var7.method_10062();
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   public vk(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      if (this.fire != null) {
         if (!this.announced) {
            this.announced = true;
            this.bonfie.speakToOwner(START_LINES[this.bonfie.method_6051().method_43048(START_LINES.length)], 0);
         }

         double var1 = this.fire.method_10263() + 0.5;
         double var3 = this.fire.method_10264() + 0.5;
         double var5 = this.fire.method_10260() + 0.5;
         this.bonfie.method_5988().method_20248(var1, var3, var5);
         if (this.bonfie.method_5649(var1, var3, var5) > 25.0) {
            if (++this.approachTicks > 200) {
               this.fire = null;
            } else {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(var1, this.fire.method_10264(), var5, 1.2);
               }
            }
         } else {
            this.approachTicks = 0;
            this.bonfie.method_5942().method_6340();
            this.extinguishAround(this.fire);
            this.fire = this.findNearestFire();
            if (this.fire == null) {
               this.bonfie.speakToOwner(DONE_LINES[this.bonfie.method_6051().method_43048(DONE_LINES.length)], 200);
            }
         }
      }
   }
}
