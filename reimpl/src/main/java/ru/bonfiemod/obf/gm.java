package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public class gm {
   public final BodyFactory factory;
   public final int copy;
   public final boolean repaired;
   public final int level;
   public final int stored;
   public final int[] repairPaid;
   public final int mood;
   public final boolean powered;
   public final double multiplier;
   public final long boostRemaining;
   public final int[] history;
   public BodyFactory factory() { return this.factory; }
   public int copy() { return this.copy; }
   public boolean repaired() { return this.repaired; }
   public int level() { return this.level; }
   public int stored() { return this.stored; }
   public int[] repairPaid() { return this.repairPaid; }
   public int mood() { return this.mood; }
   public boolean powered() { return this.powered; }
   public double multiplier() { return this.multiplier; }
   public long boostRemaining() { return this.boostRemaining; }
   public int[] history() { return this.history; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gm)) return false; gm o = (gm) other; return java.util.Objects.equals(factory, o.factory) && copy == o.copy && repaired == o.repaired && level == o.level && stored == o.stored && java.util.Arrays.equals(repairPaid, o.repairPaid) && mood == o.mood && powered == o.powered && multiplier == o.multiplier && boostRemaining == o.boostRemaining && java.util.Arrays.equals(history, o.history); }
   @Override public int hashCode() { return java.util.Objects.hash(factory, copy, repaired, level, stored, java.util.Arrays.hashCode(repairPaid), mood, powered, multiplier, boostRemaining, java.util.Arrays.hashCode(history)); }
   @Override public String toString() { return "gm[" + "factory=" + factory + ", " + "copy=" + copy + ", " + "repaired=" + repaired + ", " + "level=" + level + ", " + "stored=" + stored + ", " + "repairPaid=" + java.util.Arrays.toString(repairPaid) + ", " + "mood=" + mood + ", " + "powered=" + powered + ", " + "multiplier=" + multiplier + ", " + "boostRemaining=" + boostRemaining + ", " + "history=" + java.util.Arrays.toString(history) + "]"; }

   public gm(
      BodyFactory factory,
      int copy,
      boolean repaired,
      int level,
      int stored,
      int[] repairPaid,
      int mood,
      boolean powered,
      double multiplier,
      long boostRemaining,
      int[] history
   ) {
      repairPaid = (int[])repairPaid.clone();
      history = (int[])history.clone();
      this.factory = factory;
      this.copy = copy;
      this.repaired = repaired;
      this.level = level;
      this.stored = stored;
      this.repairPaid = repairPaid;
      this.mood = mood;
      this.powered = powered;
      this.multiplier = multiplier;
      this.boostRemaining = boostRemaining;
      this.history = history;
   }
}
