package ru.bonfiemod.obf;

import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

final class of implements class_707<EZ> {
   final class_4002 sprites;

   of(class_4002 sprites) {
      this.sprites = sprites;
   }

   public class_703 method_3090(EZ effect, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new og(world, x, y, z, velocityX, velocityY, velocityZ, effect, this.sprites);
   }
}
