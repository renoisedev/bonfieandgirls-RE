package ru.bonfiemod.obf;

class pm {
   public final pn kind;
   public final float volume;
   public pm(pn kind, float volume) { this.kind = kind; this.volume = volume; }
   public pn kind() { return this.kind; }
   public float volume() { return this.volume; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof pm)) return false; pm o = (pm) other; return java.util.Objects.equals(kind, o.kind) && volume == o.volume; }
   @Override public int hashCode() { return java.util.Objects.hash(kind, volume); }
   @Override public String toString() { return "pm[" + "kind=" + kind + ", " + "volume=" + volume + "]"; }

}
