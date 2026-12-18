package ru.bonfiemod.obf;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;
import ru.bonfiemod.ai.AiProvider;
import com.google.gson.JsonElement;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import ru.bonfiemod.obf.A;
import ru.bonfiemod.obf.P;
import ru.bonfiemod.obf.ad;
import ru.bonfiemod.obf.z;

public final class u {
   double priceInputPerMillion;
   public static final byte AI_STATE_OWN = 4;
   boolean voiceReply;
   int timeoutSeconds;
   String model;
   double hearRange;
   int sharedGapSeconds;
   boolean typewriter;
   String voiceEngine;
   boolean eventLines;
   int focusSeconds;
   boolean sisterTalk;
   double temperature;
   String ttsModel;
   static u instance;
   public static final byte AI_STATE_OFF = 0;
   int historySize;
   String apiKey;
   static final int CURRENT_VERSION = 4;
   double priceOutputPerMillion;
   public static final byte AI_STATE_NO_SOURCE = 1;
   boolean initiative;
   int cooldownSeconds;
   boolean dayPlan;
   AiProvider provider;
   String vision;
   boolean enabled = ad.exists();
   boolean structuredActions;
   static final String FILE_NAME = "bonfie_ai.json";
   boolean useBundled;
   double lookRange;
   public static final byte AI_STATE_PERSONAL = 3;
   String endpoint;
   int voiceMaxChars;
   int maxReplyChars;
   public static final byte AI_STATE_SHARED = 2;
   String systemPrompt;
   int eventGapSeconds;
   boolean voiceOnlyGenerated;
   int fileVersion;

   public double getHearRange() {
      return this.hearRange;
   }

   public static u get() {
      if (instance == null) {
         load();
      }

      return instance;
   }

   public int getHistorySize() {
      return this.historySize;
   }

   public double getPriceOutputPerMillion() {
      return this.priceOutputPerMillion;
   }

