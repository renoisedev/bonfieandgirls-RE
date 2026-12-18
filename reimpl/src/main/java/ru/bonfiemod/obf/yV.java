package ru.bonfiemod.obf;

import net.minecraft.class_3218;
import net.minecraft.class_8113.class_8115;

class yV {
   public final class_3218 world;
   public final class_8115 display;
   public final long until;
   public yV(class_3218 world, class_8115 display, long until) { this.world = world; this.display = display; this.until = until; }
   public class_3218 world() { return this.world; }
   public class_8115 display() { return this.display; }
   public long until() { return this.until; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yV)) return false; yV o = (yV) other; return java.util.Objects.equals(world, o.world) && java.util.Objects.equals(display, o.display) && until == o.until; }
   @Override public int hashCode() { return java.util.Objects.hash(world, display, until); }
   @Override public String toString() { return "yV[" + "world=" + world + ", " + "display=" + display + ", " + "until=" + until + "]"; }

}
