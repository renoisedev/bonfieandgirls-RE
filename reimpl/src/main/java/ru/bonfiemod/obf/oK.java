package ru.bonfiemod.obf;

import net.minecraft.class_243;

class oK {
   public final class_243 pos;
   public final float yaw;
   public final float pitch;
   public oK(class_243 pos, float yaw, float pitch) { this.pos = pos; this.yaw = yaw; this.pitch = pitch; }
   public class_243 pos() { return this.pos; }
   public float yaw() { return this.yaw; }
   public float pitch() { return this.pitch; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof oK)) return false; oK o = (oK) other; return java.util.Objects.equals(pos, o.pos) && yaw == o.yaw && pitch == o.pitch; }
   @Override public int hashCode() { return java.util.Objects.hash(pos, yaw, pitch); }
   @Override public String toString() { return "oK[" + "pos=" + pos + ", " + "yaw=" + yaw + ", " + "pitch=" + pitch + "]"; }

}
