package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class ea {
   private static final double CHANGE_MS = 420.0;
   private static float[][] singer;
   private static final float SOLO_STEP = 7.0F;
   private static final double SOLO_LEAD = 350.0;
   private static final double SOLO_TAIL = 650.0;
   private static final double POWER_MS = 900.0;

   static double smooth(double u) {
      u = Math.max(0.0, Math.min(1.0, u));
      return u * u * (3.0 - 2.0 * u);
   }

   private ea() {
   }

   static en compute(GirlEntity girl, int role, double ms, float weight) {
      if (weight <= 0.0F) {
         return null;
      } else {
         double var5 = rz.beatAt(ms);
         double var7 = 580.5009723391287;
         Map var9 = ep.assemble(girl, b -> role == 0 ? singerAt(ms + (b - var5) * var7, b) : backupAt(role, ms + (b - var5) * var7, b), var5, role != 0);
         return var9 == null ? null : new en(var9, weight);
      }
   }

   static float power(float[] table, double ms) {
      int var3 = Math.max(0, rz.indexAt(rz.SECTION_AT, ms));
      float var4 = table[rz.SECTION[var3]];
      if (var3 == 0) {
         return var4;
      } else {
         double var5 = ms - rz.SECTION_AT[var3];
         if (var5 >= 900.0) {
            return var4;
         } else {
            float var7 = table[rz.SECTION[var3 - 1]];
            return (float)(var7 + (var4 - var7) * smooth(var5 / 900.0));
         }
      }
   }

   private static synchronized float[][] singerPoses() {
      if (singer != null) {
         return singer;
      } else {
         float[][] var0 = new float[rz.POSE_NAMES.length][];

         try (InputStreamReader var1 = new InputStreamReader(
               ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", "concert_singer.json")).orElseThrow()).method_14482(),
               StandardCharsets.UTF_8
            )) {
            JsonObject var9 = JsonParser.parseReader(var1).getAsJsonObject().getAsJsonObject("poses");

            for (int var3 = 0; var3 < var0.length; var3++) {
               JsonArray var4 = var9.getAsJsonArray(rz.POSE_NAMES[var3]);
               var0[var3] = new float[35];

               for (int var5 = 0; var5 < 35 && var4 != null && var5 < var4.size(); var5++) {
                  var0[var3][var5] = var4.get(var5).getAsFloat();
               }
            }
         } catch (Exception var8) {
            LoggerFactory.getLogger("bonfie").error("Концерт: не прочитан concert_singer.json", var8);

            for (int var2 = 0; var2 < var0.length; var2++) {
               var0[var2] = new float[35];
            }
         }

         singer = var0;
         return var0;
      }
   }

   static float soloWeight(int role, double ms) {
      float var3 = 0.0F;

      for (int var4 = 0; var4 < rz.LINE_START.length; var4++) {
         if (rz.LINE_SINGER[var4] == role) {
            double var5 = rz.LINE_START[var4] - 350.0;
            double var7 = rz.LINE_END[var4] + 650.0;
            if (!(ms < var5) && !(ms > var7)) {
               double var9 = (ms - var5) / 350.0;
               double var11 = (var7 - ms) / 650.0;
               var3 = Math.max(var3, (float)smooth(Math.min(1.0, Math.min(var9, var11))));
            }
         }
      }

      return var3;
   }

   private static float[] backupAt(int role, double ms, double b) {
      int var5 = Math.max(0, rz.indexAt(rz.SECTION_AT, ms));
      String[] var6 = rz.DANCES[role];
      float[] var7 = danceAt(var6[var5 % var6.length], b);
      float[] var8 = var7;
      if (var5 > 0) {
         double var9 = ms - rz.SECTION_AT[var5];
         double var11 = 580.5009723391287;
         if (var9 < var11) {
            var8 = lerp(danceAt(var6[(var5 - 1) % var6.length], b), var7, smooth(var9 / var11));
         }
      }

      float var13 = power(rz.DANCE_POWER, ms);
      float var10 = soloWeight(role, ms);
      var13 = var13 * (1.0F - var10) + 0.45F * var10;
      float[] var15 = scale(var8, var13);
      if (var10 > 0.0F) {
         var15[2] += 7.0F * var10;
         var15[31] += 7.0F * var10;
         var15[34] += 7.0F * var10;
         var15[8] += -7.0F * var10;
         var15[3] *= 1.0F - var10;
      }

      float var12 = finaleWeight(ms);
      if (var12 > 0.0F) {
         var15 = lerp(var15, victory(), var12);
      }

      bow(var15, ms, role);
      return var15;
   }

   private static float[] singerAt(double ms, double b) {
      float[][] var4 = singerPoses();
      int var5 = Math.max(0, rz.indexAt(rz.POSE_AT, ms));
      float[] var6 = var4[rz.POSE[var5]];
      double var8 = ms - rz.POSE_AT[var5];
      float[] var7;
      if (var5 > 0 && var8 < 420.0) {
         var7 = lerp(var4[rz.POSE[var5 - 1]], var6, smooth(var8 / 420.0));
      } else {
         var7 = (float[])var6.clone();
      }

      float var10 = power(rz.GROOVE_POWER, ms);
      double var11 = (Math.PI * 2) * b;
      var7[1] += (float)(-1.1 * var10 * (0.5 - 0.5 * Math.cos(var11)));
      var7[0] += (float)(0.8 * var10 * Math.sin(var11 / 2.0));
      var7[4] += (float)(5.0 * var10 * Math.sin(var11 / 2.0 + 0.4));
      var7[7] += (float)(-3.0 * var10 * Math.sin(var11 / 2.0 + 0.7));
      var7[5] += (float)(1.6 * var10 * (0.5 - 0.5 * Math.cos(var11)));
      var7[8] += (float)(1.8 * var10 * (0.5 - 0.5 * Math.cos(var11 + 0.5)));
      var7[10] += (float)(2.5 * var10 * Math.sin(var11 / 4.0));
      var7[3] += (float)(11.0 * Math.min(1.0F, var10 * 1.4F) * Math.sin((Math.PI * 2) * ms / 9600.0));
      var7[22] += (float)(-4.0 * var10 * Math.sin(var11 / 2.0 + 1.1));
      var7[24] += (float)(5.0 * var10 * Math.sin(var11 / 2.0 + 1.6));
      bow(var7, ms, 0);
      return var7;
   }

   private static void bow(float[] c, double ms, int role) {
      double var4 = 156635.0;
      float var6 = (float)(smooth((ms - var4) / 600.0) * (1.0 - smooth((ms - 158035.0 - 1600.0) / 700.0)));
      if (!(var6 <= 0.0F)) {
         c[5] += 26.0F * var6;
         c[8] += 12.0F * var6;
         if (role != 0) {
            for (int var7 = 11; var7 < 29; var7++) {
               c[var7] *= 1.0F - var6;
            }
         }
      }
   }

   private static float finaleWeight(double ms) {
      int var2 = rz.SECTION_AT[rz.SECTION_AT.length - 1];
      return (float)smooth((ms - var2) / 500.0);
   }

   private static float[] victory() {
      float[] var0 = new float[35];
      var0[12] = -14.0F;
      var0[13] = 136.0F;
      var0[16] = -6.0F;
      var0[21] = 14.0F;
      var0[22] = -136.0F;
      var0[25] = 6.0F;
      var0[8] = -6.0F;
      return var0;
   }

   private static float[] scale(float[] c, float p) {
      float[] var2 = new float[35];

      for (int var3 = 0; var3 < 35; var3++) {
         var2[var3] = c[var3] * p;
      }

      return var2;
   }

   private static float[] danceAt(String id, double b) {
      float[] var3 = eC.channels(id, b);
      return var3 == null ? new float[35] : var3;
   }

   private static float[] lerp(float[] a, float[] b, double w) {
      float[] var4 = new float[35];

      for (int var5 = 0; var5 < 35; var5++) {
         var4[var5] = (float)(a[var5] + (b[var5] - a[var5]) * w);
      }

      double var7 = ((b[3] - a[3] + 180.0F) % 360.0F + 360.0F) % 360.0F - 180.0F;
      var4[3] = (float)(a[3] + var7 * w);
      return var4;
   }
}
