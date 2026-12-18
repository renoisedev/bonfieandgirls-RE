package ru.bonfiemod.obf;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1352;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieCareTask;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.home.RoomStatus;

public class uY extends class_1352 {
   private final vD unreachable = new vD();
   private final GirlEntity bonfie;
   private static final int NOTHING_COOLDOWN = 200;
   private int noPath;
   private class_2338 targetCrop;
   private static final int APPROACH_TIMEOUT = 400;
   private int cooldown;
   private int approachTicks;

   private class_2338 findRipeCrop() {
      class_2338 var1 = xq.searchCentre(this.bonfie, RoomStatus.VEGETABLE, this.bonfie.getHomePos().orElse(this.bonfie.method_24515()));
      An var2 = this.bonfie.getCareSettings();
      int var3 = var2.radius(BonfieCareTask.CROPS);
      Aj var4 = var2.crop();

      for (class_2338 var6 : class_2338.method_10097(var1.method_10069(-var3, -4, -var3), var1.method_10069(var3, 4, var3))) {
         class_2680 var7 = this.bonfie.method_37908().method_8320(var6);
         if (var7.method_26204() instanceof class_2302 var8 && var8.method_9825(var7) && var4.accepts(var8) && !this.unreachable.has(this.bonfie, var6)) {
            return var6.method_10062();
         }
      }

      return null;
   }

   public boolean method_6266() {
      return !this.bonfie.isLyingInBed() && this.bonfie.getMode() == BonfieMode.CARETAKER && this.targetCrop != null;
   }

   public boolean method_6264() {
      if (this.bonfie.isLyingInBed()) {
         return false;
      } else if (this.bonfie.getMode() != BonfieMode.CARETAKER) {
         return false;
      } else if (!this.bonfie.getCareTask().includes(BonfieCareTask.CROPS)) {
         return false;
      } else if (!Ao.allowed(this.bonfie, BonfieCareTask.CROPS)) {
         return false;
      } else if (xq.cooldownLeft(this.bonfie, this.cooldown) > 0) {
         return false;
      } else {
         this.targetCrop = this.findRipeCrop();
         if (this.targetCrop == null) {
            this.cooldown = xq.cooldownUntil(this.bonfie, 200);
            return false;
         } else {
            this.approachTicks = 0;
            this.noPath = 0;
            return true;
         }
      }
   }

   public uY(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405));
   }

   public void method_6268() {
      if (this.targetCrop != null) {
         if (++this.approachTicks > 400) {
            this.unreachable.add(this.bonfie, this.targetCrop);
            this.targetCrop = null;
            this.cooldown = xq.cooldownUntil(this.bonfie, 200);
            this.bonfie.method_5942().method_6340();
         } else {
            double var1 = this.bonfie.method_24515().method_10262(this.targetCrop);
            if (var1 > 2.5) {
               double var3 = 0.7 * Ed.getWorkEfficiencyMultiplier(this.bonfie);
               if (!this.bonfie
                     .method_5942()
                     .method_6337(this.targetCrop.method_10263() + 0.5, this.targetCrop.method_10264(), this.targetCrop.method_10260() + 0.5, var3)
                  && this.bonfie.method_24828()
                  && ++this.noPath > 3) {
                  this.unreachable.add(this.bonfie, this.targetCrop);
                  this.targetCrop = null;
                  this.bonfie.method_5942().method_6340();
               }
            } else {
               this.harvest();
               this.targetCrop = null;
               this.cooldown = xq.cooldownUntil(this.bonfie, xq.workTicks(this.bonfie, 40));
            }
         }
      }
   }

   private void harvest() {
      if (this.bonfie.method_37908() instanceof class_3218 var1) {
         class_2680 var12 = var1.method_8320(this.targetCrop);
         if (var12.method_26204() instanceof class_2302 var3 && var3.method_9825(var12)) {
            this.bonfie.requestAction("harvest");
            An var13 = this.bonfie.getCareSettings();
            List var5 = class_2248.method_9562(var12, var1, this.targetCrop, var1.method_8321(this.targetCrop));
            if (var13.flag(BonfieCareTask.CROPS, 6)) {
               var1.method_8501(this.targetCrop, var3.method_9828(0));
            } else {
               var1.method_8651(this.targetCrop, false, this.bonfie);
            }

            boolean var6 = var13.flag(BonfieCareTask.CROPS, 7);

            for (class_1799 var8 : var5) {
               int var9 = this.bonfie.hasLootModule() ? 2 : 1;

               for (int var10 = 0; var10 < var9; var10++) {
                  class_1799 var11 = var10 == 0 ? var8 : var8.method_7972();
                  if (var6) {
                     this.bonfie.addToInventoryOrDrop(var11);
                  } else {
                     var1.method_8649(
                        new class_1542(
                           var1, this.targetCrop.method_10263() + 0.5, this.targetCrop.method_10264() + 0.5, this.targetCrop.method_10260() + 0.5, var11
                        )
                     );
                  }
               }
            }

            Ao.produced(this.bonfie, BonfieCareTask.CROPS, 1);
         }
      }
   }
}
