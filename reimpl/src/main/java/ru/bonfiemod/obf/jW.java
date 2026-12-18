package ru.bonfiemod.obf;

class jW {
   public final int x;
   public final int y;
   public final int w;
   public final int h;
   public jW(int x, int y, int w, int h) { this.x = x; this.y = y; this.w = w; this.h = h; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int w() { return this.w; }
   public int h() { return this.h; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jW)) return false; jW o = (jW) other; return x == o.x && y == o.y && w == o.w && h == o.h; }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, w, h); }
   @Override public String toString() { return "jW[" + "x=" + x + ", " + "y=" + y + ", " + "w=" + w + ", " + "h=" + h + "]"; }

}
