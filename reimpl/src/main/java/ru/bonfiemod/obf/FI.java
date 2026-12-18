package ru.bonfiemod.obf;

final class FI {
   double position;
   double velocity;
   final double limit;
   final double stiffness;
   final double damping;
   final double rateLimit;

   static double clamp(double value, double limit) {
      return Math.max(-limit, Math.min(limit, value));
   }

   void advance(double target, double dt) {
      target = clamp(target, this.limit);
      this.velocity = clamp(this.velocity + ((target - this.position) * this.stiffness - this.velocity * this.damping) * dt, this.rateLimit);
      this.position = clamp(this.position + this.velocity * dt, this.limit);
      if (Math.abs(this.position) < 1.0E-4 && Math.abs(this.velocity) < 1.0E-4 && Math.abs(target) < 1.0E-4) {
         this.position = this.velocity = 0.0;
      }
   }

   FI(double stiffness, double dampingRatio, double limit, double rateLimit) {
      this.stiffness = stiffness;
      this.damping = 2.0 * Math.sqrt(stiffness) * dampingRatio;
      this.limit = limit;
      this.rateLimit = rateLimit;
   }
}
