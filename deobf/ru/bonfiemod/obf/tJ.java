package ru.bonfiemod.obf;

import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1314;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5134;
import net.minecraft.class_5132.class_5133;
import org.joml.Vector3f;

public final class tJ extends class_1314 {
   public static final byte REPAIRING = 2;
   public static final byte MOVING = 0;
   public static final byte SCANNING = 1;
   private int workTicks;
   private class_2338 destination;
   private static final class_2940<Byte> MODE = class_2945.method_12791(tJ.class, class_2943.field_13319);

   public boolean method_17326() {
      return true;
   }

   private void beginWork() {
      this.method_5942().method_6340();
      this.field_6011.method_12778(MODE, Byte.valueOf((byte)(this.field_5974.method_43057() < 0.45F ? 2 : 1)));
      this.workTicks = 70 + this.field_5974.method_43048(91);
   }

   public boolean green() {
      return this.mode() == 2;
   }

   public tJ(class_1299<? extends tJ> type, class_1937 world) {
      super(type, world);
      this.method_5971();
   }

   protected void method_5959() {
   }

   private void floorLight(class_3218 world) {
      Vector3f var2 = this.green() ? new Vector3f(0.18F, 1.0F, 0.3F) : new Vector3f(0.12F, 0.48F, 1.0F);
      double var3 = this.field_6012 * 0.24;

      for (int var5 = 0; var5 < 4; var5++) {
         double var6 = var3 + var5 * Math.PI * 0.5;

         for (int var8 = 1; var8 <= 6; var8++) {
            double var9 = var8 * 0.16;
            world.method_14199(
               new class_2390(var2, 0.72F),
               this.method_23317() + Math.cos(var6) * var9,
               this.method_23318() + 0.06,
               this.method_23321() + Math.sin(var6) * var9,
               1,
               0.015,
               0.01,
               0.015,
               0.0
            );
         }
      }

      if (this.green() && this.field_6012 % 12 == 0) {
         world.method_14199(class_2398.field_11211, this.method_23317(), this.method_23318() + 0.2, this.method_23321(), 3, 0.24, 0.08, 0.24, 0.0);
      }
   }

   public boolean method_18395(class_1309 target) {
      return false;
   }

   public boolean method_5643(class_1282 source, float amount) {
      return false;
   }

   public byte mode() {
      return (Byte)this.field_6011.method_12789(MODE);
   }

   public static class_5133 createAttributes() {
      return class_1314.method_26828()
         .method_26868(class_5134.field_23716, 10.0)
         .method_26868(class_5134.field_23719, 0.22)
         .method_26868(class_5134.field_23717, 20.0);
   }

   public boolean method_5810() {
      return false;
   }

   public boolean working() {
      return this.mode() != 0;
   }

   public void method_5773() {
      super.method_5773();
      if (!this.method_37908().field_9236 && this.method_37908() instanceof class_3218 var1) {
         if (this.mode() == 0) {
            if (this.destination == null) {
               this.chooseDestination();
            } else if (this.method_24515().method_10262(this.destination) < 2.2 || this.method_5942().method_6357() && this.field_6012 % 10 == 0) {
               this.beginWork();
            }
         } else {
            this.method_5942().method_6340();
            this.method_18799(this.method_18798().method_18805(0.25, 1.0, 0.25));
            if (this.field_6012 % 3 == 0) {
               this.floorLight(var1);
            }

            if (this.field_6012 % 80 == 0) {
               var1.method_8396(null, this.method_24515(), class_3417.field_43154, class_3419.field_15254, 0.2F, this.green() ? 1.25F : 1.65F);
            }

            if (--this.workTicks <= 0) {
               this.chooseDestination();
            }
         }
      }
   }

   private void chooseDestination() {
      this.field_6011.method_12778(MODE, (byte)0);
      int var1 = Lj.floorIndex(this.method_24515());
      int var2 = -48 + Lj.FLOOR_LEVELS[var1];

      for (int var3 = 0; var3 < 40; var3++) {
         int var4 = 2 + this.field_5974.method_43048(30);
         int var5 = 3 + this.field_5974.method_43048(57);
         class_2338 var6 = new class_2338(var4, var2, var5);
         if (this.method_37908().method_8320(var6).method_26215()
            && this.method_37908().method_8320(var6.method_10084()).method_26215()
            && this.method_37908().method_8320(var6.method_10074()).method_26212(this.method_37908(), var6.method_10074())) {
            this.destination = var6;
            if (this.method_5942().method_6337(var4 + 0.5, var2, var5 + 0.5, 0.82)) {
               return;
            }
         }
      }

      this.destination = null;
   }

   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(MODE, (byte)0);
   }
}
