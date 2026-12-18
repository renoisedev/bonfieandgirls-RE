package ru.bonfiemod.obf;

import ru.bonfiemod.world.BodyFactory;

public record gm(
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
