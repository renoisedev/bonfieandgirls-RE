package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2350;

public class vR {
   public final class_2338 cell;
   public final class_2350 dir;
   public final class_2338 target;
   public final byte work;
   public vR(class_2338 cell, class_2350 dir, class_2338 target, byte work) { this.cell = cell; this.dir = dir; this.target = target; this.work = work; }
   public class_2338 cell() { return this.cell; }
   public class_2350 dir() { return this.dir; }
   public class_2338 target() { return this.target; }
   public byte work() { return this.work; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof vR)) return false; vR o = (vR) other; return java.util.Objects.equals(cell, o.cell) && java.util.Objects.equals(dir, o.dir) && java.util.Objects.equals(target, o.target) && work == o.work; }
   @Override public int hashCode() { return java.util.Objects.hash(cell, dir, target, work); }
   @Override public String toString() { return "vR[" + "cell=" + cell + ", " + "dir=" + dir + ", " + "target=" + target + ", " + "work=" + work + "]"; }

}
