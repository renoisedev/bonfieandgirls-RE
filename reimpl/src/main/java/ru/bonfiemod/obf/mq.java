package ru.bonfiemod.obf;

class mq {
   public final int x;
   public final int y;
   public final int w;
   public final int h;
   public final String id;
   public mq(int x, int y, int w, int h, String id) { this.x = x; this.y = y; this.w = w; this.h = h; this.id = id; }
   public int x() { return this.x; }
   public int y() { return this.y; }
   public int w() { return this.w; }
   public int h() { return this.h; }
   public String id() { return this.id; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mq)) return false; mq o = (mq) other; return x == o.x && y == o.y && w == o.w && h == o.h && java.util.Objects.equals(id, o.id); }
   @Override public int hashCode() { return java.util.Objects.hash(x, y, w, h, id); }
   @Override public String toString() { return "mq[" + "x=" + x + ", " + "y=" + y + ", " + "w=" + w + ", " + "h=" + h + ", " + "id=" + id + "]"; }

}
