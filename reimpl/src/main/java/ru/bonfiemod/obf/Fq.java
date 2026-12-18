package ru.bonfiemod.obf;

public class Fq {
   public final Fr trait;
   public final boolean up;
   public Fq(Fr trait, boolean up) { this.trait = trait; this.up = up; }
   public Fr trait() { return this.trait; }
   public boolean up() { return this.up; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Fq)) return false; Fq o = (Fq) other; return java.util.Objects.equals(trait, o.trait) && up == o.up; }
   @Override public int hashCode() { return java.util.Objects.hash(trait, up); }
   @Override public String toString() { return "Fq[" + "trait=" + trait + ", " + "up=" + up + "]"; }

}
