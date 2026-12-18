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
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.A;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.ab;
import ru.bonfiemod.obf.s;
import ru.bonfiemod.obf.u;
import ru.bonfiemod.obf.xY;

public final class ac {
   static final int MIN_SPLIT_CHARS = 90;
   static final double FIRST_PIECE_SHARE = 0.25;
   static final String FALLBACK_VOICE = "Leda";
   static final Set<String> EXPLAINED = new HashSet<>();
   static final Map<UUID, Long> TOO_FAR_SAID = new HashMap<>();
   static final int MIN_PIECE_CHARS = 40;
   static final int MAX_PIECES = 2;
   static final String CLAUSE_MARKS = ",;:—–";
   static final double VOICE_RANGE = 40.0;
   static final Set<String> BROKEN_VOICES = new HashSet<>();
   static long lastRequestTick = -2305843009213693952L;
   static final int FIRST_PIECE_MIN_CHARS = 12;
   static final int TOO_FAR_COOLDOWN = 3600;
   static final double VOICE_RANGE_SQ = 1600.0;
   static final int REQUEST_GAP_TICKS = 80;

   static int ticksOf(int bytes) {
      return (int)Math.round(bytes / 2.0 / 24000.0 * 20.0);
   }

   static GirlEntity girlOf(class_3222 player, int id) {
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

   ac() {
   }

   static String grokVoiceFor(GirlEntity girl) {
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

   static void send(class_3222 class_32222, int n, byte[] byArray, boolean bl, boolean bl2) {
        if (byArray.length > 900000) {
            System.err.println((String)((Object)("[Bonfie] Кусок озвучки слишком длинный (" + ((int)byArray.length) + " байт) — пропускаю.")));
            return;
        }
        class_2540 class_25402 = PacketByteBufs.create();
        class_25402.writeInt(n);
        class_25402.writeBoolean(bl);
        class_25402.writeBoolean(bl2);
        class_25402.method_10813(byArray);
        ServerPlayNetworking.send((class_3222)class_32222, (class_2960)Ev.VOICE_REPLY, (class_2540)class_25402);
    }

   static String openAiVoiceFor(GirlEntity girl) {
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
      ArrayList<java.lang.String> var1 = new ArrayList(2);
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

   static String geminiVoiceFor(GirlEntity girl) {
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

   static void explainOnce(String reason, String message) {
      if (EXPLAINED.add(reason)) {
         System.out.println("[Bonfie] Не озвучиваю: " + (message) + ".");
      }
   }

   static int boundary(String text, int from, boolean sentence) {
      for (int var3 = Math.max(0, from - 1); var3 < text.length() - 40; var3++) {
         char var4 = text.charAt(var3);
         boolean var5 = sentence ? var4 == '.' || var4 == '!' || var4 == '?' || var4 == 8230 : ",;:—–".indexOf(var4) >= 0;
         if (var5 && (var3 + 1 >= text.length() || text.charAt(var3 + 1) == ' ')) {
            return var3 + 1;
         }
      }

      return -1;
   }

   public static boolean maybeSpeak(class_3222 class_32222, GirlEntity girlEntity, String string, boolean bl) {
        long l;
        u u2 = u.get();
        if (string == null || string.isBlank()) {
            return false;
        }
        if (!u2.isVoiceReply()) {
            ac.explainOnce("off", "\u043e\u0437\u0432\u0443\u0447\u043a\u0430 \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u0430 (voice_reply=false \u0432 config/bonfie_ai.json)");
            return false;
        }
        if (!ac.canBeHeard(class_32222, girlEntity)) {
            return false;
        }
        MinecraftServer minecraftServer = girlEntity.method_37908().method_8503();
        long l2 = l = minecraftServer == null ? 0L : (long)minecraftServer.method_3780();
        if (!bl && l - lastRequestTick < 80L) {
            ac.explainOnce("busy", "\u0444\u043e\u043d\u043e\u0432\u044b\u0435 \u0440\u0435\u043f\u043b\u0438\u043a\u0438 \u043e\u0437\u0432\u0443\u0447\u0438\u0432\u0430\u044e\u0442\u0441\u044f \u043d\u0435 \u0447\u0430\u0449\u0435 \u0440\u0430\u0437\u0430 \u0432 4 \u0441 \u2014 \u0443 \u0441\u0438\u043d\u0442\u0435\u0437\u0430 \u0440\u0435\u0447\u0438 \u0442\u0435\u0441\u043d\u044b\u0439 \u043b\u0438\u043c\u0438\u0442");
            return false;
        }
        lastRequestTick = l;
        A a = u2.resolveVoiceFor(class_32222.method_5667());
        if (!a.isUsable()) {
            ac.explainOnce("nokey", "\u043e\u0437\u0432\u0443\u0447\u0438\u0432\u0430\u0442\u044c \u043d\u0435\u0447\u0435\u043c: \u043d\u0435\u0442 \u043a\u043b\u044e\u0447\u0430, \u0443\u043c\u0435\u044e\u0449\u0435\u0433\u043e \u0441\u0438\u043d\u0442\u0435\u0437 \u0440\u0435\u0447\u0438");
            return false;
        }
        if (!s.supportsAudio(a)) {
            ac.explainOnce("provider", "\u0432\u044b\u0431\u0440\u0430\u043d\u043d\u044b\u0439 \u043f\u0440\u043e\u0432\u0430\u0439\u0434\u0435\u0440 \u043d\u0435 \u0443\u043c\u0435\u0435\u0442 \u0441\u0438\u043d\u0442\u0435\u0437 \u0440\u0435\u0447\u0438 (\u043d\u0443\u0436\u0435\u043d Gemini)");
            return false;
        }
        if (string.length() > u2.getVoiceMaxChars()) {
            ac.explainOnce("long", (String)((Object)("реплика длиннее voice_max_chars (" + ((int)u2.getVoiceMaxChars()) + ") — поднимите предел в конфиге")));
            return false;
        }
        MinecraftServer minecraftServer2 = class_32222.method_5682();
        if (minecraftServer2 == null) {
            return false;
        }
        List<String> list = ac.split(string);
        ab ab2 = new ab(class_32222.method_5667(), girlEntity.method_5628(), list.size(), string);
        String string2 = ac.voiceFor(girlEntity, a.provider(), u2.ttsModelName(a.provider()));
        String string3 = BROKEN_VOICES.contains(string2) ? FALLBACK_VOICE : string2;
        for (int i = 0; i < list.size(); ++i) {
            int n = i;
            s.speak(a, u2, list.get(i), string3).whenComplete((byArray, throwable) -> minecraftServer2.execute(() -> {
                if (throwable != null) {
                    System.err.println((String)((Object)("[Bonfie] Озвучка не вышла (голос " + ((String)string3) + "): " + ((Throwable)throwable))));
                    if (String.valueOf(throwable).contains("429")) {
                        ac.explainOnce("quota", "\u043b\u0438\u043c\u0438\u0442 \u0441\u0438\u043d\u0442\u0435\u0437\u0430 \u0440\u0435\u0447\u0438 \u043d\u0430 \u0441\u0435\u0433\u043e\u0434\u043d\u044f \u0438\u0441\u0447\u0435\u0440\u043f\u0430\u043d (\u0431\u0435\u0441\u043f\u043b\u0430\u0442\u043d\u044b\u0439 \u0442\u0430\u0440\u0438\u0444 \u0434\u0430\u0451\u0442 10 \u0437\u0430\u043f\u0440\u043e\u0441\u043e\u0432 \u0432 \u0441\u0443\u0442\u043a\u0438) \u2014 \u0434\u043e \u0437\u0430\u0432\u0442\u0440\u0430 \u0434\u0435\u0432\u0443\u0448\u043a\u0438 \u0433\u043e\u0432\u043e\u0440\u044f\u0442 \u0442\u043e\u043b\u044c\u043a\u043e \u0442\u0435\u043a\u0441\u0442\u043e\u043c");
                    }
                    if (String.valueOf(throwable).contains("402") || String.valueOf(throwable).contains("Insufficient credits")) {
                        ac.explainOnce("credits", "\u043e\u0437\u0432\u0443\u0447\u043a\u0430 \u0443 \u044d\u0442\u043e\u0433\u043e \u043f\u0440\u043e\u0432\u0430\u0439\u0434\u0435\u0440\u0430 \u043f\u043b\u0430\u0442\u043d\u0430\u044f, \u0430 \u043d\u0430 \u0441\u0447\u0435\u0442\u0443 \u043f\u0443\u0441\u0442\u043e \u2014 \u043f\u043e\u043f\u043e\u043b\u043d\u0438\u0442\u0435 \u0431\u0430\u043b\u0430\u043d\u0441 \u043b\u0438\u0431\u043e \u0432\u043f\u0438\u0448\u0438\u0442\u0435 \u043a\u043b\u044e\u0447 Gemini (aistudio.google.com): \u0443 \u043d\u0435\u0433\u043e \u0441\u0438\u043d\u0442\u0435\u0437 \u0440\u0435\u0447\u0438 \u0435\u0441\u0442\u044c \u0438 \u043d\u0430 \u0431\u0435\u0441\u043f\u043b\u0430\u0442\u043d\u043e\u043c \u0442\u0430\u0440\u0438\u0444\u0435. \u0422\u0435\u043a\u0441\u0442\u043e\u043c \u043e\u043d\u0430 \u043e\u0442\u0432\u0435\u0447\u0430\u0435\u0442 \u043f\u043e-\u043f\u0440\u0435\u0436\u043d\u0435\u043c\u0443");
                    }
                    if (String.valueOf(throwable).contains("data policy") || String.valueOf(throwable).contains("guardrail")) {
                        ac.explainOnce("policy", "OpenRouter \u043d\u0435 \u043f\u0443\u0441\u043a\u0430\u0435\u0442 \u043a \u043c\u043e\u0434\u0435\u043b\u0438 \u043e\u0437\u0432\u0443\u0447\u043a\u0438: \u0432\u043a\u043b\u044e\u0447\u0438\u0442\u0435 \u0434\u043e\u0441\u0442\u0443\u043f \u043d\u0430 https://openrouter.ai/settings/privacy \u2014 \u0442\u0435\u043a\u0441\u0442 \u043f\u0440\u0438 \u044d\u0442\u043e\u043c \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 \u0438 \u0431\u0435\u0437 \u043d\u0435\u0433\u043e");
                    }
                    if (!FALLBACK_VOICE.equals(string3) && BROKEN_VOICES.add(string3)) {
                        System.err.println("[Bonfie] \u0414\u0430\u043b\u044c\u0448\u0435 \u044d\u0442\u0430 \u0434\u0435\u0432\u0443\u0448\u043a\u0430 \u0433\u043e\u0432\u043e\u0440\u0438\u0442 \u0433\u043e\u043b\u043e\u0441\u043e\u043c Leda.");
                    }
                    ab2.fail(n);
                } else {
                    ab2.done(n, (byte[])byArray);
                }
                ab2.flush(minecraftServer2);
            }));
        }
        return true;
    }
}
