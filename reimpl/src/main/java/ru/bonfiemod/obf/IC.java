package ru.bonfiemod.obf;

import net.minecraft.class_1767;
import net.minecraft.class_2248;

public class IC {
   public final class_1767 color;
   public final class_2248 slab;
   public final class_2248 stairs;
   public IC(class_1767 color, class_2248 slab, class_2248 stairs) { this.color = color; this.slab = slab; this.stairs = stairs; }
   public class_1767 color() { return this.color; }
   public class_2248 slab() { return this.slab; }
   public class_2248 stairs() { return this.stairs; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof IC)) return false; IC o = (IC) other; return java.util.Objects.equals(color, o.color) && java.util.Objects.equals(slab, o.slab) && java.util.Objects.equals(stairs, o.stairs); }
   @Override public int hashCode() { return java.util.Objects.hash(color, slab, stairs); }
   @Override public String toString() { return "IC[" + "color=" + color + ", " + "slab=" + slab + ", " + "stairs=" + stairs + "]"; }

}
