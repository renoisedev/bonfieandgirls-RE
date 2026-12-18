package ru.bonfiemod.obf;

import java.util.UUID;

class ti {
   public final UUID girlId;
   public final long until;
   public ti(UUID girlId, long until) { this.girlId = girlId; this.until = until; }
   public UUID girlId() { return this.girlId; }
   public long until() { return this.until; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ti)) return false; ti o = (ti) other; return java.util.Objects.equals(girlId, o.girlId) && until == o.until; }
   @Override public int hashCode() { return java.util.Objects.hash(girlId, until); }
   @Override public String toString() { return "ti[" + "girlId=" + girlId + ", " + "until=" + until + "]"; }

}
