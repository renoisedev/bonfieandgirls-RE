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

public final class u {
   private double priceInputPerMillion;
   public static final byte AI_STATE_OWN = 4;
   private boolean voiceReply;
   private int timeoutSeconds;
   private String model;
   private double hearRange;
   private int sharedGapSeconds;
   private boolean typewriter;
   private String voiceEngine;
   private boolean eventLines;
   private int focusSeconds;
   private boolean sisterTalk;
   private double temperature;
   private String ttsModel;
   private static u instance;
   public static final byte AI_STATE_OFF = 0;
   private int historySize;
   private String apiKey;
   private static final int CURRENT_VERSION = 4;
   private double priceOutputPerMillion;
   public static final byte AI_STATE_NO_SOURCE = 1;
   private boolean initiative;
   private int cooldownSeconds;
   private boolean dayPlan;
   private AiProvider provider;
   private String vision;
   private boolean enabled = ad.exists();
   private boolean structuredActions;
   private static final String FILE_NAME = "bonfie_ai.json";
   private boolean useBundled;
   private double lookRange;
   public static final byte AI_STATE_PERSONAL = 3;
   private String endpoint;
   private int voiceMaxChars;
   private int maxReplyChars;
   public static final byte AI_STATE_SHARED = 2;
   private String systemPrompt;
   private int eventGapSeconds;
   private boolean voiceOnlyGenerated;
   private int fileVersion;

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
      u var0 = new u();
      Path var1 = path();
      if (Files.exists(var1)) {
         try {
            String var2 = Files.readString(var1, StandardCharsets.UTF_8);
            JsonObject var3 = JsonParser.parseString(var2).getAsJsonObject();
            var0.fileVersion = var3.has("_version") ? var3.get("_version").getAsInt() : 0;
            if (var3.has("enabled")) {
               var0.enabled = var3.get("enabled").getAsBoolean();
            }

            if (var3.has("provider")) {
               var0.provider = AiProvider.parse(var3.get("provider").getAsString());
            }

            if (var3.has("api_key")) {
               var0.apiKey = var3.get("api_key").getAsString().trim();
            }

            if (var3.has("use_bundled_key")) {
               var0.useBundled = var3.get("use_bundled_key").getAsBoolean();
            }

            if (var3.has("model")) {
               var0.model = var3.get("model").getAsString().trim();
            }

            if (var3.has("endpoint")) {
               var0.endpoint = var3.get("endpoint").getAsString().trim();
            }

            if (var3.has("temperature")) {
               var0.temperature = clamp(var3.get("temperature").getAsDouble(), 0.0, 2.0);
            }

            if (var3.has("custom_system_prompt")) {
               var0.systemPrompt = var3.get("custom_system_prompt").getAsString();
            }

            if (var3.has("history_size")) {
               var0.historySize = clamp(var3.get("history_size").getAsInt(), 0, 40);
            }

            if (var3.has("timeout_seconds")) {
               var0.timeoutSeconds = clamp(var3.get("timeout_seconds").getAsInt(), 3, 60);
            }

            if (var3.has("max_reply_chars")) {
               var0.maxReplyChars = clamp(var3.get("max_reply_chars").getAsInt(), 40, 1000);
            }

            if (var3.has("cooldown_seconds")) {
               var0.cooldownSeconds = clamp(var3.get("cooldown_seconds").getAsInt(), 0, 120);
            }

            if (var3.has("shared_gap_seconds")) {
               var0.sharedGapSeconds = clamp(var3.get("shared_gap_seconds").getAsInt(), 0, 120);
            }

            if (var3.has("hear_range")) {
               var0.hearRange = clamp(var3.get("hear_range").getAsDouble(), 1.0, 64.0);
            }

            if (var3.has("look_range")) {
               var0.lookRange = clamp(var3.get("look_range").getAsDouble(), 1.0, 32.0);
            }

            if (var3.has("focus_seconds")) {
               var0.focusSeconds = clamp(var3.get("focus_seconds").getAsInt(), 0, 600);
            }

            if (var3.has("voice_reply")) {
               var0.voiceReply = var3.get("voice_reply").getAsBoolean();
            }

            if (var3.has("voice_engine")) {
               var0.voiceEngine = var3.get("voice_engine").getAsString().trim();
            }

            if (var3.has("tts_model")) {
               var0.ttsModel = var3.get("tts_model").getAsString().trim();
            }

            if (var3.has("voice_max_chars")) {
               var0.voiceMaxChars = clamp(var3.get("voice_max_chars").getAsInt(), 40, 400);
            }

            if (var3.has("voice_only_generated")) {
               var0.voiceOnlyGenerated = var3.get("voice_only_generated").getAsBoolean();
            }

            if (var3.has("typewriter")) {
               var0.typewriter = var3.get("typewriter").getAsBoolean();
            }

            if (var3.has("event_lines")) {
               var0.eventLines = var3.get("event_lines").getAsBoolean();
            }

            if (var3.has("event_gap_seconds")) {
               var0.eventGapSeconds = clamp(var3.get("event_gap_seconds").getAsInt(), 1, 300);
            }

            if (var3.has("structured_actions")) {
               var0.structuredActions = var3.get("structured_actions").getAsBoolean();
            }

            if (var3.has("initiative")) {
               var0.initiative = var3.get("initiative").getAsBoolean();
            }

            if (var3.has("day_plan")) {
               var0.dayPlan = var3.get("day_plan").getAsBoolean();
            }

            if (var3.has("sister_talk")) {
               var0.sisterTalk = var3.get("sister_talk").getAsBoolean();
            }

            if (var3.has("vision")) {
               var0.vision = var3.get("vision").getAsString().trim();
            }

            if (var3.has("price_input_per_million")) {
               var0.priceInputPerMillion = Math.max(0.0, var3.get("price_input_per_million").getAsDouble());
            }

            if (var3.has("price_output_per_million")) {
               var0.priceOutputPerMillion = Math.max(0.0, var3.get("price_output_per_million").getAsDouble());
            }
         } catch (Exception var4) {
            System.err.println("" + var1 + var4);
            var0 = new u();
         }
      }

