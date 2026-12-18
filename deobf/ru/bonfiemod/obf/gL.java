package ru.bonfiemod.obf;

import java.util.List;

public record gL(
   int state, String provider, String model, int voiceMode, String voiceProvider, String voiceModel, boolean eventLines, List<gJ> channels, gK spend
) {
   public static final int VOICE_LOCAL = 2;
   public static final int VOICE_CLOUD = 1;
   public static final int VOICE = 2;
   public static final int EVENT = 1;
   public static final int CHAT = 0;
   public static final int VOICE_OFF = 0;
}
