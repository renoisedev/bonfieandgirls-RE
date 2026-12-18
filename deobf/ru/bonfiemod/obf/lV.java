package ru.bonfiemod.obf;

import java.util.Locale;
import java.util.Random;
import net.minecraft.class_1109;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

final class lV {
   private boolean pushed;
   private static final String NOISE = "█▓▒░#%&@$?!/\\|<>=+*";
   private final Random frame = new Random();
   private static final int[] TEAR_COLORS = new int[]{-1862332368, 1879109856, -2137981152, -805306368, 1627389951};

   void end(class_332 ctx, class_327 text, int width, int height, int left, int top, int w, int h, class_2561 name, int ticks) {
      if (this.pushed) {
         ctx.method_51448().method_22909();
         this.pushed = false;
      }

      boolean var11 = burst(ticks);
      int var12 = (int)(40.0 + 30.0 * Math.sin(System.currentTimeMillis() / 380.0));
      int var13 = Math.max(0, Math.min(255, var12)) << 24 | 5898248;
      ctx.method_25296(0, 0, width, height / 6, var13, 5898248);
      ctx.method_25296(0, height - height / 6, width, height, 5898248, var13);
      int var14 = var11 ? 5 + this.frame.nextInt(5) : (this.frame.nextInt(6) == 0 ? 1 : 0);

      for (int var15 = 0; var15 < var14; var15++) {
         int var16 = top + this.frame.nextInt(Math.max(1, h));
         int var17 = 1 + this.frame.nextInt(var11 ? 5 : 2);
         int var18 = (this.frame.nextInt(2) == 0 ? -1 : 1) * (4 + this.frame.nextInt(var11 ? 28 : 8));
         int var19 = left + Math.max(0, var18);
         int var20 = left + w + Math.min(0, var18);
         ctx.method_25294(var19, var16, var20, var16 + var17, TEAR_COLORS[this.frame.nextInt(TEAR_COLORS.length)]);
      }

      int var21 = var11 ? 18 : 3;

      for (int var22 = 0; var22 < var21; var22++) {
         int var24 = left + this.frame.nextInt(Math.max(1, w));
         int var26 = top + this.frame.nextInt(Math.max(1, h));
         int var27 = 1 + this.frame.nextInt(var11 ? 6 : 3);
         ctx.method_25294(var24, var26, var24 + var27 * (1 + this.frame.nextInt(3)), var26 + var27, TEAR_COLORS[this.frame.nextInt(TEAR_COLORS.length)]);
      }

      if (var11) {
         ctx.method_51433(
            text, name.getString().toUpperCase(Locale.ROOT), left + 23 + 2 + this.frame.nextInt(4), top + 8 + this.frame.nextInt(3) - 1, -1325458902, false
         );
      }

      int var23 = this.frame.nextInt(90);
      if (var23 == 0) {
         ctx.method_25294(left, top, left + w, top + h, -1073741824);
      } else if (var23 == 1) {
         ctx.method_25294(0, 0, width, height, 587202559);
      }

      int var25 = (int)(System.currentTimeMillis() / 12L % Math.max(1, height + 30)) - 15;
      ctx.method_25294(0, height - var25, width, height - var25 + 2, 419430399);
   }

   void begin(class_332 ctx, int width, int height, int ticks, float delta) {
      float var6 = ticks + delta;
      boolean var7 = burst(ticks);
      float var8 = var7 ? 7.0F : 1.1F;
      float var9 = (this.frame.nextFloat() - 0.5F) * 2.0F * var8;
      float var10 = (this.frame.nextFloat() - 0.5F) * 1.2F * var8;
      float var11 = 1.0F + 0.016F * (float)Math.sin(var6 * 0.31) + (var7 ? 0.014F : 0.0F);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(width / 2.0F + var9, height / 2.0F + var10, 0.0F);
      ctx.method_51448().method_22905(var11, var11, 1.0F);
      ctx.method_51448().method_46416(-width / 2.0F, -height / 2.0F, 0.0F);
      this.pushed = true;
   }

   static boolean burst(int ticks) {
      long var1 = ticks / 3;
      long var3 = var1 * -7046029254386353131L ^ var1 >>> 3;
      return Math.floorMod(var3, 7L) == 0L;
   }

   class_2561 corrupt(class_2561 source, int line, int ticks) {
      String var4 = source.getString();
      boolean var5 = burst(ticks);
      Random var6 = new Random(line * 1481765933L ^ ticks / (var5 ? 1 : 4) * 625341585L);
      double var7 = var5 ? 0.18 : 0.035;
      StringBuilder var9 = new StringBuilder(var4.length());

      for (int var10 = 0; var10 < var4.length(); var10++) {
         char var11 = var4.charAt(var10);
         var9.append(var11 != ' ' && var6.nextDouble() < var7 ? "█▓▒░#%&@$?!/\\|<>=+*".charAt(var6.nextInt("█▓▒░#%&@$?!/\\|<>=+*".length())) : var11);
      }

      return class_2561.method_43470(var9.toString());
   }

   int lineJitter(int line, int ticks) {
      if (!burst(ticks)) {
         return 0;
      } else {
         Random var3 = new Random(line * 31L ^ ticks * 40503L);
         return var3.nextInt(4) == 0 ? var3.nextInt(13) - 6 : 0;
      }
   }

   void tick(class_310 client, int ticks) {
      if (ticks % 3 == 0 && burst(ticks) && this.frame.nextInt(3) == 0) {
         client.method_1483().method_4873(class_1109.method_4757(Hn.FAULT_GLITCH, 0.6F + this.frame.nextFloat() * 0.5F, 0.35F));
      }
   }
}
