package ru.bonfiemod.obf;

import net.minecraft.class_2400;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

final class nO implements class_707<class_2400> {
   final class_4002 sprites;

   nO(class_4002 sprites) {
      this.sprites = sprites;
   }

   public class_703 method_3090(class_2400 type, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new nP(world, x, y, z, velocityX, velocityY * 0.2 + 0.03, velocityZ, this.sprites);
   }
}