   public boolean isVoiceOnlyGenerated() {
      return this.voiceOnlyGenerated;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isTypewriter() {
      return this.typewriter;
   }

   public int getCooldownSeconds() {
      return this.cooldownSeconds;
   }

   public boolean isDayPlan() {
      return this.dayPlan;
   }

   public void setVoiceReply(boolean value) {
      this.voiceReply = value;
   }

   public byte menuState() {
      return this.menuStateFor(null);
   }

   public A resolveVoiceFor(UUID playerId) {
      if (!this.enabled) {
         return A.NONE;
      } else {
         A var2 = this.resolveFor(playerId);
         boolean var3 = var2.source() == z.PLAYER || var2.source() == z.PERSONAL;
         if (var3 && var2.provider().supportsSpeech()) {
            return var2;
         } else {
            if (playerId != null) {
               A var4 = P.voiceCredentials(playerId);
               if (var4.isUsable() && var4.provider().supportsSpeech()) {
                  return var4;
               }
            }

            if (ad.voiceExists()) {
               return new A(z.BUNDLED, ad.VOICE_PROVIDER, "", "", "");
            } else {
               return var2.provider().supportsSpeech() ? var2 : A.NONE;
            }
         }
      }
   }

   public int getVoiceMaxChars() {
      return this.voiceMaxChars;
   }

   public void setApiKey(String value) {
      this.apiKey = value == null ? "" : value.trim();
   }

   public AiProvider getProvider() {
      return this.provider;
   }

   public boolean isSisterTalk() {
      return this.sisterTalk;
   }

   public static void load() {
        u u2 = new u();
        Path path = u.path();
        if (Files.exists(path, new LinkOption[0])) {
            try {
                String string = Files.readString(path, StandardCharsets.UTF_8);
                JsonObject jsonObject = JsonParser.parseString((String)string).getAsJsonObject();
                int n = u2.fileVersion = jsonObject.has("_version") ? jsonObject.get("_version").getAsInt() : 0;
                if (jsonObject.has("enabled")) {
                    u2.enabled = jsonObject.get("enabled").getAsBoolean();
                }
                if (jsonObject.has("provider")) {
                    u2.provider = AiProvider.parse(jsonObject.get("provider").getAsString());
                }
                if (jsonObject.has("api_key")) {
                    u2.apiKey = jsonObject.get("api_key").getAsString().trim();
                }
                if (jsonObject.has("use_bundled_key")) {
                    u2.useBundled = jsonObject.get("use_bundled_key").getAsBoolean();
                }
                if (jsonObject.has("model")) {
                    u2.model = jsonObject.get("model").getAsString().trim();
                }
                if (jsonObject.has("endpoint")) {
                    u2.endpoint = jsonObject.get("endpoint").getAsString().trim();
                }
                if (jsonObject.has("temperature")) {
                    u2.temperature = u.clamp(jsonObject.get("temperature").getAsDouble(), 0.0, 2.0);
                }
                if (jsonObject.has("custom_system_prompt")) {
                    u2.systemPrompt = jsonObject.get("custom_system_prompt").getAsString();
                }
                if (jsonObject.has("history_size")) {
                    u2.historySize = u.clamp(jsonObject.get("history_size").getAsInt(), 0, 40);
                }
                if (jsonObject.has("timeout_seconds")) {
                    u2.timeoutSeconds = u.clamp(jsonObject.get("timeout_seconds").getAsInt(), 3, 60);
                }
                if (jsonObject.has("max_reply_chars")) {
                    u2.maxReplyChars = u.clamp(jsonObject.get("max_reply_chars").getAsInt(), 40, 1000);
                }
                if (jsonObject.has("cooldown_seconds")) {
                    u2.cooldownSeconds = u.clamp(jsonObject.get("cooldown_seconds").getAsInt(), 0, 120);
                }
                if (jsonObject.has("shared_gap_seconds")) {
                    u2.sharedGapSeconds = u.clamp(jsonObject.get("shared_gap_seconds").getAsInt(), 0, 120);
                }
                if (jsonObject.has("hear_range")) {
                    u2.hearRange = u.clamp(jsonObject.get("hear_range").getAsDouble(), 1.0, 64.0);
                }
                if (jsonObject.has("look_range")) {
                    u2.lookRange = u.clamp(jsonObject.get("look_range").getAsDouble(), 1.0, 32.0);
                }
                if (jsonObject.has("focus_seconds")) {
                    u2.focusSeconds = u.clamp(jsonObject.get("focus_seconds").getAsInt(), 0, 600);
                }
                if (jsonObject.has("voice_reply")) {
                    u2.voiceReply = jsonObject.get("voice_reply").getAsBoolean();
                }
                if (jsonObject.has("voice_engine")) {
                    u2.voiceEngine = jsonObject.get("voice_engine").getAsString().trim();
                }
                if (jsonObject.has("tts_model")) {
                    u2.ttsModel = jsonObject.get("tts_model").getAsString().trim();
                }
                if (jsonObject.has("voice_max_chars")) {
                    u2.voiceMaxChars = u.clamp(jsonObject.get("voice_max_chars").getAsInt(), 40, 400);
                }
                if (jsonObject.has("voice_only_generated")) {
                    u2.voiceOnlyGenerated = jsonObject.get("voice_only_generated").getAsBoolean();
                }
                if (jsonObject.has("typewriter")) {
                    u2.typewriter = jsonObject.get("typewriter").getAsBoolean();
                }
                if (jsonObject.has("event_lines")) {
                    u2.eventLines = jsonObject.get("event_lines").getAsBoolean();
                }
                if (jsonObject.has("event_gap_seconds")) {
                    u2.eventGapSeconds = u.clamp(jsonObject.get("event_gap_seconds").getAsInt(), 1, 300);
                }
                if (jsonObject.has("structured_actions")) {
                    u2.structuredActions = jsonObject.get("structured_actions").getAsBoolean();
                }
                if (jsonObject.has("initiative")) {
                    u2.initiative = jsonObject.get("initiative").getAsBoolean();
                }
                if (jsonObject.has("day_plan")) {
                    u2.dayPlan = jsonObject.get("day_plan").getAsBoolean();
                }
                if (jsonObject.has("sister_talk")) {
                    u2.sisterTalk = jsonObject.get("sister_talk").getAsBoolean();
                }
                if (jsonObject.has("vision")) {
                    u2.vision = jsonObject.get("vision").getAsString().trim();
                }
                if (jsonObject.has("price_input_per_million")) {
                    u2.priceInputPerMillion = Math.max(0.0, jsonObject.get("price_input_per_million").getAsDouble());
                }
                if (jsonObject.has("price_output_per_million")) {
                    u2.priceOutputPerMillion = Math.max(0.0, jsonObject.get("price_output_per_million").getAsDouble());
                }
            }
            catch (Exception exception) {
                System.err.println((String)((Object)("[Bonfie] Не удалось прочитать " + ((Path)path) + ": " + ((Exception)exception) + " — свободный диалог выключен.")));
                u2 = new u();
            }
        }
        u2.migrate();
        instance = u2;
        u2.save();
        if (u2.enabled && !u2.isReady()) {
            System.out.println((String)((Object)("[Bonfie] Свободный диалог включён, но ключа нет. Вставьте свой: меню девушки -> «Настройки ИИ» -> «API-ключ» либо поле api_key в " + ((Path)u.path()) + " (ключ Gemini — aistudio.google.com).")));
        }
    }

   public String ttsEndpointUrl() {
      return this.ttsEndpointUrl(this.resolveVoice());
   }

   public String ttsModelName(AiProvider provider) {
      return this.ttsModel.isBlank() ? provider.getDefaultTtsModel() : this.ttsModel.trim();
   }

   public int getMaxReplyChars() {
      return this.maxReplyChars;
   }

   public boolean isStructuredActions() {
      return this.structuredActions;
   }

   u() {
      this.provider = AiProvider.GEMINI;
      this.apiKey = "";
      this.model = "";
      this.endpoint = "";
      this.temperature = 0.7;
      this.useBundled = true;
      this.systemPrompt = "";
      this.historySize = 8;
      this.timeoutSeconds = 12;
      this.maxReplyChars = 300;
      this.cooldownSeconds = 4;
      this.sharedGapSeconds = 5;
      this.hearRange = 24.0;
      this.lookRange = 5.0;
      this.focusSeconds = 60;
      this.voiceReply = true;
      this.voiceEngine = "cloud";
      this.ttsModel = "";
      this.voiceMaxChars = 300;
      this.voiceOnlyGenerated = true;
      this.typewriter = true;
      this.eventLines = false;
      this.eventGapSeconds = 6;
      this.structuredActions = true;
      this.initiative = true;
      this.dayPlan = true;
      this.sisterTalk = true;
      this.vision = "ask";
      this.fileVersion = 4;
   }

   public boolean isVisionEnabled() {
      return !"off".equalsIgnoreCase(this.vision);
   }

   public int getSharedGapSeconds() {
      return this.sharedGapSeconds;
   }

   public String getVoiceEngine() {
      return this.voiceEngine;
   }

   public boolean isReady() {
      return this.resolve().isUsable();
   }

   public boolean wantsVoice(boolean generated) {
      return this.enabled && this.voiceReply && (generated || !this.voiceOnlyGenerated);
   }

   public boolean isInitiative() {
      return this.initiative;
   }

   public A resolve() {
      if (!this.enabled) {
         return A.NONE;
      } else {
         AiProvider var1 = AiProvider.detect(this.apiKey, this.provider);
         boolean var2 = var1 != this.provider;
         A var3 = new A(z.PERSONAL, var1, var2 ? "" : this.endpoint, var2 ? "" : this.model, this.apiKey, this.temperature);
         A var4 = this.useBundled && ad.exists() ? new A(z.BUNDLED, ad.PROVIDER, "", "", "", this.temperature) : A.NONE;
         return choose(var3, var4);
      }
   }

   public void applyPersonalKey(String value) {
      this.setApiKey(value);
      this.enabled = this.hasPersonalKey() || ad.exists();
   }

   public static A choose(A personal, A bundled) {
      if (personal.isUsable()) {
         return personal;
      } else {
         return bundled.isUsable() ? bundled : A.NONE;
      }
   }

   public A resolveFor(UUID playerId) {
      if (!this.enabled) {
         return A.NONE;
      } else {
         if (playerId != null) {
            A var2 = P.credentials(playerId, this.temperature);
            if (var2.isUsable()) {
               return var2;
            }
         }

         return this.resolve();
      }
   }

   public String ttsEndpointUrl(A a) {
        String string;
        if (a.provider().usesSpeechEndpoint()) {
            return a.provider().getSpeechEndpoint();
        }
        if (a.provider() != AiProvider.GEMINI) {
            return a.endpointUrl();
        }
        String string2 = string = a.endpoint().isBlank() ? AiProvider.GEMINI.getDefaultEndpoint() : a.endpoint().trim();
        if (!string.endsWith("/")) {
            return string;
        }
        return (((String)string) + (this.ttsModelName(a.provider())) + ":generateContent");
    }

   void migrate() {
        if (this.fileVersion >= 4) {
            return;
        }
        int n = this.fileVersion;
        this.fileVersion = 4;
        if (this.temperature == 0.9) {
            this.temperature = 0.7;
            System.out.println((String)((Object)("[Bonfie] Живость ответа снижена до " + ((double)this.temperature) + ": на 0.9 лёгкая модель путала склонения. Вернуть — temperature: 0.9.")));
        }
        if (n >= 3) {
            return;
        }
        if ("gemini-2.5-flash-preview-tts".equals(this.ttsModel)) {
            this.ttsModel = "gemini-3.1-flash-tts-preview";
            System.out.println((String)((Object)("[Bonfie] Модель озвучки в конфиге не работает — перевожу на " + ((String)this.ttsModel) + ".")));
        }
        if (this.voiceMaxChars == 220) {
            this.voiceMaxChars = 300;
            System.out.println((String)((Object)("[Bonfie] Предел длины озвучки поднят до " + ((int)this.voiceMaxChars) + ": прежний обрезал часть реплик молча.")));
        }
        if ("local".equalsIgnoreCase(this.voiceEngine)) {
            this.voiceEngine = "cloud";
            System.out.println("[Bonfie] \u041e\u0437\u0432\u0443\u0447\u043a\u0430 \u0432\u043e\u0437\u0432\u0440\u0430\u0449\u0435\u043d\u0430 \u043d\u0430 \u043e\u0431\u043b\u0430\u0447\u043d\u0443\u044e: \u0441\u0438\u0441\u0442\u0435\u043c\u043d\u044b\u0439 \u0433\u043e\u043b\u043e\u0441 \u0437\u0432\u0443\u0447\u0438\u0442 \u043d\u0435\u0435\u0441\u0442\u0435\u0441\u0442\u0432\u0435\u043d\u043d\u043e. \u0412\u0435\u0440\u043d\u0443\u0442\u044c \u0435\u0433\u043e \u2014 voice_engine: local.");
        }
        if (!this.voiceOnlyGenerated) {
            this.voiceOnlyGenerated = true;
            System.out.println("[Bonfie] \u041e\u0437\u0432\u0443\u0447\u0438\u0432\u0430\u044e \u0442\u0435\u043f\u0435\u0440\u044c \u0442\u043e\u043b\u044c\u043a\u043e \u043e\u0442\u0432\u0435\u0442\u044b \u043d\u0430 \u0432\u043e\u043f\u0440\u043e\u0441\u044b: \u0443 \u0431\u0435\u0441\u043f\u043b\u0430\u0442\u043d\u043e\u0433\u043e \u0442\u0430\u0440\u0438\u0444\u0430 \u0432\u0441\u0435\u0433\u043e 10 \u0437\u0430\u043f\u0440\u043e\u0441\u043e\u0432 \u0441\u0438\u043d\u0442\u0435\u0437\u0430 \u0440\u0435\u0447\u0438 \u0432 \u0441\u0443\u0442\u043a\u0438. \u041e\u0437\u0432\u0443\u0447\u0438\u0432\u0430\u0442\u044c \u0432\u0441\u0451 \u043f\u043e\u0434\u0440\u044f\u0434 \u2014 voice_only_generated: false.");
        }
        if (this.eventLines) {
            this.eventLines = false;
            System.out.println("[Bonfie] \u0421\u043e\u0447\u0438\u043d\u0435\u043d\u0438\u0435 \u0440\u0435\u043f\u043b\u0438\u043a \u043d\u0430 \u0441\u043e\u0431\u044b\u0442\u0438\u044f \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u043e: \u043e\u043d\u043e \u0442\u0440\u0430\u0442\u0438\u043b\u043e \u043b\u0438\u043c\u0438\u0442, \u043d\u0443\u0436\u043d\u044b\u0439 \u043e\u0442\u0432\u0435\u0442\u0430\u043c \u0438\u0433\u0440\u043e\u043a\u0443 \u0438 \u043e\u0437\u0432\u0443\u0447\u043a\u0435. \u0412\u0435\u0440\u043d\u0443\u0442\u044c \u2014 event_lines: true \u0432 config/bonfie_ai.json.");
        }
        if (this.focusSeconds == 30) {
            this.focusSeconds = 60;
            System.out.println((String)((Object)("[Bonfie] Окно продолжения разговора поднято до " + ((int)this.focusSeconds) + " секунд: прежних тридцати не хватало дописать фразу.")));
        }
    }

   public boolean isLocalVoice() {
      return "local".equalsIgnoreCase(this.voiceEngine);
   }

   public int getTimeoutSeconds() {
      return this.timeoutSeconds;
   }

   public boolean isEventLines() {
      return this.eventLines;
   }

   public int getEventGapSeconds() {
      return this.eventGapSeconds;
   }

   public double getLookRange() {
      return this.lookRange;
   }

   public boolean wantsTypewriter(boolean directReply) {
      return this.enabled && this.typewriter && directReply;
   }

   public void setVoiceEngine(String value) {
      this.voiceEngine = "local".equalsIgnoreCase(value) ? "local" : "cloud";
   }

   public boolean isVisionAlways() {
      return "always".equalsIgnoreCase(this.vision);
   }

   public void enableForPlayerKey() {
      this.enabled = true;
   }

   public void save() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("_version", (Number)this.fileVersion);
        jsonObject.addProperty("_comment", "\u0421\u0432\u043e\u0431\u043e\u0434\u043d\u044b\u0439 \u0434\u0438\u0430\u043b\u043e\u0433 \u0411\u043e\u043d\u0444\u0438 \u0447\u0435\u0440\u0435\u0437 LLM. \u041c\u0435\u043d\u044e, \u0437\u0430\u0434\u0430\u0447\u0438 \u0438 \u0433\u043e\u0442\u043e\u0432\u044b\u0435 \u0434\u0438\u0430\u043b\u043e\u0433\u0438 \u043c\u043e\u0434\u0430 \u0440\u0430\u0431\u043e\u0442\u0430\u044e\u0442 \u0411\u0415\u0417 \u044d\u0442\u043e\u0433\u043e \u0444\u0430\u0439\u043b\u0430 \u0438 \u043e\u0442 \u043d\u0435\u0433\u043e \u043d\u0435 \u0437\u0430\u0432\u0438\u0441\u044f\u0442. \u041f\u0440\u0438 enabled=true \u0442\u0435\u043a\u0441\u0442, \u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u0432\u044b \u043f\u0438\u0448\u0435\u0442\u0435 \u0434\u0435\u0432\u0443\u0448\u043a\u0435, \u0443\u0445\u043e\u0434\u0438\u0442 \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440 \u0432\u044b\u0431\u0440\u0430\u043d\u043d\u043e\u0433\u043e \u043f\u0440\u043e\u0432\u0430\u0439\u0434\u0435\u0440\u0430 \u2014 \u0432\u044b\u043a\u043b\u044e\u0447\u0430\u0435\u0442\u0441\u044f \u0441\u0442\u0440\u043e\u043a\u043e\u0439 enabled: false.");
        jsonObject.addProperty("_comment_key", (String)((Object)(((String)(ad.exists() ? "api_key \u2014 \u0412\u0410\u0428 \u041b\u0418\u0427\u041d\u042b\u0419 \u043a\u043b\u044e\u0447, \u043f\u043e\u043b\u0435 \u043d\u0435\u043e\u0431\u044f\u0437\u0430\u0442\u0435\u043b\u044c\u043d\u043e\u0435: \u043e\u0441\u0442\u0430\u0432\u044c\u0442\u0435 \u043f\u0443\u0441\u0442\u044b\u043c, \u0438 \u043c\u043e\u0434 \u0432\u043e\u0437\u044c\u043c\u0451\u0442 \u043e\u0431\u0449\u0438\u0439 \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a. \u0412\u043f\u0438\u0441\u0430\u043b\u0438 \u0441\u0432\u043e\u0439 \u2014 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0435\u0442\u0441\u044f \u043e\u043d, \u043b\u0438\u043c\u0438\u0442\u044b \u0431\u0443\u0434\u0443\u0442 \u0432\u0430\u0448\u0438. " : "api_key \u2014 \u0412\u0410\u0428 \u043a\u043b\u044e\u0447, \u0438 \u0431\u0435\u0437 \u043d\u0435\u0433\u043e \u0441\u0432\u043e\u0431\u043e\u0434\u043d\u044b\u0439 \u0434\u0438\u0430\u043b\u043e\u0433 \u043d\u0435 \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442: \u043e\u0431\u0449\u0435\u0433\u043e \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a\u0430 \u0432 \u044d\u0442\u043e\u0439 \u0441\u0431\u043e\u0440\u043a\u0435 \u043d\u0435\u0442. \u0412\u0441\u0442\u0430\u0432\u0438\u0442\u044c \u043c\u043e\u0436\u043d\u043e \u0438 \u0432 \u0438\u0433\u0440\u0435: \u043c\u0435\u043d\u044e \u0434\u0435\u0432\u0443\u0448\u043a\u0438 -> \u00ab\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0418\u0418\u00bb. ")) + "Это СЕКРЕТ: не выкладывайте этот файл. Ключи: Gemini — aistudio.google.com, Groq — console.groq.com.")));
        jsonObject.addProperty("_comment_shared", "use_bundled_key: \u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c\u0441\u044f \u043b\u0438 \u043e\u0431\u0449\u0438\u043c \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a\u043e\u043c \u043c\u043e\u0434\u0430, \u043a\u043e\u0433\u0434\u0430 \u0441\u0432\u043e\u0435\u0433\u043e \u043a\u043b\u044e\u0447\u0430 \u043d\u0435\u0442. false \u2014 \u0440\u0435\u043f\u043b\u0438\u043a\u0438 \u043d\u0438\u043a\u0443\u0434\u0430, \u043a\u0440\u043e\u043c\u0435 \u0432\u0430\u0448\u0435\u0433\u043e \u0430\u0434\u0440\u0435\u0441\u0430, \u043d\u0435 \u0443\u0445\u043e\u0434\u044f\u0442. shared_gap_seconds \u043e\u0433\u0440\u0430\u043d\u0438\u0447\u0438\u0432\u0430\u0435\u0442 \u0447\u0430\u0441\u0442\u043e\u0442\u0443 \u0422\u041e\u041b\u042c\u041a\u041e \u043d\u0430 \u043e\u0431\u0449\u0435\u043c \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a\u0435: \u043e\u043d \u043e\u0434\u0438\u043d \u043d\u0430 \u0432\u0441\u0435\u0445, \u0438 \u043b\u0438\u043c\u0438\u0442 \u0443 \u043d\u0435\u0433\u043e \u043e\u0431\u0449\u0438\u0439.");
        jsonObject.addProperty("_comment_provider", "provider: gemini | openrouter | groq | custom_endpoint. \u041e\u0431\u044b\u0447\u043d\u043e \u043f\u0440\u0430\u0432\u0438\u0442\u044c \u041d\u0415 \u041d\u0423\u0416\u041d\u041e: \u043f\u0440\u043e\u0432\u0430\u0439\u0434\u0435\u0440 \u0443\u0437\u043d\u0430\u0451\u0442\u0441\u044f \u043f\u043e \u0441\u0430\u043c\u043e\u043c\u0443 \u043a\u043b\u044e\u0447\u0443 (sk-or- = OpenRouter, gsk_ = Groq, AQ./AIza = Gemini). custom_endpoint \u2014 \u0441\u0432\u043e\u0439 OpenAI-\u0441\u043e\u0432\u043c\u0435\u0441\u0442\u0438\u043c\u044b\u0439 \u0430\u0434\u0440\u0435\u0441 (llama.cpp, Ollama).");
        jsonObject.addProperty("_comment_trigger", "\u041e\u043d\u0430 \u043e\u0442\u0432\u0435\u0447\u0430\u0435\u0442, \u0435\u0441\u043b\u0438 \u043d\u0430\u043f\u0438\u0441\u0430\u0442\u044c \u0432 \u0447\u0430\u0442 \u0435\u0451 \u0438\u043c\u044f (\"\u0411\u043e\u043d\u0444\u0438, ...\"), \u043b\u0438\u0431\u043e \u0441\u043c\u043e\u0442\u0440\u0435\u0442\u044c \u043d\u0430 \u043d\u0435\u0451 \u0432 \u0443\u043f\u043e\u0440, \u043b\u0438\u0431\u043e \u043f\u0440\u043e\u0434\u043e\u043b\u0436\u0430\u0442\u044c \u043d\u0430\u0447\u0430\u0442\u044b\u0439 \u0440\u0430\u0437\u0433\u043e\u0432\u043e\u0440.");
        jsonObject.addProperty("enabled", Boolean.valueOf(this.enabled));
        jsonObject.addProperty("provider", this.provider.name().toLowerCase(Locale.ROOT));
        jsonObject.addProperty("api_key", this.apiKey);
        jsonObject.addProperty("use_bundled_key", Boolean.valueOf(this.useBundled));
        jsonObject.addProperty("model", this.model);
        jsonObject.addProperty("endpoint", this.endpoint);
        jsonObject.addProperty("_comment_temperature", "temperature (0..2) \u2014 \u00ab\u0436\u0438\u0432\u043e\u0441\u0442\u044c\u00bb \u043e\u0442\u0432\u0435\u0442\u0430. \u041d\u0438\u0436\u0435 0.5 \u043e\u043d\u0430 \u043d\u0430\u0447\u043d\u0451\u0442 \u043f\u043e\u0432\u0442\u043e\u0440\u044f\u0442\u044c\u0441\u044f \u0441\u043b\u043e\u0432\u043e \u0432 \u0441\u043b\u043e\u0432\u043e, \u0432\u044b\u0448\u0435 1.2 \u2014 \u0442\u0435\u0440\u044f\u0442\u044c \u043d\u0438\u0442\u044c. \u042d\u0442\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u043f\u043e \u0443\u043c\u043e\u043b\u0447\u0430\u043d\u0438\u044e \u0434\u043b\u044f \u0432\u0441\u0435\u0433\u043e \u0441\u0435\u0440\u0432\u0435\u0440\u0430; \u043a\u0430\u0436\u0434\u044b\u0439 \u0438\u0433\u0440\u043e\u043a \u043c\u043e\u0436\u0435\u0442 \u0437\u0430\u0434\u0430\u0442\u044c \u0441\u0432\u043e\u0451 \u0432 \u043c\u0435\u043d\u044e \u0434\u0435\u0432\u0443\u0448\u043a\u0438 -> \u00ab\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0418\u0418\u00bb.");
        jsonObject.addProperty("temperature", (Number)this.temperature);
        jsonObject.addProperty("custom_system_prompt", this.systemPrompt);
        jsonObject.addProperty("history_size", (Number)this.historySize);
        jsonObject.addProperty("timeout_seconds", (Number)this.timeoutSeconds);
        jsonObject.addProperty("max_reply_chars", (Number)this.maxReplyChars);
        jsonObject.addProperty("cooldown_seconds", (Number)this.cooldownSeconds);
        jsonObject.addProperty("shared_gap_seconds", (Number)this.sharedGapSeconds);
        jsonObject.addProperty("hear_range", (Number)this.hearRange);
        jsonObject.addProperty("look_range", (Number)this.lookRange);
        jsonObject.addProperty("focus_seconds", (Number)this.focusSeconds);
        jsonObject.addProperty("_comment_voice", "\u042d\u041a\u0421\u041f\u0415\u0420\u0418\u041c\u0415\u041d\u0422. voice_reply \u2014 \u043e\u0442\u0432\u0435\u0447\u0430\u0442\u044c \u0433\u043e\u043b\u043e\u0441\u043e\u043c (\u043d\u0443\u0436\u0435\u043d \u043a\u043b\u044e\u0447 Gemini). \u042d\u0442\u043e \u0412\u0422\u041e\u0420\u041e\u0419 \u0437\u0430\u043f\u0440\u043e\u0441 \u043d\u0430 \u043a\u0430\u0436\u0434\u0443\u044e \u0440\u0435\u043f\u043b\u0438\u043a\u0443, \u0442\u043e \u0435\u0441\u0442\u044c \u0432\u0434\u0432\u043e\u0435 \u0431\u043e\u043b\u044c\u0448\u0435 \u0440\u0430\u0441\u0445\u043e\u0434\u0430 \u0438 \u0434\u043e\u043b\u044c\u0448\u0435 \u043e\u0442\u0432\u0435\u0442; \u0437\u0432\u0443\u043a \u0438\u0434\u0451\u0442 \u043c\u0438\u043c\u043e \u0433\u0440\u043e\u043c\u043a\u043e\u0441\u0442\u0438 Minecraft. \u0413\u043e\u043b\u043e\u0441 \u0432 \u0447\u0430\u0442 (\u043a\u043b\u0430\u0432\u0438\u0448\u0430) \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 \u0438 \u0431\u0435\u0437 \u044d\u0442\u043e\u0433\u043e.");
        jsonObject.addProperty("voice_reply", Boolean.valueOf(this.voiceReply));
        jsonObject.addProperty("_comment_engine", "voice_engine: cloud \u2014 \u0447\u0435\u0440\u0435\u0437 API (\u0436\u0438\u0432\u043e\u0439 \u0433\u043e\u043b\u043e\u0441, \u043d\u043e \u0431\u0435\u0441\u043f\u043b\u0430\u0442\u043d\u044b\u0439 \u0442\u0430\u0440\u0438\u0444 \u0434\u0430\u0451\u0442 \u0432\u0441\u0435\u0433\u043e 10 \u0437\u0430\u043f\u0440\u043e\u0441\u043e\u0432 \u0441\u0438\u043d\u0442\u0435\u0437\u0430 \u0412 \u0421\u0423\u0422\u041a\u0418); local \u2014 \u043d\u0430 \u043c\u0430\u0448\u0438\u043d\u0435 \u0438\u0433\u0440\u043e\u043a\u0430: \u0431\u0435\u0441\u043f\u043b\u0430\u0442\u043d\u043e, \u043c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e \u0438 \u0431\u0435\u0437 \u043b\u0438\u043c\u0438\u0442\u0430. \u0427\u0435\u043c \u0438\u043c\u0435\u043d\u043d\u043e \u0441\u0438\u043d\u0442\u0435\u0437\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0443 \u0441\u0435\u0431\u044f, \u043a\u0430\u0436\u0434\u044b\u0439 \u0438\u0433\u0440\u043e\u043a \u0440\u0435\u0448\u0430\u0435\u0442 \u0441\u0430\u043c \u0438 \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440 \u044d\u0442\u043e \u043d\u0435 \u0435\u0434\u0435\u0442: \u0437\u0430\u0434\u0430\u043d \u043f\u0443\u0442\u044c \u043a Piper (piper_path \u0432 config/bonfie_client.json) \u2014 \u0433\u043e\u0432\u043e\u0440\u0438\u0442 \u043d\u0435\u0439\u0440\u043e\u0441\u0435\u0442\u044c, \u043d\u0435 \u0437\u0430\u0434\u0430\u043d \u2014 \u0433\u043e\u043b\u043e\u0441 Windows.");
        jsonObject.addProperty("voice_engine", this.voiceEngine);
        jsonObject.addProperty("tts_model", this.ttsModel);
        jsonObject.addProperty("voice_max_chars", (Number)this.voiceMaxChars);
        jsonObject.addProperty("_comment_voice_scope", "voice_only_generated=false \u2014 \u043e\u0437\u0432\u0443\u0447\u0438\u0432\u0430\u044e\u0442\u0441\u044f \u0412\u0421\u0415 \u0435\u0451 \u0440\u0435\u043f\u043b\u0438\u043a\u0438, \u0432\u043a\u043b\u044e\u0447\u0430\u044f \u0437\u0430\u0433\u043e\u0442\u043e\u0432\u043b\u0435\u043d\u043d\u044b\u0435. true \u2014 \u0442\u043e\u043b\u044c\u043a\u043e \u0441\u043e\u0447\u0438\u043d\u0451\u043d\u043d\u044b\u0435 \u0418\u0418: \u0437\u0430\u043f\u0440\u043e\u0441\u043e\u0432 \u0432\u0447\u0435\u0442\u0432\u0435\u0440\u043e \u043c\u0435\u043d\u044c\u0448\u0435, \u043d\u043e \u0434\u0435\u0432\u0443\u0448\u043a\u0438, \u0436\u0438\u0432\u0443\u0449\u0438\u0435 \u043d\u0430 \u0441\u043e\u0431\u044b\u0442\u0438\u044f\u0445, \u0431\u0443\u0434\u0443\u0442 \u043c\u043e\u043b\u0447\u0430\u0442\u044c \u0447\u0430\u0449\u0435, \u043f\u043e\u0442\u043e\u043c\u0443 \u0447\u0442\u043e \u043f\u0440\u0438 \u0438\u0441\u0447\u0435\u0440\u043f\u0430\u043d\u043d\u043e\u043c \u043b\u0438\u043c\u0438\u0442\u0435 \u043e\u043d\u0438 \u0433\u043e\u0432\u043e\u0440\u044f\u0442 \u0437\u0430\u0433\u043e\u0442\u043e\u0432\u043a\u0430\u043c\u0438.");
        jsonObject.addProperty("voice_only_generated", Boolean.valueOf(this.voiceOnlyGenerated));
        jsonObject.addProperty("_comment_typewriter", "typewriter \u2014 \u043f\u0435\u0447\u0430\u0442\u0430\u0442\u044c \u043e\u0442\u0432\u0435\u0442 \u0418\u0418 \u043f\u043e \u0441\u043b\u043e\u0432\u0430\u043c (\u0442\u043e\u043b\u044c\u043a\u043e \u0435\u0433\u043e; \u0437\u0430\u0433\u043e\u0442\u043e\u0432\u043b\u0435\u043d\u043d\u044b\u0435 \u0440\u0435\u043f\u043b\u0438\u043a\u0438 \u043c\u043e\u0434\u0430 \u0432\u044b\u0432\u043e\u0434\u044f\u0442\u0441\u044f \u0441\u0440\u0430\u0437\u0443, \u043a\u0430\u043a \u0438 \u0440\u0430\u043d\u044c\u0448\u0435). \u041f\u0440\u0438 \u0432\u043a\u043b\u044e\u0447\u0451\u043d\u043d\u043e\u0439 \u043e\u0437\u0432\u0443\u0447\u043a\u0435 \u043f\u0435\u0447\u0430\u0442\u044c \u0436\u0434\u0451\u0442 \u043f\u0435\u0440\u0432\u043e\u0433\u043e \u0437\u0432\u0443\u043a\u0430, \u0447\u0442\u043e\u0431\u044b \u0441\u043b\u043e\u0432\u0430 \u0438 \u0433\u043e\u043b\u043e\u0441 \u0448\u043b\u0438 \u0432\u043c\u0435\u0441\u0442\u0435.");
        jsonObject.addProperty("typewriter", Boolean.valueOf(this.typewriter));
        jsonObject.addProperty("_comment_events", "event_lines \u2014 \u0441\u043e\u0447\u0438\u043d\u044f\u0442\u044c \u0440\u0435\u043f\u043b\u0438\u043a\u0438 \u043d\u0430 \u0441\u043e\u0431\u044b\u0442\u0438\u044f (\u0435\u0434\u0430, \u0441\u043d\u0430\u0440\u044f\u0436\u0435\u043d\u0438\u0435, \u0431\u0438\u043e\u043c, \u043f\u043e\u0433\u043e\u0434\u0430, \u043d\u0430\u0445\u043e\u0434\u043a\u0438) \u0432\u043c\u0435\u0441\u0442\u043e \u0437\u0430\u0433\u043e\u0442\u043e\u0432\u043b\u0435\u043d\u043d\u044b\u0445 \u0444\u0440\u0430\u0437. \u041f\u0440\u0438 \u043b\u044e\u0431\u043e\u0439 \u043e\u0448\u0438\u0431\u043a\u0435 \u0438\u043b\u0438 \u0438\u0441\u0447\u0435\u0440\u043f\u0430\u043d\u043d\u043e\u043c \u043b\u0438\u043c\u0438\u0442\u0435 \u043e\u043d\u0430 \u0421\u0420\u0410\u0417\u0423 \u0433\u043e\u0432\u043e\u0440\u0438\u0442 \u0437\u0430\u0433\u043e\u0442\u043e\u0432\u043a\u043e\u0439, \u0430 \u043c\u043e\u0434 \u043c\u0438\u043d\u0443\u0442\u0443 \u043d\u0435 \u0442\u0440\u043e\u0433\u0430\u0435\u0442 API. event_gap_seconds \u2014 \u043f\u0440\u043e\u043c\u0435\u0436\u0443\u0442\u043e\u043a \u043c\u0435\u0436\u0434\u0443 \u0442\u0430\u043a\u0438\u043c\u0438 \u0437\u0430\u043f\u0440\u043e\u0441\u0430\u043c\u0438 \u0443 \u0432\u0441\u0435\u0445 \u0434\u0435\u0432\u0443\u0448\u0435\u043a \u0432\u043c\u0435\u0441\u0442\u0435; \u043f\u0440\u044f\u043c\u043e\u0433\u043e \u0440\u0430\u0437\u0433\u043e\u0432\u043e\u0440\u0430 \u043e\u043d \u043d\u0435 \u043a\u0430\u0441\u0430\u0435\u0442\u0441\u044f.");
        jsonObject.addProperty("event_lines", Boolean.valueOf(this.eventLines));
        jsonObject.addProperty("event_gap_seconds", (Number)this.eventGapSeconds);
        jsonObject.addProperty("_comment_actions", "structured_actions \u2014 \u0434\u0435\u0432\u0443\u0448\u043a\u0430 \u043d\u0435 \u0442\u043e\u043b\u044c\u043a\u043e \u043e\u0442\u0432\u0435\u0447\u0430\u0435\u0442, \u043d\u043e \u0438 \u0414\u0415\u0419\u0421\u0422\u0412\u0423\u0415\u0422 \u043f\u043e \u043f\u0440\u043e\u0441\u044c\u0431\u0435 \u0441\u043b\u043e\u0432\u0430\u043c\u0438: \u043e\u0431\u043d\u0438\u043c\u0430\u0435\u0442, \u0433\u043b\u0430\u0434\u0438\u0442, \u0443\u0445\u043e\u0434\u0438\u0442 \u0440\u0430\u0431\u043e\u0442\u0430\u0442\u044c. \u041c\u043e\u0434\u0435\u043b\u044c \u0432\u043e\u0437\u0432\u0440\u0430\u0449\u0430\u0435\u0442 \u043e\u0431\u044a\u0435\u043a\u0442 \u00ab\u0440\u0435\u043f\u043b\u0438\u043a\u0430 + \u043a\u043e\u043c\u0430\u043d\u0434\u044b\u00bb, \u043a\u043e\u043c\u0430\u043d\u0434\u044b \u0438\u0441\u043f\u043e\u043b\u043d\u044f\u0435\u0442 \u043c\u043e\u0434 (\u0442\u043e\u043b\u044c\u043a\u043e \u0438\u0437 \u0441\u0432\u043e\u0435\u0433\u043e \u0441\u043f\u0438\u0441\u043a\u0430, \u043d\u0435 \u0431\u043e\u043b\u044c\u0448\u0435 \u0434\u0432\u0443\u0445 \u0437\u0430 \u043e\u0442\u0432\u0435\u0442). false \u2014 \u043f\u0440\u0435\u0436\u043d\u0435\u0435 \u043f\u043e\u0432\u0435\u0434\u0435\u043d\u0438\u0435: \u0437\u0430\u043d\u044f\u0442\u0438\u0435 \u043e\u043d\u0430 \u043b\u0438\u0448\u044c \u043f\u0440\u0435\u0434\u043b\u0430\u0433\u0430\u0435\u0442, \u0430 \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0430\u0435\u0442 \u0435\u0433\u043e \u043e\u043a\u043d\u043e \u00ab\u0434\u0430/\u043d\u0435\u0442\u00bb.");
        jsonObject.addProperty("structured_actions", Boolean.valueOf(this.structuredActions));
        jsonObject.addProperty("_comment_initiative", "initiative \u2014 \u0434\u0435\u0432\u0443\u0448\u043a\u0430 \u0441\u0430\u043c\u0430 \u0440\u0430\u0437 \u0432 25-40 \u043c\u0438\u043d\u0443\u0442 \u043f\u0440\u0435\u0434\u043b\u0430\u0433\u0430\u0435\u0442 \u0447\u0442\u043e-\u043d\u0438\u0431\u0443\u0434\u044c \u043f\u043e \u043e\u0431\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0435 (\u0438 \u043c\u043e\u0436\u0435\u0442 \u043f\u0440\u043e\u043c\u043e\u043b\u0447\u0430\u0442\u044c, \u0435\u0441\u043b\u0438 \u043f\u043e\u0432\u043e\u0434\u0430 \u043d\u0435\u0442). \u0415\u0414\u0418\u041d\u0421\u0422\u0412\u0415\u041d\u041d\u0410\u042f \u043c\u0435\u0445\u0430\u043d\u0438\u043a\u0430, \u043a\u043e\u0442\u043e\u0440\u0430\u044f \u0442\u0440\u0430\u0442\u0438\u0442 \u0437\u0430\u043f\u0440\u043e\u0441\u044b \u0411\u0415\u0417 \u0432\u0430\u0448\u0435\u0433\u043e \u0443\u0447\u0430\u0441\u0442\u0438\u044f: \u043c\u043e\u043b\u0447\u0438\u0442\u0435 \u0432\u044b \u0438\u043b\u0438 \u043d\u0435\u0442, \u0440\u0430\u0437 \u0432 \u043f\u043e\u043b\u0447\u0430\u0441\u0430 \u0443\u0445\u043e\u0434\u0438\u0442 \u043e\u0434\u0438\u043d \u0437\u0430\u043f\u0440\u043e\u0441 \u043d\u0430 \u0434\u0435\u0432\u0443\u0448\u043a\u0443. \u041f\u043e\u0441\u043b\u0435 \u043b\u044e\u0431\u043e\u0433\u043e \u043e\u0442\u043a\u0430\u0437\u0430 \u0441\u0435\u0440\u0432\u0438\u0441\u0430 \u043e\u043d\u0430 \u043e\u0442\u0441\u0442\u0443\u043f\u0430\u0435\u0442 \u043d\u0430 \u043f\u044f\u0442\u044c \u043c\u0438\u043d\u0443\u0442.");
        jsonObject.addProperty("initiative", Boolean.valueOf(this.initiative));
        jsonObject.addProperty("_comment_day_plan", "day_plan \u2014 \u0443 \u0434\u0435\u0432\u0443\u0448\u043a\u0438 \u0441 \u0432\u043a\u043b\u044e\u0447\u0451\u043d\u043d\u044b\u043c \u00ab\u0441\u0432\u043e\u0438\u043c \u0443\u043c\u043e\u043c\u00bb \u0440\u0430\u0437 \u0432 \u0438\u0433\u0440\u043e\u0432\u043e\u0439 \u0434\u0435\u043d\u044c (20 \u043c\u0438\u043d\u0443\u0442) \u043c\u043e\u0434\u0435\u043b\u044c \u0432\u044b\u0431\u0438\u0440\u0430\u0435\u0442, \u0447\u0435\u043c \u043e\u043d\u0430 \u0437\u0430\u0439\u043c\u0451\u0442\u0441\u044f \u0441\u0435\u0433\u043e\u0434\u043d\u044f, \u0438 \u043e\u043d\u0430 \u043e\u0431\u044a\u044f\u0432\u043b\u044f\u0435\u0442 \u044d\u0442\u043e \u0441\u0432\u043e\u0438\u043c\u0438 \u0441\u043b\u043e\u0432\u0430\u043c\u0438. \u041e\u0434\u0438\u043d \u0437\u0430\u043f\u0440\u043e\u0441 \u0432 \u0438\u0433\u0440\u043e\u0432\u043e\u0439 \u0434\u0435\u043d\u044c \u043d\u0430 \u0442\u0430\u043a\u0443\u044e \u0434\u0435\u0432\u0443\u0448\u043a\u0443; \u0433\u0440\u0443\u0441\u0442\u044c, \u043d\u043e\u0447\u044c \u0438 \u0434\u043e\u0436\u0434\u044c \u043f\u043e-\u043f\u0440\u0435\u0436\u043d\u0435\u043c\u0443 \u0432\u0430\u0436\u043d\u0435\u0435 \u043f\u043b\u0430\u043d\u0430.");
        jsonObject.addProperty("day_plan", Boolean.valueOf(this.dayPlan));
        jsonObject.addProperty("_comment_sisters", "sister_talk \u2014 \u043a\u043e\u0433\u0434\u0430 \u0441 \u0432\u0430\u043c\u0438 \u0438\u0434\u0443\u0442 \u0434\u0432\u0435 \u0434\u0435\u0432\u0443\u0448\u043a\u0438 \u0438 \u0431\u043e\u043b\u044c\u0448\u0435, \u043e\u043d\u0438 \u0438\u043d\u043e\u0433\u0434\u0430 \u043f\u0435\u0440\u0435\u0433\u043e\u0432\u0430\u0440\u0438\u0432\u0430\u044e\u0442\u0441\u044f \u043c\u0435\u0436\u0434\u0443 \u0441\u043e\u0431\u043e\u0439 (\u043e\u0431\u0435 \u0440\u0435\u043f\u043b\u0438\u043a\u0438 \u043e\u0437\u0432\u0443\u0447\u0438\u0432\u0430\u044e\u0442\u0441\u044f). \u0421\u0440\u0430\u0431\u0430\u0442\u044b\u0432\u0430\u0435\u0442 \u043d\u0435 \u043a\u0430\u0436\u0434\u044b\u0439 \u0440\u0430\u0437 \u0438 \u043d\u0435 \u0447\u0430\u0449\u0435 \u043f\u043e\u043b\u0443\u0447\u0430\u0441\u0430. \u0422\u043e\u0436\u0435 \u0442\u0440\u0430\u0442\u0438\u0442 \u0437\u0430\u043f\u0440\u043e\u0441\u044b \u0431\u0435\u0437 \u0432\u0430\u0448\u0435\u0433\u043e \u0443\u0447\u0430\u0441\u0442\u0438\u044f.");
        jsonObject.addProperty("sister_talk", Boolean.valueOf(this.sisterTalk));
        jsonObject.addProperty("_comment_vision", "vision: off | ask | always \u2014 \u0432\u0438\u0434\u0438\u0442 \u043b\u0438 \u043e\u043d\u0430 \u0442\u043e \u0436\u0435, \u0447\u0442\u043e \u0438 \u0432\u044b. ask (\u043f\u043e \u0443\u043c\u043e\u043b\u0447\u0430\u043d\u0438\u044e) \u0448\u043b\u0451\u0442 \u043a\u0430\u0434\u0440, \u0442\u043e\u043b\u044c\u043a\u043e \u043a\u043e\u0433\u0434\u0430 \u0432\u043e\u043f\u0440\u043e\u0441 \u043f\u043e\u0445\u043e\u0436 \u043d\u0430 \u00ab\u043f\u043e\u0441\u043c\u043e\u0442\u0440\u0438 / \u043a\u0430\u043a \u0442\u0435\u0431\u0435 / \u043e\u0446\u0435\u043d\u0438\u00bb: \u043a\u0430\u0434\u0440 \u0432 \u043a\u0430\u0436\u0434\u043e\u043c \u0437\u0430\u043f\u0440\u043e\u0441\u0435 \u2014 \u044d\u0442\u043e \u043b\u0438\u0448\u043d\u0438\u0435 \u0442\u043e\u043a\u0435\u043d\u044b \u0432 \u043a\u0430\u0436\u0434\u043e\u043c \u0437\u0430\u043f\u0440\u043e\u0441\u0435. always \u2014 \u0432\u0438\u0434\u0438\u0442 \u0432\u0441\u0435\u0433\u0434\u0430, \u0434\u043e\u0440\u043e\u0436\u0435. \u0421\u043c\u043e\u0442\u0440\u0435\u0442\u044c \u043a\u0430\u0440\u0442\u0438\u043d\u043a\u0438 \u0443\u043c\u0435\u0435\u0442 Gemini \u0438 \u0447\u0430\u0441\u0442\u044c \u043c\u043e\u0434\u0435\u043b\u0435\u0439 OpenRouter.");
        jsonObject.addProperty("vision", this.vision);
        jsonObject.addProperty("_comment_price", "\u0426\u0435\u043d\u0430 \u043c\u043e\u0434\u0435\u043b\u0438 \u0432 \u0414\u041e\u041b\u041b\u0410\u0420\u0410\u0425 \u0417\u0410 \u041c\u0418\u041b\u041b\u0418\u041e\u041d \u0442\u043e\u043a\u0435\u043d\u043e\u0432 \u2014 \u0442\u043e\u043b\u044c\u043a\u043e \u0447\u0442\u043e\u0431\u044b \u043f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u0440\u0430\u0441\u0445\u043e\u0434 \u0432 \u00ab\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430\u0445\u00bb. \u041d\u043e\u043b\u044c \u0437\u043d\u0430\u0447\u0438\u0442 \u00ab\u043d\u0435 \u0437\u043d\u0430\u044e\u00bb: \u0442\u043e\u0433\u0434\u0430 \u043c\u043e\u0434 \u043f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0435\u0442 \u043d\u0435 \u0434\u0435\u043d\u044c\u0433\u0438, \u0430 \u0442\u043e\u043a\u0435\u043d\u044b \u2014 \u0432\u044b\u0434\u0443\u043c\u044b\u0432\u0430\u0442\u044c \u0446\u0435\u043d\u0443 \u043e\u043d \u043d\u0435 \u0441\u0442\u0430\u043d\u0435\u0442. OpenRouter \u0441\u043e\u043e\u0431\u0449\u0430\u0435\u0442 \u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c \u0441\u0430\u043c, \u0438 \u0434\u043b\u044f \u043d\u0435\u0433\u043e \u044d\u0442\u0438 \u043f\u043e\u043b\u044f \u043d\u0435 \u043d\u0443\u0436\u043d\u044b. \u041f\u0440\u0430\u0439\u0441 \u0441\u0432\u043e\u0435\u0439 \u043c\u043e\u0434\u0435\u043b\u0438 \u0441\u043c\u043e\u0442\u0440\u0438\u0442\u0435 \u0443 \u043f\u0440\u043e\u0432\u0430\u0439\u0434\u0435\u0440\u0430. \u0421\u0430\u043c \u0441\u0447\u0451\u0442\u0447\u0438\u043a \u043b\u0435\u0436\u0438\u0442 \u0432 bonfie_ai_spend.json; \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u0444\u0430\u0439\u043b = \u043e\u0431\u043d\u0443\u043b\u0438\u0442\u044c.");
        jsonObject.addProperty("price_input_per_million", (Number)this.priceInputPerMillion);
        jsonObject.addProperty("price_output_per_million", (Number)this.priceOutputPerMillion);
        try {
            Path path = u.path();
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Files.writeString(path, (CharSequence)new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject), StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException iOException) {
            System.err.println((String)((Object)("[Bonfie] Не удалось записать конфиг ИИ: " + ((IOException)iOException))));
        }
    }

