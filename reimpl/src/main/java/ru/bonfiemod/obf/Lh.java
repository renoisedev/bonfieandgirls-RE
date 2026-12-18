package ru.bonfiemod.obf;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2259;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2507;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_7225.class_7226;

public final class Lh {
   Lh() {
   }

   static int[] varints(byte[] raw, int count) {
      int[] var2 = new int[count];
      int var3 = 0;

      for (int var4 = 0; var4 < count; var4++) {
         int var5 = 0;
         byte var6 = 0;

         while (true) {
            int var7 = raw[var3++] & 255;
            var5 |= (var7 & 127) << var6;
            if ((var7 & 128) == 0) {
               var2[var4] = var5;
               break;
            }

            var6 += 7;
         }
      }

      return var2;
   }

   public static String translatePaletteKey(String key, String girlId) {
      if (key.startsWith("minecraft:ladder")) {
         return "minecraft:air";
      } else {
         int var2 = key.indexOf(91);
         String var3 = var2 < 0 ? key : key.substring(0, var2);
         String var4 = var2 < 0 ? "" : key.substring(var2);
         if (var3.startsWith("bonfie:") && var3.endsWith("_bonfie") && !"bonfie".equals(girlId)) {
            String var5 = var3.substring(0, var3.length() - "bonfie".length()) + girlId;
            class_2960 var6 = class_2960.method_12829(var5);
            return var6 != null && class_7923.field_41175.method_10250(var6) ? var5 + var4 : key;
         } else {
            return key;
         }
      }
   }

   static class_2487 read() {
      class_2960 var0 = new class_2960("bonfie", "structure/corpus.schem");
      InputStream var1 = Lh.class.getResourceAsStream("/data/" + var0.method_12836() + "/" + var0.method_12832());
      if (var1 == null) {
         throw new IllegalStateException("Нет схемы корпуса");
      } else {
         try {
            InputStream var2 = var1;

            class_2487 var3;
            try {
               var3 = class_2507.method_10629(var1);
            } catch (Throwable var6) {
               if (var1 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var1 != null) {
               var1.close();
            }

            return var3;
         } catch (IOException var7) {
            throw new IllegalStateException("Схема корпуса не читается", var7);
         }
      }
   }

   public static void paste(class_3218 world) {
      class_2487 var1 = read();
      short var2 = var1.method_10568("Width");
      short var3 = var1.method_10568("Height");
      short var4 = var1.method_10568("Length");
      byte[] var5 = var1.method_10547("BlockData");
      Map<java.lang.Integer, net.minecraft.class_2680> var6 = palette(world, var1.method_10562("Palette"), Lj.girlOfWorld(world));
      int[] var7 = varints(var5, var2 * var3 * var4);

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < var4; var9++) {
            for (int var10 = 0; var10 < var2; var10++) {
               class_2680 var11 = (class_2680)var6.get(var7[(var8 * var4 + var9) * var2 + var10]);
               if (var11 != null && !var11.method_26215()) {
                  class_2338 var12 = Lj.at(var10, var8, var9);
                  world.method_8652(var12, var11, 18);
               }
            }
         }
      }
   }

   static Map<Integer, class_2680> palette(class_3218 world, class_2487 palette, String girlId) {
      class_7226<net.minecraft.class_2248> var3 = world.method_30349().method_46762(class_7924.field_41254);
      HashMap<java.lang.Integer, net.minecraft.class_2680> var4 = new HashMap();

      for (String var6 : palette.method_10541()) {
         String var7 = translatePaletteKey(var6, girlId);
         class_2680 var8 = class_2246.field_10124.method_9564();
         if (!var7.startsWith("minecraft:air") && !var7.startsWith("minecraft:cave_air")) {
            try {
               var8 = class_2259.method_41957(var3, var7, false).comp_622();
            } catch (CommandSyntaxException var10) {
               var8 = class_2246.field_10124.method_9564();
            }
         }

         var4.put(palette.method_10550(var6), var8);
      }

      return var4;
   }
}
