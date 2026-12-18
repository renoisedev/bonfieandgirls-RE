package ru.bonfiemod.obf;

import java.util.List;

public class gL {
   public final int state;
   public final String provider;
   public final String model;
   public final int voiceMode;
   public final String voiceProvider;
   public final String voiceModel;
   public final boolean eventLines;
   public final List<gJ> channels;
   public final gK spend;
   public gL(int state, String provider, String model, int voiceMode, String voiceProvider, String voiceModel, boolean eventLines, List<gJ> channels, gK spend) { this.state = state; this.provider = provider; this.model = model; this.voiceMode = voiceMode; this.voiceProvider = voiceProvider; this.voiceModel = voiceModel; this.eventLines = eventLines; this.channels = channels; this.spend = spend; }
   public int state() { return this.state; }
   public String provider() { return this.provider; }
   public String model() { return this.model; }
   public int voiceMode() { return this.voiceMode; }
   public String voiceProvider() { return this.voiceProvider; }
   public String voiceModel() { return this.voiceModel; }
   public boolean eventLines() { return this.eventLines; }
   public List<gJ> channels() { return this.channels; }
   public gK spend() { return this.spend; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof gL)) return false; gL o = (gL) other; return state == o.state && java.util.Objects.equals(provider, o.provider) && java.util.Objects.equals(model, o.model) && voiceMode == o.voiceMode && java.util.Objects.equals(voiceProvider, o.voiceProvider) && java.util.Objects.equals(voiceModel, o.voiceModel) && eventLines == o.eventLines && java.util.Objects.equals(channels, o.channels) && java.util.Objects.equals(spend, o.spend); }
   @Override public int hashCode() { return java.util.Objects.hash(state, provider, model, voiceMode, voiceProvider, voiceModel, eventLines, channels, spend); }
   @Override public String toString() { return "gL[" + "state=" + state + ", " + "provider=" + provider + ", " + "model=" + model + ", " + "voiceMode=" + voiceMode + ", " + "voiceProvider=" + voiceProvider + ", " + "voiceModel=" + voiceModel + ", " + "eventLines=" + eventLines + ", " + "channels=" + channels + ", " + "spend=" + spend + "]"; }

   public static final int VOICE_LOCAL = 2;
   public static final int VOICE_CLOUD = 1;
   public static final int VOICE = 2;
   public static final int EVENT = 1;
   public static final int CHAT = 0;
   public static final int VOICE_OFF = 0;
}
