package ru.bonfiemod.obf;

import java.util.List;

public class cx {
   public final int entityId;
   public final boolean available;
   public final int mood;
   public final boolean powered;
   public final double multiplier;
   public final long boostRemaining;
   public final int[] history;
   public final List<cw> lines;
   public int entityId() { return this.entityId; }
   public boolean available() { return this.available; }
   public int mood() { return this.mood; }
   public boolean powered() { return this.powered; }
   public double multiplier() { return this.multiplier; }
   public long boostRemaining() { return this.boostRemaining; }
   public int[] history() { return this.history; }
   public List<cw> lines() { return this.lines; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof cx)) return false; cx o = (cx) other; return entityId == o.entityId && available == o.available && mood == o.mood && powered == o.powered && multiplier == o.multiplier && boostRemaining == o.boostRemaining && java.util.Arrays.equals(history, o.history) && java.util.Objects.equals(lines, o.lines); }
   @Override public int hashCode() { return java.util.Objects.hash(entityId, available, mood, powered, multiplier, boostRemaining, java.util.Arrays.hashCode(history), lines); }
   @Override public String toString() { return "cx[" + "entityId=" + entityId + ", " + "available=" + available + ", " + "mood=" + mood + ", " + "powered=" + powered + ", " + "multiplier=" + multiplier + ", " + "boostRemaining=" + boostRemaining + ", " + "history=" + java.util.Arrays.toString(history) + ", " + "lines=" + lines + "]"; }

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
