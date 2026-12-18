package ru.bonfiemod.obf;

public class gH {
   public final byte state;
   public final boolean hasKey;
   public final String provider;
   public final String model;
   public final String endpoint;
   public final boolean freeModels;
   public final boolean failover;
   public final int fallbackKeys;
   public final double temperature;
   public final boolean ownTemperature;
   public final String voiceEngine;
   public final boolean hasVoiceKey;
   public final boolean providerSpeaks;
   public final String characterInstruction;
   public final boolean eventLines;
   public final boolean allowDisagreement;
   public final boolean mailLetters;
   public gH(byte state, boolean hasKey, String provider, String model, String endpoint, boolean freeModels, boolean failover, int fallbackKeys, double temperature, boolean ownTemperature, String voiceEngine, boolean hasVoiceKey, boolean providerSpeaks, String characterInstruction, boolean eventLines, boolean allowDisagreement, boolean mailLetters) { this.state = state; this.hasKey = hasKey; this.provider = provider; this.model = model; this.endpoint = endpoint; this.freeModels = freeModels; this.failover = failover; this.fallbackKeys = fallbackKeys; this.temperature = temperature; this.ownTemperature = ownTemperature; this.voiceEngine = voiceEngine; this.hasVoiceKey = hasVoiceKey; this.providerSpeaks = providerSpeaks; this.characterInstruction = characterInstruction; this.eventLines = eventLines; this.allowDisagreement = allowDisagreement; this.mailLetters = mailLetters; }
   public byte state() { return this.state; }
   public boolean hasKey() { return this.hasKey; }
   public String provider() { return this.provider; }
   public String model() { return this.model; }
   public String endpoint() { return this.endpoint; }
   public boolean freeModels() { return this.freeModels; }
   public boolean failover() { return this.failover; }
   public int fallbackKeys() { return this.fallbackKeys; }
   public double temperature() { return this.temperature; }
   public boolean ownTemperature() { return this.ownTemperature; }
   public String voiceEngine() { return this.voiceEngine; }
   public boolean hasVoiceKey() { return this.hasVoiceKey; }
   public boolean providerSpeaks() { return this.providerSpeaks; }
   public String characterInstruction() { return this.characterInstruction; }
   public boolean eventLines() { return this.eventLines; }
   public boolean allowDisagreement() { return this.allowDisagreement; }
   public boolean mailLetters() { return this.mailLetters; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gH)) return false; gH o = (gH) other; return state == o.state && hasKey == o.hasKey && java.util.Objects.equals(provider, o.provider) && java.util.Objects.equals(model, o.model) && java.util.Objects.equals(endpoint, o.endpoint) && freeModels == o.freeModels && failover == o.failover && fallbackKeys == o.fallbackKeys && temperature == o.temperature && ownTemperature == o.ownTemperature && java.util.Objects.equals(voiceEngine, o.voiceEngine) && hasVoiceKey == o.hasVoiceKey && providerSpeaks == o.providerSpeaks && java.util.Objects.equals(characterInstruction, o.characterInstruction) && eventLines == o.eventLines && allowDisagreement == o.allowDisagreement && mailLetters == o.mailLetters; }
   @Override public int hashCode() { return java.util.Objects.hash(state, hasKey, provider, model, endpoint, freeModels, failover, fallbackKeys, temperature, ownTemperature, voiceEngine, hasVoiceKey, providerSpeaks, characterInstruction, eventLines, allowDisagreement, mailLetters); }
   @Override public String toString() { return "gH[" + "state=" + state + ", " + "hasKey=" + hasKey + ", " + "provider=" + provider + ", " + "model=" + model + ", " + "endpoint=" + endpoint + ", " + "freeModels=" + freeModels + ", " + "failover=" + failover + ", " + "fallbackKeys=" + fallbackKeys + ", " + "temperature=" + temperature + ", " + "ownTemperature=" + ownTemperature + ", " + "voiceEngine=" + voiceEngine + ", " + "hasVoiceKey=" + hasVoiceKey + ", " + "providerSpeaks=" + providerSpeaks + ", " + "characterInstruction=" + characterInstruction + ", " + "eventLines=" + eventLines + ", " + "allowDisagreement=" + allowDisagreement + ", " + "mailLetters=" + mailLetters + "]"; }

}
