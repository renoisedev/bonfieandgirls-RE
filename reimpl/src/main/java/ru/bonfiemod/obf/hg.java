package ru.bonfiemod.obf;

import net.minecraft.class_1792;

class hg {
   public final class_1792 item;
   public final int rank;
   public final int len;
   public hg(class_1792 item, int rank, int len) { this.item = item; this.rank = rank; this.len = len; }
   public class_1792 item() { return this.item; }
   public int rank() { return this.rank; }
   public int len() { return this.len; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof hg)) return false; hg o = (hg) other; return java.util.Objects.equals(item, o.item) && rank == o.rank && len == o.len; }
   @Override public int hashCode() { return java.util.Objects.hash(item, rank, len); }
   @Override public String toString() { return "hg[" + "item=" + item + ", " + "rank=" + rank + ", " + "len=" + len + "]"; }

}
