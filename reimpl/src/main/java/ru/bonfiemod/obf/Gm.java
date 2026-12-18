package ru.bonfiemod.obf;

import net.minecraft.class_243;

public class Gm {
   public final int playerId;
   public final Ge kind;
   public final byte phase;
   public final byte action;
   public final long started;
   public final long nonce;
   public final String rig;
   public final class_243 origin;
   public final float yaw;
   public final boolean interrupted;
   public Gm(int playerId, Ge kind, byte phase, byte action, long started, long nonce, String rig, class_243 origin, float yaw, boolean interrupted) { this.playerId = playerId; this.kind = kind; this.phase = phase; this.action = action; this.started = started; this.nonce = nonce; this.rig = rig; this.origin = origin; this.yaw = yaw; this.interrupted = interrupted; }
   public int playerId() { return this.playerId; }
   public Ge kind() { return this.kind; }
   public byte phase() { return this.phase; }
   public byte action() { return this.action; }
   public long started() { return this.started; }
   public long nonce() { return this.nonce; }
   public String rig() { return this.rig; }
   public class_243 origin() { return this.origin; }
   public float yaw() { return this.yaw; }
   public boolean interrupted() { return this.interrupted; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Gm)) return false; Gm o = (Gm) other; return playerId == o.playerId && java.util.Objects.equals(kind, o.kind) && phase == o.phase && action == o.action && started == o.started && nonce == o.nonce && java.util.Objects.equals(rig, o.rig) && java.util.Objects.equals(origin, o.origin) && yaw == o.yaw && interrupted == o.interrupted; }
   @Override public int hashCode() { return java.util.Objects.hash(playerId, kind, phase, action, started, nonce, rig, origin, yaw, interrupted); }
   @Override public String toString() { return "Gm[" + "playerId=" + playerId + ", " + "kind=" + kind + ", " + "phase=" + phase + ", " + "action=" + action + ", " + "started=" + started + ", " + "nonce=" + nonce + ", " + "rig=" + rig + ", " + "origin=" + origin + ", " + "yaw=" + yaw + ", " + "interrupted=" + interrupted + "]"; }

}
