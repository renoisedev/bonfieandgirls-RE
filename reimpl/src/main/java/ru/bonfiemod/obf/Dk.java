package ru.bonfiemod.obf;

import net.minecraft.class_2338;
import ru.bonfiemod.memory.MemoryKind;

public class Dk {
   public final MemoryKind kind;
   public final long day;
   public final String dimension;
   public final class_2338 pos;
   public final long photo;
   public Dk(MemoryKind kind, long day, String dimension, class_2338 pos, long photo) { this.kind = kind; this.day = day; this.dimension = dimension; this.pos = pos; this.photo = photo; }
   public MemoryKind kind() { return this.kind; }
   public long day() { return this.day; }
   public String dimension() { return this.dimension; }
   public class_2338 pos() { return this.pos; }
   public long photo() { return this.photo; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Dk)) return false; Dk o = (Dk) other; return java.util.Objects.equals(kind, o.kind) && day == o.day && java.util.Objects.equals(dimension, o.dimension) && java.util.Objects.equals(pos, o.pos) && photo == o.photo; }
   @Override public int hashCode() { return java.util.Objects.hash(kind, day, dimension, pos, photo); }
   @Override public String toString() { return "Dk[" + "kind=" + kind + ", " + "day=" + day + ", " + "dimension=" + dimension + ", " + "pos=" + pos + ", " + "photo=" + photo + "]"; }

   public boolean hasPhoto() {
      return this.photo != 0L;
   }

   public int weight() {
      return this.kind.getWeight();
   }

   public Dk(MemoryKind kind, long day, String dimension, class_2338 pos) {
      this(kind, day, dimension, pos, 0L);
   }
}
