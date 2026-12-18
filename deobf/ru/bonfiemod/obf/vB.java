package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4481;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class vB extends class_1352 {
   private int harvestTimer;
   private class_2338 hive;
   private static final double REACH_SQ = 9.0;
   private static final int SEARCH_RADIUS = 24;
   private int rescanCooldown;
   private static final String[] HARVEST_LINES = new String[]{
      "bonfie.gather_honey_goal.1", "bonfie.gather_honey_goal.2", "bonfie.gather_honey_goal.3", "bonfie.gather_honey_goal.4", "bonfie.gather_honey_goal.5"
   };
   private static final String[] NOTHING_LINES = new String[]{"bonfie.gather_honey_goal.6", "bonfie.gather_honey_goal.7"};
   private static final int REACH_HEIGHT = 6;
   private boolean complained;
   private final GirlEntity bonfie;
   private int approachTicks;
   private static final int APPROACH_TIMEOUT = 300;
   private static final int RESCAN_COOLDOWN = 100;
   private static final int SEARCH_HEIGHT = 6;
   private final Az stand = new Az();
   private static final int HARVEST_INTERVAL = 200;

   public void method_6269() {
      this.approachTicks = 0;
      this.stand.reset();
      this.harvestTimer = 200;
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.rescanCooldown) > 0) {
         return false;
      } else {
         this.hive = this.findHive();
         if (this.hive == null) {
            this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
            if (!this.complained) {
               this.complained = true;
               this.bonfie.speakToOwner(NOTHING_LINES[this.bonfie.method_6051().method_43048(NOTHING_LINES.length)], 1200);
            }

            return false;
         } else {
            this.complained = false;
            return true;
         }
      }
   }

   public void method_6268() {
      if (this.hive != null) {
         this.bonfie.method_5988().method_20248(this.hive.method_10263() + 0.5, this.hive.method_10264() + 0.5, this.hive.method_10260() + 0.5);
         double var1 = this.hive.method_10263() + 0.5 - this.bonfie.method_23317();
         double var3 = this.hive.method_10260() + 0.5 - this.bonfie.method_23321();
         int var5 = this.hive.method_10264() - this.bonfie.method_24515().method_10264();
         boolean var6 = var1 * var1 + var3 * var3 <= 9.0 && var5 <= 6 && var5 >= -2;
         if (!var6) {
            this.stand.idle(this.bonfie);
            if (++this.approachTicks > 300) {
               this.hive = null;
            } else {
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(this.hive.method_10263() + 0.5, this.hive.method_10264(), this.hive.method_10260() + 0.5, 1.0);
               }
            }
         } else {
            this.approachTicks = 0;
            if (this.stand.arrive(this.bonfie, this.hive)) {
               this.stand.work(this.bonfie, 9, class_1799.field_8037);
               if (--this.harvestTimer <= 0) {
                  this.harvestTimer = 200;
                  if (this.bonfie.method_37908() instanceof class_3218 var7) {
                     boolean var11 = this.bonfie instanceof xY var9 && var9.getVariant() == CompanionVariant.FRENNI;
                     this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_20417, var11 ? 3 : 1));
                     if (var11) {
                        this.bonfie.addToInventoryOrDrop(new class_1799(class_1802.field_20414));
                     }

                     class_2680 var12 = var7.method_8320(this.hive);
                     if ((Integer)var12.method_11654(class_4481.field_20420) > 0) {
                        var7.method_8652(this.hive, (class_2680)var12.method_11657(class_4481.field_20420, 0), 3);
                     }

                     var7.method_8396(null, this.hive, class_3417.field_20611, class_3419.field_15254, 0.8F, 1.0F);
                  }

                  this.bonfie.speakToOwner(HARVEST_LINES[this.bonfie.method_6051().method_43048(HARVEST_LINES.length)], 400);
               }
            }
         }
      }
   }

   private boolean isHive(class_2338 pos) {
      return this.bonfie.method_37908().method_8320(pos).method_26204() instanceof class_4481;
   }

   public boolean method_6266() {
      return this.isActive() && this.hive != null && this.isHive(this.hive);
   }

   private boolean isActive() {
      return !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.HONEY;
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.hive = null;
      this.rescanCooldown = xq.cooldownUntil(this.bonfie, 100);
   }

   private class_2338 findHive() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();

      for (int var6 = -24; var6 <= 24; var6++) {
         for (int var7 = -24; var7 <= 24; var7++) {
            for (int var8 = -6; var8 <= 6; var8++) {
               var5.method_10103(var1.method_10263() + var6, var1.method_10264() + var8, var1.method_10260() + var7);
               if (this.isHive(var5)) {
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

   public vB(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
