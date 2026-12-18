package ru.bonfiemod.obf;

import java.util.UUID;

class cQ {
   public final UUID girl;
   public final boolean automatic;
   public cQ(UUID girl, boolean automatic) { this.girl = girl; this.automatic = automatic; }
   public UUID girl() { return this.girl; }
   public boolean automatic() { return this.automatic; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cQ)) return false; cQ o = (cQ) other; return java.util.Objects.equals(girl, o.girl) && automatic == o.automatic; }
   @Override public int hashCode() { return java.util.Objects.hash(girl, automatic); }
   @Override public String toString() { return "cQ[" + "girl=" + girl + ", " + "automatic=" + automatic + "]"; }

}
