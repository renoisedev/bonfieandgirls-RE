package ru.bonfiemod.obf;

public final class Ic {
   public static final int FROST = 14477550;
   public static final int[][] GRASS = new int[][]{{5884220, 3193611}, {4045418, 2793301}, {5228968, 3583630}, {14198341, 13597230}, {10213483, 8375118}};
   public static final int[][] SKY = new int[][]{
      {7907327, 12638463},
      {16033480, 16767464},
      {11902192, 14865663},
      {16759180, 16769732},
      {8380616, 13828080},
      {16370027, 16772024},
      {4087736, 10335208},
      {12881128, 16761315},
      {4931468, 11569352}
   };
   public static final float[] MOON_SIZE = new float[]{12.0F, 20.0F, 32.0F, 48.0F};
   public static final int[] CLOUD = new int[]{16777215, 16763102, 14272255, 16766901, 13039075, 16770458, 12574975, 11051704};
   public static final int[] SUN = new int[]{16777215, 16765803, 16751812, 16757370, 13215487, 10285256, 10275839, 16738906};
   public static final int[] MOON = new int[]{16777215, 12572671, 16759000, 16768650, 13875455, 11072982, 16747130};
   public static final float[] SUN_SIZE = new float[]{18.0F, 30.0F, 46.0F, 66.0F};

   public static int mix(int a, int b, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int var3 = Math.round((a >> 16 & 0xFF) * (1.0F - t) + (b >> 16 & 0xFF) * t);
      int var4 = Math.round((a >> 8 & 0xFF) * (1.0F - t) + (b >> 8 & 0xFF) * t);
      int var5 = Math.round((a & 0xFF) * (1.0F - t) + (b & 0xFF) * t);
      return var3 << 16 | var4 << 8 | var5;
   }

   private Ic() {
   }
}
