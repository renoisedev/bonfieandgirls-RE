package ru.bonfiemod.obf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.invoke.StringConcatFactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import ru.bonfiemod.ai.AiProvider;

final class ak {
   ak() {
   }

   static A select(A source, HttpResponse<String> response) {
      if (response.statusCode() / 100 != 2) {
         throw new r(response.statusCode(), "Ollama: список установленных моделей недоступен (HTTP " + response.statusCode() + "). Проверьте адрес и запуск Ollama.");
      } else {
         ArrayList<java.lang.String> var2 = new ArrayList();

         try {
            for (JsonElement var5 : JsonParser.parseString((String)response.body()).getAsJsonObject().getAsJsonArray("models")) {
               JsonObject var6 = var5.getAsJsonObject();
               JsonElement var7 = var6.has("name") ? var6.get("name") : var6.get("model");
               if (var7 != null && var7.isJsonPrimitive() && !var7.getAsString().isBlank()) {
                  var2.add(var7.getAsString());
               }
            }
         } catch (Exception var8) {
            throw new IllegalStateException("Ollama вернула неверный список моделей. Проверьте адрес сервера.", var8);
         }

         if (var2.isEmpty()) {
            throw new IllegalStateException("В Ollama нет установленных моделей. Сначала установите модель через ollama pull.");
         } else {
            String var9 = source.model().trim();
            String var10 = null;

            for (String var12 : var2) {
               if (var12.equalsIgnoreCase(var9)
                  || !var9.contains(":")
                     && var12.equalsIgnoreCase((var9) + ":latest")) {
                  var10 = var12;
                  break;
               }
            }

            if (var9.isBlank()) {
               var10 = var2.contains(AiProvider.OLLAMA.getDefaultModel()) ? AiProvider.OLLAMA.getDefaultModel() : (String)var2.get(0);
            } else if (var10 == null) {
               throw new r(404, "Модель Ollama «" + var9 + "» не установлена. Доступны: " + String.join(", ", var2.subList(0, Math.min(10, var2.size()))) + ". Укажите полное имя с тегом или оставьте поле модели пустым.");
            }

            return new A(source.source(), source.provider(), source.endpoint(), var10, source.apiKey(), source.temperature());
         }
      }
   }

   static CompletableFuture<A> resolve(HttpClient http, A source) {
      try {
         String var2 = source.endpointUrl();
         String var3 = var2.substring(0, var2.length() - "/v1/chat/completions".length());
         Builder var4 = HttpRequest.newBuilder(
               URI.create((var3) + "/api/tags")
            )
            .timeout(Duration.ofSeconds(15L))
            .GET();
         if (!source.apiKey().isBlank()) {
            var4.header("Authorization", "Bearer " + (source.apiKey()));
         }

         return http.sendAsync(var4.build(), BodyHandlers.ofString(StandardCharsets.UTF_8))
            .thenApply(response -> select(source, (HttpResponse<String>)response));
      } catch (Exception var5) {
         return CompletableFuture.failedFuture(var5);
      }
   }
}
