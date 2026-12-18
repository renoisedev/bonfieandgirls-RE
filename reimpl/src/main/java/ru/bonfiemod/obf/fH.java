package ru.bonfiemod.obf;

import java.util.function.DoubleSupplier;

public class fH {
   public final sl anim;
   public final int actor;
   public final DoubleSupplier seconds;
   public final int playId;
   public fH(sl anim, int actor, DoubleSupplier seconds, int playId) { this.anim = anim; this.actor = actor; this.seconds = seconds; this.playId = playId; }
   public sl anim() { return this.anim; }
   public int actor() { return this.actor; }
   public DoubleSupplier seconds() { return this.seconds; }
   public int playId() { return this.playId; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fH)) return false; fH o = (fH) other; return java.util.Objects.equals(anim, o.anim) && actor == o.actor && java.util.Objects.equals(seconds, o.seconds) && playId == o.playId; }
   @Override public int hashCode() { return java.util.Objects.hash(anim, actor, seconds, playId); }
   @Override public String toString() { return "fH[" + "anim=" + anim + ", " + "actor=" + actor + ", " + "seconds=" + seconds + ", " + "playId=" + playId + "]"; }

}
