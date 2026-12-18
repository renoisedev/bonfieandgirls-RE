package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class eI {
   public final int[] ids;
   public final class_2561 problem;
   public final boolean substituted;
   public eI(int[] ids, class_2561 problem, boolean substituted) { this.ids = ids; this.problem = problem; this.substituted = substituted; }
   public int[] ids() { return this.ids; }
   public class_2561 problem() { return this.problem; }
   public boolean substituted() { return this.substituted; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eI)) return false; eI o = (eI) other; return java.util.Arrays.equals(ids, o.ids) && java.util.Objects.equals(problem, o.problem) && substituted == o.substituted; }
   @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(ids), problem, substituted); }
   @Override public String toString() { return "eI[" + "ids=" + java.util.Arrays.toString(ids) + ", " + "problem=" + problem + ", " + "substituted=" + substituted + "]"; }

}
