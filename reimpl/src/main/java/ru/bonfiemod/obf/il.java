package ru.bonfiemod.obf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;

final class il {
   static final Map<String, io> MODELS = load();

   static Map<String, io> load() {
      try {
         Map var12;
         try (
            InputStream var0 = ir.class.getResourceAsStream("/assets/bonfie/bonfie_portrait_fit.json");
            InputStreamReader var1 = new InputStreamReader(Objects.requireNonNull(var0), StandardCharsets.UTF_8);
         ) {
            JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject().getAsJsonObject("models");
            HashMap<java.lang.String, io> var3 = new HashMap();

            for (Entry<java.lang.String, com.google.gson.JsonElement> var5 : var2.entrySet()) {
               JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
               var3.put((String)var5.getKey(), new io(var6.get("bottom").getAsFloat(), var6.get("top").getAsFloat(), var6.get("width").getAsFloat()));
            }

            var12 = Map.copyOf(var3);
         }

         return var12;
      } catch (Exception var11) {
         throw new IllegalStateException("Нет FK-рамки головы и ушей Бонфи", var11);
      }
   }

   il() {
   }
}
