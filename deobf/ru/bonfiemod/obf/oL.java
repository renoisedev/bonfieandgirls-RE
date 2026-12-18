package ru.bonfiemod.obf;

final class oL {
   float to;
   int at;
   float from;
   int dur = 1;

   private oL() {
   }

   void set(int clock, float target, int ticks) {
      this.from = this.value(clock);
      this.to = target;
      this.at = clock;
      this.dur = Math.max(1, ticks);
   }

   float value(float t) {
      return this.from + (this.to - this.from) * oM.smooth((t - this.at) / this.dur);
   }

   void reset() {
      this.from = this.to = 0.0F;
      this.at = 0;
      this.dur = 1;
   }
}
