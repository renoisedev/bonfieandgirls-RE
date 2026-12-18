package ru.bonfiemod.obf;

public class Bq {
   public final int startMs;
   public final int endMs;
   public final String key;
   public Bq(int startMs, int endMs, String key) { this.startMs = startMs; this.endMs = endMs; this.key = key; }
   public int startMs() { return this.startMs; }
   public int endMs() { return this.endMs; }
   public String key() { return this.key; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Bq)) return false; Bq o = (Bq) other; return startMs == o.startMs && endMs == o.endMs && java.util.Objects.equals(key, o.key); }
   @Override public int hashCode() { return java.util.Objects.hash(startMs, endMs, key); }
   @Override public String toString() { return "Bq[" + "startMs=" + startMs + ", " + "endMs=" + endMs + ", " + "key=" + key + "]"; }

}
