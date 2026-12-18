package ru.bonfiemod.obf;

public class HI {
   public final String kind;
   public final int variant;
   public HI(String kind, int variant) { this.kind = kind; this.variant = variant; }
   public String kind() { return this.kind; }
   public int variant() { return this.variant; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof HI)) return false; HI o = (HI) other; return java.util.Objects.equals(kind, o.kind) && variant == o.variant; }
   @Override public int hashCode() { return java.util.Objects.hash(kind, variant); }
   @Override public String toString() { return "HI[" + "kind=" + kind + ", " + "variant=" + variant + "]"; }

}
