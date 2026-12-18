package ru.bonfiemod.obf;

class ri {
   public final String text;
   public final String pitch;
   public final String rate;
   public ri(String text, String pitch, String rate) { this.text = text; this.pitch = pitch; this.rate = rate; }
   public String text() { return this.text; }
   public String pitch() { return this.pitch; }
   public String rate() { return this.rate; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ri)) return false; ri o = (ri) other; return java.util.Objects.equals(text, o.text) && java.util.Objects.equals(pitch, o.pitch) && java.util.Objects.equals(rate, o.rate); }
   @Override public int hashCode() { return java.util.Objects.hash(text, pitch, rate); }
   @Override public String toString() { return "ri[" + "text=" + text + ", " + "pitch=" + pitch + ", " + "rate=" + rate + "]"; }

}
