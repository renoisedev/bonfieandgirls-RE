package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

final class pr extends class_1101 {
   private final GX girl;

   private void follow() {
      this.field_5439 = this.girl.method_23317();
      this.field_5450 = this.girl.method_23318() + 1.35;
      this.field_5449 = this.girl.method_23321();
      this.field_5442 = 0.62F * (oP.firstPersonView() ? 1.35F : 1.0F);
   }

   private void finish() {
      this.method_24876();
   }

   public void method_16896() {
      if (this.girl.method_31481()) {
         this.method_24876();
      } else {
         this.follow();
      }
   }

   private pr(GX girl, class_3414 sound, float pitch) {
      super(sound, class_3419.field_15254, class_1113.method_43221());
      this.girl = girlx;
      this.field_5441 = pitch;
      this.field_5446 = false;
      this.field_18936 = false;
      this.field_5440 = class_1114.field_5476;
      this.follow();
   }
}
