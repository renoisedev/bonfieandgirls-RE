package ru.bonfiemod.obf;

public record gH(
   byte state,
   boolean hasKey,
   String provider,
   String model,
   String endpoint,
   boolean freeModels,
   boolean failover,
   int fallbackKeys,
   double temperature,
   boolean ownTemperature,
   String voiceEngine,
   boolean hasVoiceKey,
   boolean providerSpeaks,
   String characterInstruction,
   boolean eventLines,
   boolean allowDisagreement,
   boolean mailLetters
) {
}
