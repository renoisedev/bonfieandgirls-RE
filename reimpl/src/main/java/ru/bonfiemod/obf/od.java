package ru.bonfiemod.obf;

import net.minecraft.class_2400;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;

class od implements class_707<class_2400> {
   public final class_4002 sprites;
   public od(class_4002 sprites) { this.sprites = sprites; }
   public class_4002 sprites() { return this.sprites; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof od)) return false; od o = (od) other; return java.util.Objects.equals(sprites, o.sprites); }
   @Override public int hashCode() { return java.util.Objects.hash(sprites); }
   @Override public String toString() { return "od[" + "sprites=" + sprites + "]"; }

   public class_703 method_3090(class_2400 type, class_638 world, double x, double y, double z, double vx, double vy, double vz) {
      return !dl.enabled(dk.SPECIAL_PARTICLES) ? null : new oe(world, x, y, z, vx, vy, vz, this.sprites);
   }
}
