package ru.bonfiemod.obf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import ru.bonfiemod.ai.AiProvider;
import java.nio.file.LinkOption;
import java.util.Map;
import ru.bonfiemod.obf.A;
import ru.bonfiemod.obf.C;
import ru.bonfiemod.obf.F;
import ru.bonfiemod.obf.R;
import ru.bonfiemod.obf.W;
import ru.bonfiemod.obf.X;
import ru.bonfiemod.obf.ak;
import ru.bonfiemod.obf.m;
import ru.bonfiemod.obf.q;
import ru.bonfiemod.obf.r;
import ru.bonfiemod.obf.u;
import ru.bonfiemod.obf.x;

public final class s {
   static final Executor POOL = Executors.newFixedThreadPool(4, new q());
   static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20L)).executor(s.POOL).build();
   static final Duration RETRY_DELAY = Duration.ofMillis(1200L);
   static final int ERROR_SNIPPET = 300;
   static final int MAX_OUTPUT_TOKENS = 2000;
   public static final int TTS_SAMPLE_RATE = 24000;
   static final int RETRIES = 1;
   static final int ATTACHMENT_CHARS = 65536;

   static JsonObject geminiParts(String text) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("text", text);
      JsonArray var2 = new JsonArray();
      var2.add(var1);
      JsonObject var3 = new JsonObject();
      var3.add("parts", var2);
      return var3;
   }

   public static boolean supportsVision(A credentials) {
      AiProvider var1 = credentials.provider();
      return var1 == AiProvider.GEMINI || var1 == AiProvider.OPENROUTER;
   }

   static W readUsage(JsonObject root) {
      if (root == null) {
         return null;
      } else {
         JsonObject var1 = root.getAsJsonObject("usageMetadata");
         if (var1 != null) {
            return new W(number(var1, "promptTokenCount"), number(var1, "candidatesTokenCount") + number(var1, "thoughtsTokenCount"), 0.0);
         } else {
            var1 = root.getAsJsonObject("usage");
            if (var1 == null) {
               return null;
            } else {
               double var2 = 0.0;
               JsonElement var4 = var1.get("cost");
               if (var4 != null && !var4.isJsonNull()) {
                  try {
                     var2 = var4.getAsDouble();
                  } catch (Exception var6) {
                  }
               }

               return new W(number(var1, "prompt_tokens"), number(var1, "completion_tokens"), var2);
            }
         }
      }
   }

   static JsonObject openAiBody(A credentials, String systemPrompt, List<x> history, String question, m attachments) {
      JsonArray var5 = new JsonArray();
      var5.add(message("system", systemPrompt));

      for (x var7 : history) {
         var5.add(message(var7.fromPlayer() ? "user" : "assistant", var7.text()));
      }

      var5.add(!attachments.hasAudio() && !attachments.hasImage() ? message("user", question) : richMessage(question, attachments));
      JsonObject var8 = new JsonObject();
      var8.addProperty("model", credentials.modelName());
      var8.add("messages", var5);
      var8.addProperty("temperature", credentials.temperature());
      var8.addProperty("max_tokens", 2000);
      if (credentials.provider() == AiProvider.OPENROUTER) {
         JsonObject var9 = new JsonObject();
         var9.addProperty("include", true);
         var8.add("usage", var9);
      }

      return var8;
   }

   static String shortReason(Throwable throwable) {
        Throwable throwable2;
        Throwable throwable3 = throwable2 = throwable instanceof CompletionException && throwable.getCause() != null ? throwable.getCause() : throwable;
        if (throwable2 instanceof r) {
            r r2 = (r)throwable2;
            return ("HTTP " + ((int)r2.code()));
        }
        return throwable2.getClass().getSimpleName();
    }

   static String readGemini(JsonObject root) {
      JsonArray var1 = root.getAsJsonArray("candidates");
      if (var1 != null && !var1.isEmpty()) {
         JsonObject var12 = var1.get(0).getAsJsonObject();
         JsonElement var13 = var12.get("finishReason");
         if (var13 != null && !var13.isJsonNull() && "MAX_TOKENS".equals(var13.getAsString())) {
            throw new IllegalStateException("ответ обрезан по пределу вывода (модель тратит его на скрытые рассуждения — смените model в конфиге)");
         } else {
            JsonObject var4 = var12.getAsJsonObject("content");
            if (var4 == null) {
               return null;
            } else {
               JsonArray var5 = var4.getAsJsonArray("parts");
               if (var5 == null) {
                  return null;
               } else {
                  StringBuilder var6 = new StringBuilder();

                  for (JsonElement var8 : var5) {
                     JsonObject var9 = var8.getAsJsonObject();
                     JsonElement var10 = var9.get("thought");
                     if (var10 == null || var10.isJsonNull() || !var10.getAsBoolean()) {
                        JsonElement var11 = var9.get("text");
                        if (var11 != null && !var11.isJsonNull()) {
                           var6.append(var11.getAsString());
                        }
                     }
                  }

                  return var6.toString();
               }
            }
         }
      } else {
         JsonObject var2 = root.getAsJsonObject("promptFeedback");
         String var3 = var2 != null && var2.has("blockReason") ? var2.get("blockReason").getAsString() : "нет кандидатов";
         throw new IllegalStateException("запрос отклонён: " + (var3));
      }
   }

   static HttpRequest buildTts(A credentials, u config, String text, String voiceName) {
      if (credentials.provider().usesSpeechEndpoint()) {
         return post(credentials, config, config.ttsEndpointUrl(credentials), speechBody(config, credentials, text, voiceName));
      } else if (credentials.provider() != AiProvider.GEMINI) {
         return post(credentials, config, config.ttsEndpointUrl(credentials), openAiTtsBody(config, credentials, text, voiceName));
      } else {
         JsonObject var4 = new JsonObject();
         JsonObject var5 = new JsonObject();
         var5.addProperty(
            "text",
            "Read this line out loud exactly as written, without adding or changing anything: " + (text)
         );
         JsonArray var6 = new JsonArray();
         var6.add(var5);
         JsonObject var7 = new JsonObject();
         var7.add("parts", var6);
         var7.addProperty("role", "user");
         JsonArray var8 = new JsonArray();
         var8.add(var7);
         var4.add("contents", var8);
         JsonArray var9 = new JsonArray();
         var9.add("AUDIO");
         JsonObject var10 = new JsonObject();
         var10.addProperty("voiceName", voiceName);
         JsonObject var11 = new JsonObject();
         var11.add("prebuiltVoiceConfig", var10);
         JsonObject var12 = new JsonObject();
         var12.add("voiceConfig", var11);
         JsonObject var13 = new JsonObject();
         var13.add("responseModalities", var9);
         var13.add("speechConfig", var12);
         var4.add("generationConfig", var13);
         return post(credentials, config, config.ttsEndpointUrl(credentials), var4);
      }
   }

   static byte[] takeRawAudio(HttpResponse<byte[]> httpResponse) {
        byte[] byArray = httpResponse.body();
        if (httpResponse.statusCode() / 100 != 2) {
            String string;
            String string2 = string = byArray == null ? "" : new String(byArray, StandardCharsets.UTF_8);
            try {
                JsonObject jsonObject = JsonParser.parseString((String)string).getAsJsonObject().getAsJsonObject("error");
                if (jsonObject != null && jsonObject.has("message")) {
                    string2 = jsonObject.get("message").getAsString();
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            throw new r(httpResponse.statusCode(), (String)((Object)("TTS HTTP " + ((int)httpResponse.statusCode()) + ": " + (s.snippet(string2)))));
        }
        if (byArray == null || byArray.length == 0) {
            throw new IllegalStateException("TTS: \u043f\u0443\u0441\u0442\u043e\u0439 \u043e\u0442\u0432\u0435\u0442");
        }
        X.recordUnknownCost();
        return byArray;
    }

   static boolean isTransient(Throwable error) {
      Throwable var1 = error instanceof CompletionException && error.getCause() != null ? error.getCause() : error;
      if (var1 instanceof r var4) {
         int var3 = var4.code();
         return var3 == 408 || var3 == 409 || var3 == 425 || var3 == 429 || var3 >= 500;
      } else if (var1 instanceof IOException) {
         return true;
      } else if (var1 instanceof TimeoutException) {
         return true;
      } else {
         String var2 = var1.getMessage();
         return var2 != null && var2.startsWith("пустой ответ");
      }
   }

   static byte[] parseAudio(HttpResponse<String> httpResponse) {
        JsonArray jsonArray;
        JsonObject jsonObject;
        if (httpResponse.statusCode() / 100 != 2) {
            throw new r(httpResponse.statusCode(), (String)((Object)("TTS HTTP " + ((int)httpResponse.statusCode()) + ": " + (s.snippet(httpResponse.body())))));
        }
        try {
            jsonObject = JsonParser.parseString((String)httpResponse.body()).getAsJsonObject();
        }
        catch (Exception exception) {
            throw new IllegalStateException((String)((Object)("TTS: не JSON в ответе: " + ((String)s.snippet(httpResponse.body())))));
        }
        X.record(s.readUsage(jsonObject));
        JsonArray jsonArray2 = jsonObject.getAsJsonArray("candidates");
        if (jsonArray2 == null || jsonArray2.isEmpty()) {
            throw new IllegalStateException((String)((Object)("TTS: нет кандидатов: " + ((String)s.snippet(httpResponse.body())))));
        }
        JsonObject jsonObject2 = jsonArray2.get(0).getAsJsonObject().getAsJsonObject("content");
        JsonArray jsonArray3 = jsonArray = jsonObject2 == null ? null : jsonObject2.getAsJsonArray("parts");
        if (jsonArray != null) {
            for (JsonElement jsonElement : jsonArray) {
                JsonElement jsonElement2;
                JsonObject jsonObject3 = jsonElement.getAsJsonObject().getAsJsonObject("inlineData");
                if (jsonObject3 == null) {
                    jsonObject3 = jsonElement.getAsJsonObject().getAsJsonObject("inline_data");
                }
                if (jsonObject3 == null || (jsonElement2 = jsonObject3.get("data")) == null || jsonElement2.isJsonNull()) continue;
                return Base64.getDecoder().decode(jsonElement2.getAsString());
            }
        }
        throw new IllegalStateException((String)((Object)("TTS: в ответе нет звука: " + ((String)s.snippet(httpResponse.body())))));
    }

   public static CompletableFuture<String> askWithFailover(
      List<A> chain, u config, String systemPrompt, List<x> history, String question, m attachments, C channel
   ) {
      return chain.isEmpty()
         ? CompletableFuture.failedFuture(new IllegalStateException("Нет ни одного источника ответов"))
         : attempt(chain, 0, config, systemPrompt, history, question, attachments, channel);
   }

   static JsonElement jsonSchema(JsonElement element) {
      if (element.isJsonObject()) {
         JsonObject var4 = new JsonObject();

         for (Entry var6 : element.getAsJsonObject().entrySet()) {
            var4.add(
               (String)var6.getKey(),
               (JsonElement)(((String)var6.getKey()).equals("type") && ((JsonElement)var6.getValue()).isJsonPrimitive()
                  ? new JsonPrimitive(((JsonElement)var6.getValue()).getAsString().toLowerCase(Locale.ROOT))
                  : jsonSchema((JsonElement)var6.getValue()))
            );
         }

         return var4;
      } else if (!element.isJsonArray()) {
         return element.deepCopy();
      } else {
         JsonArray var1 = new JsonArray();

         for (JsonElement var3 : element.getAsJsonArray()) {
            var1.add(jsonSchema(var3));
         }

         return var1;
      }
   }

   public static CompletableFuture<String> ask(A credentials, u config, String systemPrompt, List<x> history, String question, C channel) {
      return ask(credentials, config, systemPrompt, history, question, m.NONE, channel);
   }

   static CompletableFuture<String> retry(C channel, int attempt, Supplier<CompletableFuture<String>> call, A source) {
      CompletableFuture<java.lang.String> var4 = (CompletableFuture)call.get();
      return attempt >= 1
         ? var4
         : var4.thenApply(CompletableFuture::completedFuture)
            .exceptionally(
               error -> {
                  if (!isTransient(error)) {
                     return CompletableFuture.failedFuture(error);
                  } else {
                     System.out.println(source.provider().getId() + shortReason(error) + RETRY_DELAY.toMillis());
                     return CompletableFuture.<Object>supplyAsync(
                           () -> null, CompletableFuture.delayedExecutor(RETRY_DELAY.toMillis(), TimeUnit.MILLISECONDS, POOL)
                        )
                        .thenCompose(ignored -> retry(channel, attempt + 1, call, source));
                  }
               }
            )
            .thenCompose(f -> (CompletionStage<String>)f);
   }

   static CompletableFuture<String> attempt(
      List<A> chain, int index, u config, String systemPrompt, List<x> history, String question, m attachments, C channel
   ) {
      A var8 = (A)chain.get(index);
      CompletableFuture<java.lang.String> var9 = ask(var8, config, systemPrompt, history, question, attachments, channel);
      return index + 1 >= chain.size() ? var9 : var9.thenApply(CompletableFuture::completedFuture).exceptionally(error -> {
         A var10 = (A)chain.get(index + 1);
         System.out.println(var8.provider().getId() + shortReason(error) + var10.provider().getId());
         return attempt(chain, index + 1, config, systemPrompt, history, question, attachments, channel);
      }).thenCompose(f -> (CompletionStage<String>)f);
   }

   static HttpRequest build(A credentials, u config, String systemPrompt, List<x> history, String question, m attachments, C channel) {
      boolean var7 = channel == C.CHAT && config.isStructuredActions();
      JsonObject var8 = credentials.provider() == AiProvider.GEMINI
         ? geminiBody(var7, credentials.temperature(), systemPrompt, history, question, attachments)
         : openAiBody(credentials, systemPrompt, history, question, attachments);
      if (var7 && credentials.provider() == AiProvider.OLLAMA) {
         JsonObject var9 = jsonSchema(actionSchema()).getAsJsonObject();
         var9.getAsJsonObject("properties").getAsJsonObject("actions").addProperty("maxItems", 3);
         JsonArray var10 = new JsonArray();

         for (R var14 : R.values()) {
            var10.add(var14.name());
         }

         var9.getAsJsonObject("properties")
            .getAsJsonObject("actions")
            .getAsJsonObject("items")
            .getAsJsonObject("properties")
            .getAsJsonObject("type")
            .add("enum", var10);
         JsonObject var15 = new JsonObject();
         var15.addProperty("name", "bonfie_reply");
         var15.addProperty("strict", true);
         var15.add("schema", var9);
         JsonObject var16 = new JsonObject();
         var16.addProperty("type", "json_schema");
         var16.add("json_schema", var15);
         var8.add("response_format", var16);
      }

      return post(credentials, config, credentials.endpointUrl(), var8);
   }

   public static CompletableFuture<byte[]> speak(A credentials, u config, String text, String voiceName) {
      HttpRequest var4;
      try {
         var4 = buildTts(credentials, config, text, voiceName);
      } catch (Exception var6) {
         return F.watch(C.VOICE, CompletableFuture.failedFuture(var6));
      }

      AiProvider var5 = credentials.provider();
      return var5.usesSpeechEndpoint()
         ? F.watch(C.VOICE, HTTP.sendAsync(var4, BodyHandlers.ofByteArray()).thenApply(s::takeRawAudio))
         : F.watch(
            C.VOICE,
            HTTP.sendAsync(var4, BodyHandlers.ofString(StandardCharsets.UTF_8))
               .thenApply(response -> var5 == AiProvider.GEMINI ? parseAudio((HttpResponse<String>)response) : parseOpenAiAudio((HttpResponse<String>)response))
         );
   }

   static JsonObject geminiBlob(String mime, byte[] data) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("mime_type", mime);
      var2.addProperty("data", Base64.getEncoder().encodeToString(data));
      JsonObject var3 = new JsonObject();
      var3.add("inline_data", var2);
      return var3;
   }

   static String snippet(String body) {
      if (body == null) {
         return "(пусто)";
      } else {
         String var1 = body.replace('\n', ' ').trim();
         return var1.length() <= 300 ? var1 : (var1.substring(0, 300)) + "…";
      }
   }

   s() {
   }

   static Duration timeoutFor(A credentials, u config, int payloadChars) {
      long var3 = Math.max(1, config.getTimeoutSeconds());
      if (credentials.provider() == AiProvider.OLLAMA) {
         return Duration.ofSeconds(Math.max(var3, 180L));
      } else {
         return payloadChars <= 65536 ? Duration.ofSeconds(var3) : Duration.ofSeconds(Math.min(var3 * 4L, 90L));
      }
   }

   public static boolean supportsVoiceInput(A credentials) {
      AiProvider var1 = credentials.provider();
      return var1 == AiProvider.GEMINI || var1 == AiProvider.OPENROUTER;
   }

   static JsonObject geminiBody(boolean structured, double temperature, String systemPrompt, List<x> history, String question, m attachments) {
      JsonObject var7 = new JsonObject();
      var7.add("system_instruction", geminiParts(systemPrompt));
      JsonArray var8 = new JsonArray();

      for (x var10 : history) {
         JsonObject var11 = geminiParts(var10.text());
         var11.addProperty("role", var10.fromPlayer() ? "user" : "model");
         var8.add(var11);
      }

      JsonObject var12 = geminiParts(question);
      if (attachments.hasAudio()) {
         var12.getAsJsonArray("parts").add(geminiBlob("audio/wav", attachments.audioWav()));
      }

      if (attachments.hasImage()) {
         var12.getAsJsonArray("parts").add(geminiBlob("image/png", attachments.imagePng()));
      }

      var12.addProperty("role", "user");
      var8.add(var12);
      var7.add("contents", var8);
      JsonObject var13 = new JsonObject();
      var13.addProperty("temperature", temperature);
      var13.addProperty("maxOutputTokens", 2000);
      if (structured) {
         var13.addProperty("responseMimeType", "application/json");
         var13.add("responseSchema", actionSchema());
      }

      var7.add("generationConfig", var13);
      return var7;
   }

   static void debugDump(A a, String string, List<x> list, String string2, String string3, Throwable throwable) {
        try {
            Path path = FabricLoader.getInstance().getConfigDir();
            if (!Files.exists(path.resolve("bonfie_ai_debug"), new LinkOption[0])) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("=== ").append(LocalDateTime.now()).append(" ").append(a.provider().getId()).append(" / ").append(a.modelName()).append(" / t=").append(a.temperature()).append("\n");
            stringBuilder.append("--- SYSTEM (").append(string == null ? 0 : string.length()).append(" \u0441\u0438\u043c\u0432.)\n").append(string).append("\n");
            stringBuilder.append("--- HISTORY (").append(list == null ? 0 : list.size()).append(")\n");
            if (list != null) {
                for (x x2 : list) {
                    stringBuilder.append(x2).append("\n");
                }
            }
            stringBuilder.append("--- QUESTION\n").append(string2).append("\n");
            stringBuilder.append("--- REPLY\n").append((String)(throwable != null ? ("ERROR " + ((Throwable)throwable)) : string3)).append("\n\n");
            Files.writeString(path.resolve("bonfie_ai_last.txt"), (CharSequence)stringBuilder.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

   static JsonObject richMessage(String question, m attachments) {
      JsonArray var2 = new JsonArray();
      JsonObject var3 = new JsonObject();
      var3.addProperty("type", "text");
      var3.addProperty("text", question != null && !question.isBlank() ? question : "React to what I just sent.");
      var2.add(var3);
      if (attachments.hasAudio()) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("data", Base64.getEncoder().encodeToString(attachments.audioWav()));
         var4.addProperty("format", "wav");
         JsonObject var5 = new JsonObject();
         var5.addProperty("type", "input_audio");
         var5.add("input_audio", var4);
         var2.add(var5);
      }

      if (attachments.hasImage()) {
         JsonObject var6 = new JsonObject();
         var6.addProperty(
            "url",
            "data:image/png;base64," + (Base64.getEncoder().encodeToString(attachments.imagePng()))
         );
         JsonObject var8 = new JsonObject();
         var8.addProperty("type", "image_url");
         var8.add("image_url", var6);
         var2.add(var8);
      }

      JsonObject var7 = new JsonObject();
      var7.addProperty("role", "user");
      var7.add("content", var2);
      return var7;
   }

   static CompletableFuture<String> askResolved(
      A credentials, u config, String systemPrompt, List<x> history, String question, m attachments, C channel
   ) {
      HttpRequest var7;
      try {
         var7 = build(credentials, config, systemPrompt, history, question, attachments, channel);
      } catch (Exception var9) {
         return F.watch(channel, CompletableFuture.failedFuture(var9));
      }

      return retry(
            channel,
            0,
            () -> F.watch(
               channel,
               HTTP.sendAsync(var7, BodyHandlers.ofString(StandardCharsets.UTF_8)).thenApply(response -> parse(credentials, (HttpResponse<String>)response))
            ),
            credentials
         )
         .whenComplete((text, error) -> debugDump(credentials, systemPrompt, history, question, text, error));
   }

   static HttpRequest post(A credentials, u config, String url, JsonObject body) {
      String var4 = body.toString();
      Builder var5 = HttpRequest.newBuilder()
         .uri(URI.create(url))
         .timeout(timeoutFor(credentials, config, var4.length()))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(var4, StandardCharsets.UTF_8));
      String var6 = credentials.apiKey();
      if (!var6.isBlank()) {
         if (credentials.provider() == AiProvider.GEMINI) {
            var5.header("x-goog-api-key", var6);
         } else {
            var5.header("Authorization", "Bearer " + (var6));
         }
      }

      return var5.build();
   }

   static String parse(A a, HttpResponse<String> httpResponse) {
        String string;
        JsonObject jsonObject;
        if (httpResponse.statusCode() / 100 != 2) {
            throw new r(httpResponse.statusCode(), (String)((Object)("HTTP " + ((int)httpResponse.statusCode()) + ": " + (s.snippet(httpResponse.body())))));
        }
        try {
            jsonObject = JsonParser.parseString((String)httpResponse.body()).getAsJsonObject();
        }
        catch (Exception exception) {
            throw new IllegalStateException((String)((Object)("не JSON в ответе: " + ((String)s.snippet(httpResponse.body())))));
        }
        X.record(s.readUsage(jsonObject));
        String string2 = string = a.provider() == AiProvider.GEMINI ? s.readGemini(jsonObject) : s.readOpenAi(jsonObject);
        if (string == null || string.isBlank()) {
            throw new IllegalStateException((String)((Object)("пустой ответ: " + ((String)s.snippet(httpResponse.body())))));
        }
        return string;
    }

   static JsonObject openAiTtsBody(u config, A credentials, String text, String voiceName) {
      JsonArray var4 = new JsonArray();
      var4.add("text");
      var4.add("audio");
      JsonObject var5 = new JsonObject();
      var5.addProperty("voice", voiceName);
      var5.addProperty("format", "pcm16");
      JsonArray var6 = new JsonArray();
      var6.add(
         message(
            "user",
            "Read this line out loud exactly as written, without adding or changing anything: " + (text)
         )
      );
      JsonObject var7 = new JsonObject();
      var7.addProperty("model", config.ttsModelName(credentials.provider()));
      var7.add("modalities", var4);
      var7.add("audio", var5);
      var7.add("messages", var6);
      return var7;
   }

   public static boolean supportsAudio(A credentials) {
      return credentials.provider().supportsSpeech();
   }

   public static JsonObject actionSchema() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("type", "STRING");
      JsonObject var1 = new JsonObject();
      var1.add("type", var0);
      var1.add("action_id", var0);
      JsonObject var2 = new JsonObject();
      var2.addProperty("type", "OBJECT");
      var2.add("properties", var1);
      JsonArray var3 = new JsonArray();
      var3.add("type");
      var3.add("action_id");
      var2.add("required", var3);
      JsonObject var4 = new JsonObject();
      var4.addProperty("type", "ARRAY");
      var4.add("items", var2);
      JsonObject var5 = new JsonObject();
      var5.add("dialogue", var0);
      var5.add("heard", var0);
      var5.add("thought", var0);
      var5.add("remember", var0);
      var5.add("reply", var0);
      var5.add("actions", var4);
      JsonArray var6 = new JsonArray();
      var6.add("dialogue");
      var6.add("actions");
      JsonObject var7 = new JsonObject();
      var7.addProperty("type", "OBJECT");
      var7.add("properties", var5);
      var7.add("required", var6);
      return var7;
   }

   public static CompletableFuture<String> ask(A credentials, u config, String systemPrompt, List<x> history, String question, m attachments, C channel) {
      m var7 = attachments == null ? m.NONE : attachments;
      CompletableFuture<A> var8 = credentials.provider() == AiProvider.OLLAMA ? ak.resolve(HTTP, credentials) : CompletableFuture.completedFuture(credentials);
      return var8.<CompletableFuture<String>>handle(
            (selected, error) -> error == null
               ? askResolved(selected, config, systemPrompt, history, question, var7, channel)
               : F.watch(channel, CompletableFuture.failedFuture(error))
         )
         .thenCompose(Function.identity());
   }

   static JsonObject speechBody(u config, A credentials, String text, String voiceName) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("model", config.ttsModelName(credentials.provider()));
      var4.addProperty("input", text);
      var4.addProperty("voice", voiceName);
      var4.addProperty("response_format", "pcm");
      return var4;
   }

   static JsonObject message(String role, String content) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("role", role);
      var2.addProperty("content", content);
      return var2;
   }

   static byte[] parseOpenAiAudio(HttpResponse<String> httpResponse) {
        JsonElement jsonElement;
        JsonObject jsonObject;
        if (httpResponse.statusCode() / 100 != 2) {
            throw new r(httpResponse.statusCode(), (String)((Object)("TTS HTTP " + ((int)httpResponse.statusCode()) + ": " + (s.snippet(httpResponse.body())))));
        }
        try {
            jsonObject = JsonParser.parseString((String)httpResponse.body()).getAsJsonObject();
        }
        catch (Exception exception) {
            throw new IllegalStateException((String)((Object)("TTS: не JSON в ответе: " + ((String)s.snippet(httpResponse.body())))));
        }
        X.record(s.readUsage(jsonObject));
        JsonArray jsonArray = jsonObject.getAsJsonArray("choices");
        if (jsonArray == null || jsonArray.isEmpty()) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("error");
            throw new IllegalStateException((String)((Object)("TTS: " + ((String)(jsonObject2 != null && jsonObject2.has("message") ? jsonObject2.get("message").getAsString() : s.snippet(httpResponse.body()))))));
        }
        JsonObject jsonObject3 = jsonArray.get(0).getAsJsonObject().getAsJsonObject("message");
        JsonObject jsonObject4 = jsonObject3 == null ? null : jsonObject3.getAsJsonObject("audio");
        JsonElement jsonElement2 = jsonElement = jsonObject4 == null ? null : jsonObject4.get("data");
        if (jsonElement == null || jsonElement.isJsonNull()) {
            throw new IllegalStateException((String)((Object)("TTS: в ответе нет звука: " + ((String)s.snippet(httpResponse.body())))));
        }
        return Base64.getDecoder().decode(jsonElement.getAsString());
    }

   static String readOpenAi(JsonObject root) {
      JsonArray var1 = root.getAsJsonArray("choices");
      if (var1 != null && !var1.isEmpty()) {
         JsonObject var4 = var1.get(0).getAsJsonObject().getAsJsonObject("message");
         if (var4 == null) {
            return null;
         } else {
            JsonElement var3 = var4.get("content");
            return var3 != null && !var3.isJsonNull() ? var3.getAsString() : null;
         }
      } else {
         JsonObject var2 = root.getAsJsonObject("error");
         if (var2 != null && var2.has("message")) {
            throw new IllegalStateException(
               "API: " + (var2.get("message").getAsString())
            );
         } else {
            return null;
         }
      }
   }

   static long number(JsonObject holder, String key) {
      JsonElement var2 = holder.get(key);
      if (var2 != null && !var2.isJsonNull()) {
         try {
            return var2.getAsLong();
         } catch (Exception var4) {
            return 0L;
         }
      } else {
         return 0L;
      }
   }}
