package ru.bonfiemod.obf;

public class fN {
   public final String root;
   public final String mid;
   public final String end;
   public fN(String root, String mid, String end) { this.root = root; this.mid = mid; this.end = end; }
   public String root() { return this.root; }
   public String mid() { return this.mid; }
   public String end() { return this.end; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fN)) return false; fN o = (fN) other; return java.util.Objects.equals(root, o.root) && java.util.Objects.equals(mid, o.mid) && java.util.Objects.equals(end, o.end); }
   @Override public int hashCode() { return java.util.Objects.hash(root, mid, end); }
   @Override public String toString() { return "fN[" + "root=" + root + ", " + "mid=" + mid + ", " + "end=" + end + "]"; }

}
