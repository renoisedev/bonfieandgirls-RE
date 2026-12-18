package ru.bonfiemod.client.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;

public final class LapEyePath {
   static Map<String, Map<String, LapEyePath.Track>> data;

   LapEyePath() {
   }

   static Map<String, Map<String, LapEyePath.Track>> data() {
      if (data != null) {
         return data;
      } else {
         HashMap<java.lang.String, java.util.Map<java.lang.String, LapEyePath.Track>> var0 = new HashMap();

         for (String var4 : new String[]{"lap_eye.json", "sit_eye.json", "thigh_eye.json", "squish_eye.json"}) {
            read(var4, var0);
         }

         data = var0;
         return var0;
      }
   }

   static void read(String file, Map<String, Map<String, LapEyePath.Track>> out) {
      try (InputStreamReader var2 = new InputStreamReader(
            ((class_3298)class_310.method_1551().method_1478().method_14486(new class_2960("bonfie", file)).orElseThrow()).method_14482(),
            StandardCharsets.UTF_8
         )) {
         JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();

         for (Entry<java.lang.String, com.google.gson.JsonElement> var5 : var3.entrySet()) {
            Map<java.lang.String, LapEyePath.Track> var6 = out.computeIfAbsent((String)var5.getKey(), k -> new HashMap());

            for (Entry<java.lang.String, com.google.gson.JsonElement> var8 : ((JsonElement)var5.getValue()).getAsJsonObject().entrySet()) {
               JsonObject var9 = ((JsonElement)var8.getValue()).getAsJsonObject();
               JsonArray var10 = var9.getAsJsonArray("keys");
               float[] var11 = new float[var10.size()];
               float[][] var12 = new float[var10.size()][3];

               for (int var13 = 0; var13 < var10.size(); var13++) {
                  JsonArray var14 = var10.get(var13).getAsJsonArray();
                  var11[var13] = var14.get(0).getAsFloat();

                  for (int var15 = 0; var15 < 3; var15++) {
                     var12[var13][var15] = var14.get(var15 + 1).getAsFloat();
                  }
               }

               var6.put((String)var8.getKey(), new LapEyePath.Track(var9.get("length").getAsFloat(), var9.get("loop").getAsBoolean(), var11, var12));
            }
         }
      } catch (Exception var18) {
      }
   }

   public static class_243 eye(String girl, String kind, float seconds) {
      Map<java.lang.String, LapEyePath.Track> var3 = data().get(girl);
      if (var3 == null) {
         var3 = data().get("bonfie");
      }

      LapEyePath.Track var4 = var3 == null ? null : (LapEyePath.Track)var3.get(kind);
      if (var4 != null && var4.t.length != 0) {
         float var5 = var4.loop && var4.length > 0.0F ? seconds % var4.length : Math.min(seconds, var4.length);
         float[] var6 = var4.t;
         int var7 = 0;

         while (var7 < var6.length - 2 && var6[var7 + 1] < var5) {
            var7++;
         }

         if (var6.length != 1 && !(var5 <= var6[0])) {
            if (var5 >= var6[var6.length - 1]) {
               return vec(var4.p[var6.length - 1]);
            } else {
               float var8 = (var5 - var6[var7]) / Math.max(1.0E-6F, var6[var7 + 1] - var6[var7]);
               float[] var9 = var4.p[Math.max(0, var7 - 1)];
               float[] var10 = var4.p[var7];
               float[] var11 = var4.p[var7 + 1];
               float[] var12 = var4.p[Math.min(var6.length - 1, var7 + 2)];
               double[] var13 = new double[3];

               for (int var14 = 0; var14 < 3; var14++) {
                  float var15 = var8 * var8;
                  float var16 = var15 * var8;
                  var13[var14] = 0.5
                     * (
                        2.0F * var10[var14]
                           + (var11[var14] - var9[var14]) * var8
                           + (2.0F * var9[var14] - 5.0F * var10[var14] + 4.0F * var11[var14] - var12[var14]) * var15
                           + (3.0F * var10[var14] - var9[var14] - 3.0F * var11[var14] + var12[var14]) * var16
                     );
               }

               return new class_243(var13[0], var13[1], var13[2]);
            }
         } else {
            return vec(var4.p[0]);
         }
      } else {
         return null;
      }
   }

   static class_243 vec(float[] p) {
      return new class_243(p[0], p[1], p[2]);
   }

   static class Track {
      public final float length;
      public final boolean loop;
      public final float[] t;
      public final float[][] p;
      public Track(float length, boolean loop, float[] t, float[][] p) { this.length = length; this.loop = loop; this.t = t; this.p = p; }
      public float length() { return this.length; }
      public boolean loop() { return this.loop; }
      public float[] t() { return this.t; }
      public float[][] p() { return this.p; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Track)) return false; Track o = (Track) other; return length == o.length && loop == o.loop && java.util.Arrays.equals(t, o.t) && java.util.Arrays.equals(p, o.p); }
      @Override public int hashCode() { return java.util.Objects.hash(length, loop, java.util.Arrays.hashCode(t), java.util.Arrays.hashCode(p)); }
      @Override public String toString() { return "Track[" + "length=" + length + ", " + "loop=" + loop + ", " + "t=" + java.util.Arrays.toString(t) + ", " + "p=" + java.util.Arrays.toString(p) + "]"; }

   }
}
