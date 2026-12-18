package ru.bonfiemod.obf;

public class zW {
   public final float x;
   public final float up;
   public final float down;
   public final float span;
   public zW(float x, float up, float down, float span) { this.x = x; this.up = up; this.down = down; this.span = span; }
   public float x() { return this.x; }
   public float up() { return this.up; }
   public float down() { return this.down; }
   public float span() { return this.span; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof zW)) return false; zW o = (zW) other; return x == o.x && up == o.up && down == o.down && span == o.span; }
   @Override public int hashCode() { return java.util.Objects.hash(x, up, down, span); }
   @Override public String toString() { return "zW[" + "x=" + x + ", " + "up=" + up + ", " + "down=" + down + ", " + "span=" + span + "]"; }

   public static final zW GOLDIE = new zW(0.6F, 0.5F, 0.5F, 22.0F);
   public static final zW CELESTIA = new zW(0.38F, 0.04F, 0.11F, 45.0F);
   public static final zW SIERA = new zW(0.0F, 0.0F, 0.0F, 45.0F);
   public static final zW MIKO = new zW(0.0F, 0.0F, 0.0F, 45.0F);
   public static final zW DEFAULT = new zW(0.38F, 0.04F, 0.26F, 45.0F);
   public static final zW TSIRA = new zW(0.24F, 0.04F, 0.26F, 45.0F);
   public static final zW RUBIE = new zW(0.18F, 0.0F, 0.0F, 45.0F);
   public static final zW RORRE = new zW(0.38F, 0.04F, 0.0F, 45.0F);
   public static final zW NYX = new zW(0.38F, 0.04F, 0.0F, 45.0F);
}
