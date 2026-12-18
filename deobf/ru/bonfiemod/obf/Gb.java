package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import ru.bonfiemod.BonfieMod;

public final class Gb {
   private Gb() {
   }

   private static Map<Ge, Map<Byte, List<FZ>>> load() {
      InputStream var0 = BonfieMod.class.getResourceAsStream("/assets/bonfie/authored_rest_cues.json");
      if (var0 == null) {
         throw new IllegalStateException("Нет контактных меток авторских сцен");
      } else {
         try {
            Map var22;
            try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
               JsonObject var2 = (JsonObject)new Gson().fromJson(var1, JsonObject.class);
               HashMap var3 = new HashMap();

               for (Ge var7 : Ge.values()) {
                  HashMap var8 = new HashMap();

                  for (Entry var10 : var2.getAsJsonObject(var7.id).entrySet()) {
                     String var12 = (String)var10.getKey();

                     byte var11 = switch (var12) {
                        case "kiss" -> 2;
                        case "squeeze" -> 1;
                        case "hug" -> 3;
                        default -> throw new IllegalStateException(
                           StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Неизвестная контактная метка ">(
                              (String)var10.getKey()
                           )
                        );
                     };
                     ArrayList var23 = new ArrayList();
                     int var24 = -1;
                     int var14 = Gg.of(var7).ticks((String)var10.getKey());

                     for (JsonElement var16 : ((JsonElement)var10.getValue()).getAsJsonArray()) {
                        JsonObject var17 = var16.getAsJsonObject();
                        int var18 = var17.get("tick").getAsInt();
                        if (var18 <= var24 || var18 >= var14) {
                           throw new IllegalStateException(
                              StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Метки контакта выходят за клип ">(var7.id)
                           );
                        }

                        var23.add(new FZ(var18, Ga.valueOf(var17.get("sound").getAsString())));
                        var24 = var18;
                     }

                     var8.put(var11, List.copyOf(var23));
                  }

                  var3.put(var7, Map.copyOf(var8));
               }

               var22 = Map.copyOf(var3);
            }

            return var22;
         } catch (Exception var21) {
            throw new IllegalStateException("Не удалось прочитать контактные метки авторских сцен", var21);
         }
      }
   }

   public static List<FZ> markers(Ge kind, byte action) {
      return FY.MARKERS.getOrDefault(kind, Map.of()).getOrDefault(action, List.of());
   }
}
