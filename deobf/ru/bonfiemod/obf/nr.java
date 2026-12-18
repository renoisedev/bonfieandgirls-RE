package ru.bonfiemod.obf;

final class nr {
   final float limit;
   float angle;
   float velocity;
   final float speed;

   float step(float target, float seconds) {
      target = Math.max(-this.limit, Math.min(this.limit, target));
      int var3 = Math.max(1, (int)Math.ceil(seconds * 240.0F));
      float var4 = seconds / var3;

      for (int var5 = 0; var5 < var3; var5++) {
         this.velocity = this.velocity + (180.0F * (target - this.angle) - 18.0F * this.velocity) * var4;
         this.velocity = Math.max(-this.speed, Math.min(this.speed, this.velocity));
         this.angle = Math.max(-this.limit, Math.min(this.limit, this.angle + this.velocity * var4));
      }

      if (Math.abs(target) < 0.001 && Math.abs(this.angle) < 0.005 && Math.abs(this.velocity) < 0.03) {
         this.angle = this.velocity = 0.0F;
      }

      return this.angle;
   }

   nr(float limit, float speed) {
      this.limit = limitx;
      this.speed = speedx;
   }
}
