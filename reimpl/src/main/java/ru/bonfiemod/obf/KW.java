package ru.bonfiemod.obf;

import net.minecraft.class_1937;
import net.minecraft.class_2338;

public class KW {
   public final class_2338 centre;
   public final class_1937 world;
   public KW(class_2338 centre, class_1937 world) { this.centre = centre; this.world = world; }
   public class_2338 centre() { return this.centre; }
   public class_1937 world() { return this.world; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof KW)) return false; KW o = (KW) other; return java.util.Objects.equals(centre, o.centre) && java.util.Objects.equals(world, o.world); }
   @Override public int hashCode() { return java.util.Objects.hash(centre, world); }
   @Override public String toString() { return "KW[" + "centre=" + centre + ", " + "world=" + world + "]"; }

}
