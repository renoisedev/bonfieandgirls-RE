package ru.bonfiemod.obf;

import java.util.UUID;

class v {
   public final UUID player;
   public final UUID girl;
   public v(UUID player, UUID girl) { this.player = player; this.girl = girl; }
   public UUID player() { return this.player; }
   public UUID girl() { return this.girl; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof v)) return false; v o = (v) other; return java.util.Objects.equals(player, o.player) && java.util.Objects.equals(girl, o.girl); }
   @Override public int hashCode() { return java.util.Objects.hash(player, girl); }
   @Override public String toString() { return "v[" + "player=" + player + ", " + "girl=" + girl + "]"; }

}
