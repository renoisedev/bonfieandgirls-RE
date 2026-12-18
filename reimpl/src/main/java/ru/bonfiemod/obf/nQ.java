package ru.bonfiemod.obf;

import net.minecraft.class_2400;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

final class nQ implements class_707<class_2400> {
   final class_4002 sprites;

   nQ(class_4002 sprites) {
      this.sprites = sprites;
   }

   public class_703 method_3090(class_2400 type, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new nR(world, x, y, z, velocityX, velocityY, velocityZ, this.sprites);
   }
}
