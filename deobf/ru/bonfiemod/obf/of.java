package ru.bonfiemod.obf;

import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

final class of implements class_707<EZ> {
   private final class_4002 sprites;

   private of(class_4002 sprites) {
      this.sprites = spritesx;
   }

   public class_703 createParticle(EZ effect, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new og(world, x, y, z, velocityX, velocityY, velocityZ, effect, this.sprites);
   }
}
