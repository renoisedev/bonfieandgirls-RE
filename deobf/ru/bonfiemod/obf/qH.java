package ru.bonfiemod.obf;

final class qH {
   private float value;
   private float speed;

   void step(float target, float dt, float omega) {
      if (!(dt <= 0.0F)) {
         double var4 = this.value - target;
         double var6 = this.speed + omega * var4;
         double var8 = Math.exp(-omega * dt);
         this.value = (float)(target + (var4 + var6 * dt) * var8);
         this.speed = (float)((this.speed - omega * var6 * dt) * var8);
      }
   }

   float speed() {
      return this.speed;
   }

   float value() {
      return this.value;
   }
}
