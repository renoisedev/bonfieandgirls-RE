package ru.bonfiemod.obf;

import java.util.Map;

public final class tR {
   public static final float[] KEY_SECONDS = new float[]{0.0F, 0.3F, 0.6F, 0.9F, 1.05F, 1.125F, 1.1625F, 1.1812F, 1.1906F, 1.2F, 2.0F, 2.4F, 2.6F, 2.8F};
   public static final float DOWN_SECONDS = 2.8F;
   private static final Map<String, float[]> LIFT = Map.ofEntries(
      Map.entry("bonfie", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.56F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F}),
      Map.entry("chiku", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.56F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F}),
      Map.entry("fexa", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.57F, 0.0F, 0.0F, 0.81F, 1.04F, 1.26F}),
      Map.entry("frenni", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.56F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F}),
      Map.entry("marie", new float[]{0.0F, 0.0F, -0.58F, -0.6F, -0.52F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.68F, 0.69F, 0.0F}),
      Map.entry("elora", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.56F, 0.0F, 0.0F, 0.81F, 1.04F, 1.26F}),
      Map.entry("lucia", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.54F, 0.0F, 0.0F, 0.81F, 1.04F, 1.26F}),
      Map.entry("rubie", new float[]{0.0F, 1.41F, 3.15F, 5.22F, 6.03F, 6.33F, 6.75F, 6.97F, 7.07F, 6.23F, 3.67F, -0.88F, -0.98F, -1.09F}),
      Map.entry("goldie", new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.56F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F}),
      Map.entry("malo", new float[]{0.0F, 0.0F, 0.91F, 1.46F, 1.61F, 1.65F, 1.97F, 2.15F, 2.23F, 1.66F, 1.93F, 0.8F, 1.03F, 1.25F}),
      Map.entry("renamon", new float[]{0.0F, 0.0F, 0.59F, 1.28F, 1.56F, 1.65F, 2.0F, 2.19F, 2.27F, 1.69F, 1.76F, 0.68F, 0.69F, 0.0F}),
      Map.entry("roxy", new float[]{0.0F, 0.0F, 0.93F, 1.59F, 1.78F, 1.83F, 2.16F, 2.34F, 2.42F, 1.85F, 2.09F, 0.81F, 1.04F, 1.26F}),
      Map.entry("miko", new float[]{0.0F, 0.0F, 0.91F, 1.46F, 1.61F, 1.65F, 1.97F, 2.15F, 2.23F, 1.66F, 1.64F, 0.0F, 0.0F, 0.0F}),
      Map.entry("nile", new float[]{0.0F, 0.0F, 0.97F, 1.81F, 2.14F, 2.26F, 2.61F, 2.81F, 2.89F, 2.33F, 2.26F, 1.87F, 1.84F, 0.93F}),
      Map.entry("sammy", new float[]{0.0F, 0.0F, 0.62F, 0.9F, 0.92F, 0.9F, 1.19F, 1.36F, 1.44F, 0.89F, 1.91F, 1.14F, 1.12F, 0.99F}),
      Map.entry("poppi", new float[]{0.0F, 0.0F, 0.62F, 0.91F, 0.92F, 0.91F, 1.21F, 1.37F, 1.45F, 0.89F, 1.39F, 0.0F, 0.0F, -0.86F}),
      Map.entry("bonfie_overhaul", new float[]{0.0F, 0.0F, 0.0F, -0.65F, -0.72F, -0.74F, 0.0F, 0.0F, 0.0F, -0.71F, 0.0F, 1.58F, 1.49F, 0.99F}),
      Map.entry("ari", new float[]{0.0F, 0.51F, 1.13F, 1.92F, 2.2F, 2.29F, 2.64F, 2.83F, 2.91F, 2.34F, 2.74F, 1.13F, 0.73F, 0.0F}),
      Map.entry("siera", new float[]{0.0F, 0.0F, -0.73F, -1.53F, -1.55F, -1.56F, -1.25F, -1.08F, -1.0F, -1.58F, -1.01F, 0.0F, 0.0F, -1.07F})
   );

   public static float liftBlocks(String girl, float seconds) {
      float[] var2 = LIFT.get(girl);
      if (var2 == null) {
         return 0.0F;
      } else if (seconds <= KEY_SECONDS[0]) {
         return var2[0] / 16.0F;
      } else {
         for (int var3 = 1; var3 < KEY_SECONDS.length; var3++) {
            if (seconds <= KEY_SECONDS[var3]) {
               float var4 = (seconds - KEY_SECONDS[var3 - 1]) / (KEY_SECONDS[var3] - KEY_SECONDS[var3 - 1]);
               return (var2[var3 - 1] + (var2[var3] - var2[var3 - 1]) * var4) / 16.0F;
            }
         }

         return var2[var2.length - 1] / 16.0F;
      }
   }

   private tR() {
   }
}
