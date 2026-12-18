package ru.bonfiemod.obf;

public final class sn {
   private long untilAge = -1L;
   private final ud pin;
   private final GirlEntity girl;
   private boolean begun;

   public sn(GirlEntity girl) {
      this.girl = girlx;
      this.pin = new ud(girlx);
   }

   public void release() {
      this.untilAge = -1L;
   }

   public void enforce() {
      this.pin.enforce();
   }

   public void hold(int ticks) {
      long var2 = this.girl.field_6012 + Math.max(1, ticks);
      if (var2 > this.untilAge) {
         this.untilAge = var2;
      }
   }

   public void end() {
      this.begun = false;
      this.pin.forget();
   }

   public void placeAt(double x, double y, double z, float yaw) {
      this.girl.method_5808(x, y, z, yaw, 0.0F);
      this.girl.method_5636(yaw);
      this.girl.method_5847(yaw);
      this.pin.forget();
   }

   public boolean isActive() {
      return this.untilAge > this.girl.field_6012 && this.girl.method_5805();
   }

   public void begin() {
      if (!this.begun) {
         this.pin.begin();
         this.begun = true;
      }
   }
}
