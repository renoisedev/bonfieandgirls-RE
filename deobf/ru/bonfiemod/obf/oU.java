package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_2398;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5819;

public final class oU {
   public static void tick(class_310 client, class_1297 anchor, int ticks) {
      if (cI.isSceneEffects() && client.field_1687 != null) {
         class_5819 var3 = client.field_1687.field_9229;
         if (ticks % 3 == 0) {
            float var4 = var3.method_43056() ? 1.0F : 0.94F;
            float var5 = var3.method_43056() ? 0.42F : 0.68F;
            float var6 = var3.method_43056() ? 0.72F : 0.92F;
            addMote(client, anchor, var3, var4, var5, var6);
         }

         if (ticks % 10 == 0) {
            double var8 = var3.method_43058() * Math.PI * 2.0;
            double var9 = 1.3 + var3.method_43058() * 2.5;
            client.field_1687
               .method_8406(
                  class_2398.field_43379,
                  anchor.method_23317() + Math.cos(var8) * var9,
                  anchor.method_23318() + 1.0 + var3.method_43058() * 2.6,
                  anchor.method_23321() + Math.sin(var8) * var9,
                  (var3.method_43058() - 0.5) * 0.008,
                  -0.006 - var3.method_43058() * 0.008,
                  (var3.method_43058() - 0.5) * 0.008
               );
         }

         if (ticks % 17 == 0) {
            addMote(client, anchor, var3, 1.0F, 0.82F, 0.48F);
         }
      }
   }

   private static void addMote(class_310 client, class_1297 anchor, class_5819 random, float red, float green, float blue) {
      double var6 = random.method_43058() * Math.PI * 2.0;
      double var8 = 1.15 + random.method_43058() * 2.9;
      client.field_1687
         .method_8406(
            new EZ(red, green, blue, 1),
            anchor.method_23317() + Math.cos(var6) * var8,
            anchor.method_23318() + 0.35 + random.method_43058() * 3.0,
            anchor.method_23321() + Math.sin(var6) * var8,
            (random.method_43058() - 0.5) * 0.006,
            0.005 + random.method_43058() * 0.008,
            (random.method_43058() - 0.5) * 0.006
         );
   }

   private oU() {
   }

   public static void draw(class_332 context, int width, int height, float time) {
      if (cI.isSceneEffects() && width > 0 && height > 0) {
         for (int var4 = 0; var4 < 6; var4++) {
            int var5 = 13 - var4 * 2;
            int var6 = var5 << 24 | 15165856;
            int var7 = var4 * 3;
            context.method_25294(var7, var7, width - var7, var7 + 3, var6);
            context.method_25294(var7, height - var7 - 3, width - var7, height - var7, var6);
            context.method_25294(var7, var7 + 3, var7 + 3, height - var7 - 3, var6);
            context.method_25294(width - var7 - 3, var7 + 3, width - var7, height - var7 - 3, var6);
         }

         for (int var12 = 0; var12 < 9; var12++) {
            double var13 = time * 0.035 + var12 * 1.73;
            int var14 = Math.floorMod(var12 * 137 + (int)(Math.sin(var13) * 38.0), width);
            int var8 = Math.floorMod(var12 * 83 + (int)(Math.cos(var13 * 0.71) * 24.0), height);
            float var9 = 0.5F + 0.5F * (float)Math.sin(var13 * 1.9);
            int var10 = 12 + Math.round(var9 * 22.0F);
            int var11 = var10 << 24 | (var12 % 3 == 0 ? 16769184 : 16765158);
            context.method_25294(var14 - 2, var8, var14 + 3, var8 + 1, var11);
            context.method_25294(var14, var8 - 2, var14 + 1, var8 + 3, var11);
         }
      }
   }
}
