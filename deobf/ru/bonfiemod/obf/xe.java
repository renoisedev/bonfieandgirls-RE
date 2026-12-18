package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_3195;
import net.minecraft.class_3218;
import net.minecraft.class_6862;
import net.minecraft.class_7924;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieMode;

public class xe extends class_1352 {
   private int repathTimer;
   private static final double ARRIVE_DIST = 12.0;
   private static final int REPATH_INTERVAL = 10;
   private final GirlEntity bonfie;
   private static final double RESUME_SQ = 144.0;
   private int waitTalkCooldown;
   public static final int COOLDOWN = 12000;
   private static final double WAIT_SQ = 484.0;
   private static final class_6862<class_3195> TREASURE_TARGETS = class_6862.method_40092(class_7924.field_41246, new class_2960("bonfie", "treasure_targets"));
   private boolean waiting;
   private class_2338 treasure;
   private static final int LOCATE_RADIUS_CHUNKS = 50;

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
      this.treasure = null;
      this.waiting = false;
   }

   public boolean method_6264() {
      return this.bonfie.getMode() == BonfieMode.TREASURE && !this.bonfie.isLyingInBed() && !this.bonfie.method_24345();
   }

   public boolean method_6266() {
      class_1309 var1 = this.bonfie.method_35057();
      return this.bonfie.getMode() == BonfieMode.TREASURE && this.treasure != null && var1 != null && var1.method_5805();
   }

   public xe(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6269() {
      this.repathTimer = 0;
      this.waitTalkCooldown = 0;
      this.waiting = false;
      this.treasure = this.locateNearestStructure();
      if (this.treasure == null) {
         this.bonfie.speakToOwner("bonfie.treasure_hunt_goal.1", 0);
         this.finishToFollow(false);
      } else {
         this.bonfie.speakToOwner("bonfie.treasure_hunt_goal.2", 0);
      }
   }

   private class_2338 locateNearestStructure() {
      return this.bonfie.method_37908() instanceof class_3218 var1 ? var1.method_8487(TREASURE_TARGETS, this.bonfie.method_24515(), 50, false) : null;
   }

   public void method_6268() {
      if (this.treasure != null) {
         class_1309 var1 = this.bonfie.method_35057();
         if (var1 != null) {
            double var2 = this.treasure.method_10263() + 0.5 - this.bonfie.method_23317();
            double var4 = this.treasure.method_10260() + 0.5 - this.bonfie.method_23321();
            double var6 = Math.sqrt(var2 * var2 + var4 * var4);
            if (var6 < 12.0) {
               this.bonfie.method_5942().method_6340();
               this.bonfie.requestAction("nod_smile");
               this.bonfie.speakToOwner("bonfie.treasure_hunt_goal.3", 0);
               this.finishToFollow(true);
            } else {
               double var8 = this.bonfie.method_5858(var1);
               if (!this.waiting && var8 > 484.0) {
                  this.waiting = true;
                  this.bonfie.method_5942().method_6340();
               } else if (this.waiting && var8 < 144.0) {
                  this.waiting = false;
               }

               if (this.waiting) {
                  this.bonfie.method_5988().method_35111(var1);
                  this.bonfie.method_5942().method_6340();
                  if (--this.waitTalkCooldown <= 0) {
                     this.waitTalkCooldown = 120;
                     this.bonfie.speakToOwner("bonfie.treasure_hunt_goal.4", 120);
                  }
               } else {
                  this.bonfie.method_5988().method_20248(this.treasure.method_10263() + 0.5, this.bonfie.method_23318(), this.treasure.method_10260() + 0.5);
                  if (--this.repathTimer <= 0 || this.bonfie.method_5942().method_6357()) {
                     this.repathTimer = 10;
                     double var10 = Math.min(var6, 14.0);
                     double var12 = this.bonfie.method_23317() + var2 / var6 * var10;
                     double var14 = this.bonfie.method_23321() + var4 / var6 * var10;
                     this.bonfie.method_5942().method_6337(var12, this.bonfie.method_23318(), var14, 1.05);
                  }
               }
            }
         }
      }
   }

   private void finishToFollow(boolean startCooldown) {
      if (startCooldown) {
         this.bonfie.startTreasureCooldown(12000);
      }

      this.treasure = null;
      this.bonfie.setMode(BonfieMode.FOLLOW);
   }
}
