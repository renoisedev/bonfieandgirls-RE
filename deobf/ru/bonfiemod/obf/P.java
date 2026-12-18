package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.loader.api.FabricLoader;
import ru.bonfiemod.ai.AiProvider;

public final class P {
   private static final String FILE_NAME = "bonfie_ai_players.json";
   public static final int MAX_KEY_CHARS = 200;
   public static final int MAX_FALLBACK_KEYS = 4;
   private static volatile boolean loaded;
   private static final Map<UUID, O> ENTRIES = new ConcurrentHashMap<>();

   public static void addFallbackKey(UUID playerId, String rawKey) {
      String var2 = rawKey == null ? "" : rawKey.trim();
      if (!var2.isBlank()) {
         O var3 = mutable(playerId);
         if (!var3.fallbackKeys.contains(var2) && !var2.equals(var3.apiKey)) {
            if (var3.fallbackKeys.size() < 4) {
               var3.fallbackKeys.add(var2);
               cleanup(playerId, var3);
            }
         }
      }
   }

   public static void setKey(UUID playerId, String rawKey) {
      O var2 = mutable(playerId);
      String var3 = rawKey == null ? "" : rawKey.trim();
      AiProvider var4 = AiProvider.detect(var3, var2.provider);
      if (var4 != var2.provider) {
         var2.provider = var4;
         var2.endpoint = "";
         var2.model = "";
      }

      var2.apiKey = var3;
      cleanup(playerId, var2);
   }

   public static void setModel(UUID playerId, String model) {
      O var2 = mutable(playerId);
      var2.model = model == null ? "" : model.trim();
      cleanup(playerId, var2);
   }

   public static A voiceCredentials(UUID playerId) {
      O var1 = ENTRIES.get(playerId);
      if (var1 != null && !var1.voiceKey.isBlank()) {
         AiProvider var2 = AiProvider.detect(var1.voiceKey, AiProvider.GEMINI);
         return new A(z.PLAYER, var2, "", "", var1.voiceKey);
      } else {
         return A.NONE;
      }
   }

   private static void ensureLoaded() {
      if (!loaded) {
         synchronized (P.class) {
            if (!loaded) {
               load();
               loaded = true;
            }
         }
      }
   }

   public static boolean isMailLetters(UUID playerId) {
      ensureLoaded();
      O var1 = ENTRIES.get(playerId);
      return var1 == null || var1.mailLetters;
   }

   private static O mutable(UUID playerId) {
      ensureLoaded();
      return ENTRIES.computeIfAbsent(playerId, k -> new O());
   }

   private static void cleanup(UUID playerId, O e) {
      if (e.isBlank()) {
         ENTRIES.remove(playerId);
      }

      save();
   }

   public static void setAutoFailover(UUID playerId, boolean value) {
      O var2 = mutable(playerId);
      var2.autoFailover = value;
      cleanup(playerId, var2);
   }

   public static O get(UUID playerId) {
      ensureLoaded();
      O var1 = ENTRIES.get(playerId);
      return var1 != null && !var1.isConnectionBlank() ? var1 : null;
   }

   public static void clearFallbackKeys(UUID playerId) {
      O var1 = mutable(playerId);
      var1.fallbackKeys.clear();
      cleanup(playerId, var1);
   }

   public static void setTemperature(UUID playerId, double value) {
      O var3 = mutable(playerId);
      var3.temperature = value < 0.0 ? -1.0 : Math.min(2.0, value);
      cleanup(playerId, var3);
   }

   private P() {
   }

   private static void save() {
      JsonObject var0 = new JsonObject();
      var0.addProperty(
         "_comment",
         "ЛИЧНЫЕ ключи ИИ игроков этого сервера. Это СЕКРЕТЫ и не только ваши: не выкладывайте этот файл и не прикладывайте его к отчётам об ошибках. Вписываются в игре: меню девушки -> «Настройки ИИ». Общий ключ сервера лежит отдельно, в bonfie_ai.json, и используется теми, кто своего не вписал."
      );
      JsonObject var1 = new JsonObject();

      for (Entry var3 : ENTRIES.entrySet()) {
         O var4 = (O)var3.getValue();
         JsonObject var5 = new JsonObject();
         var5.addProperty("provider", var4.provider.name().toLowerCase(Locale.ROOT));
         var5.addProperty("api_key", var4.apiKey);
         var5.addProperty("voice_key", var4.voiceKey);
         var5.addProperty("model", var4.model);
         var5.addProperty("endpoint", var4.endpoint);
         var5.addProperty("temperature", var4.temperature);
         var5.addProperty("auto_failover", var4.autoFailover);
         var5.addProperty("use_free_models", var4.useFreeModels);
         var5.addProperty("mail_letters", var4.mailLetters);
         JsonArray var6 = new JsonArray();
         var4.fallbackKeys.forEach(var6::add);
         var5.add("fallback_keys", var6);
         var1.add(((UUID)var3.getKey()).toString(), var5);
      }

      var0.add("players", var1);

      try {
         Path var8 = path();
         Files.createDirectories(var8.getParent());
         Files.writeString(var8, new GsonBuilder().setPrettyPrinting().create().toJson(var0), StandardCharsets.UTF_8);
      } catch (IOException var7) {
         System.err.println(var7 + "");
      }
   }

