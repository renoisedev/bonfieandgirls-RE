package ru.bonfiemod.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1309;
import net.minecraft.class_1366;

public class uE extends class_1366 {
   private final GirlEntity bonfie;
   private int nextHitAge;

   protected int method_28349() {
      return this.method_38847(this.bonfie.meleeCooldownTicks());
   }

   public uE(GirlEntity bonfie, double speed, boolean pauseWhenMobIdle) {
      super(bonfiex, speed, pauseWhenMobIdle);
      this.bonfie = bonfiex;
   }

   public boolean method_6266() {
      return !this.bonfie.prefersRangedAttack() && this.bonfie.prepareCombatPose() && super.method_6266();
   }

   public boolean method_6264() {
      return !this.bonfie.prefersRangedAttack() && this.bonfie.method_5968() != null && this.bonfie.prepareCombatPose() && super.method_6264();
   }

   protected void method_6288(class_1309 target, double squaredDistance) {
      if (this.bonfie.prepareCombatPose()) {
         int var4 = this.bonfie.meleeCooldownTicks();
         if (var4 == 20) {
            super.method_6288(target, squaredDistance);
         } else {
            if (squaredDistance <= this.method_6289(target) && this.bonfie.field_6012 >= this.nextHitAge) {
               this.nextHitAge = this.bonfie.field_6012 + var4;
               this.method_28346();
               this.field_6503.method_6104(class_1268.field_5808);
               this.field_6503.method_6121(target);
            }
         }
      }
   }
}
