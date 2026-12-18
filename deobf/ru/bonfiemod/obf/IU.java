package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1313;
import net.minecraft.class_1314;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2680;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public class IU extends IY {
   private class_2338 perch;
   private int fleeTicks;
   private int decisionTicks;
   private int flightTicks;
   private int restTicks;
   private class_243 destination;
   private int scanTicks;
   private static final class_2940<Float> BANK = class_2945.method_12791(IU.class, class_2943.field_13320);
   private class_243 alarmOrigin;

   protected void approach(class_243 point) {
      this.destination = point;
      this.perch = null;
      this.decisionTicks = 40;
   }

   private void chooseDestination() {
      this.decisionTicks = 60 + this.field_5974.method_43048(70);
      this.perch = null;
      if (this.flightTicks <= 0) {
         for (int var1 = 0; var1 < 22; var1++) {
            class_2338 var2 = this.method_24515()
               .method_10069(this.field_5974.method_43048(21) - 10, this.field_5974.method_43048(17) - 9, this.field_5974.method_43048(21) - 10);
            if (this.validPerch(var2)) {
               class_243 var3 = this.perchPoint(var2);
               if (this.clearAhead(this.method_19538().method_1031(0.0, 0.3, 0.0), var3.method_1031(0.0, 0.3, 0.0))) {
                  this.perch = var2;
                  this.destination = var3;
                  this.decisionTicks = 160;
                  return;
               }
            }
         }
      }

      for (int var6 = 0; var6 < 12; var6++) {
         double var7 = this.kind == Ja.VIRTUAL_BUTTERFLY ? 8.0 : 22.0;
         class_243 var4 = this.method_19538()
            .method_1031(
               (this.field_5974.method_43058() - 0.5) * var7,
               this.field_5974.method_43058() * (var7 < 10.0 ? 3 : 7) - (var7 < 10.0 ? 1 : 3),
               (this.field_5974.method_43058() - 0.5) * var7
            );
         if (!In.isVirtual(this.method_37908()) || !(Math.abs(var4.field_1352) > 220.0) && !(Math.abs(var4.field_1350) > 220.0)) {
            class_2338 var5 = class_2338.method_49638(var4);
            if (this.method_37908().method_22340(var5)
               && !(var4.field_1351 < this.method_37908().method_31607() + 4)
               && !(var4.field_1351 > this.method_37908().method_31600() - 8)
               && this.method_37908().method_22347(var5)
               && this.method_37908().method_22347(var5.method_10074())
               && this.clearAhead(this.method_19538(), var4)) {
               this.destination = var4;
               return;
            }
         }
      }

      this.destination = this.method_19538().method_1031(0.0, 2.0, 0.0);
   }

   @Override
   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(BANK, 0.0F);
   }

   protected class_243 perchPoint(class_2338 support) {
      return class_243.method_24955(support.method_10084());
   }

   @Override
   protected void method_5959() {
   }

   public boolean method_5747(float fallDistance, float damageMultiplier, class_1282 source) {
      return false;
   }

   private boolean clearAhead(class_243 from, class_243 to) {
      return !this.method_37908().method_22340(class_2338.method_49638(to))
         ? false
         : this.method_37908().method_17742(new class_3959(from, to, class_3960.field_17558, class_242.field_1348, this)).method_17783()
            == class_240.field_1333;
   }

   private class_243 escapeDestination(class_243 source) {
      class_243 var2 = IZ.escape(this.method_19538(), source, this.method_5667().getLeastSignificantBits(), this.field_5974.method_43058());
      if (In.isVirtual(this.method_37908())) {
         double var3 = 218.0;
         var2 = new class_243(class_3532.method_15350(var2.field_1352, -var3, var3), var2.field_1351, class_3532.method_15350(var2.field_1350, -var3, var3));
      }

      return var2;
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         if (this.scanTicks-- <= 0) {
            this.scanTicks = 8;
            class_1657 var1 = this.method_37908().method_18460(this, this.alertRadius());
            if (var1 != null && !var1.method_7325() && (!var1.method_5715() || this.method_5858(var1) < 8.0) && this.method_6057(var1)) {
               this.startle(var1.method_19538(), true);
            }
         }

         if (this.fleeTicks > 0) {
            this.fleeTicks--;
         }

         if (!this.tickActivity(this.fleeTicks > 0)) {
            if (this.isPerched()) {
               if (this.perch != null && this.validPerch(this.perch) && --this.restTicks > 0 && !this.method_5799()) {
                  this.method_18799(class_243.field_1353);
                  this.field_6011.method_12778(BANK, this.bank() * 0.75F);
                  if (this.field_6012 % 70 == 0) {
                     this.method_5988()
                        .method_20248(
                           this.method_23317() + this.field_5974.method_43058() - 0.5,
                           this.method_23320(),
                           this.method_23321() + this.field_5974.method_43058() - 0.5
                        );
                  }

                  return;
               }

               this.perch = null;
               this.destination = this.method_19538().method_1031(this.field_5974.method_43058() * 8.0 - 4.0, 4.0, this.field_5974.method_43058() * 8.0 - 4.0);
               this.decisionTicks = 45;
               this.flightTicks = 150 + this.field_5974.method_43048(220);
               this.setMotion(6);
            }

            this.flightTicks--;
            if (this.decisionTicks-- <= 0 || this.destination == null || this.method_5707(this.destination) < 0.7) {
               if (this.fleeTicks > 0 && this.alarmOrigin != null) {
                  this.destination = this.escapeDestination(this.alarmOrigin);
                  this.decisionTicks = 35;
               } else {
                  this.chooseDestination();
               }
            }

            if (this.destination != null) {
               if (this.perch != null) {
                  if (!this.validPerch(this.perch)) {
                     this.perch = null;
                     this.destination = null;
                     return;
                  }

                  double var9 = this.method_5707(this.destination);
                  if (var9 < 0.11 && Math.abs(this.method_23318() - this.destination.field_1351) < 0.22) {
                     this.method_33574(this.destination);
                     this.method_18799(class_243.field_1353);
                     this.setMotion(4);
                     this.restTicks = 140 + this.field_5974.method_43048(340);
                     this.method_5783(VirtualFauna.sound(this.kind, "move"), 0.14F, 0.85F);
                     return;
                  }
               }

               class_243 var10 = this.destination.method_1020(this.method_19538());
               double var2 = this.flightSpeed(this.fleeTicks > 0);
               boolean var4 = this.perch != null && var10.method_1027() < 12.0;
               if (var4) {
                  var2 = Math.min(0.17, Math.max(0.035, var10.method_1033() * 0.16));
               }

               class_243 var5 = var10.method_1029().method_1021(var2);
               if (!this.clearAhead(this.method_19538(), this.method_19538().method_1019(this.method_18798().method_1029().method_1021(2.0)))) {
                  this.perch = null;
                  this.destination = this.method_19538().method_1031(-this.method_18798().field_1350 * 12.0, 3.5, this.method_18798().field_1352 * 12.0);
                  var5 = new class_243(var5.field_1352 * 0.25, 0.24, var5.field_1350 * 0.25);
                  this.decisionTicks = 20;
               }

               class_243 var6 = this.method_18798().method_35590(var5, var4 ? 0.18 : 0.075);
               if (this.method_5799() || this.field_5976) {
                  var6 = var6.method_1031(0.0, 0.12, 0.0);
               }

               this.method_18799(var6);
               float var7 = (float)(class_3532.method_15349(-var6.field_1352, var6.field_1350) * 180.0F / (float)Math.PI);
               float var8 = class_3532.method_15393(var7 - this.method_36454());
               this.method_36456(class_3532.method_17821(0.18F, this.method_36454(), var7));
               this.field_6283 = this.method_36454();
               this.field_6241 = this.method_36454();
               this.field_6011.method_12778(BANK, class_3532.method_16439(0.12F, this.bank(), class_3532.method_15363(-var8 * 0.65F, -25.0F, 25.0F)));
               if (this.fleeTicks > 0 && this.fleeTicks > 85) {
                  this.setMotion(6);
               } else if (var4) {
                  this.setMotion(5);
               } else {
                  this.setMotion(this.fleeTicks == 0 && (this.field_6012 + this.method_5628() * 7) % 85 > 48 && var6.field_1351 < 0.025 ? 3 : 2);
               }

               if (this.motion() != 3 && this.field_6012 % 22 == 0) {
                  this.method_5783(VirtualFauna.sound(this.kind, "move"), 0.1F, 1.0F);
               }
            }
         }
      }
   }

   public boolean isPerched() {
      return this.motion() == 4;
   }

   public void startle(class_243 source, boolean spread) {
      if (!this.method_37908().field_9236 && this.fleeTicks <= 65) {
         this.alarmOrigin = source;
         this.fleeTicks = 90 + this.field_5974.method_43048(65);
         this.restTicks = 0;
         this.perch = null;
         this.destination = this.escapeDestination(source);
         this.decisionTicks = 55;
         this.setMotion(6);
         if (spread) {
            this.method_5783(VirtualFauna.sound(this.kind, "alarm"), 0.45F, 0.9F + this.field_5974.method_43057() * 0.2F);

            for (IU var4 : this.method_37908().method_8390(IU.class, this.method_5829().method_1009(10.0, 6.0, 10.0), e -> e != this)) {
               var4.startle(source, false);
            }
         }
      }
   }

   public IU(class_1299<? extends class_1314> type, class_1937 world, Ja kind) {
      super(type, world, kind);
      this.method_5875(true);
      this.flightTicks = 100 + this.field_5974.method_43048(160);
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      if (this.perch != null && this.isPerched()) {
         nbt.method_10544("FaunaPerch", this.perch.method_10063());
         nbt.method_10569("FaunaRestTicks", this.restTicks);
      }
   }

   public boolean validPerch(class_2338 p) {
      if (this.method_37908().method_22340(p) && this.method_37908().method_22347(p.method_10084()) && this.method_37908().method_22347(p.method_10086(2))) {
         class_2680 var2 = this.method_37908().method_8320(p);
         return var2.method_26164(class_3481.field_15503) || var2.method_26164(class_3481.field_15475);
      } else {
         return false;
      }
   }

   protected double flightSpeed(boolean fleeing) {
      return fleeing ? 0.36 : (this.kind == Ja.AZURE_SWALLOW ? 0.28 : 0.22);
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (nbt.method_10545("FaunaPerch")) {
         this.perch = class_2338.method_10092(nbt.method_10537("FaunaPerch"));
         this.restTicks = class_3532.method_15340(nbt.method_10550("FaunaRestTicks"), 1, 600);
      } else {
         this.setMotion(2);
      }
   }

   public float bank() {
      return (Float)this.field_6011.method_12789(BANK);
   }

   protected boolean tickActivity(boolean fleeing) {
      return false;
   }

   public void method_6091(class_243 movementInput) {
      if (!this.method_5987() && this.method_5805()) {
         this.method_5784(class_1313.field_6308, this.method_18798());
      }
   }

   public boolean method_5643(class_1282 source, float amount) {
      boolean var3 = super.method_5643(source, amount);
      if (var3 && !this.method_37908().field_9236) {
         class_1297 var4 = source.method_5529();
         this.startle(var4 == null ? this.method_19538().method_1031(1.0, 0.0, 0.0) : var4.method_19538(), true);
      }

      return var3;
   }

   protected double alertRadius() {
      return 8.0;
   }
}
