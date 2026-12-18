package ru.bonfiemod.obf;

public final class sj {
   public float[] v = new float[]{0.0F, 0.0F, 0.0F};
   public String ease = "easeinoutsine";
   public float t;

   public sj() {
   }

   public sj copy() {
      return new sj(this.t, this.v[0], this.v[1], this.v[2], this.ease);
   }

   public sj(float t, float x, float y, float z, String ease) {
      this.t = tx;
      this.v = new float[]{x, y, z};
      this.ease = easex;
   }
}
