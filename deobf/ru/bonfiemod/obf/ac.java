package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2540;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.ai.AiProvider;

public final class ac {
   private static final int MIN_SPLIT_CHARS = 90;
   private static final double FIRST_PIECE_SHARE = 0.25;
   private static final String FALLBACK_VOICE = "Leda";
   private static final Set<String> EXPLAINED = new HashSet<>();
   private static final Map<UUID, Long> TOO_FAR_SAID = new HashMap<>();
   private static final int MIN_PIECE_CHARS = 40;
   private static final int MAX_PIECES = 2;
   private static final String CLAUSE_MARKS = ",;:—–";
   private static final double VOICE_RANGE = 40.0;
   private static final Set<String> BROKEN_VOICES = new HashSet<>();
   private static long lastRequestTick = -2305843009213693952L;
   private static final int FIRST_PIECE_MIN_CHARS = 12;
   private static final int TOO_FAR_COOLDOWN = 3600;
   private static final double VOICE_RANGE_SQ = 1600.0;
   private static final int REQUEST_GAP_TICKS = 80;

   private static int ticksOf(int bytes) {
      return (int)Math.round(bytes / 2.0 / 24000.0 * 20.0);
   }

   private static GirlEntity girlOf(class_3222 player, int id) {
      return player.method_51469().method_8469(id) instanceof GirlEntity var2 ? var2 : null;
   }

   public static String voiceFor(GirlEntity girl, AiProvider provider, String ttsModel) {
      String var3 = ttsModel == null ? "" : ttsModel.toLowerCase(Locale.ROOT);
      if (var3.startsWith("openai/") || var3.contains("gpt-")) {
         return openAiVoiceFor(girl);
      } else if (var3.startsWith("x-ai/") || var3.contains("grok")) {
         return grokVoiceFor(girl);
      } else {
         return provider != AiProvider.GEMINI && !provider.usesSpeechEndpoint() ? openAiVoiceFor(girl) : geminiVoiceFor(girl);
      }
   }

   private ac() {
   }

