package ru.bonfiemod.obf;

public final class Fx {
   private static int girlId = -1;
   private static double[] eye;

   private Fx() {
   }

   public static double[] eyeFor(int girl) {
      return girl == girlId ? eye : null;
   }

   public static void capture(int girl, double left, double up, double forward) {
      girlId = girl;
      eye = new double[]{left, up, forward};
   }

   public static void clear() {
      girlId = -1;
      eye = null;
   }
}
