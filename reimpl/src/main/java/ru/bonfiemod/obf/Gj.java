package ru.bonfiemod.obf;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import ru.bonfiemod.BonfieMod;

public final class Gj {
   public static List<String> lines(String girl, Ge kind) {
      Map<java.lang.String, java.util.List<java.lang.String>> var2 = Gh.LINES.get(girl);
      return var2 == null ? List.of() : var2.getOrDefault(kind.id, List.of());
   }

   Gj() {
   }

   static Map<String, Map<String, List<String>>> load() {
      InputStream var0 = BonfieMod.class.getResourceAsStream("/assets/bonfie/authored_rest_dialogue.json");
      if (var0 == null) {
         throw new IllegalStateException("Нет личных реплик парных сцен");
      } else {
         try {
            Map var18;
            try (InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8)) {
               JsonObject var2 = (JsonObject)new Gson().fromJson(var1, JsonObject.class);
               HashMap<java.lang.String, java.util.Map<java.lang.String, java.util.List<java.lang.String>>> var3 = new HashMap();

               for (Entry<java.lang.String, com.google.gson.JsonElement> var5 : var2.entrySet()) {
                  HashMap<java.lang.String, java.util.List<java.lang.String>> var6 = new HashMap();
                  Set<Ge> var7 = FW.dialogueKinds((String)var5.getKey());
                  HashSet<java.lang.String> var8 = new HashSet();

                  for (Ge var10 : var7) {
                     var8.add(var10.id);
                  }

                  if (!((JsonElement)var5.getValue()).getAsJsonObject().keySet().equals(var8)) {
                     throw new IllegalStateException(
                        "Виды личных реплик расходятся с контрактом: " + ((String)var5.getKey())
                     );
                  }

                  for (Ge var20 : var7) {
                     JsonArray var11 = ((JsonElement)var5.getValue()).getAsJsonObject().getAsJsonArray(var20.id);
                     ArrayList<java.lang.String> var12 = new ArrayList();

                     for (JsonElement var14 : var11) {
                        var12.add(var14.getAsString());
                     }

                     if (var12.size() != 10 || var12.stream().distinct().count() != 10L || var12.stream().anyMatch(String::isBlank)) {
                        throw new IllegalStateException("Нужны десять разных реплик: " + var5.getKey() + "/" + var20.id);
                     }

                     var6.put(var20.id, List.copyOf(var12));
                  }

                  var3.put((String)var5.getKey(), Map.copyOf(var6));
               }

               var18 = Map.copyOf(var3);
            }

            return var18;
         } catch (Exception var17) {
            throw new IllegalStateException("Не удалось прочитать личные реплики парных сцен", var17);
         }
      }
   }

   static List<String> bonfieReactions(Ge kind, byte action) {
      if (kind == Ge.BACK_HUG && action == 3) {
         return List.of("bonfie.authored_rest.react.hug.1", "bonfie.authored_rest.react.hug.2", "bonfie.authored_rest.react.hug.3");
      } else if (kind == Ge.FEET && action == 1) {
         return List.of("bonfie.authored_rest.react.squeeze.1", "bonfie.authored_rest.react.squeeze.2", "bonfie.authored_rest.react.squeeze.3");
      } else if (kind == Ge.FEET && action == 2) {
         return List.of("bonfie.authored_rest.react.kiss_feet.1", "bonfie.authored_rest.react.kiss_feet.2", "bonfie.authored_rest.react.kiss_feet.3");
      } else {
         return kind == Ge.SIDE_KISS && action == 2
            ? List.of("bonfie.authored_rest.react.kiss_side.1", "bonfie.authored_rest.react.kiss_side.2", "bonfie.authored_rest.react.kiss_side.3")
            : List.of();
      }
   }
}
