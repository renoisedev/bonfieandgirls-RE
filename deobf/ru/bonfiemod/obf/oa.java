package ru.bonfiemod.obf;

import net.minecraft.class_2400;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

record oa(class_4002 sprites, boolean laser) implements class_707<class_2400> {
   public class_703 createParticle(class_2400 type, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new ob(world, x, y, z, velocityX, velocityY, velocityZ, this.sprites, this.laser);
   }
}
