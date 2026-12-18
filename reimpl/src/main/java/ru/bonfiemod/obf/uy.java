package ru.bonfiemod.obf;

class uy {
   public final boolean water;
   public final boolean trees;
   public final boolean underground;
   public uy(boolean water, boolean trees, boolean underground) { this.water = water; this.trees = trees; this.underground = underground; }
   public boolean water() { return this.water; }
   public boolean trees() { return this.trees; }
   public boolean underground() { return this.underground; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uy)) return false; uy o = (uy) other; return water == o.water && trees == o.trees && underground == o.underground; }
   @Override public int hashCode() { return java.util.Objects.hash(water, trees, underground); }
   @Override public String toString() { return "uy[" + "water=" + water + ", " + "trees=" + trees + ", " + "underground=" + underground + "]"; }

}
