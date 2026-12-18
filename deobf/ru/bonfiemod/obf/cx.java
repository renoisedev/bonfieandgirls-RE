package ru.bonfiemod.obf;

import java.util.List;

public record cx(int entityId, boolean available, int mood, boolean powered, double multiplier, long boostRemaining, int[] history, List<cw> lines) {
   public cx(int entityId, boolean available, int mood, boolean powered, double multiplier, long boostRemaining, int[] history, List<cw> lines) {
      history = (int[])history.clone();
      lines = List.copyOf(lines);
      this.entityId = entityId;
      this.available = available;
      this.mood = mood;
      this.powered = powered;
      this.multiplier = multiplier;
      this.boostRemaining = boostRemaining;
      this.history = history;
      this.lines = lines;
   }
}
