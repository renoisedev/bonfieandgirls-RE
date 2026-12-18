package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3532;

public final class op {
   private static JsonObject data;
   private static final int HOLD_MS = 60;
   public static final int SLAP_MS = 80;

   static float[] lerp(float[] a, float[] b, float u) {
      float[] var3 = new float[a.length];

      for (int var4 = 0; var4 < a.length; var4++) {
         var3[var4] = a[var4] + (b[var4] - a[var4]) * u;
      }

      return var3;
   }

   private static float[] after(oo e, float[] from, float[] ready, float returnMs, float t) {
      if (t <= e.peak) {
         float var7 = e.peak - e.start <= 0.001F ? 1.0F : class_3532.method_15363((t - e.start) / (e.peak - e.start), 0.0F, 1.0F);
         return lerp(from, e.pose, var7 * var7 * (2.0F - var7) * 0.5F + var7 * var7 * 0.5F);
      } else if (t <= e.holdEnd) {
         return e.pose;
      } else {
         float var5 = class_3532.method_15363((t - e.holdEnd) / returnMs, 0.0F, 1.0F);
         float var6 = 1.0F - (1.0F - var5) * (1.0F - var5);
         return lerp(e.pose, ready, var6);
      }
   }

   public static JsonObject of(String girl) {
      JsonObject var1 = data();
      if (!var1.has(girl)) {
         girl = zn.fallback(girl);
      }

      return var1.has(girl) ? var1.getAsJsonObject(girl) : var1.getAsJsonObject("bonfie");
   }

   public static float[] vec(JsonObject girl, String group, String key) {
      JsonArray var3 = girl.getAsJsonObject(group).getAsJsonArray(key);
      float[] var4 = new float[var3.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = var3.get(var5).getAsFloat();
      }

      return var4;
   }

   private static float[] evaluate(List<oo> events, float[] ready, float returnMs, float t) {
      int var4 = -1;

      for (int var5 = 0; var5 < events.size(); var5++) {
         if (((oo)events.get(var5)).start <= t) {
            var4 = var5;
         }
      }

      if (var4 < 0) {
         return ready;
      } else {
         float[] var8 = ready;

         for (int var6 = 0; var6 <= var4; var6++) {
            oo var7 = (oo)events.get(var6);
            if (var6 > 0) {
               var8 = after((oo)events.get(var6 - 1), var8, ready, returnMs, var7.start);
            }

            if (var6 == var4) {
               return after(var7, var8, ready, returnMs, t);
            }
         }

         return ready;
      }
   }

   public static void reload() {
      data = null;
   }

   public static float[] rigArm(JsonObject girl, String side, List<Fg> beats, int[] presses, int countMs, float t) {
      float[] var6 = vec(girl, "rig", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ready_">(side));
      float[] var7 = vec(girl, "rig", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","self_">(side));
      float[] var8 = vec(girl, "rig", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","hit_">(side));
      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < beats.size(); var10++) {
         Fg var11 = (Fg)beats.get(var10);
         if (!(var11.ms() < t - 3000.0F) && !(var11.ms() - countMs > t + 50.0F)) {
            if (var11.type() == 0) {
               var9.add(new oo(var11.ms() - countMs * 0.42F, var11.ms(), var11.ms() + 45, var7));
            } else if (presses != null && presses[var10] >= 0) {
               int var12 = presses[var10];
               var9.add(new oo(var12, var12 + 80, var12 + 80 + 60, var8));
            }
         }
      }

      var9.sort((a, b) -> Float.compare(a.start, b.start));
      return evaluate(var9, var6, countMs * 0.38F, t);
   }

   private static JsonObject data() {
      if (data == null) {
         try (InputStreamReader var0 = new InputStreamReader(
               ((class_3298)class_310.method_1551()
                     .method_1478()
                     .method_14486(new class_2960("bonfie", "pattycake_poses.json"))
                     .orElseThrow(() -> new IllegalStateException("Нет рассчитанных поз ладушек")))
                  .method_14482(),
               StandardCharsets.UTF_8
            )) {
            data = JsonParser.parseReader(var0).getAsJsonObject();
         } catch (IOException var5) {
            throw new IllegalStateException("Не удалось прочитать позы ладушек", var5);
         }
      }

      return data;
   }

   private op() {
   }

   public static float[] plain(JsonObject girl, String key) {
      JsonArray var2 = girl.getAsJsonArray(key);
      float[] var3 = new float[var2.size()];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = var2.get(var4).getAsFloat();
      }

      return var3;
   }

   public static float[] girlArm(JsonObject girl, String side, List<Fg> beats, int[] hisArrival, int countMs, int goodMs, float t) {
      float[] var7 = vec(girl, "girl", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ready_">(side));
      float[] var8 = vec(girl, "girl", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","self_">(side));
      float[] var9 = vec(girl, "girl", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","hit_">(side));
      ArrayList var10 = new ArrayList();

      for (int var11 = 0; var11 < beats.size(); var11++) {
         Fg var12 = (Fg)beats.get(var11);
         if (!(var12.ms() < t - 3000.0F) && !(var12.ms() - countMs > t + 50.0F)) {
            boolean var13 = var12.type() == 0 || "right".equals(side) && Fi.needsLeft(var12.type()) || "left".equals(side) && Fi.needsRight(var12.type());
            if (var13) {
               boolean var14 = var12.partner();
               float var15 = var14 ? Math.min(countMs * 0.5F, 300.0F) : countMs * 0.42F;
               float var16 = var12.ms() + (var14 ? 60 : 45);
               if (var14 && hisArrival != null && hisArrival[var11] > var12.ms()) {
                  var16 = Math.min(Math.max(var16, (float)(hisArrival[var11] + 50)), (float)(var12.ms() + goodMs + 80));
               }

               var10.add(new oo(var12.ms() - var15, var12.ms(), var16, var14 ? var9 : var8));
            }
         }
      }

      return evaluate(var10, var7, countMs * 0.38F, t);
   }
}
