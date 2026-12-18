package ru.bonfiemod.obf;

public final class pY {
   public float y;
   public float x;

   public pY(float x, float y) {
      this.x = xx;
      this.y = yx;
      this.repair();
   }

   public pY() {
   }

   private void repair() {
      if (!Float.isFinite(this.x)) {
         this.x = 0.0F;
      }

      if (!Float.isFinite(this.y)) {
         this.y = 0.0F;
      }

      this.x = Math.max(0.0F, Math.min(1.0F, this.x));
      this.y = Math.max(0.0F, Math.min(1.0F, this.y));
   }
}
