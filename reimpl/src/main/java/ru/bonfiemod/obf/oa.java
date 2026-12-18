package ru.bonfiemod.obf;

import net.minecraft.class_2400;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

class oa implements class_707<class_2400> {
   public final class_4002 sprites;
   public final boolean laser;
   public oa(class_4002 sprites, boolean laser) { this.sprites = sprites; this.laser = laser; }
   public class_4002 sprites() { return this.sprites; }
   public boolean laser() { return this.laser; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof oa)) return false; oa o = (oa) other; return java.util.Objects.equals(sprites, o.sprites) && laser == o.laser; }
   @Override public int hashCode() { return java.util.Objects.hash(sprites, laser); }
   @Override public String toString() { return "oa[" + "sprites=" + sprites + ", " + "laser=" + laser + "]"; }

   public class_703 method_3090(class_2400 type, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new ob(world, x, y, z, velocityX, velocityY, velocityZ, this.sprites, this.laser);
   }
}
