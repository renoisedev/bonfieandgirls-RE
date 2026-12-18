package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2338.class_2339;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;

public class xm extends class_1352 {
   private boolean saidNoTorch;
   private static final double REACH_SQ = 6.0;
   private static final int RESCAN_COOLDOWN = 120;
   private static final String[] PLACED_LINES = new String[]{
      "bonfie.ward_torch_goal.1", "bonfie.ward_torch_goal.2", "bonfie.ward_torch_goal.3", "bonfie.ward_torch_goal.4"
   };
   private static final String[] NO_TORCH_LINES = new String[]{"bonfie.ward_torch_goal.5", "bonfie.ward_torch_goal.6"};
   private static final int HEIGHT = 3;
   private static final int APPROACH_TIMEOUT = 240;
   private class_2338 spot;
   private boolean saidDone;
   private int approachTicks;
   private final GirlEntity girl;
   private int rescanCooldown;
   private static final String[] DONE_LINES = new String[]{"bonfie.ward_torch_goal.7", "bonfie.ward_torch_goal.8"};

   private boolean takeTorch() {
      tm var1 = this.girl.getBonfieInventory();

      for (int var2 = 0; var2 < var1.method_5439(); var2++) {
         class_1799 var3 = var1.method_5438(var2);
         if (var3.method_31574(class_1802.field_8810)) {
            var3.method_7934(1);
            var1.method_5431();
            return true;
         }
      }

      return false;
   }

   private boolean hasTorch() {
      return this.countTorches() > 0;
   }

   public xm(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private class_2338 findDarkSpot() {
      class_2338 var1 = this.girl.getHomePos().orElse(this.girl.method_24515());
      class_2338 var2 = null;
      double var3 = Double.MAX_VALUE;
      class_2339 var5 = new class_2339();
      An var6 = this.girl.getCareSettings();
      int var7 = var6.radius(BonfieCareTask.WARDS);
      int var8 = var6.darkLevel();

      for (int var9 = -var7; var9 <= var7; var9++) {
         for (int var10 = -var7; var10 <= var7; var10++) {
            for (int var11 = -3; var11 <= 3; var11++) {
               var5.method_10103(var1.method_10263() + var9, var1.method_10264() + var11, var1.method_10260() + var10);
               if (this.girl.method_37908().method_8320(var5).method_26215()
                  && this.girl.method_37908().method_8320(var5.method_10074()).method_26212(this.girl.method_37908(), var5.method_10074())
                  && this.girl.method_37908().method_8314(class_1944.field_9282, var5) <= var8) {
                  double var12 = this.girl.method_5649(var5.method_10263() + 0.5, var5.method_10264(), var5.method_10260() + 0.5);
                  if (var12 < var3) {
                     var3 = var12;
                     var2 = var5.method_10062();
                  }
               }
            }
         }
      }

      return var2;
   }

   public void method_6268() {
      if (this.spot != null) {
         this.approachTicks++;
         this.girl.method_5988().method_20248(this.spot.method_10263() + 0.5, this.spot.method_10264() + 0.5, this.spot.method_10260() + 0.5);
         double var1 = this.girl.method_5649(this.spot.method_10263() + 0.5, this.spot.method_10264(), this.spot.method_10260() + 0.5);
         if (var1 > 6.0) {
            class_2338 var3 = xq.standingSpotNear(this.girl, this.spot);
            if (var3 == null) {
               this.spot = null;
            } else {
               this.girl.method_5942().method_6337(var3.method_10263() + 0.5, var3.method_10264(), var3.method_10260() + 0.5, 1.0);
            }
         } else {
            this.girl.method_5942().method_6340();
            if (!this.takeTorch()) {
               this.spot = null;
            } else {
               this.girl.method_37908().method_8501(this.spot, class_2246.field_10336.method_9564());
               Ao.produced(this.girl, BonfieCareTask.WARDS, 1);
               this.girl.method_37908().method_8396(null, this.spot, class_3417.field_14718, class_3419.field_15245, 0.8F, 1.0F);
               this.girl.speakToOwner(PLACED_LINES[this.girl.method_6051().method_43048(PLACED_LINES.length)], 900);
               this.spot = null;
            }
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
   }

   private boolean isActive() {
      if (this.girl instanceof xY var1) {
         return var1.getVariant() != CompanionVariant.LUCIA
            ? false
            : !this.girl.isLyingInBed()
               && !this.girl.method_24345()
               && this.girl.method_5968() == null
               && this.girl.getMode() == BonfieMode.CARETAKER
               && this.girl.getCareTask().includes(BonfieCareTask.WARDS)
               && Ao.allowed(this.girl, BonfieCareTask.WARDS);
      } else {
         return false;
      }
   }

   public boolean method_6264() {
      if (!this.isActive()) {
         return false;
      } else if (xq.cooldownLeft(this.girl, this.rescanCooldown) > 0) {
         return false;
      } else if (!this.hasTorch()) {
         this.rescanCooldown = xq.cooldownUntil(this.girl, 120);
         if (!this.saidNoTorch) {
            this.saidNoTorch = true;
            this.girl.speakToOwner(NO_TORCH_LINES[this.girl.method_6051().method_43048(NO_TORCH_LINES.length)], 1800);
         }

         return false;
      } else {
         this.saidNoTorch = false;
         this.spot = this.findDarkSpot();
         if (this.spot == null) {
            this.rescanCooldown = xq.cooldownUntil(this.girl, 120);
            if (!this.saidDone) {
               this.saidDone = true;
               this.girl.speakToOwner(DONE_LINES[this.girl.method_6051().method_43048(DONE_LINES.length)], 2400);
            }

            return false;
         } else {
            this.saidDone = false;
            return true;
         }
      }
   }

   public void method_6270() {
      this.girl.clearWorkState();
      this.girl.method_5942().method_6340();
      this.spot = null;
      this.rescanCooldown = xq.cooldownUntil(this.girl, 120);
   }

   public boolean method_6266() {
      return this.isActive() && this.spot != null && this.approachTicks < 240 && this.girl.method_37908().method_8320(this.spot).method_26215();
   }

   private int countTorches() {
      int var1 = 0;
      tm var2 = this.girl.getBonfieInventory();

      for (int var3 = 0; var3 < var2.method_5439(); var3++) {
         class_1799 var4 = var2.method_5438(var3);
         if (var4.method_31574(class_1802.field_8810)) {
            var1 += var4.method_7947();
         }
      }

      return var1;
   }
}
