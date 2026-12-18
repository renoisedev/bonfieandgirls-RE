package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1569;
import net.minecraft.class_238;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class xg extends class_1352 {
   private static final int RESCAN_COOLDOWN = 100;
   private int reportCooldown;
   private final GirlEntity girl;
   private class_1309 prey;
   private boolean saidEmpty;
   private static final double SEARCH_HEIGHT = 8.0;
   private static final int REPORT_COOLDOWN = 600;
   private int rescanCooldown;
   private static final String[] EMPTY_LINES = new String[]{"bonfie.undead_hunt_goal.5", "bonfie.undead_hunt_goal.6"};
   private static final double SEARCH_RADIUS = 24.0;
   private static final String[] FOUND_LINES = new String[]{
      "bonfie.undead_hunt_goal.1", "bonfie.undead_hunt_goal.2", "bonfie.undead_hunt_goal.3", "bonfie.undead_hunt_goal.4"
   };

   public void method_6270() {
      this.prey = null;
      this.rescanCooldown = 100;
   }

   private boolean isActive() {
      if (this.girl instanceof xY var1) {
         return var1.getVariant() != CompanionVariant.LUCIA
            ? false
            : !this.girl.isLyingInBed()
               && !this.girl.method_24345()
               && this.girl.getMode() == BonfieMode.GATHER
               && this.girl.getGatherTask() == BonfieGatherTask.UNDEAD_HUNT;
      } else {
         return false;
      }
   }

   public boolean method_6266() {
      return this.isActive() && this.prey != null && this.prey.method_5805() && this.girl.method_5858(this.prey) <= 864.0;
   }

   public void method_6268() {
      if (this.prey != null) {
         this.girl.method_5988().method_6226(this.prey, 30.0F, 30.0F);
         if (this.girl.method_5968() == null && this.prey.method_5805()) {
            this.girl.method_5980(this.prey);
         }
      }
   }

   public xg(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18406));
   }

   private class_1309 findUndead() {
      class_238 var1 = this.girl.method_5829().method_1009(24.0, 8.0, 24.0);
      List var2 = this.girl
         .method_37908()
         .method_8390(class_1309.class, var1, e -> e.method_5805() && e.method_5999() && e instanceof class_1569 && this.girl.method_6057(e));
      class_1309 var3 = null;
      double var4 = Double.MAX_VALUE;

      for (class_1309 var7 : var2) {
         double var8 = this.girl.method_5858(var7);
         if (var8 < var4) {
            var4 = var8;
            var3 = var7;
         }
      }

      return var3;
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else {
         if (this.reportCooldown > 0) {
            this.reportCooldown--;
         }

         if (this.rescanCooldown > 0) {
            this.rescanCooldown--;
            return false;
         } else {
            this.prey = this.findUndead();
            if (this.prey == null) {
               this.rescanCooldown = 100;
               if (!this.saidEmpty && this.reportCooldown <= 0) {
                  this.saidEmpty = true;
                  this.reportCooldown = 600;
                  this.girl.speakToOwner(EMPTY_LINES[this.girl.method_6051().method_43048(EMPTY_LINES.length)], 1200);
               }

               return false;
            } else {
               this.saidEmpty = false;
               return true;
            }
         }
      }
   }

   public void method_6269() {
      if (this.prey != null) {
         this.girl.method_5980(this.prey);
         if (this.reportCooldown <= 0) {
            this.reportCooldown = 600;
            this.girl.speakToOwner(FOUND_LINES[this.girl.method_6051().method_43048(FOUND_LINES.length)], 600);
         }
      }
   }
}
