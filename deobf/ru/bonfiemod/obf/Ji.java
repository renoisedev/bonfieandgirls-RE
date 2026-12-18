package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1314;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import ru.bonfiemod.virtual.fauna.VirtualFauna;

public final class Ji extends IU {
   private int peckTicks;
   private class_2338 trunk;
   private int searchTicks = 100;
   private class_2350 side;

   public Ji(class_1299<? extends class_1314> type, class_1937 world) {
      super(type, world, Ja.VIRTUAL_WOODPECKER);
   }

   @Override
   protected boolean tickActivity(boolean fleeing) {
      if (fleeing || this.method_5799()) {
         this.trunk = null;
         this.peckTicks = 0;
         return false;
      } else if (this.trunk != null) {
         if (this.method_37908().method_22340(this.trunk)
            && this.method_37908().method_8320(this.trunk).method_26164(class_3481.field_15475)
            && this.method_37908().method_22347(this.trunk.method_10093(this.side))) {
            class_243 var8 = class_243.method_24953(this.trunk).method_1031(this.side.method_10148() * 1.1, -0.15, this.side.method_10165() * 1.1);
            class_243 var9 = var8.method_1020(this.method_19538());
            if (this.peckTicks > 0) {
               this.method_18799(class_243.field_1353);
               this.setMotion(10);
               this.faceTrunk();
               int var10 = (int)this.peckPhase(0.0F);
               if (var10 < 32 && var10 % 4 == 2) {
                  this.method_5783(VirtualFauna.sound(this.kind, "peck"), 0.38F, 0.94F + this.field_5974.method_43057() * 0.12F);
               }

               if (--this.peckTicks == 0) {
                  this.trunk = null;
                  this.searchTicks = 220 + this.field_5974.method_43048(240);
               }

               return true;
            } else {
               this.approach(var8);
               if (var9.method_1027() < 1.2) {
                  this.method_18799(this.method_18798().method_35590(var9.method_1021(0.16), 0.25));
                  this.setMotion(5);
                  this.faceTrunk();
                  if (var9.method_1027() < 0.018) {
                     this.method_33574(var8);
                     this.method_18799(class_243.field_1353);
                     this.peckTicks = 100 + this.field_5974.method_43048(140);
                     this.setMotion(10);
                  }

                  return true;
               } else {
                  return false;
               }
            }
         } else {
            this.trunk = null;
            this.peckTicks = 0;
            this.searchTicks = 180;
            return false;
         }
      } else if (--this.searchTicks <= 0 && !this.isPerched()) {
         this.searchTicks = 180 + this.field_5974.method_43048(180);

         for (int var2 = 0; var2 < 48; var2++) {
            class_2338 var3 = this.method_24515()
               .method_10069(this.field_5974.method_43048(17) - 8, this.field_5974.method_43048(15) - 9, this.field_5974.method_43048(17) - 8);
            if (this.method_37908().method_22340(var3) && this.method_37908().method_8320(var3).method_26164(class_3481.field_15475)) {
               class_2350 var4 = class_2350.method_10139(this.field_5974.method_43048(4));
               class_2338 var5 = var3.method_10093(var4);
               class_243 var6 = class_243.method_24953(var3).method_1031(var4.method_10148() * 1.1, 0.2, var4.method_10165() * 1.1);
               boolean var7 = this.method_37908()
                     .method_17742(new class_3959(this.method_33571(), var6, class_3960.field_17558, class_242.field_1348, this))
                     .method_17783()
                  == class_240.field_1333;
               if (this.method_37908().method_22347(var5) && this.method_37908().method_22347(var5.method_10084()) && var7) {
                  this.trunk = var3.method_10062();
                  this.side = var4;
                  return false;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (nbt.method_10545("PeckTrunk")) {
         this.trunk = class_2338.method_10092(nbt.method_10537("PeckTrunk"));
         this.side = class_2350.method_10139(class_3532.method_15340(nbt.method_10550("PeckSide"), 0, 3));
         this.peckTicks = class_3532.method_15340(nbt.method_10550("PeckTicks"), 0, 240);
      }
   }

   private void faceTrunk() {
      class_243 var1 = class_243.method_24953(this.trunk).method_1020(this.method_19538());
      this.method_36456((float)(class_3532.method_15349(-var1.field_1352, var1.field_1350) * 180.0F / (float)Math.PI));
      this.field_6283 = this.field_6241 = this.method_36454();
   }

   @Override
   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      if (this.trunk != null && this.side != null) {
         nbt.method_10544("PeckTrunk", this.trunk.method_10063());
         nbt.method_10569("PeckSide", this.side.method_10161());
         nbt.method_10569("PeckTicks", this.peckTicks);
      }
   }

   @Override
   public boolean method_5643(class_1282 source, float amount) {
      this.trunk = null;
      this.peckTicks = 0;
      return super.method_5643(source, amount);
   }

   public float peckPhase(float partial) {
      return Math.floorMod(this.method_37908().method_8510() + this.method_5628() * 7L, 60) + partial;
   }
}
