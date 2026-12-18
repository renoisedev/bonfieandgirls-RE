package ru.bonfiemod.obf;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import ru.bonfiemod.obf.qb;
import ru.bonfiemod.obf.qf;

public final class qg {
   static final Pattern LEGACY_KEYS = Pattern.compile("bonfie\\.system\\.mail\\.auto\\.(?:voice|closing)\\.[a-z_]+\\.\\d+\\b");
   static final Set<String> GIRLS = Set.of(
      "bonfie",
      "chiku",
      "fexa",
      "frenni",
      "marie",
      "elora",
      "lucia",
      "rubie",
      "goldie",
      "malo",
      "renamon",
      "roxy",
      "miko",
      "nile",
      "sammy",
      "poppi",
      "celestia",
      "ballora",
      "ffreddy",
      "ffoxy",
      "lolbit",
      "tangle",
      "ankha",
      "vilma",
      "eliza",
      "enni",
      "fluttershy",
      "rorre",
      "tsira",
      "ari",
      "siera"
   );
   static final int LETTERS_PER_GIRL = 15;
   static final int CLOSING_LINES = 3;
   static final int VOICE_LINES = 5;

   static String translated(String key) {
      String var1 = class_2561.method_43471(key).getString();
      return var1.equals(key) ? "" : var1;
   }

   public static qf letter(qb qb2, qb qb3) {
        String string = GIRLS.contains(qb2.girl) ? qb2.girl : "bonfie";
        int n = Math.max(0, qb2.autoMailSequence++);
        int n2 = Math.floorMod(n * 7 + string.hashCode(), 15);
        String string2 = class_2561.method_43471((String)((Object)("bonfie.system.mail.auto.subject." + ((int)n2)))).getString();
        String string3 = String.join((CharSequence)" ", class_2561.method_43469((String)"bonfie.system.mail.auto.greeting", (Object[])new Object[]{qb3.name}).getString(), class_2561.method_43471((String)((Object)("bonfie.system.mail.auto.topic." + ((int)n2)))).getString(), qg.translated((String)((Object)("bonfie.system.mail.auto.voice." + ((String)string) + "." + ((int)(n2 % 5))))), qg.translated((String)((Object)("bonfie.system.mail.auto.closing." + ((String)string) + "." + ((int)(n2 % 3))))));
        return new qf(string2, string3);
    }

   public static String resolveLegacyText(String body) {
      return body == null ? "" : LEGACY_KEYS.matcher(body).replaceAll(match -> Matcher.quoteReplacement(translated(match.group())));
   }

   qg() {
   }
}
