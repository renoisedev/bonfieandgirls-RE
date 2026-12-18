package ru.bonfiemod.obf;

import net.minecraft.class_3532;

final class qw {
   long touched;
   final qH spring = new qH();
   float restart;

   float amount(long now) {
      if (this.touched < 0L) {
         return 0.0F;
      } else {
         float var3 = (float)(now - this.touched) / 1000.0F;
         return var3 < 0.16F
            ? class_3532.method_16439(qx.smooth(var3 / 0.16F), this.restart, 1.0F)
            : (var3 < 0.45F ? 1.0F : 1.0F - qx.smooth((var3 - 0.45F) / 2.0F));
      }
   }

   private qw() {
      this.touched = -1L;
   }
}
