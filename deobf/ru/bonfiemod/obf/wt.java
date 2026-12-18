package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.home.RoomStatus;

public class wt extends class_1352 {
   private int paintTimer;
   private int approachTicks;
   private static final double REACH_SQ = 12.25;
   private class_2338 table;
   private static final int ALL_REST_COOLDOWN = 600;
   private final Az stand = new Az();
   private static final int RESCAN_COOLDOWN = 400;
   private static final int APPROACH_TIMEOUT = 240;
   private int lineIndex;
   private int sessionTicks;
   private static final String[] LINES = new String[]{
      "bonfie.paint_pictures_goal.1",
      "bonfie.paint_pictures_goal.2",
      "bonfie.paint_pictures_goal.3",
      "bonfie.paint_pictures_goal.4",
      "bonfie.paint_pictures_goal.5"
   };
   private static final int PAINT_INTERVAL = 300;
   private final GirlEntity bonfie;
   private int rescanCooldown;
   private static final int ALL_SESSION_TICKS = 1200;
   private static final int SEARCH_RADIUS = 16;

   private boolean isDoingEverything() {
      return this.bonfie.getCareTask() == BonfieCareTask.ALL;
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else {
         this.table = this.findTable();
         if (this.table == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 400);
            return false;
         } else {
            return true;
         }
      }
   }

   public void method_6268() {
      if (this.table != null) {
         this.sessionTicks++;
         double var1 = this.table.method_10263() + 0.5;
         double var3 = this.table.method_10264() + 0.5;
         double var5 = this.table.method_10260() + 0.5;
         this.bonfie.method_5988().method_20248(var1, var3, var5);
         if (this.bonfie.method_5649(var1, var3, var5) > 12.25) {
            this.stand.idle(this.bonfie);
            if (++this.approachTicks > 240) {
               this.table = null;
            } else {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(var1, this.table.method_10264(), var5, 0.8);
               }
            }
         } else if (this.stand.arrive(this.bonfie, this.table)) {
            this.stand.work(this.bonfie, 5, class_1799.field_8037);
            if (--this.paintTimer <= 0) {
               this.paintTimer = 300;
               this.paintOne();
            }
         }
      }
   }

   private boolean isActive() {
      return this.bonfie instanceof xY var1
         && var1.getVariant() == CompanionVariant.FRENNI
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.CARETAKER
         && this.bonfie.getCareTask().includes(BonfieCareTask.PAINT)
         && Ao.allowed(this.bonfie, BonfieCareTask.PAINT);
   }

   private boolean isTable(class_2338 pos) {
      return this.bonfie.method_37908().method_8320(pos).method_27852(class_2246.field_16336);
   }

   public boolean method_6266() {
      return this.isActive() && this.table != null && this.isTable(this.table) ? !this.isDoingEverything() || this.sessionTicks <= 1200 : false;
   }

   private class_2338 findTable() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.WORKSHOP, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-16, -5, -16), var1.method_10069(16, 5, 16))) {
         if (this.isTable(var6)) {
            double var7 = var6.method_19770(this.bonfie.method_19538());
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      return var2;
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.sessionTicks = 0;
      this.paintTimer = 300;
   }

   private void paintOne() {
      this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_8892));
      Ao.produced(this.bonfie, BonfieCareTask.PAINT, 1);
      if (this.bonfie.method_37908() instanceof class_3218 var1) {
         var1.method_14199(EW.CONTACT_HEART, this.bonfie.method_23317(), this.bonfie.method_23323(1.0), this.bonfie.method_23321(), 6, 0.3, 0.3, 0.3, 0.01);
      }

      this.bonfie.speakToOwner(LINES[this.lineIndex++ % LINES.length], 600);
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.table = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, this.isDoingEverything() ? 600 : 400);
   }

   public wt(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