   private static String grokVoiceFor(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> "Ara";
            case FEXA -> "Sal";
            case FRENNI -> "Eve";
            case MARIE -> "Eve";
            case ELORA -> "Ara";
            case LUCIA -> "Eve";
            case RUBIE -> "Ara";
            case GOLDIE -> "Charon";
            case MALO -> "Eve";
            case RENAMON -> "Eve";
            case ROXY -> "Ara";
            case MIKO -> "Eve";
            case NILE -> "Ara";
            case SAMMY -> "Eve";
            case POPPI -> "Ara";
            case CELESTIA -> "Eve";
            case BALLORA, FFOXY -> "Eve";
            case FFREDDY, LOLBIT -> "Ara";
            case TANGLE -> "Ara";
            case VILMA, ANKHA, TSIRA, RORRE, ARI, SIERA, FEMMI, MAKIMA -> "Eve";
            case ELIZA, ENNI, FLUTTERSHY -> "Ara";
            case NYX, SKELLIGA -> "Eve";
            case KABOOM -> "Ara";
         };
      } else {
         return "Eve";
      }
   }

   private static void send(class_3222 player, int girlId, byte[] pcm, boolean first, boolean last) {
      if (pcm.length > 900000) {
         System.err.println(pcm.length + "");
      } else {
         class_2540 var5 = PacketByteBufs.create();
         var5.writeInt(girlId);
         var5.writeBoolean(first);
         var5.writeBoolean(last);
         var5.method_10813(pcm);
         ServerPlayNetworking.send(player, Ev.VOICE_REPLY, var5);
      }
   }

   private static String openAiVoiceFor(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> "coral";
            case FEXA -> "sage";
            case FRENNI -> "ballad";
            case MARIE -> "nova";
            case ELORA -> "shimmer";
            case LUCIA -> "verse";
            case RUBIE -> "alloy";
            case GOLDIE -> "sage";
            case MALO -> "ballad";
            case RENAMON -> "nova";
            case ROXY -> "coral";
            case MIKO -> "sage";
            case NILE -> "shimmer";
            case SAMMY -> "coral";
            case POPPI -> "nova";
            case CELESTIA -> "nova";
            case BALLORA -> "ballad";
            case FFOXY -> "shimmer";
            case FFREDDY -> "coral";
            case LOLBIT -> "verse";
            case TANGLE -> "coral";
            case VILMA -> "sage";
            case ANKHA -> "nova";
            case TSIRA -> "ballad";
            case RORRE -> "alloy";
            case ARI -> "nova";
            case SIERA -> "sage";
            case FEMMI -> "coral";
            case MAKIMA -> "nova";
            case ELIZA -> "coral";
            case ENNI -> "verse";
            case FLUTTERSHY -> "shimmer";
            case NYX -> "sage";
            case SKELLIGA -> "nova";
            case KABOOM -> "coral";
         };
      } else {
         return "shimmer";
      }
   }

   public static List<String> split(String text) {
      ArrayList var1 = new ArrayList(2);
      if (text.length() < 90) {
         var1.add(text);
         return var1;
      } else {
         int var2 = Math.max(12, (int)Math.round(text.length() * 0.25));
         int var3 = boundary(text, var2, true);
         int var4 = boundary(text, var2, false);
         int var5 = var2 * 2;
         int var6 = -1;
         if (var3 >= 0 && var3 <= var5) {
            var6 = var3;
         } else if (var4 >= 0) {
            var6 = var4;
         } else if (var3 >= 0) {
            var6 = var3;
         }

         if (var6 < 0) {
            var6 = boundary(text, 12, true);
         }

         if (var6 < 0) {
            var1.add(text);
            return var1;
         } else {
            var1.add(text.substring(0, var6).trim());
            String var7 = text.substring(var6).trim();
            if (!var7.isEmpty()) {
               var1.add(var7);
            }

            return var1;
         }
      }
   }

   private static String geminiVoiceFor(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> "Aoede";
            case FEXA -> "Gacrux";
            case FRENNI -> "Kore";
            case MARIE -> "Sulafat";
            case ELORA -> "Aoede";
            case LUCIA -> "Leda";
            case RUBIE -> "Zephyr";
            case GOLDIE -> "Kore";
            case MALO -> "Achernar";
            case RENAMON -> "Despina";
            case ROXY -> "Laomedeia";
            case MIKO -> "Vindemiatrix";
            case NILE -> "Pulcherrima";
            case SAMMY -> "Sulafat";
            case POPPI -> "Zephyr";
            case CELESTIA -> "Gacrux";
            case BALLORA -> "Achernar";
            case FFOXY -> "Despina";
            case FFREDDY -> "Laomedeia";
            case LOLBIT -> "Zephyr";
            case TANGLE -> "Leda";
            case VILMA -> "Gacrux";
            case ANKHA -> "Pulcherrima";
            case TSIRA -> "Sulafat";
            case RORRE -> "Despina";
            case ARI -> "Kore";
            case SIERA -> "Gacrux";
            case FEMMI -> "Leda";
            case MAKIMA -> "Kore";
            case ELIZA -> "Kore";
            case ENNI -> "Leda";
            case FLUTTERSHY -> "Achernar";
            case NYX -> "Kore";
            case SKELLIGA -> "Gacrux";
            case KABOOM -> "Laomedeia";
         };
      } else {
         return "Leda";
      }
   }

   public static boolean canBeHeard(class_3222 player, GirlEntity girl) {
      if (girl.sceneHushed()) {
         return false;
      } else if (!girl.isVoiceEnabled()) {
         return false;
      } else if (girl.method_5858(player) <= 1600.0) {
         return true;
      } else {
         MinecraftServer var2 = girl.method_37908().method_8503();
         long var3 = var2 == null ? 0L : var2.method_3780();
         Long var5 = TOO_FAR_SAID.get(player.method_5667());
         if (var5 == null || var3 - var5 > 3600L) {
            TOO_FAR_SAID.put(player.method_5667(), var3);
            girl.sayTo(player, "bonfie.ai.voice_too_far");
         }

         return false;
      }
   }

   private static void explainOnce(String reason, String message) {
      if (EXPLAINED.add(reason)) {
         System.out.println(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","[Bonfie] Не озвучиваю: ",".">(message));
      }
   }

   private static int boundary(String text, int from, boolean sentence) {
      for (int var3 = Math.max(0, from - 1); var3 < text.length() - 40; var3++) {
         char var4 = text.charAt(var3);
         boolean var5 = sentence ? var4 == '.' || var4 == '!' || var4 == '?' || var4 == 8230 : ",;:—–".indexOf(var4) >= 0;
         if (var5 && (var3 + 1 >= text.length() || text.charAt(var3 + 1) == ' ')) {
            return var3 + 1;
         }
      }

      return -1;
   }

   public static boolean maybeSpeak(class_3222 player, GirlEntity girl, String text, boolean answerToPlayer) {
      u var4 = u.get();
      if (text == null || text.isBlank()) {
         return false;
      } else if (!var4.isVoiceReply()) {
         explainOnce("off", "озвучка выключена (voice_reply=false в config/bonfie_ai.json)");
         return false;
      } else if (!canBeHeard(player, girl)) {
         return false;
      } else {
         MinecraftServer var5 = girl.method_37908().method_8503();
         long var6 = var5 == null ? 0L : var5.method_3780();
         if (!answerToPlayer && var6 - lastRequestTick < 80L) {
            explainOnce("busy", "фоновые реплики озвучиваются не чаще раза в 4 с — у синтеза речи тесный лимит");
            return false;
         } else {
            lastRequestTick = var6;
            A var8 = var4.resolveVoiceFor(player.method_5667());
            if (!var8.isUsable()) {
               explainOnce("nokey", "озвучивать нечем: нет ключа, умеющего синтез речи");
               return false;
            } else if (!s.supportsAudio(var8)) {
               explainOnce("provider", "выбранный провайдер не умеет синтез речи (нужен Gemini)");
               return false;
            } else if (text.length() > var4.getVoiceMaxChars()) {
               explainOnce("long", var4.getVoiceMaxChars() + "");
               return false;
            } else {
               MinecraftServer var9 = player.method_5682();
               if (var9 == null) {
                  return false;
               } else {
                  List var10 = split(text);
                  ab var11 = new ab(player.method_5667(), girl.method_5628(), var10.size(), text);
                  String var12 = voiceFor(girl, var8.provider(), var4.ttsModelName(var8.provider()));
                  String var13 = BROKEN_VOICES.contains(var12) ? "Leda" : var12;

                  for (int var14 = 0; var14 < var10.size(); var14++) {
                     int var15 = var14;
                     s.speak(var8, var4, (String)var10.get(var14), var13)
                        .whenComplete(
                           (pcm, error) -> var9.execute(
                              () -> {
                                 if (error != null) {
                                    System.err.println(var13 + error);
                                    if (String.valueOf(error).contains("429")) {
                                       explainOnce(
                                          "quota",
                                          "лимит синтеза речи на сегодня исчерпан (бесплатный тариф даёт 10 запросов в сутки) — до завтра девушки говорят только текстом"
                                       );
                                    }

                                    if (String.valueOf(error).contains("402") || String.valueOf(error).contains("Insufficient credits")) {
                                       explainOnce(
                                          "credits",
                                          "озвучка у этого провайдера платная, а на счету пусто — пополните баланс либо впишите ключ Gemini (aistudio.google.com): у него синтез речи есть и на бесплатном тарифе. Текстом она отвечает по-прежнему"
                                       );
                                    }

                                    if (String.valueOf(error).contains("data policy") || String.valueOf(error).contains("guardrail")) {
                                       explainOnce(
                                          "policy",
                                          "OpenRouter не пускает к модели озвучки: включите доступ на https://openrouter.ai/settings/privacy — текст при этом работает и без него"
                                       );
                                    }

                                    if (!"Leda".equals(var13) && BROKEN_VOICES.add((String)var13)) {
                                       System.err.println("[Bonfie] Дальше эта девушка говорит голосом Leda.");
                                    }

                                    var11.fail(var15);
                                 } else {
                                    var11.done(var15, pcm);
                                 }

                                 var11.flush(var9);
                              }
                           )
                        );
                  }

                  return true;
               }
            }
         }
      }
   }
}
