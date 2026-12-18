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

public final class s {
   private static final Duration RETRY_DELAY = Duration.ofMillis(1200L);
   private static final int ERROR_SNIPPET = 300;
   private static final int MAX_OUTPUT_TOKENS = 2000;
   public static final int TTS_SAMPLE_RATE = 24000;
   private static final int RETRIES = 1;
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20L)).executor(s.POOL).build();
   private static final int ATTACHMENT_CHARS = 65536;
   private static final Executor POOL = Executors.newFixedThreadPool(4, new q());

   private static JsonObject geminiParts(String text) {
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

   private static W readUsage(JsonObject root) {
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

   private static JsonObject openAiBody(A credentials, String systemPrompt, List<x> history, String question, m attachments) {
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

   private static String shortReason(Throwable error) {
      Throwable var1 = error instanceof CompletionException && error.getCause() != null ? error.getCause() : error;
      return var1 instanceof r var2 ? var2.code() + "" : var1.getClass().getSimpleName();
   }

   private static String readGemini(JsonObject root) {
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
         throw new IllegalStateException(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","запрос отклонён: ">(var3));
      }
   }

   private static HttpRequest buildTts(A credentials, u config, String text, String voiceName) {
      if (credentials.provider().usesSpeechEndpoint()) {
         return post(credentials, config, config.ttsEndpointUrl(credentials), speechBody(config, credentials, text, voiceName));
      } else if (credentials.provider() != AiProvider.GEMINI) {
         return post(credentials, config, config.ttsEndpointUrl(credentials), openAiTtsBody(config, credentials, text, voiceName));
      } else {
         JsonObject var4 = new JsonObject();
         JsonObject var5 = new JsonObject();
         var5.addProperty(
            "text",
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Read this line out loud exactly as written, without adding or changing anything: ">(
               text
            )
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

   private static byte[] takeRawAudio(HttpResponse<byte[]> response) {
      byte[] var1 = (byte[])response.body();
      if (response.statusCode() / 100 != 2) {
         String var2 = var1 == null ? "" : new String(var1, StandardCharsets.UTF_8);
         String var3 = var2;

         try {
            JsonObject var4 = JsonParser.parseString(var2).getAsJsonObject().getAsJsonObject("error");
            if (var4 != null && var4.has("message")) {
               var3 = var4.get("message").getAsString();
            }
         } catch (Exception var5) {
         }

         throw new r(response.statusCode(), response.statusCode() + snippet(var3));
      } else if (var1 != null && var1.length != 0) {
         X.recordUnknownCost();
         return var1;
      } else {
         throw new IllegalStateException("TTS: пустой ответ");
      }
   }

   private static boolean isTransient(Throwable error) {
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

   private static byte[] parseAudio(HttpResponse<String> response) {
      if (response.statusCode() / 100 != 2) {
         throw new r(response.statusCode(), response.statusCode() + snippet((String)response.body()));
      } else {
         JsonObject var1;
         try {
            var1 = JsonParser.parseString((String)response.body()).getAsJsonObject();
         } catch (Exception var9) {
            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","TTS: не JSON в ответе: ">(snippet((String)response.body()))
            );
         }

         X.record(readUsage(var1));
         JsonArray var2 = var1.getAsJsonArray("candidates");
         if (var2 != null && !var2.isEmpty()) {
            JsonObject var3 = var2.get(0).getAsJsonObject().getAsJsonObject("content");
            JsonArray var4 = var3 == null ? null : var3.getAsJsonArray("parts");
            if (var4 != null) {
               for (JsonElement var6 : var4) {
                  JsonObject var7 = var6.getAsJsonObject().getAsJsonObject("inlineData");
                  if (var7 == null) {
                     var7 = var6.getAsJsonObject().getAsJsonObject("inline_data");
                  }

                  if (var7 != null) {
                     JsonElement var8 = var7.get("data");
                     if (var8 != null && !var8.isJsonNull()) {
                        return Base64.getDecoder().decode(var8.getAsString());
                     }
                  }
               }
            }

            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","TTS: в ответе нет звука: ">(
                  snippet((String)response.body())
               )
            );
         } else {
            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","TTS: нет кандидатов: ">(snippet((String)response.body()))
            );
         }
      }
   }

   public static CompletableFuture<String> askWithFailover(
      List<A> chain, u config, String systemPrompt, List<x> history, String question, m attachments, C channel
   ) {
      return chain.isEmpty()
         ? CompletableFuture.failedFuture(new IllegalStateException("Нет ни одного источника ответов"))
         : attempt(chain, 0, config, systemPrompt, history, question, attachments, channel);
   }

   private static JsonElement jsonSchema(JsonElement element) {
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

   private static CompletableFuture<String> retry(C channel, int attempt, Supplier<CompletableFuture<String>> call, A source) {
      CompletableFuture var4 = (CompletableFuture)call.get();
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

   private static CompletableFuture<String> attempt(
      List<A> chain, int index, u config, String systemPrompt, List<x> history, String question, m attachments, C channel
   ) {
      A var8 = (A)chain.get(index);
      CompletableFuture var9 = ask(var8, config, systemPrompt, history, question, attachments, channel);
      return index + 1 >= chain.size() ? var9 : var9.thenApply(CompletableFuture::completedFuture).exceptionally(error -> {
         A var10 = (A)chain.get(index + 1);
         System.out.println(var8.provider().getId() + shortReason(error) + var10.provider().getId());
         return attempt(chain, index + 1, config, systemPrompt, history, question, attachments, channel);
      }).thenCompose(f -> (CompletionStage<String>)f);
   }

   private static HttpRequest build(A credentials, u config, String systemPrompt, List<x> history, String question, m attachments, C channel) {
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

   private static JsonObject geminiBlob(String mime, byte[] data) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("mime_type", mime);
      var2.addProperty("data", Base64.getEncoder().encodeToString(data));
      JsonObject var3 = new JsonObject();
      var3.add("inline_data", var2);
      return var3;
   }

   private static String snippet(String body) {
      if (body == null) {
         return "(пусто)";
      } else {
         String var1 = body.replace('\n', ' ').trim();
         return var1.length() <= 300 ? var1 : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","…">(var1.substring(0, 300));
      }
   }

   private s() {
   }

   private static Duration timeoutFor(A credentials, u config, int payloadChars) {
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

   private static JsonObject geminiBody(boolean structured, double temperature, String systemPrompt, List<x> history, String question, m attachments) {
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

   private static void debugDump(A source, String systemPrompt, List<x> history, String question, String reply, Throwable error) {
      try {
         Path var6 = FabricLoader.getInstance().getConfigDir();
         if (!Files.exists(var6.resolve("bonfie_ai_debug"))) {
            return;
         }

         StringBuilder var7 = new StringBuilder();
         var7.append("=== ")
            .append(LocalDateTime.now())
            .append(" ")
            .append(source.provider().getId())
            .append(" / ")
            .append(source.modelName())
            .append(" / t=")
            .append(source.temperature())
            .append("\n");
         var7.append("--- SYSTEM (").append(systemPrompt == null ? 0 : systemPrompt.length()).append(" симв.)\n").append(systemPrompt).append("\n");
         var7.append("--- HISTORY (").append(history == null ? 0 : history.size()).append(")\n");
         if (history != null) {
            for (x var9 : history) {
               var7.append(var9).append("\n");
            }
         }

         var7.append("--- QUESTION\n").append(question).append("\n");
         var7.append("--- REPLY\n").append(error != null ? error + "" : reply).append("\n\n");
         Files.writeString(var6.resolve("bonfie_ai_last.txt"), var7.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
      } catch (Exception var10) {
      }
   }

   private static JsonObject richMessage(String question, m attachments) {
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
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","data:image/png;base64,">(
               Base64.getEncoder().encodeToString(attachments.imagePng())
            )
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

   private static CompletableFuture<String> askResolved(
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

   private static HttpRequest post(A credentials, u config, String url, JsonObject body) {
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
            var5.header("Authorization", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Bearer ">(var6));
         }
      }

      return var5.build();
   }

   private static String parse(A credentials, HttpResponse<String> response) {
      if (response.statusCode() / 100 != 2) {
         throw new r(response.statusCode(), response.statusCode() + snippet((String)response.body()));
      } else {
         JsonObject var2;
         try {
            var2 = JsonParser.parseString((String)response.body()).getAsJsonObject();
         } catch (Exception var4) {
            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","не JSON в ответе: ">(snippet((String)response.body()))
            );
         }

         X.record(readUsage(var2));
         String var3 = credentials.provider() == AiProvider.GEMINI ? readGemini(var2) : readOpenAi(var2);
         if (var3 != null && !var3.isBlank()) {
            return var3;
         } else {
            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","пустой ответ: ">(snippet((String)response.body()))
            );
         }
      }
   }

   private static JsonObject openAiTtsBody(u config, A credentials, String text, String voiceName) {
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
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","Read this line out loud exactly as written, without adding or changing anything: ">(
               text
            )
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
      CompletableFuture var8 = credentials.provider() == AiProvider.OLLAMA ? ak.resolve(HTTP, credentials) : CompletableFuture.completedFuture(credentials);
      return var8.<CompletableFuture<String>>handle(
            (selected, error) -> error == null
               ? askResolved(selected, config, systemPrompt, history, question, var7, channel)
               : F.watch(channel, CompletableFuture.failedFuture(error))
         )
         .thenCompose(Function.identity());
   }

   private static JsonObject speechBody(u config, A credentials, String text, String voiceName) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("model", config.ttsModelName(credentials.provider()));
      var4.addProperty("input", text);
      var4.addProperty("voice", voiceName);
      var4.addProperty("response_format", "pcm");
      return var4;
   }

   private static JsonObject message(String role, String content) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("role", role);
      var2.addProperty("content", content);
      return var2;
   }

   private static byte[] parseOpenAiAudio(HttpResponse<String> response) {
      if (response.statusCode() / 100 != 2) {
         throw new r(response.statusCode(), response.statusCode() + snippet((String)response.body()));
      } else {
         JsonObject var1;
         try {
            var1 = JsonParser.parseString((String)response.body()).getAsJsonObject();
         } catch (Exception var6) {
            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","TTS: не JSON в ответе: ">(snippet((String)response.body()))
            );
         }

         X.record(readUsage(var1));
         JsonArray var2 = var1.getAsJsonArray("choices");
         if (var2 != null && !var2.isEmpty()) {
            JsonObject var7 = var2.get(0).getAsJsonObject().getAsJsonObject("message");
            JsonObject var4 = var7 == null ? null : var7.getAsJsonObject("audio");
            JsonElement var5 = var4 == null ? null : var4.get("data");
            if (var5 != null && !var5.isJsonNull()) {
               return Base64.getDecoder().decode(var5.getAsString());
            } else {
               throw new IllegalStateException(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","TTS: в ответе нет звука: ">(
                     snippet((String)response.body())
                  )
               );
            }
         } else {
            JsonObject var3 = var1.getAsJsonObject("error");
            throw new IllegalStateException(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","TTS: ">(
                  var3 != null && var3.has("message") ? var3.get("message").getAsString() : snippet((String)response.body())
               )
            );
         }
      }
   }

   private static String readOpenAi(JsonObject root) {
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
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","API: ">(var2.get("message").getAsString())
            );
         } else {
            return null;
         }
      }
   }

   private static long number(JsonObject holder, String key) {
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
   }
}
