package ru.bonfiemod.obf;

class aF {
   public final GirlEntity girl;
   public final ap facts;
   public aF(GirlEntity girl, ap facts) { this.girl = girl; this.facts = facts; }
   public GirlEntity girl() { return this.girl; }
   public ap facts() { return this.facts; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof aF)) return false; aF o = (aF) other; return java.util.Objects.equals(girl, o.girl) && java.util.Objects.equals(facts, o.facts); }
   @Override public int hashCode() { return java.util.Objects.hash(girl, facts); }
   @Override public String toString() { return "aF[" + "girl=" + girl + ", " + "facts=" + facts + "]"; }

}
