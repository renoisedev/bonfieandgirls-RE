package ru.bonfiemod.obf;

import net.minecraft.class_2248;

class hO {
   public final class_2248 block;
   public final int rank;
   public final int len;
   public hO(class_2248 block, int rank, int len) { this.block = block; this.rank = rank; this.len = len; }
   public class_2248 block() { return this.block; }
   public int rank() { return this.rank; }
   public int len() { return this.len; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof hO)) return false; hO o = (hO) other; return java.util.Objects.equals(block, o.block) && rank == o.rank && len == o.len; }
   @Override public int hashCode() { return java.util.Objects.hash(block, rank, len); }
   @Override public String toString() { return "hO[" + "block=" + block + ", " + "rank=" + rank + ", " + "len=" + len + "]"; }

}
