package ru.bonfiemod.obf;

record io(float bottom, float top, float width) {
   io(float bottom, float top) {
      this(bottomx, topx, 0.0F);
   }

   float centre() {
      return (this.top + this.bottom) / 2.0F;
   }

   float height() {
      return this.top - this.bottom;
   }
}
