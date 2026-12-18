package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_3532;
import net.minecraft.class_1352.class_4134;

public class uq extends class_1352 {
   private final GirlEntity bonfie;
   private static final double SWEEP_HEIGHT = 12.0;
   private int patrolCooldown;
   private int volleyCooldown;
   private int sweepTick;
   private static final int PATROL_INTERVAL = 600;
   private static final int SWEEP_PERIOD = 160;
   private static final double SWEEP_RADIUS = 16.0;
   private int lastPatrolLine = -1;

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   public void method_6268() {
      if (this.bonfie.prepareCombatPose()) {
         this.bonfie.method_5942().method_6340();
         this.sweepTick++;
         double var1 = this.sweepTick % 160 / 160.0 * Math.PI * 2.0;
         this.bonfie
            .method_5988()
            .method_20248(
               this.bonfie.method_23317() + class_3532.method_15362((float)var1) * 16.0,
               this.bonfie.method_23318() + 12.0,
               this.bonfie.method_23321() + class_3532.method_15374((float)var1) * 16.0
            );
         if (--this.volleyCooldown <= 0) {
            this.volleyCooldown = 60;
            this.bonfie.fireAaVolley();
         }

         if (--this.patrolCooldown <= 0) {
            this.patrolCooldown = 600;
            this.reportFromPost();
         }
      }
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   private void reportFromPost() {
      if (this.bonfie.method_35057() instanceof class_1657 var1) {
         String[] var4 = this.bonfie.aaPatrolLinePool();
         if (var4.length != 0) {
            int var3;
            if (var4.length == 1) {
               var3 = 0;
            } else {
               do {
                  var3 = this.bonfie.method_6051().method_43048(var4.length);
               } while (var3 == this.lastPatrolLine);
            }

            this.lastPatrolLine = var3;
            this.bonfie.sayTo(var1, var4[var3]);
         }
      }
   }

   public boolean method_6264() {
      return this.bonfie.isAaMode() && !this.bonfie.hasRider() && this.bonfie.prepareCombatPose();
   }

   public uq(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public boolean method_38846() {
      return true;
   }

   public void method_6269() {
      this.bonfie.method_5942().method_6340();
      this.volleyCooldown = 20;
      this.sweepTick = 0;
      this.patrolCooldown = 600;
   }
}
