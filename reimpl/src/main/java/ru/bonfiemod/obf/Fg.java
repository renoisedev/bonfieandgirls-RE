package ru.bonfiemod.obf;

public class Fg {
   public final int ms;
   public final byte type;
   public Fg(int ms, byte type) { this.ms = ms; this.type = type; }
   public int ms() { return this.ms; }
   public byte type() { return this.type; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Fg)) return false; Fg o = (Fg) other; return ms == o.ms && type == o.type; }
   @Override public int hashCode() { return java.util.Objects.hash(ms, type); }
   @Override public String toString() { return "Fg[" + "ms=" + ms + ", " + "type=" + type + "]"; }

   public boolean partner() {
      return this.type != 0;
   }
}
