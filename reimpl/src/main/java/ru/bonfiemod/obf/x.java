package ru.bonfiemod.obf;

public class x {
   public final boolean fromPlayer;
   public final String text;
   public x(boolean fromPlayer, String text) { this.fromPlayer = fromPlayer; this.text = text; }
   public boolean fromPlayer() { return this.fromPlayer; }
   public String text() { return this.text; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof x)) return false; x o = (x) other; return fromPlayer == o.fromPlayer && java.util.Objects.equals(text, o.text); }
   @Override public int hashCode() { return java.util.Objects.hash(fromPlayer, text); }
   @Override public String toString() { return "x[" + "fromPlayer=" + fromPlayer + ", " + "text=" + text + "]"; }

}
