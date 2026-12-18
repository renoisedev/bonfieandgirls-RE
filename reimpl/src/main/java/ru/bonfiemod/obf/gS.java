package ru.bonfiemod.obf;

class gS {
   public final String label;
   public final String[] anims;
   public gS(String label, String[] anims) { this.label = label; this.anims = anims; }
   public String label() { return this.label; }
   public String[] anims() { return this.anims; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gS)) return false; gS o = (gS) other; return java.util.Objects.equals(label, o.label) && java.util.Arrays.equals(anims, o.anims); }
   @Override public int hashCode() { return java.util.Objects.hash(label, java.util.Arrays.hashCode(anims)); }
   @Override public String toString() { return "gS[" + "label=" + label + ", " + "anims=" + java.util.Arrays.toString(anims) + "]"; }

}
