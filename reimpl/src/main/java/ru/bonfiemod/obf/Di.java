package ru.bonfiemod.obf;

import ru.bonfiemod.memory.MemoryKind;

class Di {
   public final long photo;
   public final MemoryKind kind;
   public final long day;
   public final int tick;
   public Di(long photo, MemoryKind kind, long day, int tick) { this.photo = photo; this.kind = kind; this.day = day; this.tick = tick; }
   public long photo() { return this.photo; }
   public MemoryKind kind() { return this.kind; }
   public long day() { return this.day; }
   public int tick() { return this.tick; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Di)) return false; Di o = (Di) other; return photo == o.photo && java.util.Objects.equals(kind, o.kind) && day == o.day && tick == o.tick; }
   @Override public int hashCode() { return java.util.Objects.hash(photo, kind, day, tick); }
   @Override public String toString() { return "Di[" + "photo=" + photo + ", " + "kind=" + kind + ", " + "day=" + day + ", " + "tick=" + tick + "]"; }

}
