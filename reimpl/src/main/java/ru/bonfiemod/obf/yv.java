package ru.bonfiemod.obf;

class yv {
   public final float yaw;
   public final float pitch;
   public yv(float yaw, float pitch) { this.yaw = yaw; this.pitch = pitch; }
   public float yaw() { return this.yaw; }
   public float pitch() { return this.pitch; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yv)) return false; yv o = (yv) other; return yaw == o.yaw && pitch == o.pitch; }
   @Override public int hashCode() { return java.util.Objects.hash(yaw, pitch); }
   @Override public String toString() { return "yv[" + "yaw=" + yaw + ", " + "pitch=" + pitch + "]"; }

}
