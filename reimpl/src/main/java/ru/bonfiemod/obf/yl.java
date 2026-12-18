package ru.bonfiemod.obf;

import java.util.UUID;

class yl {
   public final UUID owner;
   public final long until;
   public final long hint;
   public final double lastDist;
   public yl(UUID owner, long until, long hint, double lastDist) { this.owner = owner; this.until = until; this.hint = hint; this.lastDist = lastDist; }
   public UUID owner() { return this.owner; }
   public long until() { return this.until; }
   public long hint() { return this.hint; }
   public double lastDist() { return this.lastDist; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof yl)) return false; yl o = (yl) other; return java.util.Objects.equals(owner, o.owner) && until == o.until && hint == o.hint && lastDist == o.lastDist; }
   @Override public int hashCode() { return java.util.Objects.hash(owner, until, hint, lastDist); }
   @Override public String toString() { return "yl[" + "owner=" + owner + ", " + "until=" + until + ", " + "hint=" + hint + ", " + "lastDist=" + lastDist + "]"; }

}
