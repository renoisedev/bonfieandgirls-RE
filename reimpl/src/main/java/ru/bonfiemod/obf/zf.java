package ru.bonfiemod.obf;

import java.util.UUID;

class zf {
   public final UUID girl;
   public final long start;
   public final long until;
   public zf(UUID girl, long start, long until) { this.girl = girl; this.start = start; this.until = until; }
   public UUID girl() { return this.girl; }
   public long start() { return this.start; }
   public long until() { return this.until; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof zf)) return false; zf o = (zf) other; return java.util.Objects.equals(girl, o.girl) && start == o.start && until == o.until; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, start, until); }
   @Override public String toString() { return "zf[" + "girl=" + girl + ", " + "start=" + start + ", " + "until=" + until + "]"; }

}