      var0.migrate();
      instance = var0;
      var0.save();
      if (var0.enabled && !var0.isReady()) {
         System.out.println(path() + "");
      }
   }

   public String ttsEndpointUrl() {
      return this.ttsEndpointUrl(this.resolveVoice());
   }

   public String ttsModelName(AiProvider provider) {
      return this.ttsModel.isBlank() ? providerx.getDefaultTtsModel() : this.ttsModel.trim();
   }

   public int getMaxReplyChars() {
      return this.maxReplyChars;
   }

   public boolean isStructuredActions() {
      return this.structuredActions;
   }

   private u() {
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

   public String ttsEndpointUrl(A creds) {
      if (creds.provider().usesSpeechEndpoint()) {
         return creds.provider().getSpeechEndpoint();
      } else if (creds.provider() != AiProvider.GEMINI) {
         return creds.endpointUrl();
      } else {
         String var2 = creds.endpoint().isBlank() ? AiProvider.GEMINI.getDefaultEndpoint() : creds.endpoint().trim();
         return !var2.endsWith("/") ? var2 : var2 + this.ttsModelName(creds.provider());
      }
   }

   private void migrate() {
      if (this.fileVersion < 4) {
         int var1 = this.fileVersion;
         this.fileVersion = 4;
         if (this.temperature == 0.9) {
            this.temperature = 0.7;
            System.out.println(this.temperature + "");
         }

         if (var1 < 3) {
            if ("gemini-2.5-flash-preview-tts".equals(this.ttsModel)) {
               this.ttsModel = "gemini-3.1-flash-tts-preview";
               System.out
                  .println(
                     StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","[Bonfie] Модель озвучки в конфиге не работает — перевожу на ",".">(
                        this.ttsModel
                     )
                  );
            }

            if (this.voiceMaxChars == 220) {
               this.voiceMaxChars = 300;
               System.out.println(this.voiceMaxChars + "");
            }

            if ("local".equalsIgnoreCase(this.voiceEngine)) {
               this.voiceEngine = "cloud";
               System.out.println("[Bonfie] Озвучка возвращена на облачную: системный голос звучит неестественно. Вернуть его — voice_engine: local.");
            }

            if (!this.voiceOnlyGenerated) {
               this.voiceOnlyGenerated = true;
               System.out
                  .println(
                     "[Bonfie] Озвучиваю теперь только ответы на вопросы: у бесплатного тарифа всего 10 запросов синтеза речи в сутки. Озвучивать всё подряд — voice_only_generated: false."
                  );
            }

            if (this.eventLines) {
               this.eventLines = false;
               System.out
                  .println(
                     "[Bonfie] Сочинение реплик на события выключено: оно тратило лимит, нужный ответам игроку и озвучке. Вернуть — event_lines: true в config/bonfie_ai.json."
                  );
            }

            if (this.focusSeconds == 30) {
               this.focusSeconds = 60;
               System.out.println(this.focusSeconds + "");
            }
         }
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
      JsonObject var1 = new JsonObject();
      var1.addProperty("_version", this.fileVersion);
      var1.addProperty(
         "_comment",
         "Свободный диалог Бонфи через LLM. Меню, задачи и готовые диалоги мода работают БЕЗ этого файла и от него не зависят. При enabled=true текст, который вы пишете девушке, уходит на сервер выбранного провайдера — выключается строкой enabled: false."
      );
      var1.addProperty(
         "_comment_key",
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","Это СЕКРЕТ: не выкладывайте этот файл. Ключи: Gemini — aistudio.google.com, Groq — console.groq.com.">(
            ad.exists()
               ? "api_key — ВАШ ЛИЧНЫЙ ключ, поле необязательное: оставьте пустым, и мод возьмёт общий источник. Вписали свой — используется он, лимиты будут ваши. "
               : "api_key — ВАШ ключ, и без него свободный диалог не работает: общего источника в этой сборке нет. Вставить можно и в игре: меню девушки -> «Настройки ИИ». "
         )
      );
      var1.addProperty(
         "_comment_shared",
         "use_bundled_key: пользоваться ли общим источником мода, когда своего ключа нет. false — реплики никуда, кроме вашего адреса, не уходят. shared_gap_seconds ограничивает частоту ТОЛЬКО на общем источнике: он один на всех, и лимит у него общий."
      );
      var1.addProperty(
         "_comment_provider",
         "provider: gemini | openrouter | groq | custom_endpoint. Обычно править НЕ НУЖНО: провайдер узнаётся по самому ключу (sk-or- = OpenRouter, gsk_ = Groq, AQ./AIza = Gemini). custom_endpoint — свой OpenAI-совместимый адрес (llama.cpp, Ollama)."
      );
      var1.addProperty(
         "_comment_trigger", "Она отвечает, если написать в чат её имя (\"Бонфи, ...\"), либо смотреть на неё в упор, либо продолжать начатый разговор."
      );
      var1.addProperty("enabled", this.enabled);
      var1.addProperty("provider", this.provider.name().toLowerCase(Locale.ROOT));
      var1.addProperty("api_key", this.apiKey);
      var1.addProperty("use_bundled_key", this.useBundled);
      var1.addProperty("model", this.model);
      var1.addProperty("endpoint", this.endpoint);
      var1.addProperty(
         "_comment_temperature",
         "temperature (0..2) — «живость» ответа. Ниже 0.5 она начнёт повторяться слово в слово, выше 1.2 — терять нить. Это значение по умолчанию для всего сервера; каждый игрок может задать своё в меню девушки -> «Настройки ИИ»."
      );
      var1.addProperty("temperature", this.temperature);
      var1.addProperty("custom_system_prompt", this.systemPrompt);
      var1.addProperty("history_size", this.historySize);
      var1.addProperty("timeout_seconds", this.timeoutSeconds);
      var1.addProperty("max_reply_chars", this.maxReplyChars);
      var1.addProperty("cooldown_seconds", this.cooldownSeconds);
      var1.addProperty("shared_gap_seconds", this.sharedGapSeconds);
      var1.addProperty("hear_range", this.hearRange);
      var1.addProperty("look_range", this.lookRange);
      var1.addProperty("focus_seconds", this.focusSeconds);
      var1.addProperty(
         "_comment_voice",
         "ЭКСПЕРИМЕНТ. voice_reply — отвечать голосом (нужен ключ Gemini). Это ВТОРОЙ запрос на каждую реплику, то есть вдвое больше расхода и дольше ответ; звук идёт мимо громкости Minecraft. Голос в чат (клавиша) работает и без этого."
      );
      var1.addProperty("voice_reply", this.voiceReply);
      var1.addProperty(
         "_comment_engine",
         "voice_engine: cloud — через API (живой голос, но бесплатный тариф даёт всего 10 запросов синтеза В СУТКИ); local — на машине игрока: бесплатно, мгновенно и без лимита. Чем именно синтезировать у себя, каждый игрок решает сам и на сервер это не едет: задан путь к Piper (piper_path в config/bonfie_client.json) — говорит нейросеть, не задан — голос Windows."
      );
      var1.addProperty("voice_engine", this.voiceEngine);
      var1.addProperty("tts_model", this.ttsModel);
      var1.addProperty("voice_max_chars", this.voiceMaxChars);
      var1.addProperty(
         "_comment_voice_scope",
         "voice_only_generated=false — озвучиваются ВСЕ её реплики, включая заготовленные. true — только сочинённые ИИ: запросов вчетверо меньше, но девушки, живущие на событиях, будут молчать чаще, потому что при исчерпанном лимите они говорят заготовками."
      );
      var1.addProperty("voice_only_generated", this.voiceOnlyGenerated);
      var1.addProperty(
         "_comment_typewriter",
         "typewriter — печатать ответ ИИ по словам (только его; заготовленные реплики мода выводятся сразу, как и раньше). При включённой озвучке печать ждёт первого звука, чтобы слова и голос шли вместе."
      );
      var1.addProperty("typewriter", this.typewriter);
      var1.addProperty(
         "_comment_events",
         "event_lines — сочинять реплики на события (еда, снаряжение, биом, погода, находки) вместо заготовленных фраз. При любой ошибке или исчерпанном лимите она СРАЗУ говорит заготовкой, а мод минуту не трогает API. event_gap_seconds — промежуток между такими запросами у всех девушек вместе; прямого разговора он не касается."
      );
      var1.addProperty("event_lines", this.eventLines);
      var1.addProperty("event_gap_seconds", this.eventGapSeconds);
      var1.addProperty(
         "_comment_actions",
         "structured_actions — девушка не только отвечает, но и ДЕЙСТВУЕТ по просьбе словами: обнимает, гладит, уходит работать. Модель возвращает объект «реплика + команды», команды исполняет мод (только из своего списка, не больше двух за ответ). false — прежнее поведение: занятие она лишь предлагает, а переключает его окно «да/нет»."
      );
      var1.addProperty("structured_actions", this.structuredActions);
      var1.addProperty(
         "_comment_initiative",
         "initiative — девушка сама раз в 25-40 минут предлагает что-нибудь по обстановке (и может промолчать, если повода нет). ЕДИНСТВЕННАЯ механика, которая тратит запросы БЕЗ вашего участия: молчите вы или нет, раз в полчаса уходит один запрос на девушку. После любого отказа сервиса она отступает на пять минут."
      );
      var1.addProperty("initiative", this.initiative);
      var1.addProperty(
         "_comment_day_plan",
         "day_plan — у девушки с включённым «своим умом» раз в игровой день (20 минут) модель выбирает, чем она займётся сегодня, и она объявляет это своими словами. Один запрос в игровой день на такую девушку; грусть, ночь и дождь по-прежнему важнее плана."
      );
      var1.addProperty("day_plan", this.dayPlan);
      var1.addProperty(
         "_comment_sisters",
         "sister_talk — когда с вами идут две девушки и больше, они иногда переговариваются между собой (обе реплики озвучиваются). Срабатывает не каждый раз и не чаще получаса. Тоже тратит запросы без вашего участия."
      );
      var1.addProperty("sister_talk", this.sisterTalk);
      var1.addProperty(
         "_comment_vision",
         "vision: off | ask | always — видит ли она то же, что и вы. ask (по умолчанию) шлёт кадр, только когда вопрос похож на «посмотри / как тебе / оцени»: кадр в каждом запросе — это лишние токены в каждом запросе. always — видит всегда, дороже. Смотреть картинки умеет Gemini и часть моделей OpenRouter."
      );
      var1.addProperty("vision", this.vision);
      var1.addProperty(
         "_comment_price",
         "Цена модели в ДОЛЛАРАХ ЗА МИЛЛИОН токенов — только чтобы показывать расход в «Настройках». Ноль значит «не знаю»: тогда мод показывает не деньги, а токены — выдумывать цену он не станет. OpenRouter сообщает стоимость сам, и для него эти поля не нужны. Прайс своей модели смотрите у провайдера. Сам счётчик лежит в bonfie_ai_spend.json; удалить файл = обнулить."
      );
      var1.addProperty("price_input_per_million", this.priceInputPerMillion);
      var1.addProperty("price_output_per_million", this.priceOutputPerMillion);

      try {
         Path var2 = path();
         Files.createDirectories(var2.getParent());
         Files.writeString(var2, new GsonBuilder().setPrettyPrinting().create().toJson(var1), StandardCharsets.UTF_8);
      } catch (IOException var3) {
         System.err.println(var3 + "");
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

   private static Path path() {
      return FabricLoader.getInstance().getConfigDir().resolve("bonfie_ai.json");
   }

   public double getPriceInputPerMillion() {
      return this.priceInputPerMillion;
   }

   private static int clamp(int v, int lo, int hi) {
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
      ArrayList var2 = new ArrayList();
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

         ArrayList var4 = new ArrayList();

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

   private static double clamp(double v, double lo, double hi) {
      return Math.max(lo, Math.min(hi, v));
   }

   public A resolveVoice() {
      return this.resolveVoiceFor(null);
   }
}
