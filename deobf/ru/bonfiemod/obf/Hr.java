package ru.bonfiemod.obf;

public record Hr(Hp cue, int[] ticks) {
   public Hr(Hp cue, int[] ticks) {
      ticks = (int[])ticks.clone();
      this.cue = cue;
      this.ticks = ticks;
   }

   public int[] ticks() {
      return (int[])this.ticks.clone();
   }
}
