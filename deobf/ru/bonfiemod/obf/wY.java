package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class wY extends class_1352 {
   private static final int NOTHING_COOLDOWN = 600;
   private int workTicks;
   private int cooldown;
   private static final int SEARCH_RADIUS = 24;
   private class_2338 target;
   private final GirlEntity bonfie;

   public boolean method_6266() {
      return this.isActive() && this.target != null;
   }

   public void method_6270() {
      this.bonfie.clearWorkState();
      this.bonfie.method_5942().method_6340();
      this.target = null;
   }

   private class_2338 findSnowOrIce() {
      class_2338 var1 = this.bonfie.method_24515();
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-24, -4, -24), var1.method_10069(24, 4, 24))) {
         if (this.isSnowOrIce(var6)) {
            double var7 = var1.method_10262(var6);
            if (var7 < var3) {
               var3 = var7;
               var2 = var6.method_10062();
            }
         }
      }

      return var2;
   }

   private boolean isSnowOrIce(class_2338 p) {
      class_2680 var2 = this.bonfie.method_37908().method_8320(p);
      return var2.method_27852(class_2246.field_10477)
         || var2.method_27852(class_2246.field_10491)
         || var2.method_27852(class_2246.field_10295)
         || var2.method_27852(class_2246.field_10225)
         || var2.method_27852(class_2246.field_10384);
   }

   public wY(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         this.target = this.findSnowOrIce();
         if (this.target == null) {
            this.bonfie.speakToOwner("bonfie.snow_ice_gather_goal.1", 1800);
            this.cooldown = xq.cooldownUntil(this.bonfie, 600);
            return false;
         } else {
            return true;
         }
      }
   }

   private boolean isActive() {
      return this.bonfie instanceof xY var1
         && var1.getVariant() == CompanionVariant.FEXA
         && !this.bonfie.isLyingInBed()
         && !this.bonfie.method_24345()
         && this.bonfie.method_5968() == null
         && this.bonfie.getMode() == BonfieMode.GATHER
         && this.bonfie.getGatherTask() == BonfieGatherTask.SNOW_ICE;
   }

   public void method_6268() {
      if (this.target != null) {
         if (!this.isSnowOrIce(this.target)) {
            this.target = null;
         } else {
            double var1 = this.bonfie.method_5649(this.target.method_10263() + 0.5, this.target.method_10264() + 0.5, this.target.method_10260() + 0.5);
            if (var1 > 5.5) {
               this.bonfie.setWorkAnim((byte)0);
               this.workTicks = 0;
               if (this.bonfie.method_5942().method_6357()) {
                  this.bonfie.method_5942().method_6337(this.target.method_10263() + 0.5, this.target.method_10264(), this.target.method_10260() + 0.5, 0.85);
               }
            } else {
               this.bonfie.method_5942().method_6340();
               this.bonfie.method_5988().method_20248(this.target.method_10263() + 0.5, this.target.method_10264() + 0.5, this.target.method_10260() + 0.5);
               this.bonfie.setWorkAnim((byte)2);
               if (++this.workTicks >= xq.workTicks(this.bonfie, 30)) {
                  this.workTicks = 0;
                  class_1799 var3 = xq.PICKAXE.method_7972();
                  var3.method_7978(class_1893.field_9099, 1);
                  xq.breakIntoInventory(this.bonfie, this.target, var3);
                  this.target = null;
                  this.cooldown = xq.cooldownUntil(this.bonfie, 10);
               }
            }
         }
      }
   }
}
