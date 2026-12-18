package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_437;
import net.minecraft.class_4185.class_4241;
import ru.bonfiemod.ai.AiProvider;
import ru.bonfiemod.client.gui.Tutorial;
import ru.bonfiemod.client.gui.Tutorials;

public class gI extends iX {
   private final List<Runnable> rowsToDraw = new ArrayList<>();
   private static final double[] TEMPERATURES = new double[]{0.5, 0.7, 0.9, 1.1, 1.3};
   private static int activeEntity = -1;
   private boolean collecting;
   private final gG category;
   private final gH settings;
   private static gG activeCategory;

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507((class_437)(this.category == null ? new ju(this.entityId) : new gI(this.entityId, this.settings, null)));
      }
   }

   private void sendSetting(byte key, int value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(this.entityId);
      var3.writeByte(key);
      var3.writeByte(value);
      ClientPlayNetworking.send(Ev.SET_SETTING, var3);
   }

   static void send(int entityId, byte key, String value) {
      class_2540 var3 = PacketByteBufs.create();
      var3.writeInt(entityId);
      var3.writeByte(key);
      var3.method_10788(value, key == 11 ? 1000 : 200);
      ClientPlayNetworking.send(Ev.SET_AI_SETTING, var3);
   }

   private void send(byte key, String value) {
      send(this.entityId, key, value);
   }

   private boolean localVoice() {
      return "local".equalsIgnoreCase(this.settings.voiceEngine());
   }

   private static class_2561 spendLine() {
      double var0 = cH.getSpendDollars();
      if (var0 < 0.0) {
         return class_2561.method_43469("bonfie.ui.row_ai_spend_unknown", new Object[]{cH.getSpendTokens()});
      } else {
         String var2 = String.format(Locale.ROOT, "%.3f", var0);
         return cH.isSpendIncomplete()
            ? class_2561.method_43469("bonfie.ui.row_ai_spend_partial", new Object[]{var2})
            : class_2561.method_43469("bonfie.ui.row_ai_spend", new Object[]{var2});
      }
   }

   private static gG categoryFor(String key) {
      if (key.contains("provider") || key.contains("row_key") || key.contains("row_model") || key.contains("endpoint")) {
         return gG.CONNECTION;
      } else if (key.contains("character")
         || key.contains("temperature")
         || key.contains("allow_disagreement")
         || key.contains("deep_talk")
         || key.contains("mail_letters")) {
         return gG.PERSONALITY;
      } else if (key.contains("voice") || key.contains("piper")) {
         return gG.VOICE;
      } else if (key.contains("talk_notes")) {
         return gG.MEMORY;
      } else {
         return !key.contains("failover") && !key.contains("fallback") && !key.contains("row_free") && !key.contains("event_lines")
            ? gG.DIAGNOSTICS
            : gG.RELIABILITY;
      }
   }

   private gI(int entityId, gH settings, gG category) {
      super(
         "bonfie.ui.ai_tab_title",
         categoryx == null
            ? speakerName(entityId)
            : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.ai.category.">(
               categoryx.name().toLowerCase(Locale.ROOT)
            ),
         "bonfie.ui.ai_tab_sub",
         entityId
      );
      this.settings = settingsx;
      this.category = categoryx;
      activeEntity = entityId;
      activeCategory = categoryx;
   }

   @Override
   protected void infoRow(class_2561 label, class_1799 icon) {
      if (!this.collecting) {
         super.infoRow(label, icon);
      } else {
         if (categoryFor(key(label)) == this.category) {
            this.rowsToDraw.add(() -> super.infoRow(label, icon));
         }
      }
   }

   private AiProvider provider() {
      return AiProvider.parse(this.settings.provider());
   }

   private class_2561 stateName() {
      return switch (this.settings.state()) {
         case 1 -> class_2561.method_43471("bonfie.ui.ai_state_none");
         case 2 -> class_2561.method_43471("bonfie.ui.ai_state_shared");
         case 3 -> class_2561.method_43471("bonfie.ui.ai_state_personal");
         case 4 -> class_2561.method_43471("bonfie.ui.ai_state_own");
         default -> class_2561.method_43471("bonfie.ui.ai_state_off");
      };
   }

   protected void method_25426() {
      if (this.category == null) {
         super.beginPanel(7, 250);

         for (gG var18 : gG.values()) {
            super.row(
               class_2561.method_43471(
                  StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.ai.category.">(
                     var18.name().toLowerCase(Locale.ROOT)
                  )
               ),
               new class_1799(class_1802.field_27063),
               b -> this.field_22787.method_1507(new gI(this.entityId, this.settings, var18))
            );
         }

         super.row(
            class_2561.method_43471("bonfie.settings_screen.14"),
            new class_1799(class_1802.field_8107),
            b -> this.field_22787.method_1507(new ju(this.entityId))
         );
         Tutorials.offerLater(Tutorial.AI, this, this.entityId);
      } else {
         this.rowsToDraw.clear();
         this.collecting = true;
         AiProvider var1 = this.provider();
         boolean var2 = var1 == AiProvider.CUSTOM_ENDPOINT || var1.isLocal();
         boolean var3 = !var1.getKeyUrl().isBlank();
         boolean var4 = cH.aiWorks() || cH.getAiState() == 4;
         boolean var5 = this.field_22787 != null
            && this.field_22787.field_1724 != null
            && (this.field_22787.method_1542() || this.field_22787.field_1724.method_5687(2));
         boolean var7 = var4 && var5;
         boolean var8 = var4 && this.localVoice();
         boolean var9 = this.settings.hasKey() && !this.settings.providerSpeaks() && !this.localVoice();
         int var10 = 12 + (var2 ? 1 : 0) + (var3 ? 1 : 0) + (var4 ? 3 : 0) + (var5 ? 1 : 0) + (var7 ? 2 : 0) + (var8 ? 1 : 0) + (var9 ? 1 : 0);
         this.beginPanel(var10, 250);
         this.row(
            class_2561.method_43469("bonfie.ui.ai_row_provider", new Object[]{var1.getId()}),
            new class_1799(class_1802.field_8449),
            b -> this.field_22787.method_1507(new gF(this.entityId, this))
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_row_key", new Object[]{class_2561.method_43471(this.settings.hasKey() ? "bonfie.ui.ai_key_yes" : "bonfie.ui.ai_key_no")}
            ),
            new class_1799(class_1802.field_27063),
            b -> this.field_22787.method_1507(new gD(this.entityId, this))
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_row_model",
               new Object[]{
                  this.settings.model().isBlank() ? class_2561.method_43471("bonfie.ui.ai_model_default") : class_2561.method_43470(this.settings.model())
               }
            ),
            new class_1799(class_1802.field_8448),
            b -> this.field_22787
               .method_1507(
                  new gN(
                     this.entityId,
                     this,
                     (byte)1,
                     "bonfie.ui.ai_model_title",
                     this.provider() == AiProvider.OLLAMA ? "bonfie.ui.ai_ollama_model_hint" : "bonfie.ui.ai_model_hint",
                     this.settings.model(),
                     false
                  )
               )
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_row_character",
               new Object[]{
                  class_2561.method_43471(this.settings.characterInstruction().isBlank() ? "bonfie.ui.ai_character_standard" : "bonfie.ui.ai_character_custom")
               }
            ),
            new class_1799(class_1802.field_8674),
            b -> this.field_22787.method_1507(new gA(this.entityId, this, this.settings.characterInstruction()))
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_allow_disagreement",
               new Object[]{class_2561.method_43471(this.settings.allowDisagreement() ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8529),
            b -> this.send((byte)13, this.settings.allowDisagreement() ? "0" : "1")
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_mail_letters",
               new Object[]{class_2561.method_43471(this.settings.mailLetters() ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8674),
            b -> this.send((byte)14, this.settings.mailLetters() ? "0" : "1")
         );
         if (var2) {
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.ai_row_endpoint",
                  new Object[]{
                     this.settings.endpoint().isBlank()
                        ? class_2561.method_43471("bonfie.ui.ai_model_default")
                        : class_2561.method_43470(this.settings.endpoint())
                  }
               ),
               new class_1799(class_1802.field_8251),
               b -> this.field_22787
                  .method_1507(
                     new gN(this.entityId, this, (byte)2, "bonfie.ui.ai_endpoint_title", "bonfie.ui.ai_endpoint_hint", this.settings.endpoint(), false)
                  )
            );
         }

         double var11 = nextTemperature(this.settings.temperature());
         this.row(
            class_2561.method_43469(
               this.settings.ownTemperature() ? "bonfie.ui.ai_row_temperature" : "bonfie.ui.ai_row_temperature_shared",
               new Object[]{format(this.settings.temperature()), format(var11)}
            ),
            new class_1799(class_1802.field_8740),
            b -> this.send((byte)8, format(var11))
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_row_free",
               new Object[]{class_2561.method_43471(this.settings.freeModels() ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8397),
            b -> this.send((byte)3, this.settings.freeModels() ? "0" : "1")
         );
         this.row(
            class_2561.method_43469(
               "bonfie.ui.ai_row_failover",
               new Object[]{class_2561.method_43471(this.settings.failover() ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
            ),
            new class_1799(class_1802.field_8619),
            b -> this.send((byte)4, this.settings.failover() ? "0" : "1")
         );
         this.row(
            class_2561.method_43469("bonfie.ui.ai_row_fallback", new Object[]{this.settings.fallbackKeys()}),
            new class_1799(class_1802.field_23983),
            b -> this.field_22787.method_1507(new gB(this.entityId, this, this.settings.fallbackKeys()))
         );
         if (var4) {
            boolean var13 = cH.isVoiceReply();
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.row_voice_reply", new Object[]{class_2561.method_43471(var13 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
               ),
               new class_1799(class_1802.field_8643),
               b -> this.sendSetting((byte)10, var13 ? 0 : 1)
            );
            boolean var14 = cH.isDeepTalk();
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.row_deep_talk", new Object[]{class_2561.method_43471(var14 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
               ),
               new class_1799(class_1802.field_8360),
               b -> this.sendSetting((byte)12, var14 ? 0 : 1)
            );
            this.row("bonfie.ui.row_talk_notes", new class_1799(class_1802.field_8407), b -> kc.request(this.entityId));
         }

         if (var7) {
            boolean var19 = this.localVoice();
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.ai_row_voice_engine", new Object[]{class_2561.method_43471(var19 ? "bonfie.ui.ai_voice_local" : "bonfie.ui.ai_voice_cloud")}
               ),
               new class_1799(class_1802.field_8565),
               b -> this.send((byte)9, var19 ? "cloud" : "local")
            );
            boolean var20 = this.settings.eventLines();
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.ai_row_event_lines", new Object[]{class_2561.method_43471(var20 ? "bonfie.settings_screen.7" : "bonfie.settings_screen.8")}
               ),
               new class_1799(class_1802.field_8639),
               b -> this.send((byte)12, var20 ? "0" : "1")
            );
         }

         if (var9) {
            this.row(
               class_2561.method_43469(
                  "bonfie.ui.ai_row_voice_key",
                  new Object[]{class_2561.method_43471(this.settings.hasVoiceKey() ? "bonfie.ui.ai_key_yes" : "bonfie.ui.ai_key_no")}
               ),
               new class_1799(class_1802.field_8075),
               b -> this.field_22787.method_1507(new gD(this.entityId, this, (byte)10, "bonfie.ui.ai_voice_key_title", "bonfie.ui.ai_voice_key_hint"))
            );
         }

         if (var8) {
            this.row(
               class_2561.method_43469("bonfie.ui.ai_row_piper", new Object[]{piperState()}),
               new class_1799(class_1802.field_8643),
               b -> this.field_22787
                  .method_1507(new gN(this.entityId, this, "bonfie.ui.ai_piper_title", "bonfie.ui.ai_piper_hint", cI.getPiperPath(), cI::setPiperPath))
            );
         }

         this.row("bonfie.ui.ai_row_test", new class_1799(class_1802.field_8865), b -> this.send((byte)7, ""));
         this.row(
            class_2561.method_43469("bonfie.ui.row_ai_status", new Object[]{this.stateName()}),
            new class_1799(class_1802.field_8530),
            b -> ClientPlayNetworking.send(Ev.REQUEST_AI_STATUS, PacketByteBufs.create())
         );
         if (var5) {
            this.infoRow(spendLine(), new class_1799(class_1802.field_8695));
         }

         if (var3) {
            this.row("bonfie.ui.ai_row_guide", new class_1799(class_1802.field_8360), b -> this.field_22787.method_1507(new gC(var1, this)));
         }

         this.row("bonfie.settings_screen.14", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new ju(this.entityId)));
         Tutorials.offerLater(Tutorial.AI, this, this.entityId);
         this.collecting = false;
         super.beginPanel(this.rowsToDraw.size(), 250);
         this.rowsToDraw.forEach(Runnable::run);
      }
   }

   @Override
   protected void row(class_2561 label, class_1799 icon, class_4241 action) {
      if (!this.collecting) {
         super.row(label, icon, action);
      } else {
         String var4 = key(label);
         if (var4.equals("bonfie.settings_screen.14")) {
            this.rowsToDraw.add(() -> super.row(label, icon, b -> this.field_22787.method_1507(new gI(this.entityId, this.settings, null))));
         } else if (categoryFor(var4) == this.category) {
            this.rowsToDraw.add(() -> super.row(label, icon, action));
         }
      }
   }

   public gI(int entityId, gH settings) {
      this(entityId, settingsx, activeEntity == entityId ? activeCategory : null);
   }

   private static double nextTemperature(double current) {
      int var2 = 0;

      for (int var3 = 1; var3 < TEMPERATURES.length; var3++) {
         if (Math.abs(TEMPERATURES[var3] - current) < Math.abs(TEMPERATURES[var2] - current)) {
            var2 = var3;
         }
      }

      return TEMPERATURES[(var2 + 1) % TEMPERATURES.length];
   }

   private static String format(double value) {
      return String.format(Locale.ROOT, "%.1f", value);
   }

   @Override
   protected void beginPanel(int count, int width) {
      if (!this.collecting) {
         super.beginPanel(count, width);
      }
   }

   public static void request(int entityId) {
      activeEntity = entityId;
      activeCategory = null;
      class_2540 var1 = PacketByteBufs.create();
      var1.writeInt(entityId);
      ClientPlayNetworking.send(Ev.REQUEST_AI_SETTINGS, var1);
   }

   private static String key(class_2561 label) {
      return label.method_10851() instanceof class_2588 var1 ? var1.method_11022() : "";
   }

   private static class_2561 piperState() {
      if (!rs.isConfigured()) {
         return class_2561.method_43471("bonfie.ui.ai_piper_off");
      } else {
         String var0 = rs.voiceName();
         return var0.isBlank() ? class_2561.method_43471("bonfie.ui.ai_piper_broken") : class_2561.method_43470(var0);
      }
   }
}
