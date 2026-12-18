package ru.bonfiemod.obf;

public class k {
   public final GirlEntity girl;
   public final String text;
   public k(GirlEntity girl, String text) { this.girl = girl; this.text = text; }
   public GirlEntity girl() { return this.girl; }
   public String text() { return this.text; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof k)) return false; k o = (k) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(text, o.text); }
   @Override public int hashCode() { return java.util.Objects.hash(girl, text); }
   @Override public String toString() { return "k[" + "girl=" + girl + ", " + "text=" + text + "]"; }

}
