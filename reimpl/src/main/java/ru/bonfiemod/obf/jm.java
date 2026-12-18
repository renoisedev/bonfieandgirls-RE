package ru.bonfiemod.obf;

import java.util.UUID;

public class jm {
   public final UUID uuid;
   public final String name;
   public final int distance;
   public final byte modeId;
   public final boolean frozen;
   public jm(UUID uuid, String name, int distance, byte modeId, boolean frozen) { this.uuid = uuid; this.name = name; this.distance = distance; this.modeId = modeId; this.frozen = frozen; }
   public UUID uuid() { return this.uuid; }
   public String name() { return this.name; }
   public int distance() { return this.distance; }
   public byte modeId() { return this.modeId; }
   public boolean frozen() { return this.frozen; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof jm)) return false; jm o = (jm) other; return java.util.Objects.equals(uuid, o.uuid) && java.util.Objects.equals(name, o.name) && distance == o.distance && modeId == o.modeId && frozen == o.frozen; }
   @Override public int hashCode() { return java.util.Objects.hash(uuid, name, distance, modeId, frozen); }
   @Override public String toString() { return "jm[" + "uuid=" + uuid + ", " + "name=" + name + ", " + "distance=" + distance + ", " + "modeId=" + modeId + ", " + "frozen=" + frozen + "]"; }

}
