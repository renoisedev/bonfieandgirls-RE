package ru.bonfiemod.obf;

import net.minecraft.class_243;

public final class ud {
   private final GirlEntity girl;
   private double x;
   private float pitch;
   private double y;
   private boolean pinned;
   private static final double POS_EPSILON = 4.0E-4;
   private float yaw = Float.NaN;
   private double z;

   public void forget() {
      this.pinned = false;
      this.yaw = Float.NaN;
   }

   public void begin() {
      this.girl.method_24346(false);
      this.girl.method_6179(false);
      this.girl.calmDownFromStorm();
      this.girl.stopDancing();
      this.girl.stopLeaning();
      this.girl.clearWorkState();
      this.girl.method_5942().method_6340();
      this.girl.method_5980(null);
      this.girl.method_19540(false);
      this.forget();
   }

   public void enforce() {
      if (!this.pinned) {
         this.x = this.girl.method_23317();
         this.y = this.girl.method_23318();
         this.z = this.girl.method_23321();
         this.yaw = this.girl.method_36454();
         this.pitch = this.girl.method_36455();
         this.pinned = true;
      }

      this.girl.method_5942().method_6340();
      if (this.girl.method_5968() != null) {
         this.girl.method_5980(null);
      }

      this.girl.method_5962().method_6239(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), 0.0);
      class_243 var1 = this.girl.method_18798();
      if (var1.field_1352 != 0.0 || var1.field_1350 != 0.0) {
         this.girl.method_18800(0.0, var1.field_1351, 0.0);
      }

      double var2 = this.girl.method_23317() - this.x;
      double var4 = this.girl.method_23321() - this.z;
      if (var2 * var2 + var4 * var4 > 4.0E-4) {
         this.girl.method_5808(this.x, this.girl.method_23318(), this.z, this.yaw, this.pitch);
      }

      this.y = this.girl.method_23318();
      this.girl.method_36456(this.yaw);
      this.girl.method_36457(this.pitch);
      this.girl.field_5982 = this.yaw;
      this.girl.field_6004 = this.pitch;
      this.girl.method_5636(this.yaw);
      this.girl.field_6220 = this.yaw;
      this.girl.method_5847(this.yaw);
      this.girl.field_6259 = this.yaw;
   }

   public ud(GirlEntity girl) {
      this.girl = girlx;
   }
}
