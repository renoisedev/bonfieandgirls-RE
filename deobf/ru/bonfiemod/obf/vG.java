package ru.bonfiemod.obf;

final class vG {
   private int still;
   private static final int TICKS = 9;
   private double x = Double.NaN;
   private double z;

   boolean tick(GirlEntity girl) {
      double var2 = girl.method_23317() - this.x;
      double var4 = girl.method_23321() - this.z;
      boolean var6 = Double.isNaN(this.x) || var2 * var2 + var4 * var4 > 2.5E-5 || !girl.method_5942().method_6357();
      this.x = girl.method_23317();
      this.z = girl.method_23321();
      this.still = var6 ? 0 : this.still + 1;
      return this.still >= 9;
   }
}
