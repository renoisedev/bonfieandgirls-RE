package ru.bonfiemod.obf;

import net.minecraft.class_3532;

record qp(float from, float to, long startedAt) {
   float at(long now) {
      float var3 = class_3532.method_15363((float)(now - this.startedAt) / 220.0F, 0.0F, 1.0F);
      return class_3532.method_16439(var3 * var3 * (3.0F - 2.0F * var3), this.from, this.to);
   }
}
