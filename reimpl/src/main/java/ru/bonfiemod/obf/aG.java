package ru.bonfiemod.obf;

import java.util.UUID;

class aG {
   public final UUID ownerId;
   public final GirlEntity girl;
   public final String girlId;
   public final long worldDay;
   public final long startedAt;
   public final int girlAgeMonths;
   public final boolean playerBirthday;
   public final boolean ready;
   public aG(UUID ownerId, GirlEntity girl, String girlId, long worldDay, long startedAt, int girlAgeMonths, boolean playerBirthday, boolean ready) { this.ownerId = ownerId; this.girl = girl; this.girlId = girlId; this.worldDay = worldDay; this.startedAt = startedAt; this.girlAgeMonths = girlAgeMonths; this.playerBirthday = playerBirthday; this.ready = ready; }
   public UUID ownerId() { return this.ownerId; }
   public GirlEntity girl() { return this.girl; }
   public String girlId() { return this.girlId; }
   public long worldDay() { return this.worldDay; }
   public long startedAt() { return this.startedAt; }
   public int girlAgeMonths() { return this.girlAgeMonths; }
   public boolean playerBirthday() { return this.playerBirthday; }
   public boolean ready() { return this.ready; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof aG)) return false; aG o = (aG) other; return java.util.Objects.equals(ownerId, o.ownerId) && java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(girlId, o.girlId) && worldDay == o.worldDay && startedAt == o.startedAt && girlAgeMonths == o.girlAgeMonths && playerBirthday == o.playerBirthday && ready == o.ready; }
   @Override public int hashCode() { return java.util.Objects.hash(ownerId, girl, girlId, worldDay, startedAt, girlAgeMonths, playerBirthday, ready); }
   @Override public String toString() { return "aG[" + "ownerId=" + ownerId + ", " + "girl=" + girl + ", " + "girlId=" + girlId + ", " + "worldDay=" + worldDay + ", " + "startedAt=" + startedAt + ", " + "girlAgeMonths=" + girlAgeMonths + ", " + "playerBirthday=" + playerBirthday + ", " + "ready=" + ready + "]"; }

   aG markReady() {
      return new aG(this.ownerId, this.girl, this.girlId, this.worldDay, this.startedAt, this.girlAgeMonths, this.playerBirthday, true);
   }
}
