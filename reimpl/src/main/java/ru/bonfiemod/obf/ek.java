package ru.bonfiemod.obf;

class ek {
   public final ej groove;
   public final ej warmup;
   public final ej[][] moves;
   public final ej[] combos;
   public final float[] finale;
   public ek(ej groove, ej warmup, ej[][] moves, ej[] combos, float[] finale) { this.groove = groove; this.warmup = warmup; this.moves = moves; this.combos = combos; this.finale = finale; }
   public ej groove() { return this.groove; }
   public ej warmup() { return this.warmup; }
   public ej[][] moves() { return this.moves; }
   public ej[] combos() { return this.combos; }
   public float[] finale() { return this.finale; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ek)) return false; ek o = (ek) other; return java.util.Objects.equals(groove, o.groove) && java.util.Objects.equals(warmup, o.warmup) && java.util.Arrays.equals(moves, o.moves) && java.util.Arrays.equals(combos, o.combos) && java.util.Arrays.equals(finale, o.finale); }
   @Override public int hashCode() { return java.util.Objects.hash(groove, warmup, java.util.Arrays.hashCode(moves), java.util.Arrays.hashCode(combos), java.util.Arrays.hashCode(finale)); }
   @Override public String toString() { return "ek[" + "groove=" + groove + ", " + "warmup=" + warmup + ", " + "moves=" + java.util.Arrays.toString(moves) + ", " + "combos=" + java.util.Arrays.toString(combos) + ", " + "finale=" + java.util.Arrays.toString(finale) + "]"; }

}
