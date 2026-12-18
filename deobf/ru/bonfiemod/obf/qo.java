package ru.bonfiemod.obf;

record qo(float x, float y, float z) {
   boolean moves() {
      return Math.abs(this.x) + Math.abs(this.y) + Math.abs(this.z) > 1.0E-4F;
   }
}
