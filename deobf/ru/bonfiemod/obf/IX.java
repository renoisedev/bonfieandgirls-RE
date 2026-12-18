package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1313;
import net.minecraft.class_1314;
import net.minecraft.class_1338;
import net.minecraft.class_1374;
import net.minecraft.class_1376;
import net.minecraft.class_1391;
import net.minecraft.class_1394;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class IX extends IY {
   private int waterSearch;
   private int panicTicks;
   private class_243 pondTarget;
   private int paddleTicks;

   public IX(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.LAGOON_DUCK);
      this.method_49477(1.0F);
   }

   public boolean method_5747(float fallDistance, float multiplier, class_1282 source) {
      return false;
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (this.method_5799()) {
            this.method_5942().method_6340();
            if (this.field_6012 % 10 == 0) {
               class_1657 var1 = this.method_37908().method_18460(this, 5.0);
               if (var1 != null && !var1.method_5715() && !var1.method_7325()) {
                  class_243 var2 = this.method_19538().method_1020(var1.method_19538()).method_18805(1.0, 0.0, 1.0).method_1029();
                  this.pondTarget = this.method_19538().method_1019(var2.method_1021(7.0));
                  this.panicTicks = 50;
               }
            }

            if (this.panicTicks > 0) {
               this.panicTicks--;
            }

            if (this.paddleTicks-- <= 0 || this.pondTarget == null || this.method_5707(this.pondTarget) < 1.0) {
               this.paddleTicks = 45 + this.field_5974.method_43048(65);
               class_2338 var5 = this.method_24515().method_10069(this.field_5974.method_43048(15) - 7, 0, this.field_5974.method_43048(15) - 7);
               this.pondTarget = this.method_37908().method_22340(var5) && this.method_37908().method_8316(var5).method_15767(class_3486.field_15517)
                  ? class_243.method_24953(var5)
                  : this.method_19538();
            }

            class_243 var6 = this.pondTarget.method_1020(this.method_19538()).method_18805(1.0, 0.0, 1.0).method_1029();
            double var8 = this.method_37908().method_8316(this.method_24515().method_10084()).method_15767(class_3486.field_15517)
               ? 0.09
               : class_3532.method_15350(
                  (
                        this.method_37908().method_8316(this.method_24515()).method_15763(this.method_37908(), this.method_24515()) + this.method_31478()
                           - this.method_23318()
                           - 0.14
                     )
                     * 0.13,
                  -0.04,
                  0.055
               );
            this.method_18799(this.method_18798().method_35590(var6.method_1021(this.panicTicks > 0 ? 0.17 : 0.065).method_1031(0.0, var8, 0.0), 0.14));
            if (var6.method_1027() > 0.01) {
               float var4 = (float)(class_3532.method_15349(-var6.field_1352, var6.field_1350) * 180.0F / (float)Math.PI);
               this.method_36456(class_3532.method_17821(0.1F, this.method_36454(), var4));
               this.field_6283 = this.method_36454();
            }

            this.setMotion(7);
            if (this.field_6012 % 55 == 0 && this.method_18798().method_37268() > 0.002) {
               this.method_5783(VirtualFauna.sound(this.kind, "move"), 0.13F, 1.0F);
            }
         } else {
            if (this.waterSearch-- <= 0) {
               this.waterSearch = 120 + this.field_5974.method_43048(100);

               for (int var7 = 0; var7 < 28; var7++) {
                  class_2338 var9 = this.method_24515()
                     .method_10069(this.field_5974.method_43048(21) - 10, this.field_5974.method_43048(5) - 2, this.field_5974.method_43048(21) - 10);
                  if (this.method_37908().method_22340(var9)
                     && this.method_37908().method_8316(var9).method_15767(class_3486.field_15517)
                     && this.method_37908().method_22347(var9.method_10084())) {
                     this.method_5942().method_6337(var9.method_10263() + 0.5, var9.method_10264(), var9.method_10260() + 0.5, 0.9);
                     break;
                  }
               }
            }

            super.tickFauna();
         }
      }
   }

   public void method_6091(class_243 movementInput) {
      if (this.method_5799() && !this.method_5987()) {
         this.method_5784(class_1313.field_6308, this.method_18798());
      } else {
         super.method_6091(movementInput);
      }
   }

   @Override
   protected void method_5959() {
      this.field_6201.method_6277(1, new class_1374(this, 1.5));
      this.field_6201
         .method_6277(
            2,
            new class_1338(
               this, class_1657.class, 4.0F, 1.05, 1.4, e -> !e.method_5715() && !e.method_7325() && !(e instanceof class_1657 var1 && var1.method_7337())
            )
         );
      this.field_6201.method_6277(3, new class_1391(this, 0.9, class_1856.method_8091(new class_1935[]{class_1802.field_8317}), false));
      this.field_6201.method_6277(6, new class_1394(this, 0.8, 0.01F));
      this.field_6201.method_6277(7, new class_1376(this));
   }
}
