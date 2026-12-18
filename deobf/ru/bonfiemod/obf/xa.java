package ru.bonfiemod.obf;

import java.util.EnumSet;
import net.minecraft.class_1352;
import net.minecraft.class_243;
import net.minecraft.class_1352.class_4134;

public class xa extends class_1352 {
   private boolean run;
   private int ticks;
   private final GirlEntity girl;
   private int scanIn;
   private int calmUntil;
   private static final double RUN_SPEED = 1.5;
   private static final double PANIC_SPEED = 1.75;
   private static final int SCAN_EVERY = 10;
   private int repath;
   private xY springy;

   public void method_6269() {
      this.ticks = 0;
      this.repath = 0;
      boolean var1 = zz.panicking(this.girl);
      this.run = var1 || this.girl.method_6051().method_43056();
      this.girl.method_24346(false);
      this.girl.method_6179(false);
      if (!var1) {
         zz.spooked(this.girl);
      } else {
         this.girl.triggerFearFace(240);
      }
   }

   public boolean method_38846() {
      return true;
   }

   public xa(GirlEntity girl) {
      this.girl = girlx;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }

   public void method_6268() {
      if (this.springy != null) {
         this.ticks++;
         if (this.ticks % 40 == 0) {
            this.girl.triggerFearFace(60);
         }

         class_243 var1 = this.girl.method_19538().method_1020(this.springy.method_19538()).method_18805(1.0, 0.0, 1.0);
         if (var1.method_1027() < 1.0E-4) {
            var1 = new class_243(this.girl.method_6051().method_43058() - 0.5, 0.0, 0.5);
         }

         var1 = var1.method_1029();
         if (!this.run && this.girl.method_5858(this.springy) < 25.0) {
            this.run = true;
            this.repath = 0;
         }

         if (this.run) {
            if (--this.repath <= 0) {
               this.repath = 10;
               class_243 var2 = this.girl.method_19538().method_1019(var1.method_1021(10.0));
               this.girl.method_5942().method_6337(var2.field_1352, var2.field_1351, var2.field_1350, zz.panicking(this.girl) ? 1.75 : 1.5);
            }
         } else {
            this.girl.method_5942().method_6340();
            this.girl.method_5951(this.springy, 30.0F, 30.0F);
            this.girl.method_5988().method_6226(this.springy, 30.0F, 30.0F);
            this.girl.method_5962().method_6243(-0.45F, 0.0F);
         }
      }
   }

   public boolean method_6266() {
      if (this.springy == null || !zz.isScary(this.springy) || this.springy.method_37908() != this.girl.method_37908()) {
         return false;
      } else if (this.girl.method_5968() == null && zz.canFlee(this.girl)) {
         boolean var1 = zz.panicking(this.girl);
         double var2 = var1 ? 24.0 : 18.0;
         return this.girl.method_5858(this.springy) > var2 * var2 ? false : var1 || this.ticks < 240;
      } else {
         return false;
      }
   }

   public boolean method_6264() {
      if (!this.girl.method_37908().field_9236 && !zz.isSpringy(this.girl)) {
         boolean var1 = zz.panicking(this.girl);
         if (!var1 && this.girl.field_6012 < this.calmUntil) {
            return false;
         } else if (--this.scanIn > 0 && !var1) {
            return false;
         } else {
            this.scanIn = 10;
            if (this.girl.method_5968() == null && zz.canFlee(this.girl)) {
               xY var2 = zz.nearestSpringy(this.girl, var1 ? 24.0 : 12.0, !var1);
               if (var2 == null) {
                  return false;
               } else {
                  this.springy = var2;
                  return true;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public void method_6270() {
      this.girl.method_5942().method_6340();
      this.girl.method_5930(0.0F);
      this.girl.method_5938(0.0F);
      this.springy = null;
      this.calmUntil = this.girl.field_6012 + 160;
   }
}
