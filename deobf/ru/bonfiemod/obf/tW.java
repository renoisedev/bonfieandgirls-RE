package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_5132.class_5133;
import org.joml.Vector3f;

public class tW extends class_1308 {
   public static final byte REPAIRING = 2;
   public static final byte SCANNING = 1;
   private static final class_2940<Byte> MODE = class_2945.method_12791(tW.class, class_2943.field_13319);
   private class_243 destination;
   public static final byte MOVING = 0;
   private int workTicks;

   public boolean green() {
      return this.mode() == 2;
   }

   public boolean method_5643(class_1282 source, float amount) {
      return false;
   }

   public tW(class_1299<? extends tW> type, class_1937 world) {
      super(type, world);
      this.method_5875(true);
      this.method_5971();
   }

   protected void method_5959() {
   }

   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(MODE, (byte)0);
   }

   private void beam(class_3218 world) {
      Vector3f var2 = this.green() ? new Vector3f(0.2F, 1.0F, 0.32F) : new Vector3f(0.16F, 0.55F, 1.0F);
      double var3 = this.floorBelow();
      double var5 = Math.max(0.5, this.method_23318() - var3);
      int var7 = Math.max(3, Math.min(12, (int)Math.ceil(var5 * 2.0)));

      for (int var8 = 1; var8 <= var7; var8++) {
         double var9 = (double)var8 / var7;
         double var11 = this.green() ? 0.035 : var9 * 0.18;
         world.method_14199(
            new class_2390(var2, 0.85F), this.method_23317(), this.method_23318() - var5 * var9, this.method_23321(), 1, var11, 0.01, var11, 0.0
         );
      }

      if (this.green() && this.field_6012 % 12 == 0) {
         world.method_14199(class_2398.field_11211, this.method_23317(), var3 + 0.15, this.method_23321(), 3, 0.22, 0.05, 0.22, 0.0);
      }
   }

   public void method_5773() {
      super.method_5773();
      if (!this.method_37908().field_9236 && this.method_37908() instanceof class_3218 var1) {
         if (this.mode() == 0) {
            this.tickFlight();
         } else {
            this.tickWork(var1);
         }
      }
   }

   public boolean working() {
      return this.mode() != 0;
   }

   public boolean method_5810() {
      return false;
   }

   private void chooseDestination() {
      this.field_6011.method_12778(MODE, (byte)0);
      this.workTicks = 0;
      int var1 = Lj.floorIndex(this.method_24515());
      int var2 = -48 + Lj.FLOOR_LEVELS[var1];

      for (int var3 = 0; var3 < 32; var3++) {
         int var4 = 2 + this.field_5974.method_43048(30);
         int var5 = 3 + this.field_5974.method_43048(57);
         double var6 = var2 + 2.2 + this.field_5974.method_43058() * 3.2;
         class_2338 var8 = class_2338.method_49637(var4 + 0.5, var6, var5 + 0.5);
         if (this.method_37908().method_8320(var8).method_26215() && this.method_37908().method_8320(var8.method_10084()).method_26215()) {
            this.destination = new class_243(var4 + 0.5, var6, var5 + 0.5);
            return;
         }
      }

      this.destination = this.method_19538().method_1031(this.field_5974.method_43058() * 6.0 - 3.0, 0.5, this.field_5974.method_43058() * 6.0 - 3.0);
   }

   public byte mode() {
      return (Byte)this.field_6011.method_12789(MODE);
   }

   private void beginWork() {
      this.method_18799(class_243.field_1353);
      this.field_6037 = true;
      this.field_6011.method_12778(MODE, Byte.valueOf((byte)(this.field_5974.method_43057() < 0.38F ? 2 : 1)));
      this.workTicks = 80 + this.field_5974.method_43048(81);
   }

   public boolean method_17326() {
      return true;
   }

   private double floorBelow() {
      class_2339 var1 = this.method_24515().method_25503();

      for (int var2 = 0; var2 < 12; var2++) {
         var1.method_10098(class_2350.field_11033);
         if (!this.method_37908().method_8320(var1).method_26215()) {
            return var1.method_10264() + 1.02;
         }
      }

      return this.method_23318() - 5.0;
   }

   public boolean method_18395(class_1309 target) {
      return false;
   }

   private void tickFlight() {
      if (this.destination == null) {
         this.chooseDestination();
      } else {
         class_243 var1 = this.destination.method_1020(this.method_19538());
         if (var1.method_1027() < 0.2) {
            this.beginWork();
         } else {
            class_243 var2 = var1.method_1029().method_1021(0.135);
            class_243 var3 = this.method_18798().method_1021(0.68).method_1019(var2.method_1021(0.32));
            this.method_18799(var3);
            this.field_6037 = true;
            if (var3.method_37268() > 1.0E-4) {
               this.method_36456((float)(class_3532.method_15349(var3.field_1350, var3.field_1352) * 180.0 / Math.PI) - 90.0F);
            }
         }
      }
   }

   private void tickWork(class_3218 world) {
      this.method_18799(class_243.field_1353);
      if (this.field_6012 % 3 == 0) {
         this.beam(world);
      }

      if (this.field_6012 % 70 == 0) {
         world.method_43128(
            null,
            this.method_23317(),
            this.method_23318(),
            this.method_23321(),
            class_3417.field_15045,
            class_3419.field_15254,
            0.22F,
            this.green() ? 1.35F : 1.75F
         );
      }

      if (--this.workTicks <= 0) {
         this.chooseDestination();
      }
   }

   public static class_5133 createNanoAttributes() {
      return class_1308.method_26828()
         .method_26868(class_5134.field_23716, 8.0)
         .method_26868(class_5134.field_23719, 0.28)
         .method_26868(class_5134.field_23717, 24.0);
   }
}
