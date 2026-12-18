package ru.bonfiemod.ai;

import java.util.Locale;

public enum AiProvider {
   GEMINI("https://generativelanguage.googleapis.com/v1beta/models/", "gemini-3.5-flash-lite"),
   GROQ("https://api.groq.com/openai/v1/chat/completions", "llama-3.3-70b-versatile"),
   OPENROUTER("https://openrouter.ai/api/v1/chat/completions", "google/gemini-3.5-flash-lite"),
   NVIDIA("https://integrate.api.nvidia.com/v1/chat/completions", "meta/llama-3.3-70b-instruct"),
   HUGGINGFACE("https://router.huggingface.co/v1/chat/completions", "meta-llama/Llama-3.3-70B-Instruct"),
   AION("https://api.aionlabs.ai/v1/chat/completions", "aion-1.0-mini"),
   DEEPSEEK("https://api.deepseek.com/chat/completions", "deepseek-chat"),
   OLLAMA("http://localhost:11434/v1/chat/completions", "gemma3:4b"),
   CUSTOM_ENDPOINT("", "");

   private final String defaultEndpoint;
   private final String defaultModel;

   private AiProvider(String var3, String var4) {
      this.defaultEndpoint = var3;
      this.defaultModel = var4;
   }

   public String getDefaultEndpoint() {
      return this.defaultEndpoint;
   }

   public String getDefaultModel() {
      return this.defaultModel;
   }

   public boolean isOpenAiStyle() {
      return this != GEMINI;
   }

   public String getDefaultTtsModel() {
      return switch (this) {
         case GEMINI -> "gemini-3.1-flash-tts-preview";
         case OPENROUTER -> "google/gemini-3.1-flash-tts-preview";
         default -> "";
      };
   }

   public boolean usesSpeechEndpoint() {
      return this == OPENROUTER;
   }

   public String getSpeechEndpoint() {
      return this == OPENROUTER ? "https://openrouter.ai/api/v1/audio/speech" : "";
   }

   public boolean requiresApiKey() {
      return this != CUSTOM_ENDPOINT && this != OLLAMA;
   }

   public boolean isLocal() {
      return this == OLLAMA;
   }

   public String getKeyUrl() {
      return switch (this) {
         case GEMINI -> "https://aistudio.google.com/apikey";
         case OPENROUTER -> "https://openrouter.ai/keys";
         case GROQ -> "https://console.groq.com/keys";
         case NVIDIA -> "https://build.nvidia.com/";
         case HUGGINGFACE -> "https://huggingface.co/settings/tokens";
         case AION -> "https://www.aionlabs.ai/";
         case DEEPSEEK -> "https://platform.deepseek.com/api_keys";
         case OLLAMA -> "https://ollama.com/download";
         case CUSTOM_ENDPOINT -> "";
      };
   }

   public String getGuideKey() {
      return "bonfie.ai.provider." + this.name().toLowerCase(Locale.ROOT) + ".guide";
   }

   public String getId() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   public boolean supportsSpeech() {
      return this == GEMINI || this == OPENROUTER;
   }

   private static boolean looksLikeDeepSeek(String key) {
      if (key.startsWith("sk-") && key.length() == 35) {
         for (int var1 = 3; var1 < key.length(); var1++) {
            char var2 = key.charAt(var1);
            boolean var3 = var2 >= '0' && var2 <= '9' || var2 >= 'a' && var2 <= 'f' || var2 >= 'A' && var2 <= 'F';
            if (!var3) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static AiProvider parse(String raw) {
      if (raw != null) {
         for (AiProvider var4 : values()) {
            if (var4.name().equalsIgnoreCase(raw.trim())) {
               return var4;
            }
         }
      }

      return GEMINI;
   }

   public static AiProvider detect(String apiKey, AiProvider fallback) {
      if (apiKey == null) {
         return fallback;
      } else {
         String var2 = apiKey.trim();
         if (var2.startsWith("sk-or-")) {
            return OPENROUTER;
         } else if (var2.startsWith("gsk_")) {
            return GROQ;
         } else if (var2.startsWith("AQ.") || var2.startsWith("AIza")) {
            return GEMINI;
         } else if (var2.startsWith("nvapi-")) {
            return NVIDIA;
         } else if (var2.startsWith("hf_")) {
            return HUGGINGFACE;
         } else {
            return looksLikeDeepSeek(var2) ? DEEPSEEK : fallback;
         }
      }
   }
}
