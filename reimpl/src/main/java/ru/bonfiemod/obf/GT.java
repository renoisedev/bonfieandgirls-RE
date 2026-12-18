package ru.bonfiemod.obf;

import net.minecraft.class_243;

public class GT {
   public final long nonce;
   public final int started;
   public final byte kind;
   public final class_243 origin;
   public final float yaw;
   public GT(long nonce, int started, byte kind, class_243 origin, float yaw) { this.nonce = nonce; this.started = started; this.kind = kind; this.origin = origin; this.yaw = yaw; }
   public long nonce() { return this.nonce; }
   public int started() { return this.started; }
   public byte kind() { return this.kind; }
   public class_243 origin() { return this.origin; }
   public float yaw() { return this.yaw; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof GT)) return false; GT o = (GT) other; return nonce == o.nonce && started == o.started && kind == o.kind && java.util.Objects.equals(origin, o.origin) && yaw == o.yaw; }
   @Override public int hashCode() { return java.util.Objects.hash(nonce, started, kind, origin, yaw); }
   @Override public String toString() { return "GT[" + "nonce=" + nonce + ", " + "started=" + started + ", " + "kind=" + kind + ", " + "origin=" + origin + ", " + "yaw=" + yaw + "]"; }

}
