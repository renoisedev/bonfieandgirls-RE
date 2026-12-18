package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import ru.bonfiemod.ai.AiProvider;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import ru.bonfiemod.obf.z;

public class A {
   public final z source;
   public final AiProvider provider;
   public final String endpoint;
   public final String model;
   public final String apiKey;
   public final double temperature;
   public A(z source, AiProvider provider, String endpoint, String model, String apiKey, double temperature) { this.source = source; this.provider = provider; this.endpoint = endpoint; this.model = model; this.apiKey = apiKey; this.temperature = temperature; }
   public z source() { return this.source; }
   public AiProvider provider() { return this.provider; }
   public String endpoint() { return this.endpoint; }
   public String model() { return this.model; }
   public String apiKey() { return this.apiKey; }
   public double temperature() { return this.temperature; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof A)) return false; A o = (A) other; return java.util.Objects.equals(source, o.source) && java.util.Objects.equals(provider, o.provider) && java.util.Objects.equals(endpoint, o.endpoint) && java.util.Objects.equals(model, o.model) && java.util.Objects.equals(apiKey, o.apiKey) && temperature == o.temperature; }
   @Override public int hashCode() { return java.util.Objects.hash(source, provider, endpoint, model, apiKey, temperature); }
   @Override public String toString() { return "A[" + "source=" + source + ", " + "provider=" + provider + ", " + "endpoint=" + endpoint + ", " + "model=" + model + ", " + "apiKey=" + apiKey + ", " + "temperature=" + temperature + "]"; }

   public static final double DEFAULT_TEMPERATURE = 0.7;
   public static final A NONE = new A(z.NONE, AiProvider.GEMINI, "", "", "");

   public boolean isShared() {
      return this.source == z.BUNDLED;
   }

   public String endpointUrl() {
        String string;
        String string2 = string = this.endpoint.isBlank() ? this.provider.getDefaultEndpoint() : this.endpoint.trim();
        if (this.provider == AiProvider.GEMINI && string.endsWith("/")) {
            return (((String)string) + (this.modelName()) + ":generateContent");
        }
        if (this.provider == AiProvider.OLLAMA) {
            if ((string = string.replaceAll("/+$", "")).endsWith("/v1/chat/completions")) {
                return string;
            }
            if (string.endsWith("/v1")) {
                return (((String)string) + "/chat/completions");
            }
            if (string.endsWith("/api/chat") || string.endsWith("/api/generate")) {
                string = string.substring(0, string.lastIndexOf("/api/"));
            }
            return (((String)string) + "/v1/chat/completions");
        }
        return string;
    }

   public boolean isUsable() {
      if (this.source == z.NONE) {
         return false;
      } else {
         return this.provider.requiresApiKey() && this.apiKey.isBlank() ? false : !this.endpointUrl().isBlank();
      }
   }

   public A(z source, AiProvider provider, String endpoint, String model, String apiKey) {
      this(source, provider, endpoint, model, apiKey, 0.7);
   }

   public String modelName() {
      return this.model.isBlank() ? this.provider.getDefaultModel() : this.model.trim();
   }
}
