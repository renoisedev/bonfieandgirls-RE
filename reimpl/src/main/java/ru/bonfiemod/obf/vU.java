package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_243;

class vU {
   public final class_243 stand;
   public final class_2338 target;
   public final int cycles;
   public final boolean rowEnd;
   public final int row;
   public final boolean wall;
   public final byte work;
   public final float heading;
   public vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row, boolean wall, byte work, float heading) { this.stand = stand; this.target = target; this.cycles = cycles; this.rowEnd = rowEnd; this.row = row; this.wall = wall; this.work = work; this.heading = heading; }
   public class_243 stand() { return this.stand; }
   public class_2338 target() { return this.target; }
   public int cycles() { return this.cycles; }
   public boolean rowEnd() { return this.rowEnd; }
   public int row() { return this.row; }
   public boolean wall() { return this.wall; }
   public byte work() { return this.work; }
   public float heading() { return this.heading; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof vU)) return false; vU o = (vU) other; return java.util.Objects.equals(stand, o.stand) && java.util.Objects.equals(target, o.target) && cycles == o.cycles && rowEnd == o.rowEnd && row == o.row && wall == o.wall && work == o.work && heading == o.heading; }
   @Override public int hashCode() { return java.util.Objects.hash(stand, target, cycles, rowEnd, row, wall, work, heading); }
   @Override public String toString() { return "vU[" + "stand=" + stand + ", " + "target=" + target + ", " + "cycles=" + cycles + ", " + "rowEnd=" + rowEnd + ", " + "row=" + row + ", " + "wall=" + wall + ", " + "work=" + work + ", " + "heading=" + heading + "]"; }

   vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row, boolean wall) {
      this(stand, target, cycles, rowEnd, row, wall, (byte)0);
   }

   vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row) {
      this(stand, target, cycles, rowEnd, row, false);
   }

   vU(class_243 stand, class_2338 target, int cycles, boolean rowEnd, int row, boolean wall, byte work) {
      this(stand, target, cycles, rowEnd, row, wall, work, Float.NaN);
   }
}
