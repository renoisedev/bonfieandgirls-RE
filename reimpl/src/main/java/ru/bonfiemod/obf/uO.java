package ru.bonfiemod.obf;

import java.util.function.Predicate;

class uO {
   public final String anim;
   public final String[] lines;
   public final Predicate<uP> prepare;
   public uO(String anim, String[] lines, Predicate<uP> prepare) { this.anim = anim; this.lines = lines; this.prepare = prepare; }
   public String anim() { return this.anim; }
   public String[] lines() { return this.lines; }
   public Predicate<uP> prepare() { return this.prepare; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof uO)) return false; uO o = (uO) other; return java.util.Objects.equals(anim, o.anim) && java.util.Arrays.equals(lines, o.lines) && java.util.Objects.equals(prepare, o.prepare); }
   @Override public int hashCode() { return java.util.Objects.hash(anim, java.util.Arrays.hashCode(lines), prepare); }
   @Override public String toString() { return "uO[" + "anim=" + anim + ", " + "lines=" + java.util.Arrays.toString(lines) + ", " + "prepare=" + prepare + "]"; }

}
