package ru.bonfiemod.obf;

public class kP {
   public final int accent;
   public final int light;
   public final int top;
   public final int bottom;
   public kP(int accent, int light, int top, int bottom) { this.accent = accent; this.light = light; this.top = top; this.bottom = bottom; }
   public int accent() { return this.accent; }
   public int light() { return this.light; }
   public int top() { return this.top; }
   public int bottom() { return this.bottom; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof kP)) return false; kP o = (kP) other; return accent == o.accent && light == o.light && top == o.top && bottom == o.bottom; }
   @Override public int hashCode() { return java.util.Objects.hash(accent, light, top, bottom); }
   @Override public String toString() { return "kP[" + "accent=" + accent + ", " + "light=" + light + ", " + "top=" + top + ", " + "bottom=" + bottom + "]"; }

}
