package ru.bonfiemod.obf;

import ru.bonfiemod.memory.MemoryKind;

public class Dl {
   public final MemoryKind kind;
   public final long worldTime;
   public Dl(MemoryKind kind, long worldTime) { this.kind = kind; this.worldTime = worldTime; }
   public MemoryKind kind() { return this.kind; }
   public long worldTime() { return this.worldTime; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Dl)) return false; Dl o = (Dl) other; return java.util.Objects.equals(kind, o.kind) && worldTime == o.worldTime; }
   @Override public int hashCode() { return java.util.Objects.hash(kind, worldTime); }
   @Override public String toString() { return "Dl[" + "kind=" + kind + ", " + "worldTime=" + worldTime + "]"; }

}
