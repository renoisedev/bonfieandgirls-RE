package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_1352.class_4134;

public class wO extends class_1352 {
   private static final int REPATH_INTERVAL = 10;
   private final GirlEntity bonfie;
   private static final double SPEED = 0.6;
   private static final double DIRECT_RANGE = 2.0;
   private int repathCooldown;

   public boolean method_6266() {
      return this.method_6264();
   }

   public void method_6268() {
      class_2338 var1 = this.target();
      if (var1 == null) {
         this.bonfie.method_5942().method_6340();
      } else {
         double var2 = var1.method_10263() + 0.5;
         double var4 = var1.method_10264();
         double var6 = var1.method_10260() + 0.5;
         this.bonfie.method_5988().method_6230(var2, var4 + 1.0, var6, 20.0F, 20.0F);
         if (--this.repathCooldown <= 0) {
            this.repathCooldown = 10;
            if (!this.bonfie.method_5942().method_6337(var2, var4, var6, 0.6)) {
               double var8 = var2 - this.bonfie.method_23317();
               double var10 = var6 - this.bonfie.method_23321();
               if (var8 * var8 + var10 * var10 <= 4.0) {
                  this.bonfie.method_5962().method_6239(var2, var4, var6, 0.6);
               }
            }
         }
      }
   }

   public wO(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   public boolean method_38846() {
      return true;
   }

   public boolean method_6264() {
      return this.target() != null || this.bonfie.isSleepHeld();
   }

   public void method_6269() {
      this.repathCooldown = 0;
      this.bonfie.setLyingInBed(false);
      this.bonfie.method_24346(false);
      this.bonfie.method_6179(false);
   }

   private class_2338 target() {
      return this.bonfie.getSleepWalkTarget();
   }
}
