package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1352.class_4134;

public class wD extends class_1352 {
   private int bulletCooldown;
   private final GirlEntity bonfie;
   private int missileCooldown;

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   public void method_6269() {
      this.bonfie.method_5942().method_6340();
      this.bulletCooldown = 10;
      this.missileCooldown = 40;
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_5968();
      if (var1 != null && this.bonfie.prepareCombatPose()) {
         this.bonfie.method_5942().method_6340();
         this.bonfie.method_5988().method_6226(var1, 30.0F, 30.0F);
         this.faceBodyToward(var1.method_23317(), var1.method_23321());
         if (--this.bulletCooldown <= 0) {
            this.bulletCooldown = 60;
            this.bonfie.fireBullet(var1);
         }

         if (--this.missileCooldown <= 0) {
            this.missileCooldown = 120;
            this.bonfie.fireMissileVolley(var1);
         }
      }
   }

   public boolean method_6264() {
      return this.bonfie.prefersRangedAttack() && this.bonfie.prepareCombatPose();
   }

   public wD(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   private void faceBodyToward(double tx, double tz) {
      this.bonfie.faceBodyToward(tx, tz, 15.0F);
   }
}
