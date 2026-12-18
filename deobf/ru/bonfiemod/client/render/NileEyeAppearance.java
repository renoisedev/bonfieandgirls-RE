package ru.bonfiemod.client.render;

public final class NileEyeAppearance {
   public static final int SIZE = 24;
   public static final int FRAMES = 32;

   private NileEyeAppearance() {
   }

   public static int frame(float dilation) {
      return Math.round(clamp(dilation) * 31.0F);
   }

   public static float slitHalfWidth(float dilation) {
      return 0.035F + 0.155F * clamp(dilation);
   }

   public static int argb(int frame, int x, int y) {
      float var3 = (x + 0.5F) * 2.0F / 24.0F - 1.0F;
      float var4 = (y + 0.5F) * 2.0F / 24.0F - 1.0F;
      float var5 = Math.max(Math.abs(var3), Math.abs(var4));
      float var6 = (var4 + 1.0F) * 0.5F;
      float var7 = smooth(0.78F, 1.0F, var5);
      float var8 = 0.1F * (float)Math.cos(Math.atan2(var4, var3) * 12.0) * var5 * (1.0F - var7);
      float var9 = 186.0F + 49.0F * var6 + 10.0F * var8 - 45.0F * var7;
      float var10 = 171.0F + 44.0F * var6 + 10.0F * var8 - 48.0F * var7;
      float var11 = 48.0F + 43.0F * var6 + 5.0F * var8 - 21.0F * var7;
      float var12 = Math.max(0, Math.min(31, frame)) / 31.0F;
      float var13 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var4 * var4 / 0.6083999F));
      float var14 = slitHalfWidth(var12) * var13;
      float var15 = Math.abs(var4) < 0.78F ? clamp(0.5F + (var14 - Math.abs(var3)) * 24.0F * 0.5F) : 0.0F;
      var9 += (19.0F - var9) * var15;
      var10 += (17.0F - var10) * var15;
      var11 += (14.0F - var11) * var15;
      float var16 = ellipse(var3 - 0.36F, var4 + 0.08F, 0.15F, 0.17F);
      float var17 = ellipse(var3 + 0.34F, var4 - 0.44F, 0.075F, 0.1F) * 0.62F;
      float var18 = Math.max(var16, var17);
      var9 += (255.0F - var9) * var18;
      var10 += (251.0F - var10) * var18;
      var11 += (225.0F - var11) * var18;
      return 0xFF000000 | Math.round(var9) << 16 | Math.round(var10) << 8 | Math.round(var11);
   }

   public static int scleraArgb(int x, int y) {
      float var2 = Math.abs((x + 0.5F) * 2.0F / 24.0F - 1.0F);
      float var3 = (y + 0.5F) * 2.0F / 24.0F - 1.0F;
      float var4 = Math.max(0.0F, -var3) * 0.7F + var2 * var2 * 0.12F;
      return 0xFF000000 | Math.round(250.0F - 25.0F * var4) << 16 | Math.round(249.0F - 20.0F * var4) << 8 | Math.round(240.0F - 3.0F * var4);
   }

   private static float ellipse(float x, float y, float rx, float ry) {
      return clamp((1.0F - x * x / (rx * rx) - y * y / (ry * ry)) * 3.0F);
   }

   private static float smooth(float from, float to, float value) {
      float var3 = clamp((value - from) / (to - from));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float clamp(float value) {
      return Math.max(0.0F, Math.min(1.0F, value));
   }
}
