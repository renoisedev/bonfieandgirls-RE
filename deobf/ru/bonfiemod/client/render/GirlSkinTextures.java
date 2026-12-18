package ru.bonfiemod.client.render;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import ru.bonfiemod.entity.BonfieOutfit;

public final class GirlSkinTextures {
   private static final Map<String, class_2960> CACHE = new HashMap<>();
   private static boolean warned = false;

   private GirlSkinTextures() {
   }

   public static class_2960 get(String base, byte outfitId, byte makeupId, byte hairId) {
      return getVariant(base, "", outfitId, makeupId, hairId);
   }

   public static class_2960 getVariant(String base, String variant, byte outfitId, byte makeupId, byte hairId) {
      String var5 = base + variant;
      BonfieOutfit var6 = BonfieOutfit.byId(outfitId);
      BonfieOutfit var7 = BonfieOutfit.byId(makeupId);
      BonfieOutfit var8 = BonfieOutfit.byId(hairId);
      if (var6 == BonfieOutfit.DEFAULT && var7 == BonfieOutfit.DEFAULT && var8 == BonfieOutfit.DEFAULT) {
         return plain(var5);
      } else {
         String var9 = var5 + "_o" + var6.getId() + "_m" + var7.getId() + "_h" + var8.getId();
         class_2960 var10 = CACHE.get(var9);
         if (var10 != null) {
            return var10;
         } else {
            class_2960 var11 = build(base, var5, var9, var6, var7, var8);
            CACHE.put(var9, var11);
            return var11;
         }
      }
   }

   private static class_2960 plain(String base) {
      return new class_2960("bonfie", "textures/entity/" + base + ".png");
   }

   private static class_2960 build(String base, String source, String key, BonfieOutfit outfit, BonfieOutfit makeup, BonfieOutfit hair) {
      class_310 var6 = class_310.method_1551();
      class_1011 var7 = null;

      try {
         class_1011 var8 = read(new class_2960("bonfie", "textures/entity/masks/" + base + "_parts.png"));

         class_2960 var17;
         label91: {
            class_2960 var9;
            try {
               var7 = read(plain(source));
               if (var7 != null && var8 != null && var7.method_4307() == var8.method_4307() && var7.method_4323() == var8.method_4323()) {
                  BonfieOutfit[] var15 = new BonfieOutfit[]{null, outfit, hair, makeup, makeup, makeup};

                  for (int var10 = 1; var10 <= 5; var10++) {
                     BonfieOutfit var11 = var15[var10];
                     if (var11 != null && var11 != BonfieOutfit.DEFAULT) {
                        paint(var7, var8, var10, var11);
                     }
                  }

                  class_2960 var16 = new class_2960("bonfie", "dynamic/" + key);
                  var6.method_1531().method_4616(var16, new class_1043(var7));
                  var17 = var16;
                  break label91;
               }

               if (var7 != null) {
                  var7.close();
               }

               var9 = plain(source);
            } catch (Throwable var13) {
               if (var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var12) {
                     var13.addSuppressed(var12);
                  }
               }

               throw var13;
            }

            if (var8 != null) {
               var8.close();
            }

            return var9;
         }

         if (var8 != null) {
            var8.close();
         }

         return var17;
      } catch (Exception var14) {
         if (var7 != null) {
            var7.close();
         }

         if (!warned) {
            warned = true;
            System.err.println("[bonfie] не удалось собрать текстуру внешнего вида " + key + ": " + var14);
         }

         return plain(source);
      }
   }

   private static class_1011 read(class_2960 id) throws IOException {
      Optional var1 = class_310.method_1551().method_1478().method_14486(id);
      if (var1.isEmpty()) {
         return null;
      } else {
         class_1011 var3;
         try (InputStream var2 = ((class_3298)var1.get()).method_14482()) {
            var3 = class_1011.method_4309(var2);
         }

         return var3;
      }
   }

   private static void paint(class_1011 img, class_1011 mask, int part, BonfieOutfit color) {
      int var4 = img.method_4307();
      int var5 = img.method_4323();
      float[] var6 = new float[var4 * var5];
      int var7 = 0;

      for (int var8 = 0; var8 < var5; var8++) {
         for (int var9 = 0; var9 < var4; var9++) {
            if (partAt(mask, var9, var8) == part) {
               int var10 = img.method_4315(var9, var8);
               if (alpha(var10) != 0) {
                  var6[var7++] = Math.max(red(var10), Math.max(green(var10), blue(var10))) / 255.0F;
               }
            }
         }
      }

      if (var7 != 0) {
         float[] var19 = Arrays.copyOf(var6, var7);
         Arrays.sort(var19);
         float var20 = var19[(int)(var7 * 0.05F)];
         float var21 = var19[(int)(var7 * 0.95F)];
         float var11 = Math.max(var21 - var20, 1.0E-6F);

         for (int var12 = 0; var12 < var5; var12++) {
            for (int var13 = 0; var13 < var4; var13++) {
               if (partAt(mask, var13, var12) == part) {
                  int var14 = img.method_4315(var13, var12);
                  int var15 = alpha(var14);
                  if (var15 != 0) {
                     float var16 = Math.max(red(var14), Math.max(green(var14), blue(var14))) / 255.0F;
                     float var17 = Math.min(1.0F, Math.max(0.0F, (var16 - var20) / var11));
                     int var18 = hsvToRgb(color.getHue(), color.getSaturation(), color.getValueLo() + var17 * (color.getValueHi() - color.getValueLo()));
                     img.method_4305(var13, var12, pack(var15, var18 >> 16 & 0xFF, var18 >> 8 & 0xFF, var18 & 0xFF));
                  }
               }
            }
         }
      }
   }

   private static int partAt(class_1011 mask, int x, int y) {
      return red(mask.method_4315(x, y));
   }

   private static int alpha(int c) {
      return c >> 24 & 0xFF;
   }

   private static int blue(int c) {
      return c >> 16 & 0xFF;
   }

   private static int green(int c) {
      return c >> 8 & 0xFF;
   }

   private static int red(int c) {
      return c & 0xFF;
   }

   private static int pack(int a, int r, int g, int b) {
      return a << 24 | b << 16 | g << 8 | r;
   }

   private static int hsvToRgb(float hueDeg, float sat, float val) {
      float var3 = (hueDeg % 360.0F + 360.0F) % 360.0F / 60.0F;
      float var4 = val * sat;
      float var5 = var4 * (1.0F - Math.abs(var3 % 2.0F - 1.0F));
      float var6 = val - var4;
      float var7;
      float var8;
      float var9;
      if (var3 < 1.0F) {
         var7 = var4;
         var8 = var5;
         var9 = 0.0F;
      } else if (var3 < 2.0F) {
         var7 = var5;
         var8 = var4;
         var9 = 0.0F;
      } else if (var3 < 3.0F) {
         var7 = 0.0F;
         var8 = var4;
         var9 = var5;
      } else if (var3 < 4.0F) {
         var7 = 0.0F;
         var8 = var5;
         var9 = var4;
      } else if (var3 < 5.0F) {
         var7 = var5;
         var8 = 0.0F;
         var9 = var4;
      } else {
         var7 = var4;
         var8 = 0.0F;
         var9 = var5;
      }

      return Math.round((var7 + var6) * 255.0F) << 16 | Math.round((var8 + var6) * 255.0F) << 8 | Math.round((var9 + var6) * 255.0F);
   }
}
