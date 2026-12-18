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
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import ru.bonfiemod.obf.A;
import ru.bonfiemod.obf.O;
import ru.bonfiemod.obf.z;

public final class P {
   static final String FILE_NAME = "bonfie_ai_players.json";
   public static final int MAX_KEY_CHARS = 200;
   public static final int MAX_FALLBACK_KEYS = 4;
   static volatile boolean loaded;
   static final Map<UUID, O> ENTRIES = new ConcurrentHashMap<>();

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

   static void ensureLoaded() {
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

   static O mutable(UUID playerId) {
      ensureLoaded();
      return ENTRIES.computeIfAbsent(playerId, k -> new O());
   }

   static void cleanup(UUID playerId, O e) {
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

   P() {
   }

   static void save() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("_comment", "\u041b\u0418\u0427\u041d\u042b\u0415 \u043a\u043b\u044e\u0447\u0438 \u0418\u0418 \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u044d\u0442\u043e\u0433\u043e \u0441\u0435\u0440\u0432\u0435\u0440\u0430. \u042d\u0442\u043e \u0421\u0415\u041a\u0420\u0415\u0422\u042b \u0438 \u043d\u0435 \u0442\u043e\u043b\u044c\u043a\u043e \u0432\u0430\u0448\u0438: \u043d\u0435 \u0432\u044b\u043a\u043b\u0430\u0434\u044b\u0432\u0430\u0439\u0442\u0435 \u044d\u0442\u043e\u0442 \u0444\u0430\u0439\u043b \u0438 \u043d\u0435 \u043f\u0440\u0438\u043a\u043b\u0430\u0434\u044b\u0432\u0430\u0439\u0442\u0435 \u0435\u0433\u043e \u043a \u043e\u0442\u0447\u0451\u0442\u0430\u043c \u043e\u0431 \u043e\u0448\u0438\u0431\u043a\u0430\u0445. \u0412\u043f\u0438\u0441\u044b\u0432\u0430\u044e\u0442\u0441\u044f \u0432 \u0438\u0433\u0440\u0435: \u043c\u0435\u043d\u044e \u0434\u0435\u0432\u0443\u0448\u043a\u0438 -> \u00ab\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0418\u0418\u00bb. \u041e\u0431\u0449\u0438\u0439 \u043a\u043b\u044e\u0447 \u0441\u0435\u0440\u0432\u0435\u0440\u0430 \u043b\u0435\u0436\u0438\u0442 \u043e\u0442\u0434\u0435\u043b\u044c\u043d\u043e, \u0432 bonfie_ai.json, \u0438 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0435\u0442\u0441\u044f \u0442\u0435\u043c\u0438, \u043a\u0442\u043e \u0441\u0432\u043e\u0435\u0433\u043e \u043d\u0435 \u0432\u043f\u0438\u0441\u0430\u043b.");
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<UUID, O> entry : ENTRIES.entrySet()) {
            O o = entry.getValue();
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("provider", o.provider.name().toLowerCase(Locale.ROOT));
            jsonObject3.addProperty("api_key", o.apiKey);
            jsonObject3.addProperty("voice_key", o.voiceKey);
            jsonObject3.addProperty("model", o.model);
            jsonObject3.addProperty("endpoint", o.endpoint);
            jsonObject3.addProperty("temperature", (Number)o.temperature);
            jsonObject3.addProperty("auto_failover", Boolean.valueOf(o.autoFailover));
            jsonObject3.addProperty("use_free_models", Boolean.valueOf(o.useFreeModels));
            jsonObject3.addProperty("mail_letters", Boolean.valueOf(o.mailLetters));
            JsonArray jsonArray = new JsonArray();
            o.fallbackKeys.forEach(arg_0 -> ((JsonArray)jsonArray).add(arg_0));
            jsonObject3.add("fallback_keys", (JsonElement)jsonArray);
            jsonObject2.add(entry.getKey().toString(), (JsonElement)jsonObject3);
        }
        jsonObject.add("players", (JsonElement)jsonObject2);
        try {
            Path path = P.path();
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Files.writeString(path, (CharSequence)new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject), StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException iOException) {
            System.err.println((String)((Object)("[Bonfie] Не удалось записать личные ключи ИИ: " + ((IOException)iOException))));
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

   static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_ai_players.json");
   }

   public static List<A> chain(UUID playerId, double fallbackTemperature) {
      O var3 = get(playerId);
      if (var3 == null) {
         return List.of();
      } else {
         ArrayList<A> var4 = new ArrayList();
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

   static void load() {
        Path path = P.path();
        if (!Files.exists(path, new LinkOption[0])) {
            return;
        }
        try {
            JsonObject jsonObject = JsonParser.parseString((String)Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject();
            if (!jsonObject.has("players")) {
                return;
            }
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("players");
            for (String string : jsonObject2.keySet()) {
                UUID uUID;
                try {
                    uUID = UUID.fromString(string);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    continue;
                }
                JsonObject jsonObject3 = jsonObject2.getAsJsonObject(string);
                O o = new O();
                if (jsonObject3.has("provider")) {
                    o.provider = AiProvider.parse(jsonObject3.get("provider").getAsString());
                }
                if (jsonObject3.has("api_key")) {
                    o.apiKey = jsonObject3.get("api_key").getAsString().trim();
                }
                if (jsonObject3.has("voice_key")) {
                    o.voiceKey = jsonObject3.get("voice_key").getAsString().trim();
                }
                if (jsonObject3.has("model")) {
                    o.model = jsonObject3.get("model").getAsString().trim();
                }
                if (jsonObject3.has("endpoint")) {
                    o.endpoint = jsonObject3.get("endpoint").getAsString().trim();
                }
                if (jsonObject3.has("temperature")) {
                    double d = jsonObject3.get("temperature").getAsDouble();
                    double d2 = o.temperature = d < 0.0 ? -1.0 : Math.min(2.0, d);
                }
                if (jsonObject3.has("auto_failover")) {
                    o.autoFailover = jsonObject3.get("auto_failover").getAsBoolean();
                }
                if (jsonObject3.has("use_free_models")) {
                    o.useFreeModels = jsonObject3.get("use_free_models").getAsBoolean();
                }
                if (jsonObject3.has("mail_letters")) {
                    o.mailLetters = jsonObject3.get("mail_letters").getAsBoolean();
                }
                if (jsonObject3.has("fallback_keys")) {
                    for (JsonElement jsonElement : jsonObject3.getAsJsonArray("fallback_keys")) {
                        if (o.fallbackKeys.size() >= 4) break;
                        o.fallbackKeys.add(jsonElement.getAsString().trim());
                    }
                }
                if (o.isBlank()) continue;
                ENTRIES.put(uUID, o);
            }
        }
        catch (Exception exception) {
            System.err.println((String)((Object)("[Bonfie] Не удалось прочитать " + ((Path)path) + ": " + ((Exception)exception) + " — личные ключи ИИ на этот запуск недоступны.")));
        }
    }

   public static void setEndpoint(UUID playerId, String endpoint) {
      O var2 = mutable(playerId);
      var2.endpoint = endpoint == null ? "" : endpoint.trim();
      cleanup(playerId, var2);
   }
}
