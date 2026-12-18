package ru.bonfiemod.obf;

record pz(float[] samples) {
   float seconds() {
      return this.samples.length / 96000.0F;
   }
}
