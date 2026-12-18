package ru.bonfiemod.obf;

public record cB(
   int entityId, String kind, int elapsed, int remaining, int phase, int revealed, int left, int right, int successes, int cue, int next, long received
) {
   public float nextNow() {
      return this.next - this.since();
   }

   public float since() {
      return Math.min(6.0F, (float)(System.nanoTime() - this.received) / 5.0E7F);
   }

   public float elapsedNow() {
      return this.elapsed + this.since();
   }
}
