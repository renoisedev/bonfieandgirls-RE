package ru.bonfiemod.obf;

import java.util.UUID;

class xJ {
   public final UUID owner;
   public final long clipAt;
   public final long songAt;
   public final float yaw;
   public xJ(UUID owner, long clipAt, long songAt, float yaw) { this.owner = owner; this.clipAt = clipAt; this.songAt = songAt; this.yaw = yaw; }
   public UUID owner() { return this.owner; }
   public long clipAt() { return this.clipAt; }
   public long songAt() { return this.songAt; }
   public float yaw() { return this.yaw; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof xJ)) return false; xJ o = (xJ) other; return java.util.Objects.equals(owner, o.owner) && clipAt == o.clipAt && songAt == o.songAt && yaw == o.yaw; }
   @Override public int hashCode() { return java.util.Objects.hash(owner, clipAt, songAt, yaw); }
   @Override public String toString() { return "xJ[" + "owner=" + owner + ", " + "clipAt=" + clipAt + ", " + "songAt=" + songAt + ", " + "yaw=" + yaw + "]"; }

}
