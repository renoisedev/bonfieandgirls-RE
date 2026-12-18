package ru.bonfiemod.obf;

public final class FJ {
   private final FI chestPitch;
   private final FI chestRoll;
   private final FI sway;
   private final FI turn = new FI(0.17, 0.86, 12.0, 3.5);

   private static double finite(double value) {
      return Double.isFinite(value) ? value : 0.0;
   }

   public FJ() {
      this.sway = new FI(0.14, 0.9, 7.0, 2.4);
      this.chestPitch = new FI(0.26, 0.72, 4.8, 1.6);
      this.chestRoll = new FI(0.24, 0.76, 3.2, 1.2);
   }

   public void advance(double yawChange, double sideAcceleration, double forwardAcceleration, double verticalAcceleration, double ticks) {
      if (Double.isFinite(ticks) && !(ticks <= 0.0)) {
         double var11 = Math.min(5.0, ticks);
         double var13 = finite(yawChange);
         double var15 = finite(sideAcceleration);
         double var17 = finite(forwardAcceleration);
         double var19 = finite(verticalAcceleration);
         int var21 = Math.max(1, (int)Math.ceil(var11 / 0.25));

         for (int var22 = 0; var22 < var21; var22++) {
            double var23 = var11 / var21;
            this.turn.advance(-var13 * 0.43 - var15 * 11.0, var23);
            this.sway.advance(-var15 * 12.0 - var17 * 3.0, var23);
            this.chestPitch.advance(-var19 * 18.0 + var17 * 7.0, var23);
            this.chestRoll.advance(var13 * 0.13 + var15 * 3.2, var23);
         }
      }
   }

   public FH pose() {
      return new FH(this.turn.position, this.sway.position, this.chestPitch.position, this.chestRoll.position);
   }
}
