package ru.bonfiemod.obf;

class uA {
   public final int built;
   public final int tier;
   public uA(int built, int tier) { this.built = built; this.tier = tier; }
   public int built() { return this.built; }
   public int tier() { return this.tier; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uA)) return false; uA o = (uA) other; return built == o.built && tier == o.tier; }
   @Override public int hashCode() { return java.util.Objects.hash(built, tier); }
   @Override public String toString() { return "uA[" + "built=" + built + ", " + "tier=" + tier + "]"; }

}
