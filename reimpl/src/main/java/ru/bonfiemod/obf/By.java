package ru.bonfiemod.obf;

public class By {
   public final int beatMs;
   public final int beforeMs;
   public final int afterMs;
   public By(int beatMs, int beforeMs, int afterMs) { this.beatMs = beatMs; this.beforeMs = beforeMs; this.afterMs = afterMs; }
   public int beatMs() { return this.beatMs; }
   public int beforeMs() { return this.beforeMs; }
   public int afterMs() { return this.afterMs; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof By)) return false; By o = (By) other; return beatMs == o.beatMs && beforeMs == o.beforeMs && afterMs == o.afterMs; }
   @Override public int hashCode() { return java.util.Objects.hash(beatMs, beforeMs, afterMs); }
   @Override public String toString() { return "By[" + "beatMs=" + beatMs + ", " + "beforeMs=" + beforeMs + ", " + "afterMs=" + afterMs + "]"; }

}
