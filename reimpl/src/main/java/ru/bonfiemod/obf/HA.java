package ru.bonfiemod.obf;

import java.util.UUID;

class HA {
   public final UUID ownerId;
   public final UUID girlId;
   public final String key;
   public HA(UUID ownerId, UUID girlId, String key) { this.ownerId = ownerId; this.girlId = girlId; this.key = key; }
   public UUID ownerId() { return this.ownerId; }
   public UUID girlId() { return this.girlId; }
   public String key() { return this.key; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof HA)) return false; HA o = (HA) other; return java.util.Objects.equals(ownerId, o.ownerId) && java.util.Objects.equals(girlId, o.girlId) && java.util.Objects.equals(key, o.key); }
   @Override public int hashCode() { return java.util.Objects.hash(ownerId, girlId, key); }
   @Override public String toString() { return "HA[" + "ownerId=" + ownerId + ", " + "girlId=" + girlId + ", " + "key=" + key + "]"; }

}
