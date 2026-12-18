package ru.bonfiemod.obf;

import java.util.UUID;

class Ck {
   public final UUID uuid;
   public final String name;
   public final int distance;
   public final byte mode;
   public final boolean frozen;
   public final boolean here;
   public final boolean loaded;
   public Ck(UUID uuid, String name, int distance, byte mode, boolean frozen, boolean here, boolean loaded) { this.uuid = uuid; this.name = name; this.distance = distance; this.mode = mode; this.frozen = frozen; this.here = here; this.loaded = loaded; }
   public UUID uuid() { return this.uuid; }
   public String name() { return this.name; }
   public int distance() { return this.distance; }
   public byte mode() { return this.mode; }
   public boolean frozen() { return this.frozen; }
   public boolean here() { return this.here; }
   public boolean loaded() { return this.loaded; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Ck)) return false; Ck o = (Ck) other; return java.util.Objects.equals(uuid, o.uuid) && java.util.Objects.equals(name, o.name) && distance == o.distance && mode == o.mode && frozen == o.frozen && here == o.here && loaded == o.loaded; }
   @Override public int hashCode() { return java.util.Objects.hash(uuid, name, distance, mode, frozen, here, loaded); }
   @Override public String toString() { return "Ck[" + "uuid=" + uuid + ", " + "name=" + name + ", " + "distance=" + distance + ", " + "mode=" + mode + ", " + "frozen=" + frozen + ", " + "here=" + here + ", " + "loaded=" + loaded + "]"; }

}
