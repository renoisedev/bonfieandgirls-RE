package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_5819;
import net.minecraft.class_1352.class_4134;
import net.minecraft.class_2902.class_2903;
import ru.bonfiemod.entity.BonfieMode;

public class wv extends class_1352 {
   private final double speed;
   private int cooldown;
   private final GirlEntity bonfie;

   public wv(GirlEntity bonfie, double speed) {
      this.bonfie = bonfiex;
      this.speed = speedx;
      this.method_6265(EnumSet.of(class_4134.field_18405));
   }

   public boolean method_6264() {
      return !this.bonfie.isLyingInBed() && this.bonfie.getMode() == BonfieMode.GUARD && this.bonfie.method_5968() == null;
   }

   public boolean method_6266() {
      return !this.bonfie.isLyingInBed() && this.bonfie.getMode() == BonfieMode.GUARD && this.bonfie.method_5968() == null;
   }

   private class_243 findPatrolPoint(class_2338 center, int radius) {
      class_5819 var3 = this.bonfie.method_6051();

      for (int var4 = 0; var4 < 8; var4++) {
         int var5 = var3.method_43048(radius * 2) - radius;
         int var6 = var3.method_43048(radius * 2) - radius;
         class_2338 var7 = center.method_10069(var5, 0, var6);
         class_2338 var8 = this.bonfie.method_37908().method_8598(class_2903.field_13203, var7);
         if (this.bonfie.method_37908().method_8621().method_11952(var8)) {
            return class_243.method_24955(var8);
         }
      }

      return null;
   }

   public void method_6268() {
      if (this.cooldown > 0) {
         this.cooldown--;
      } else {
         if (this.bonfie.method_5942().method_6357()) {
            class_2338 var1 = this.bonfie.getHomePos().orElse(this.bonfie.method_24515());
            int var2 = this.bonfie.getHomeRadius();
            class_243 var3 = this.findPatrolPoint(var1, var2);
            if (var3 != null) {
               this.bonfie.method_5942().method_6337(var3.field_1352, var3.field_1351, var3.field_1350, this.speed);
            }

            this.cooldown = 100 + this.bonfie.method_6051().method_43048(120);
         }
      }
   }
}
