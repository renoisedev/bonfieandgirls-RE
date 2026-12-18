package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1313;
import net.minecraft.class_1314;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_5761;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class IO extends IY implements class_5761 {
   private int dryTicks;
   private int decisionTicks;
   private boolean fromBucket;
   private class_243 target;
   private int panicTicks;
   private class_243 schoolForce = class_243.field_1353;

   public IO(class_1299<? extends class_1314> type, class_1937 world, Ja kind) {
      super(type, world, kind);
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      this.fromBucket = nbt.method_10577("FromBucket");
   }

   public void method_6454(boolean value) {
      this.fromBucket = value;
   }

   public void method_35170(class_2487 nbt) {
      class_5761.method_35168(this, nbt);
      this.fromBucket = true;
   }

   public class_3414 method_35171() {
      return class_3417.field_14568;
   }

   private boolean wet(class_243 p) {
      class_2338 var2 = class_2338.method_49638(p);
      return this.method_37908().method_22340(var2) && this.method_37908().method_8316(var2).method_15767(class_3486.field_15517);
   }

   public class_1799 method_6452() {
      return new class_1799(VirtualFauna.bucket(this.kind));
   }

   public boolean method_6453() {
      return this.fromBucket;
   }

   public boolean method_6094() {
      return true;
   }

   public void method_6455(class_1799 stack) {
      class_5761.method_35167(this, stack);
      stack.method_7948().method_10556("FromBucket", true);
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      nbt.method_10556("FromBucket", this.fromBucket);
   }

   @Override
   public boolean method_5974(double distanceSquared) {
      return !this.fromBucket && super.method_5974(distanceSquared);
   }

   @Override
   protected void tickFauna() {
      if (!this.method_5987()) {
         boolean var1 = this.method_5799();
         this.method_5875(var1);
         if (!var1) {
            if (++this.dryTicks % 20 == 0 && this.method_24828()) {
               this.method_18800(this.field_5974.method_43058() * 0.12 - 0.06, 0.24, this.field_5974.method_43058() * 0.12 - 0.06);
               this.method_5783(VirtualFauna.sound(this.kind, "move"), 0.22F, 1.0F);
            }

            if (this.dryTicks > 200 && this.dryTicks % 20 == 0) {
               this.method_5643(this.method_48923().method_48834(), 1.0F);
            }

            this.setMotion(9);
         } else {
            this.dryTicks = 0;
            if (this.panicTicks > 0) {
               this.panicTicks--;
            }

            if (this.field_6012 % 12 == 0) {
               class_1657 var2 = this.method_37908().method_18460(this, 4.0);
               if (var2 != null && !var2.method_7325() && this.method_6057(var2)) {
                  class_243 var3 = this.method_19538().method_1020(var2.method_19538()).method_1029();
                  class_243 var4 = this.method_19538().method_1019(var3.method_1021(5.0));
                  if (this.wet(var4)) {
                     this.target = var4;
                  }

                  this.panicTicks = 45;
               }
            }

            if (this.decisionTicks-- <= 0 || this.target == null || this.method_5707(this.target) < 0.5 || !this.wet(this.target)) {
               this.decisionTicks = 35 + this.field_5974.method_43048(45);
               this.target = null;

               for (int var6 = 0; var6 < 12; var6++) {
                  class_243 var8 = this.method_19538()
                     .method_1031(
                        this.field_5974.method_43058() * 12.0 - 6.0, this.field_5974.method_43058() * 4.0 - 2.0, this.field_5974.method_43058() * 12.0 - 6.0
                     );
                  if (this.wet(var8)
                     && this.method_37908()
                        .method_8320(class_2338.method_49638(var8))
                        .method_26220(this.method_37908(), class_2338.method_49638(var8))
                        .method_1110()) {
                     this.target = var8;
                     break;
                  }
               }
            }

            class_243 var7 = this.target == null
               ? class_243.field_1353
               : this.target.method_1020(this.method_19538()).method_1029().method_1021(this.panicTicks > 0 ? 0.2 : 0.065);
            if (this.kind == Ja.SHIMMER_SALMON && this.field_6012 % 20 == 0 && this.panicTicks == 0) {
               List var9 = this.method_37908().method_8390(IO.class, this.method_5829().method_1009(6.0, 3.0, 6.0), e -> e != this && e.kind == this.kind);
               if (!var9.isEmpty()) {
                  IO var11 = (IO)var9.get(0);
                  class_243 var5 = var11.method_19538().method_1020(this.method_19538());
                  this.schoolForce = var5.method_1027() > 4.0
                     ? var5.method_1029().method_1021(0.035)
                     : (var5.method_1027() < 0.7 ? var5.method_1029().method_1021(-0.035) : class_243.field_1353);
               } else {
                  this.schoolForce = class_243.field_1353;
               }
            }

            if (this.panicTicks == 0) {
               var7 = var7.method_1019(this.schoolForce);
            }

            if (!this.wet(this.method_19538().method_1019(var7.method_1029().method_1021(1.2))) || this.field_5976) {
               var7 = new class_243(-var7.field_1352, this.wet(this.method_19538().method_1031(0.0, 0.7, 0.0)) ? 0.06 : -0.06, -var7.field_1350);
               this.decisionTicks = 0;
            }

            this.method_18799(this.method_18798().method_35590(var7, this.kind == Ja.LAGOON_SHRIMP && this.panicTicks > 0 ? 0.35 : 0.1));
            class_243 var10 = this.method_18798();
            if (var10.method_37268() > 1.0E-4) {
               float var12 = (float)(class_3532.method_15349(-var10.field_1352, var10.field_1350) * 180.0F / (float)Math.PI);
               if (this.kind == Ja.LAGOON_SHRIMP && this.panicTicks > 0) {
                  var12 += 180.0F;
               }

               this.method_36456(class_3532.method_17821(0.14F, this.method_36454(), var12));
               this.field_6283 = this.method_36454();
               this.field_6241 = this.method_36454();
            }

            this.setMotion(this.panicTicks > 0 ? 9 : 7);
            if (this.kind == Ja.SHIMMER_SALMON && this.field_6012 % 36 == 0) {
               ((class_3218)this.method_37908())
                  .method_14199(class_2398.field_28479, this.method_23317(), this.method_23318() + 0.18, this.method_23321(), 1, 0.15, 0.08, 0.15, 0.005);
            }
         }
      }
   }

   @Override
   protected void method_5959() {
   }

   @Override
   public class_1269 method_5992(class_1657 player, class_1268 hand) {
      return class_5761.method_35169(player, hand, this).orElseGet(() -> super.method_5992(player, hand));
   }

   public boolean method_5643(class_1282 source, float amount) {
      boolean var3 = super.method_5643(source, amount);
      if (var3 && !this.method_37908().field_9236) {
         this.panicTicks = 70;
         this.decisionTicks = 0;
      }

      return var3;
   }

   public void method_6091(class_243 input) {
      if (this.method_5799() && !this.method_5987()) {
         this.method_5784(class_1313.field_6308, this.method_18798());
      } else {
         super.method_6091(input);
      }
   }
}
