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
import java.io.Reader;
import ru.bonfiemod.obf.FW;
import ru.bonfiemod.obf.Gc;
import ru.bonfiemod.obf.Gd;
import ru.bonfiemod.obf.Ge;
import ru.bonfiemod.obf.Gf;
import ru.bonfiemod.obf.GirlEntity;

public final class Gg {
   static class_243 vector(JsonObject object, String key, class_243 fallback) {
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

   static Map<String, Gc> load() {
      InputStream var0 = BonfieMod.class.getResourceAsStream("/assets/bonfie/authored_rest.json");
      if (var0 == null) {
         throw new IllegalStateException("Нет таблицы авторских парных поз authored_rest.json");
      } else {
         try {
            Map var17;
            try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
               JsonObject var2 = ((JsonObject)new Gson().fromJson(var1, JsonObject.class)).getAsJsonObject("families");
               mergeProfiles(var2);
               HashMap<java.lang.String, Gc> var3 = new HashMap();

               for (Ge var7 : Ge.values()) {
                  JsonObject var8 = var2.getAsJsonObject(var7.id);
                  HashMap<java.lang.String, java.lang.Integer> var9 = new HashMap();
                  var8.getAsJsonObject("phase_ticks").entrySet().forEach(entry -> var9.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsInt()));
                  HashMap<java.lang.String, Gf> var10 = new HashMap();

                  for (Entry<java.lang.String, com.google.gson.JsonElement> var12 : var8.getAsJsonObject("rigs").entrySet()) {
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
                        "Нет обеих моделей авторской позы: " + (var7.id)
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

   static String string(JsonObject object, String key, String fallback) {
      return object.has(key) ? object.get(key).getAsString() : fallback;
   }

   public static Gf rig(Ge kind, String rig) {
      if (kind != null && FW.modelKinds((String)rig).contains(kind)) {
         return of(kind).rig((String)rig);
      } else {
         throw new IllegalArgumentException("Вид отдыха не поддерживается моделью " + rig + ": " + kind);
      }
   }

   public static Gc of(Ge kind) {
      return Gd.FAMILIES.get(kind.id);
   }

   static Map<String, String> strings(JsonObject object) {
      HashMap<java.lang.String, java.lang.String> var1 = new HashMap();
      object.entrySet().forEach(entry -> var1.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString()));
      return Map.copyOf(var1);
   }

   Gg() {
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

   static void mergeProfiles(JsonObject jsonObject) throws Exception {
        InputStream inputStream = BonfieMod.class.getResourceAsStream("/assets/bonfie/authored_rest_profiles.json");
        if (inputStream == null) {
            throw new IllegalStateException("\u041d\u0435\u0442 \u0430\u0434\u0430\u043f\u0442\u0430\u0446\u0438\u0438 \u043f\u0430\u0440\u043d\u044b\u0445 \u0441\u0446\u0435\u043d \u043a \u043e\u0431\u043b\u0438\u043a\u0430\u043c \u0434\u0435\u0432\u0443\u0448\u0435\u043a");
        }
        try (InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);){
            JsonObject jsonObject2 = ((JsonObject)new Gson().fromJson((Reader)inputStreamReader, JsonObject.class)).getAsJsonObject("families");
            for (Ge ge : Ge.values()) {
                JsonObject jsonObject3 = jsonObject.getAsJsonObject(ge.id).getAsJsonObject("rigs");
                for (Map.Entry entry : jsonObject2.getAsJsonObject(ge.id).getAsJsonObject("rigs").entrySet()) {
                    if (jsonObject3.has((String)entry.getKey())) {
                        throw new IllegalStateException((String)((Object)("Повтор модели парной сцены: " + ((String)ge.id) + "/" + ((String)entry.getKey()))));
                    }
                    jsonObject3.add((String)entry.getKey(), (JsonElement)entry.getValue());
                }
            }
        }
    }

   static double[] bounds(JsonObject object) {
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
