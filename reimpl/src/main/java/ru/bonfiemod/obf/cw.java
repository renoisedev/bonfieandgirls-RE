package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public class cw {
   public final BodyFactory factory;
   public final int copy;
   public final boolean repaired;
   public final int level;
   public final double stored;
   public cw(BodyFactory factory, int copy, boolean repaired, int level, double stored) { this.factory = factory; this.copy = copy; this.repaired = repaired; this.level = level; this.stored = stored; }
   public BodyFactory factory() { return this.factory; }
   public int copy() { return this.copy; }
   public boolean repaired() { return this.repaired; }
   public int level() { return this.level; }
   public double stored() { return this.stored; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cw)) return false; cw o = (cw) other; return java.util.Objects.equals(factory, o.factory) && copy == o.copy && repaired == o.repaired && level == o.level && stored == o.stored; }
   @Override public int hashCode() { return java.util.Objects.hash(factory, copy, repaired, level, stored); }
   @Override public String toString() { return "cw[" + "factory=" + factory + ", " + "copy=" + copy + ", " + "repaired=" + repaired + ", " + "level=" + level + ", " + "stored=" + stored + "]"; }

}
