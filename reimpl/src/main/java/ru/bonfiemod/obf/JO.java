package ru.bonfiemod.obf;

public class JO {
   public final int x;
   public final int z;
   public JO(int x, int z) { this.x = x; this.z = z; }
   public int x() { return this.x; }
   public int z() { return this.z; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof JO)) return false; JO o = (JO) other; return x == o.x && z == o.z; }
   @Override public int hashCode() { return java.util.Objects.hash(x, z); }
   @Override public String toString() { return "JO[" + "x=" + x + ", " + "z=" + z + "]"; }

}
