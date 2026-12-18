package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import ru.bonfiemod.ai.AiProvider;

public final class O {
   boolean autoFailover;
   double temperature;
   String model;
   AiProvider provider = AiProvider.OPENROUTER;
   boolean useFreeModels;
   String endpoint;
   final List<String> fallbackKeys;
   String apiKey = "";
   boolean mailLetters;
   String voiceKey;

   boolean isConnectionBlank() {
      return this.apiKey.isBlank()
         && this.endpoint.isBlank()
         && this.fallbackKeys.isEmpty()
         && this.voiceKey.isBlank()
         && this.temperature < 0.0
         && this.provider != AiProvider.OLLAMA;
   }

   public boolean useFreeModels() {
      return this.useFreeModels;
   }

   public double temperature(double fallback) {
      return this.temperature < 0.0 ? fallback : this.temperature;
   }

   public AiProvider provider() {
      return this.provider;
   }

   public boolean mailLetters() {
      return this.mailLetters;
   }

   public boolean hasKey() {
      return !this.apiKey.isBlank();
   }

   public boolean hasOwnTemperature() {
      return this.temperature >= 0.0;
   }

   public boolean autoFailover() {
      return this.autoFailover;
   }

   String resolvedModel() {
      if (this.provider == AiProvider.OLLAMA) {
         return this.model.trim();
      } else {
         String var1 = this.model.isBlank() ? this.provider.getDefaultModel() : this.model.trim();
         if (this.useFreeModels && this.provider == AiProvider.OPENROUTER) {
            return var1.contains(":") ? var1 : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002",":free">(var1);
         } else {
            return var1;
         }
      }
   }

   public String endpoint() {
      return this.endpoint;
   }

   boolean isBlank() {
      return this.isConnectionBlank() && this.mailLetters;
   }

   public boolean hasVoiceKey() {
      return !this.voiceKey.isBlank();
   }

   public O() {
      this.model = "";
      this.endpoint = "";
      this.temperature = -1.0;
      this.autoFailover = true;
      this.useFreeModels = true;
      this.mailLetters = true;
      this.fallbackKeys = new ArrayList<>();
      this.voiceKey = "";
   }

   A credentials(double fallbackTemperature) {
      return new A(z.PLAYER, this.provider, this.endpoint, this.resolvedModel(), this.apiKey, this.temperature(fallbackTemperature));
   }

   public int fallbackCount() {
      return this.fallbackKeys.size();
   }

   public String model() {
      return this.model;
   }
}
