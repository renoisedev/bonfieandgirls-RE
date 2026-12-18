package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_243;
import ru.bonfiemod.BonfieMod;

public final class Gg {
   private static class_243 vector(JsonObject object, String key, class_243 fallback) {
      if (!object.has(key)) {
         return fallback;
      } else {
         JsonArray var3 = object.getAsJsonArray(key);
         return new class_243(var3.get(0).getAsDouble(), var3.get(1).getAsDouble(), var3.get(2).getAsDouble());
      }
   }

   public static String rigId(GirlEntity girl) {
      return girl.getStyle().geoName(girl.girlAssetId(), girl.getStyleVariant());
   }

   private static Map<String, Gc> load() {
      InputStream var0 = BonfieMod.class.getResourceAsStream("/assets/bonfie/authored_rest.json");
      if (var0 == null) {
         throw new IllegalStateException("Нет таблицы авторских парных поз authored_rest.json");
      } else {
         try {
            Map var17;
            try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
               JsonObject var2 = ((JsonObject)new Gson().fromJson(var1, JsonObject.class)).getAsJsonObject("families");
               mergeProfiles(var2);
               HashMap var3 = new HashMap();

               for (Ge var7 : Ge.values()) {
                  JsonObject var8 = var2.getAsJsonObject(var7.id);
                  HashMap var9 = new HashMap();
                  var8.getAsJsonObject("phase_ticks").entrySet().forEach(entry -> var9.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsInt()));
                  HashMap var10 = new HashMap();

                  for (Entry var12 : var8.getAsJsonObject("rigs").entrySet()) {
                     JsonObject var13 = ((JsonElement)var12.getValue()).getAsJsonObject();
                     var10.put(
                        (String)var12.getKey(),
                        new Gf(
                           strings(var13.getAsJsonObject("girl_clips")),
                           strings(var13.getAsJsonObject("player_clips")),
                           var13.get("player_geo").getAsString(),
                           var13.get("player_geo_slim").getAsString(),
                           var13.get("player_animation").getAsString(),
                           vector(var13, "player_origin", class_243.field_1353),
                           string(var13, "eye_bone", "head2"),
                           vector(var13, "eye_offset", new class_243(0.0, 4.5, -3.5)),
                           var13.has("standing_yaw") ? var13.get("standing_yaw").getAsFloat() : 180.0F,
                           bounds(var13) != null ? bounds(var13) : bounds(var8),
                           vector(var13, "rest_centre", vector(var13, "player_origin", class_243.field_1353).method_1031(0.0, 10.0, 0.0))
                        )
                     );
                  }

                  if (!var10.containsKey("bonfie") || !var10.containsKey("bonfie_overhaul")) {
                     throw new IllegalStateException(
                        StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Нет обеих моделей авторской позы: ">(var7.id)
                     );
                  }

                  int var18 = var8.has("kiss_sound_tick") ? var8.get("kiss_sound_tick").getAsInt() : Math.max(1, var9.getOrDefault("kiss", 50) * 2 / 5);
                  var3.put(var7.id, new Gc(Map.copyOf(var9), Map.copyOf(var10), var18));
               }

               var17 = Map.copyOf(var3);
            }

            return var17;
         } catch (Exception var16) {
            throw new IllegalStateException("Не удалось прочитать постановку авторских парных поз", var16);
         }
      }
   }

   public static Gf rig(Ge kind, GirlEntity girl) {
      return rig(kind, rigId(girl));
   }

   private static String string(JsonObject object, String key, String fallback) {
      return object.has(key) ? object.get(key).getAsString() : fallback;
   }

   public static Gf rig(Ge kind, String rig) {
      if (kind != null && FW.modelKinds((String)rig).contains(kind)) {
         return of(kind).rig((String)rig);
      } else {
         throw new IllegalArgumentException(rig + kind);
      }
   }

   public static Gc of(Ge kind) {
      return Gd.FAMILIES.get(kind.id);
   }

   private static Map<String, String> strings(JsonObject object) {
      HashMap var1 = new HashMap();
      object.entrySet().forEach(entry -> var1.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString()));
      return Map.copyOf(var1);
   }

   private Gg() {
   }

   public static String phaseName(byte phase, byte action) {
      return switch (phase) {
         case 1 -> "enter";
         default -> "idle";
         case 3 -> action == 1 ? "squeeze" : (action == 3 ? "hug" : "kiss");
         case 4 -> "exit";
      };
   }

   public static boolean available(GirlEntity girl, Ge kind) {
      if (girl != null && kind != null) {
         String var2 = rigId(girl);
         return FW.modelKinds(var2).contains(kind) && of(kind).rigs().containsKey(var2);
      } else {
         return false;
      }
   }

   private static void mergeProfiles(JsonObject families) throws Exception {
      InputStream var1 = BonfieMod.class.getResourceAsStream("/assets/bonfie/authored_rest_profiles.json");
      if (var1 == null) {
         throw new IllegalStateException("Нет адаптации парных сцен к обликам девушек");
      } else {
         try (InputStreamReader var2 = new InputStreamReader(var1, StandardCharsets.UTF_8)) {
            JsonObject var3 = ((JsonObject)new Gson().fromJson(var2, JsonObject.class)).getAsJsonObject("families");

            for (Ge var7 : Ge.values()) {
               JsonObject var8 = families.getAsJsonObject(var7.id).getAsJsonObject("rigs");

               for (Entry var10 : var3.getAsJsonObject(var7.id).getAsJsonObject("rigs").entrySet()) {
                  if (var8.has((String)var10.getKey())) {
                     throw new IllegalStateException(var7.id + (String)var10.getKey());
                  }

                  var8.add((String)var10.getKey(), (JsonElement)var10.getValue());
               }
            }
         }
      }
   }

   private static double[] bounds(JsonObject object) {
      if (!object.has("scene_bounds")) {
         return null;
      } else {
         JsonArray var1 = object.getAsJsonArray("scene_bounds");
         if (var1.size() != 6) {
            return null;
         } else {
            double[] var2 = new double[6];

            for (int var3 = 0; var3 < var2.length; var3++) {
               var2[var3] = var1.get(var3).getAsDouble();
            }

            return var2;
         }
      }
   }

   public static boolean available(GirlEntity girl) {
      return girl == null ? false : FW.modelKinds(rigId(girl)).stream().anyMatch(kind -> available(girl, kind));
   }
}
