package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;

public final class L {
   private static final String GRAMMAR = "- Write like a native speaker of that language talks: natural word order, correct case endings, verb forms and agreement, only real words. You are a girl: about yourself use feminine forms where the language has grammatical gender. Every line must make sense on its own and follow from what was just said. If example lines, a draft or the context are in another language, rephrase the meaning freely — never translate them word for word.";
   private static final Map<String, String> NAMES = new HashMap<>();
   private static final Map<UUID, String> BY_PLAYER = new HashMap<>();

   public static String rule(class_1657 player) {
      String var1 = nameFor(player);
      return var1 == null
         ? "- Answer in the language the player writes in. Never mention this rule.\n- Write like a native speaker of that language talks: natural word order, correct case endings, verb forms and agreement, only real words. You are a girl: about yourself use feminine forms where the language has grammatical gender. Every line must make sense on its own and follow from what was just said. If example lines, a draft or the context are in another language, rephrase the meaning freely — never translate them word for word."
         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","- Answer in ",". Always, whatever language other lines are in. Never mention this rule.\n- Write like a native speaker of that language talks: natural word order, correct case endings, verb forms and agreement, only real words. You are a girl: about yourself use feminine forms where the language has grammatical gender. Every line must make sense on its own and follow from what was just said. If example lines, a draft or the context are in another language, rephrase the meaning freely — never translate them word for word.">(
            var1
         );
   }

   public static void remember(UUID player, String code) {
      if (code != null && !code.isBlank()) {
         BY_PLAYER.put(player, code.trim().toLowerCase(Locale.ROOT));
      }
   }

   private L() {
   }

   public static void forget(UUID player) {
      BY_PLAYER.remove(player);
   }

   static {
      NAMES.put("ru_ru", "Russian");
      NAMES.put("uk_ua", "Ukrainian");
      NAMES.put("be_by", "Belarusian");
      NAMES.put("en_us", "English");
      NAMES.put("en_gb", "English");
      NAMES.put("de_de", "German");
      NAMES.put("fr_fr", "French");
      NAMES.put("es_es", "Spanish");
      NAMES.put("es_mx", "Spanish");
      NAMES.put("pt_br", "Portuguese");
      NAMES.put("pt_pt", "Portuguese");
      NAMES.put("pl_pl", "Polish");
      NAMES.put("it_it", "Italian");
      NAMES.put("tr_tr", "Turkish");
      NAMES.put("zh_cn", "Chinese");
      NAMES.put("zh_tw", "Chinese");
      NAMES.put("ja_jp", "Japanese");
      NAMES.put("ko_kr", "Korean");
   }

   public static String nameFor(class_1657 player) {
      String var1 = BY_PLAYER.get(player.method_5667());
      if (var1 == null) {
         return null;
      } else {
         String var2 = NAMES.get(var1);
         return var2 != null ? var2 : var1;
      }
   }
}
