package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.class_11;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;

public final class xt extends class_1352 {
   private int nextSearch;
   private int searchCursor;
   private final GirlEntity girl;
   private int requestedUntil;
   private int settleUntil;

   public boolean ready() {
      return this.girl.canRecoverCombatPose()
         && !this.girl.isDucking()
         && !this.girl.isCrawlTransitioning()
         && !this.girl.method_24345()
         && !this.girl.method_6172()
         && !this.girl.isLyingInBed()
         && !this.girl.isLeaningOnBlock()
         && !this.girl.hasCombatWorkPose()
         && this.girl.field_6012 >= this.settleUntil
         && this.girl.hasCurrentCombatHeadroom();
   }

   private void holdPosition() {
      if (this.girl.method_5942() instanceof vL var1) {
         var1.stopForCombatPose();
      } else {
         this.girl.method_5942().method_6340();
      }

      this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
      this.girl.method_5930(0.0F);
      this.girl.method_5938(0.0F);
      this.girl.method_18800(0.0, this.girl.method_18798().field_1351, 0.0);
   }

   public boolean method_38846() {
      return true;
   }

   public xt(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18407));
   }

   public void method_6268() {
      if (!this.girl.isDucking()) {
         this.holdPosition();
      } else if (this.girl.hasCurrentCombatHeadroom()) {
         this.girl.setDucking(false);
         this.holdPosition();
      } else if (this.girl.method_5942().method_6357() && this.girl.field_6012 >= this.nextSearch) {
         this.nextSearch = this.girl.field_6012 + 25;
         class_2338 var1 = this.girl.method_24515();
         ArrayList var2 = new ArrayList();

         for (int var3 = -6; var3 <= 6; var3++) {
            for (int var4 = -6; var4 <= 6; var4++) {
               if (var3 * var3 + var4 * var4 <= 36) {
                  class_2338 var5 = var1.method_10069(var3, 0, var4);
                  if (!var5.equals(var1)
                     && this.girl.hasCombatHeadroom(var5)
                     && this.girl.method_37908().method_8320(var5.method_10074()).method_26212(this.girl.method_37908(), var5.method_10074())) {
                     var2.add(var5);
                  }
               }
            }
         }

         var2.sort(Comparator.comparingDouble(spot -> spot.method_10262(var1)));
         int var7 = Math.min(12, var2.size());

         for (int var8 = 0; var8 < var7; var8++) {
            int var9 = Math.floorMod(this.searchCursor + var8, var2.size());
            class_11 var6 = this.girl.method_5942().method_6348((class_2338)var2.get(var9), 0);
            if (var6 != null && var6.method_21655()) {
               this.girl.method_5942().method_6334(var6, 1.0);
               return;
            }
         }

         if (!var2.isEmpty()) {
            this.searchCursor = (this.searchCursor + var7) % var2.size();
         }
      }
   }

   public void method_6269() {
      this.nextSearch = 0;
      this.searchCursor = 0;
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public void serverTick() {
      if (this.girl.method_5968() != null && this.girl.method_5968().method_5805()) {
         this.request();
      }

      if (!this.girl.canRecoverCombatPose()) {
         this.requestedUntil = 0;
      }

      if (this.requestedUntil > this.girl.field_6012 && !this.girl.isDucking() && !this.ready() || this.finishingShot()) {
         this.holdPosition();
      }
   }

   public boolean method_6264() {
      return this.girl.canRecoverCombatPose() && (this.requestedUntil > this.girl.field_6012 && !this.ready() || this.finishingShot());
   }

   private boolean finishingShot() {
      return this.girl.canRecoverCombatPose()
         && (this.girl.method_5968() == null || !this.girl.method_5968().method_5805())
         && this.girl.isCombatShotAnimationPlaying();
   }

   public boolean request() {
      if (!this.girl.method_37908().field_9236 && this.girl.canRecoverCombatPose()) {
         this.requestedUntil = this.girl.field_6012 + 200;
         this.girl.releaseCombatGestureWait();
         if (this.girl.hasCombatWorkPose()) {
            this.settleUntil = Math.max(this.settleUntil, this.girl.field_6012 + 12);
         }

         if (this.girl.method_24345() || this.girl.method_6172() || this.girl.isLyingInBed() || this.girl.isLeaningOnBlock()) {
            this.girl.releaseCombatRestPose();
            this.settleUntil = Math.max(this.settleUntil, this.girl.field_6012 + 12);
         }

         return this.ready();
      } else {
         return this.ready();
      }
   }
}
