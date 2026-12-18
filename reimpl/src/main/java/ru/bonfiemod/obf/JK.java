package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import net.minecraft.class_2350;

class JK {
   public final class_2338 leaf;
   public final class_2350 out;
   public final int length;
   public JK(class_2338 leaf, class_2350 out, int length) { this.leaf = leaf; this.out = out; this.length = length; }
   public class_2338 leaf() { return this.leaf; }
   public class_2350 out() { return this.out; }
   public int length() { return this.length; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JK)) return false; JK o = (JK) other; return java.util.Objects.equals(leaf, o.leaf) && java.util.Objects.equals(out, o.out) && length == o.length; }
   @Override public int hashCode() { return java.util.Objects.hash(leaf, out, length); }
   @Override public String toString() { return "JK[" + "leaf=" + leaf + ", " + "out=" + out + ", " + "length=" + length + "]"; }

}
