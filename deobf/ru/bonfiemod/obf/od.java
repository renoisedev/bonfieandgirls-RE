package ru.bonfiemod.obf;

import net.minecraft.class_2400;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

record od(class_4002 sprites) implements class_707<class_2400> {
   public class_703 createParticle(class_2400 type, class_638 world, double x, double y, double z, double vx, double vy, double vz) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new oe(world, x, y, z, vx, vy, vz, this.sprites);
   }
}