   public static void setProvider(UUID playerId, AiProvider provider) {
      O var2 = mutable(playerId);
      if (var2.provider != provider) {
         var2.provider = provider;
         var2.endpoint = "";
         var2.model = "";
         cleanup(playerId, var2);
      }
   }

   public static void setVoiceKey(UUID playerId, String rawKey) {
      O var2 = mutable(playerId);
      var2.voiceKey = rawKey == null ? "" : rawKey.trim();
      cleanup(playerId, var2);
   }

   private static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_ai_players.json");
   }

   public static List<A> chain(UUID playerId, double fallbackTemperature) {
      O var3 = get(playerId);
      if (var3 == null) {
         return List.of();
      } else {
         ArrayList var4 = new ArrayList();
         A var5 = var3.credentials(fallbackTemperature);
         if (var5.isUsable()) {
            var4.add(var5);
         }

         if (!var3.autoFailover) {
            return var4;
         } else {
            double var6 = var3.temperature(fallbackTemperature);

            for (String var9 : var3.fallbackKeys) {
               AiProvider var10 = AiProvider.detect(var9, AiProvider.OPENROUTER);
               A var11 = new A(z.PLAYER, var10, "", "", var9, var6);
               if (var11.isUsable()) {
                  var4.add(var11);
               }
            }

            var4.sort((a, b) -> Boolean.compare(a.provider().isLocal(), b.provider().isLocal()));
            return var4;
         }
      }
   }

   public static void setMailLetters(UUID playerId, boolean value) {
      O var2 = mutable(playerId);
      var2.mailLetters = value;
      cleanup(playerId, var2);
   }

   public static A credentials(UUID playerId, double fallbackTemperature) {
      O var3 = get(playerId);
      return var3 == null ? A.NONE : var3.credentials(fallbackTemperature);
   }

   public static void setUseFreeModels(UUID playerId, boolean value) {
      O var2 = mutable(playerId);
      var2.useFreeModels = value;
      cleanup(playerId, var2);
   }

   private static void load() {
      Path var0 = path();
      if (Files.exists(var0)) {
         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.has("players")) {
               JsonObject var2 = var1.getAsJsonObject("players");
               Iterator var3 = var2.keySet().iterator();

               while (true) {
                  String var4;
                  UUID var5;
                  while (true) {
                     if (!var3.hasNext()) {
                        return;
                     }

                     var4 = (String)var3.next();

                     try {
                        var5 = UUID.fromString(var4);
                        break;
                     } catch (IllegalArgumentException var10) {
                     }
                  }

                  JsonObject var6 = var2.getAsJsonObject(var4);
                  O var7 = new O();
                  if (var6.has("provider")) {
                     var7.provider = AiProvider.parse(var6.get("provider").getAsString());
                  }

                  if (var6.has("api_key")) {
                     var7.apiKey = var6.get("api_key").getAsString().trim();
                  }

                  if (var6.has("voice_key")) {
                     var7.voiceKey = var6.get("voice_key").getAsString().trim();
                  }

                  if (var6.has("model")) {
                     var7.model = var6.get("model").getAsString().trim();
                  }

                  if (var6.has("endpoint")) {
                     var7.endpoint = var6.get("endpoint").getAsString().trim();
                  }

                  if (var6.has("temperature")) {
                     double var8 = var6.get("temperature").getAsDouble();
                     var7.temperature = var8 < 0.0 ? -1.0 : Math.min(2.0, var8);
                  }

                  if (var6.has("auto_failover")) {
                     var7.autoFailover = var6.get("auto_failover").getAsBoolean();
                  }

                  if (var6.has("use_free_models")) {
                     var7.useFreeModels = var6.get("use_free_models").getAsBoolean();
                  }

                  if (var6.has("mail_letters")) {
                     var7.mailLetters = var6.get("mail_letters").getAsBoolean();
                  }

                  if (var6.has("fallback_keys")) {
                     for (JsonElement var9 : var6.getAsJsonArray("fallback_keys")) {
                        if (var7.fallbackKeys.size() >= 4) {
                           break;
                        }

                        var7.fallbackKeys.add(var9.getAsString().trim());
                     }
                  }

                  if (!var7.isBlank()) {
                     ENTRIES.put(var5, var7);
                  }
               }
            }
         } catch (Exception var11) {
            System.err.println("" + var0 + var11);
         }
      }
   }

   public static void setEndpoint(UUID playerId, String endpoint) {
      O var2 = mutable(playerId);
      var2.endpoint = endpoint == null ? "" : endpoint.trim();
      cleanup(playerId, var2);
   }
}
