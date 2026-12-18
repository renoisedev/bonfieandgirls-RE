package ru.bonfiemod.obf;

class o {
   public final String text;
   public final String rest;
   public o(String text, String rest) { this.text = text; this.rest = rest; }
   public String text() { return this.text; }
   public String rest() { return this.rest; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof o)) return false; o o = (o) other; return java.util.Objects.equals(text, o.text) && java.util.Objects.equals(rest, o.rest); }
   @Override public int hashCode() { return java.util.Objects.hash(text, rest); }
   @Override public String toString() { return "o[" + "text=" + text + ", " + "rest=" + rest + "]"; }

}
