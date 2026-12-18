package ru.bonfiemod.obf;

record np(int barMs, float[] energy) {
   float at(double songMs) {
      double var3 = Math.max(0.0, songMs / this.barMs - 0.5);
      int var5 = Math.min(this.energy.length - 1, (int)var3);
      float var6 = ns.smooth((float)(var3 - var5));
      return this.energy[var5] + (this.energy[Math.min(var5 + 1, this.energy.length - 1)] - this.energy[var5]) * var6;
   }
}
