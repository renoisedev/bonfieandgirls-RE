package ru.bonfiemod.obf;

class lK {
   public final String key;
   public final kL glyph;
   public final lJ action;
   public lK(String key, kL glyph, lJ action) { this.key = key; this.glyph = glyph; this.action = action; }
   public String key() { return this.key; }
   public kL glyph() { return this.glyph; }
   public lJ action() { return this.action; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof lK)) return false; lK o = (lK) other; return java.util.Objects.equals(key, o.key) && java.util.Objects.equals(glyph, o.glyph) && java.util.Objects.equals(action, o.action); }
   @Override public int hashCode() { return java.util.Objects.hash(key, glyph, action); }
   @Override public String toString() { return "lK[" + "key=" + key + ", " + "glyph=" + glyph + ", " + "action=" + action + "]"; }

}
