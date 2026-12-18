package ru.bonfiemod.obf;

class jV {
   public final int x;
   public final int y;
   public jV(int x, int y) { this.x = x; this.y = y; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jV)) return false; jV o = (jV) other; return x == o.x && y == o.y; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y); }
   @Override public String toString() { return "jV[" + "x=" + x + ", " + "y=" + y + "]"; }

}
