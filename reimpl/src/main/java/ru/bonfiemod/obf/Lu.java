package ru.bonfiemod.obf;
import ru.bonfiemod.obf.bs;

public final class Lu {
   public static final float[][] COLORS = new float[][]{
      {0.49F, 0.36F, 0.66F},
      {0.69F, 0.24F, 0.26F},
      {0.78F, 0.65F, 0.24F},
      {0.48F, 0.33F, 0.21F},
      {0.38F, 0.38F, 0.44F},
      {0.76F, 0.47F, 0.61F},
      {0.43F, 0.61F, 0.2F},
      {0.59F, 0.13F, 0.19F},
      {0.9F, 0.7F, 0.13F},
      {0.84F, 0.41F, 0.06F},
      {0.47F, 0.28F, 0.53F},
      {0.18F, 0.67F, 0.16F},
      {0.95F, 0.6F, 0.67F},
      {0.13F, 0.55F, 0.66F},
      {0.86F, 0.67F, 0.47F},
      {0.55F, 0.16F, 0.39F},
      {0.36F, 0.2F, 0.55F},
      {0.25F, 0.31F, 0.62F},
      {0.85F, 0.25F, 0.55F},
      {0.98F, 0.42F, 0.72F},
      {1.0F, 0.58F, 0.12F},
      {0.95F, 0.36F, 0.66F},
      {0.96F, 0.78F, 0.22F},
      {0.42F, 0.5F, 0.2F},
      {0.86F, 0.12F, 0.2F},
      {0.3F, 0.3F, 0.36F},
      {0.99F, 0.73F, 0.86F},
      {0.64F, 0.56F, 0.95F},
      {0.3F, 0.62F, 0.28F},
      {0.3411765F, 0.4980392F, 0.5607843F},
      {0.4392157F, 0.3137255F, 0.6588235F},
      {0.7254902F, 0.6078431F, 0.4156863F},
      {0.7686275F, 0.3568627F, 0.2705882F},
      {0.55F, 0.32F, 0.5F},
      {0.14F, 0.42F, 0.45F},
      {0.45F, 0.65F, 0.25F}
   };

   public static int rgb(int index) {
      float[] var1 = COLORS[Math.floorMod(index, COLORS.length)];
      return channel(var1[0]) << 16 | channel(var1[1]) << 8 | channel(var1[2]);
   }

   Lu() {
   }

   public static int indexForPath(String path) {
      String var1 = path.startsWith("inner_") ? path.substring("inner_".length()) : (path.startsWith("body_") ? path.substring("body_".length()) : path);
      return bs.girlIndex(var1);
   }

   static {
      if (COLORS.length != bs.GIRLS.length) {
         throw new IllegalStateException("InnerPalette.COLORS: строк " + COLORS.length + ", а девушек " + bs.GIRLS.length + " — добавь цвет новой девушке");
      }
   }

   public static int accent(int index) {
      float[] var1 = COLORS[Math.floorMod(index, COLORS.length)];
      float var2 = Math.max(var1[0], Math.max(var1[1], var1[2]));
      float var3 = var2 <= 0.01F ? 1.0F : Math.min(1.0F / var2, 2.2F);
      return channel(var1[0] * var3) << 16 | channel(var1[1] * var3) << 8 | channel(var1[2] * var3);
   }

   static int channel(float value) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, value)) * 255.0F);
   }
}
