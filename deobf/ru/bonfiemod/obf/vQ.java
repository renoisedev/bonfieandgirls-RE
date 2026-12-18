package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3920;
import net.minecraft.class_3922;
import net.minecraft.class_3924;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.home.RoomStatus;

public class vQ extends class_1352 {
   private int approachTicks;
   private int rescanCooldown;
   private final Az stand = new Az();
   private static final int RESUME_COOLDOWN = 60;
   private static final String[] NO_CAMPFIRE_LINES = new String[]{"bonfie.hearth_goal.6", "bonfie.hearth_goal.7"};
   private static final int APPROACH_TIMEOUT = 300;
   private static final int RADIUS = 6;
   private int workTimer;
   private final GirlEntity girl;
   private static final String[] COOK_LINES = new String[]{"bonfie.hearth_goal.3", "bonfie.hearth_goal.4", "bonfie.hearth_goal.5"};
   private class_2338 target;
   private boolean placing;
   private int lineIndex;
   private static final int RESCAN_COOLDOWN = 200;
   private boolean saidNoCampfire;
   private static final int HEIGHT = 3;
   private static final String[] LIT_LINES = new String[]{"bonfie.hearth_goal.1", "bonfie.hearth_goal.2"};
   private static final double REACH_SQ = 6.0;

