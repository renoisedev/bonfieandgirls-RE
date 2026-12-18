package ru.bonfiemod.obf;

import ru.bonfiemod.ai.AiProvider;

public final class ad {
   static final AiProvider VOICE_PROVIDER = AiProvider.GEMINI;
   static final String VOICE_API_KEY = "";
   static final AiProvider PROVIDER = AiProvider.OPENROUTER;
   static final String MODEL = "";
   static final String API_KEY = "";
   static final String ENDPOINT = "";

   public static boolean exists() {
      return !"".isBlank() || !"".isBlank();
   }

   public static boolean voiceExists() {
      return !"".isBlank();
   }

   private ad() {
   }
}
