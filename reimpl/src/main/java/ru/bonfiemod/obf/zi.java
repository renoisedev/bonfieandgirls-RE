package ru.bonfiemod.obf;

import net.minecraft.class_243;

class zi {
   public final long until;
   public final class_243 at;
   public zi(long until, class_243 at) { this.until = until; this.at = at; }
   public long until() { return this.until; }
   public class_243 at() { return this.at; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof zi)) return false; zi o = (zi) other; return until == o.until && java.util.Objects.equals(at, o.at); }
   @Override public int hashCode() { return java.util.Objects.hash(until, at); }
   @Override public String toString() { return "zi[" + "until=" + until + ", " + "at=" + at + "]"; }

}
