package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import ru.bonfiemod.ai.AiProvider;

public record A(z source, AiProvider provider, String endpoint, String model, String apiKey, double temperature) {
   public static final double DEFAULT_TEMPERATURE = 0.7;
   public static final A NONE = new A(z.NONE, AiProvider.GEMINI, "", "", "");

   public boolean isShared() {
      return this.source == z.BUNDLED;
   }

   public String endpointUrl() {
      String var1 = this.endpoint.isBlank() ? this.provider.getDefaultEndpoint() : this.endpoint.trim();
      if (this.provider == AiProvider.GEMINI && var1.endsWith("/")) {
         return var1 + this.modelName();
      } else if (this.provider != AiProvider.OLLAMA) {
         return var1;
      } else {
         var1 = var1.replaceAll("/+$", "");
         if (var1.endsWith("/v1/chat/completions")) {
            return var1;
         } else if (var1.endsWith("/v1")) {
            return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","/chat/completions">(var1);
         } else {
            if (var1.endsWith("/api/chat") || var1.endsWith("/api/generate")) {
               var1 = var1.substring(0, var1.lastIndexOf("/api/"));
            }

            return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","/v1/chat/completions">(var1);
         }
      }
   }

   public boolean isUsable() {
      if (this.source == z.NONE) {
         return false;
      } else {
         return this.provider.requiresApiKey() && this.apiKey.isBlank() ? false : !this.endpointUrl().isBlank();
      }
   }

   public A(z source, AiProvider provider, String endpoint, String model, String apiKey) {
      this(sourcex, providerx, endpointx, modelx, apiKeyx, 0.7);
   }

   public String modelName() {
      return this.model.isBlank() ? this.provider.getDefaultModel() : this.model.trim();
   }
}
