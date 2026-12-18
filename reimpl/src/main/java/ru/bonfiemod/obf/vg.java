package ru.bonfiemod.obf;

import net.minecraft.class_1799;

class vg {
   public final class_1799 stack;
   public final int weight;
   public vg(class_1799 stack, int weight) { this.stack = stack; this.weight = weight; }
   public class_1799 stack() { return this.stack; }
   public int weight() { return this.weight; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof vg)) return false; vg o = (vg) other; return java.util.Objects.equals(stack, o.stack) && weight == o.weight; }
   @Override public int hashCode() { return java.util.Objects.hash(stack, weight); }
   @Override public String toString() { return "vg[" + "stack=" + stack + ", " + "weight=" + weight + "]"; }

}
