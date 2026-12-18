package ru.bonfiemod.obf;

public record ln(lm[] lines, int mood, boolean powered, double multiplier, long boostRemaining, int[] history) {
   public ln(lm[] lines, int mood, boolean powered, double multiplier, long boostRemaining, int[] history) {
      lines = (lm[])lines.clone();
      history = (int[])history.clone();
      this.lines = lines;
      this.mood = mood;
      this.powered = powered;
      this.multiplier = multiplier;
      this.boostRemaining = boostRemaining;
      this.history = history;
   }
}