   public vQ(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.girl, this.rescanCooldown) > 0) {
         return false;
      } else {
         class_2338 var1 = this.findCampfire();
         if (var1 != null) {
            if (this.rawSlot() >= 0 && this.hasFreeSlot(var1)) {
               this.target = var1;
               this.placing = false;
               this.saidNoCampfire = false;
               return true;
            } else {
               this.rescanCooldown = xq.cooldownUntil(this.girl, 200);
               return false;
            }
         } else if (!this.hasCampfire()) {
            this.rescanCooldown = xq.cooldownUntil(this.girl, 200);
            if (!this.saidNoCampfire) {
               this.saidNoCampfire = true;
               this.girl.speakToOwner(NO_CAMPFIRE_LINES[this.girl.method_6051().method_43048(NO_CAMPFIRE_LINES.length)], 2400);
            }

            return false;
         } else {
            this.target = this.findSpot();
            if (this.target == null) {
               this.rescanCooldown = xq.cooldownUntil(this.girl, 200);
               return false;
            } else {
               this.placing = true;
               this.saidNoCampfire = false;
               return true;
            }
         }
      }
   }

   private boolean hasFreeSlot(class_2338 fire) {
      if (this.girl.method_37908().method_8321(fire) instanceof class_3924 var2) {
         for (class_1799 var4 : var2.method_17505()) {
            if (var4.method_7960()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.workTimer = 20;
   }

   private class_2338 scan(Predicate<class_2338> fits) {
      class_2338 var2 = xq.searchCentre(this.girl, RoomStatus.KITCHEN, this.girl.getHomePos().orElse(this.girl.method_24515()));
      class_2338 var3 = null;
      double var4 = Double.MAX_VALUE;
      class_2339 var6 = new class_2339();

      for (int var7 = -6; var7 <= 6; var7++) {
         for (int var8 = -6; var8 <= 6; var8++) {
            for (int var9 = -3; var9 <= 3; var9++) {
               var6.method_10103(var2.method_10263() + var7, var2.method_10264() + var9, var2.method_10260() + var8);
               if (fits.test(var6)) {
                  double var10 = this.girl.method_5649(var6.method_10263() + 0.5, var6.method_10264(), var6.method_10260() + 0.5);
                  if (var10 < var4) {
                     var4 = var10;
                     var3 = var6.method_10062();
                  }
               }
            }
         }
      }

      return var3;
   }

   public void method_6268() {
      if (this.target != null) {
         this.approachTicks++;
         double var1 = this.target.method_10263() + 0.5;
         double var3 = this.target.method_10264() + 0.5;
         double var5 = this.target.method_10260() + 0.5;
         this.girl.method_5988().method_20248(var1, var3, var5);
         if (!(this.girl.method_5649(var1, var3, var5) > 6.0)) {
            if (this.stand.arrive(this.girl, this.target)) {
               this.stand.work(this.girl, 11, class_1799.field_8037);
               if (this.stand.loopTicks(this.girl) >= Ay.TICKS[11]) {
                  if (--this.workTimer <= 0) {
                     this.workTimer = 60;
                     if (this.placing) {
                        this.placeCampfire();
                     } else {
                        this.putFood();
                     }

                     this.target = null;
                  }
               }
            }
         } else {
            this.girl.clearWorkState();
            this.stand.idle(this.girl);
            if (this.girl.method_5942().method_6357()) {
               class_2338 var7 = xq.standingSpotNear(this.girl, this.target);
               if (var7 == null || !this.girl.method_5942().method_6337(var7.method_10263() + 0.5, var7.method_10264(), var7.method_10260() + 0.5, 0.9)) {
                  this.target = null;
               }
            }
         }
      }
   }

   private void placeCampfire() {
      tm var1 = this.girl.getBonfieInventory();

      for (int var2 = 0; var2 < var1.method_5439(); var2++) {
         class_1799 var3 = var1.method_5438(var2);
         if (var3.method_31574(class_1802.field_17346)) {
            var3.method_7934(1);
            var1.method_5431();
            this.girl.method_37908().method_8501(this.target, class_2246.field_17350.method_9564());
            this.girl.method_37908().method_8396(null, this.target, class_3417.field_15013, class_3419.field_15245, 0.7F, 1.0F);
            this.girl.speakToOwner(LIT_LINES[this.girl.method_6051().method_43048(LIT_LINES.length)], 1200);
            return;
         }
      }
   }

   private boolean isActive() {
      if (this.girl instanceof xY var1) {
         return var1.getVariant() != CompanionVariant.RUBIE
            ? false
            : !this.girl.isLyingInBed()
               && !this.girl.method_24345()
               && this.girl.method_5968() == null
               && this.girl.getMode() == BonfieMode.CARETAKER
               && this.girl.getCareTask().includes(BonfieCareTask.HEARTH)
               && Ao.allowed(this.girl, BonfieCareTask.HEARTH);
      } else {
         return false;
      }
   }

   public void method_6270() {
      this.girl.clearWorkState();
      this.girl.method_5942().method_6340();
      this.target = null;
      this.rescanCooldown = xq.cooldownUntil(this.girl, 60);
   }

   private class_2338 findSpot() {
      return this.scan(
         p -> this.girl.method_37908().method_8320(p).method_26215()
            && this.girl.method_37908().method_8320(p.method_10074()).method_26212(this.girl.method_37908(), p.method_10074())
      );
   }

   private void putFood() {
      int var1 = this.rawSlot();
      if (var1 >= 0) {
         if (this.girl.method_37908().method_8321(this.target) instanceof class_3924 var2) {
            tm var8 = this.girl.getBonfieInventory();
            class_1799 var4 = var8.method_5438(var1);
            class_1799 var5 = var4.method_7972();
            var5.method_7939(1);
            Optional var6 = var2.method_17502(var5);
            if (!var6.isEmpty()) {
               int var7 = ((class_3920)var6.get()).method_8167();
               if (var2.method_17503(this.girl, var5, var7)) {
                  var4.method_7934(1);
                  var8.method_5431();
                  Ao.produced(this.girl, BonfieCareTask.HEARTH, 1);
                  this.girl.method_37908().method_8396(null, this.target, class_3417.field_17483, class_3419.field_15245, 0.8F, 1.0F);
                  this.girl.speakToOwner(COOK_LINES[this.lineIndex++ % COOK_LINES.length], 800);
               }
            }
         }
      }
   }

   private class_2338 findCampfire() {
      return this.scan(this::isLitCampfire);
   }

   private boolean hasCampfire() {
      tm var1 = this.girl.getBonfieInventory();

      for (int var2 = 0; var2 < var1.method_5439(); var2++) {
         if (var1.method_5438(var2).method_31574(class_1802.field_17346)) {
            return true;
         }
      }

      return false;
   }

   private int rawSlot() {
      tm var1 = this.girl.getBonfieInventory();

      for (int var2 = 0; var2 < var1.method_5439(); var2++) {
         class_1799 var3 = var1.method_5438(var2);
         if (!var3.method_7960() && this.girl.getCareSettings().hearthFood().accepts(var3)) {
            return var2;
         }
      }

      return -1;
   }

   private boolean isLitCampfire(class_2338 pos) {
      class_2680 var2 = this.girl.method_37908().method_8320(pos);
      return (var2.method_27852(class_2246.field_17350) || var2.method_27852(class_2246.field_23860)) && (Boolean)var2.method_11654(class_3922.field_17352);
   }

   public boolean method_6266() {
      if (!this.isActive() || this.target == null) {
         return false;
      } else if (this.approachTicks > 300) {
         return false;
      } else {
         return this.placing ? this.girl.method_37908().method_8320(this.target).method_26215() : this.isLitCampfire(this.target);
      }
   }
}
