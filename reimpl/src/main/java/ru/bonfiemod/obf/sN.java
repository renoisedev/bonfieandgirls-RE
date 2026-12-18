package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_2338;
import net.minecraft.class_2960;

class sN {
   public final UUID owner;
   public final class_2960 dimension;
   public final class_2338 point;
   public final int radius;
   public sN(UUID owner, class_2960 dimension, class_2338 point, int radius) { this.owner = owner; this.dimension = dimension; this.point = point; this.radius = radius; }
   public UUID owner() { return this.owner; }
   public class_2960 dimension() { return this.dimension; }
   public class_2338 point() { return this.point; }
   public int radius() { return this.radius; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof sN)) return false; sN o = (sN) other; return java.util.Objects.equals(owner, o.owner) && java.util.Objects.equals(dimension, o.dimension) && java.util.Objects.equals(point, o.point) && radius == o.radius; }
   @Override public int hashCode() { return java.util.Objects.hash(owner, dimension, point, radius); }
   @Override public String toString() { return "sN[" + "owner=" + owner + ", " + "dimension=" + dimension + ", " + "point=" + point + ", " + "radius=" + radius + "]"; }

}
