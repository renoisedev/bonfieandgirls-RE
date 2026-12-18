package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3532;
import ru.bonfiemod.minigame.GameDifficulty;

public final class ny {
   private static JsonObject data;
   private static final float OPEN_FROM = 0.55F;

   public static float[] rig(String girlId, GameDifficulty level, float ms, boolean end) {
      JsonObject var4 = of(girlId).getAsJsonObject("rig");
      float[] var5 = vec(var4, "ready_right");
      float[] var6 = vec(var4, "up_right");
      float[] var7 = vec(var4, "throw_right");
      if (end) {
         return var5;
      } else {
         nx var8 = phase(level, ms);
         return lerp(lerp(var5, var6, var8.shake()), var7, var8.thrown());
      }
   }

   public static float open(float thrown) {
      float var1 = class_3532.method_15363((thrown - 0.55F) / 0.45F, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static float[] herBody(String girlId) {
      return vec(of(girlId), "her_body");
   }

   public static nx phase(GameDifficulty level, float ms) {
      int var2 = Bz.roundAt(level, ms);
      if (var2 + 1 < 6) {
         float var3 = Bz.roundStart(level, var2 + 1);
         if (ms >= var3 - Bz.level(level).beatMs() / 2.0F) {
            var2++;
         }
      }

      float var11 = Bz.level(level).beatMs();
      float var4 = ms - Bz.roundStart(level, var2);
      float var5 = var4 / var11;
      float var6;
      float var7;
      if (var5 < 0.0F) {
         var6 = var5 < -0.5F ? 0.0F : Math.max(0.0F, class_3532.method_15374((float) Math.PI * (var5 + 0.5F) * 2.0F));
         var7 = 0.0F;
      } else if (var5 < 2.5F) {
         var6 = 0.5F - 0.5F * class_3532.method_15362((float) (Math.PI * 2) * var5);
         var7 = 0.0F;
      } else if (var5 < 3.0F) {
         float var8 = (var5 - 2.5F) * 2.0F;
         var6 = 1.0F - var8;
         var7 = var8 * var8;
      } else {
         float var12 = var4 - 3.0F * var11 - 1400.0F;
         float var9 = 700.0F - var11 / 2.0F;
         float var10 = class_3532.method_15363(var12 / var9, 0.0F, 1.0F);
         var6 = 0.0F;
         var7 = 1.0F - var10 * var10 * (3.0F - 2.0F * var10);
      }

      return new nx(var2, class_3532.method_15363(var6, 0.0F, 1.0F), class_3532.method_15363(var7, 0.0F, 1.0F), var4);
   }

   public static boolean hasFingers(String girl) {
      JsonObject var1 = of(girl).getAsJsonObject("fingers");
      return var1 != null && var1.has("rock") && var1.getAsJsonObject("rock").size() > 0;
   }

   private static JsonObject of(String girl) {
      JsonObject var1 = data();
      if (!var1.has(girl)) {
         girl = zn.fallback(girl);
      }

      return var1.has(girl) ? var1.getAsJsonObject(girl) : var1.getAsJsonObject("bonfie");
   }

   private static float[] vec(JsonObject o, String key) {
      JsonArray var2 = o.getAsJsonArray(key);
      float[] var3 = new float[var2.size()];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = var2.get(var4).getAsFloat();
      }

      return var3;
   }

   public static Map<String, float[]> girl(String girlId, GameDifficulty level, float ms, byte sign, boolean end) {
      JsonObject var5 = of(girlId);
      JsonObject var6 = var5.getAsJsonObject("girl");
      float[] var7 = vec(var6, "ready_right");
      float[] var8 = vec(var6, "up_right");
      float[] var9 = vec(var6, "throw_right");
      float[] var10;
      float var11;
      if (end) {
         var10 = var7;
         var11 = 0.0F;
      } else {
         nx var12 = phase(level, ms);
         var10 = lerp(lerp(var7, var8, var12.shake()), var9, var12.thrown());
         var11 = open(var12.thrown());
      }

      LinkedHashMap var23 = new LinkedHashMap();
      String[] var13 = new String[]{"RightArm", "bone4", "bone5"};

      for (int var14 = 0; var14 < 3; var14++) {
         var23.put(var13[var14], new float[]{var10[var14 * 3], var10[var14 * 3 + 1], var10[var14 * 3 + 2]});
      }

      float[] var24 = vec(var6, "rest_left");
      String[] var15 = new String[]{"LeftArm", "bone18", "bone19"};

      for (int var16 = 0; var16 < 3; var16++) {
         var23.put(var15[var16], new float[]{var24[var16 * 3], var24[var16 * 3 + 1], var24[var16 * 3 + 2]});
      }

      JsonObject var25 = var5.getAsJsonObject("fingers");
      JsonObject var17 = var25.getAsJsonObject("rock");
      JsonObject var18 = var25.getAsJsonObject(signName(sign));

      for (String var20 : var17.keySet()) {
         float[] var21 = vec(var17, var20);
         float[] var22 = var18.has(var20) ? vec(var18, var20) : var21;
         var23.put(var20, lerp(var21, var22, var11));
      }

      return var23;
   }

   private static JsonObject data() {
      if (data == null) {
         try (InputStreamReader var0 = new InputStreamReader(
               ((class_3298)class_310.method_1551()
                     .method_1478()
                     .method_14486(new class_2960("bonfie", "hand_rps_poses.json"))
                     .orElseThrow(() -> new IllegalStateException("Нет рассчитанных поз камня-ножниц-бумаги")))
                  .method_14482(),
               StandardCharsets.UTF_8
            )) {
            data = JsonParser.parseReader(var0).getAsJsonObject();
         } catch (IOException var5) {
            throw new IllegalStateException("Не удалось прочитать позы камня-ножниц-бумаги", var5);
         }
      }

      return data;
   }

   public static String signName(byte sign) {
      return switch (sign) {
         case 1 -> "scissors";
         case 2 -> "paper";
         default -> "rock";
      };
   }

   static float[] lerp(float[] a, float[] b, float u) {
      float[] var3 = new float[a.length];

      for (int var4 = 0; var4 < a.length; var4++) {
         var3[var4] = a[var4] + (b[var4] - a[var4]) * u;
      }

      return var3;
   }

   public static void reload() {
      data = null;
   }

   private ny() {
   }
}