   public double getTemperature() {
      return this.temperature;
   }

   public int getFocusSeconds() {
      return this.focusSeconds;
   }

   public byte menuStateFor(UUID playerId) {
      if (!this.enabled) {
         return 0;
      } else {
         A var2 = this.resolveFor(playerId);
         if (!var2.isUsable()) {
            return 1;
         } else {
            return switch (var2.source()) {
               case PLAYER -> 4;
               case BUNDLED -> 2;
               default -> 3;
            };
         }
      }
   }

   public void setVoiceOnlyGenerated(boolean value) {
      this.voiceOnlyGenerated = value;
   }

   static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_ai.json");
   }

   public double getPriceInputPerMillion() {
      return this.priceInputPerMillion;
   }

   static int clamp(int v, int lo, int hi) {
      return Math.max(lo, Math.min(hi, v));
   }

   public boolean isVoiceReply() {
      return this.voiceReply;
   }

   public String getSystemPrompt() {
      return this.systemPrompt;
   }

   public void setEventLines(boolean value) {
      this.eventLines = value;
   }

   public List<A> chainFor(UUID playerId) {
      ArrayList<A> var2 = new ArrayList();
      if (!this.enabled) {
         return var2;
      } else {
         if (playerId != null) {
            var2.addAll(P.chain(playerId, this.temperature));
         }

         A var3 = this.resolve();
         if (var3.isUsable()) {
            var2.add(var3);
         }

         ArrayList<A> var4 = new ArrayList();

         for (A var6 : var2) {
            boolean var7 = var4.stream().anyMatch(u -> u.apiKey().equals(var6.apiKey()) && u.endpointUrl().equals(var6.endpointUrl()));
            if (!var7) {
               var4.add(var6);
            }
         }

         return var4;
      }
   }

   public boolean hasPersonalKey() {
      return !this.apiKey.isBlank();
   }

   static double clamp(double v, double lo, double hi) {
      return Math.max(lo, Math.min(hi, v));
   }

   public A resolveVoice() {
      return this.resolveVoiceFor(null);
   }
}
