package ru.bonfiemod.obf;

import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

final class dB extends class_1101 {
   dB() {
      super(cI.musicTrackSound(dD.track()), class_3419.field_15247, class_1113.method_43221());
      this.field_5446 = true;
      this.field_5451 = 0;
      this.field_18936 = true;
      this.field_5440 = class_1114.field_5478;
      this.field_5442 = dD.volume() / 100.0F;
   }

   void finish() {
      this.method_24876();
   }

   public void method_16896() {
      if (dC.active() && dD.music()) {
         this.field_5442 = dD.volume() / 100.0F;
      } else {
         this.method_24876();
      }
   }
}
