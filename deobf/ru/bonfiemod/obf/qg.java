package ru.bonfiemod.obf;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;

public final class qg {
   private static final Pattern LEGACY_KEYS = Pattern.compile("bonfie\\.system\\.mail\\.auto\\.(?:voice|closing)\\.[a-z_]+\\.\\d+\\b");
   private static final Set<String> GIRLS = Set.of(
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
   private static final int LETTERS_PER_GIRL = 15;
   private static final int CLOSING_LINES = 3;
   private static final int VOICE_LINES = 5;

   private static String translated(String key) {
      String var1 = class_2561.method_43471(key).getString();
      return var1.equals(key) ? "" : var1;
   }

   public static qf letter(qb sender, qb recipient) {
      String var2 = GIRLS.contains(sender.girl) ? sender.girl : "bonfie";
      int var3 = Math.max(0, sender.autoMailSequence++);
      int var4 = Math.floorMod(var3 * 7 + var2.hashCode(), 15);
      String var5 = class_2561.method_43471(var4 + "").getString();
      String var6 = String.join(
         " ",
         class_2561.method_43469("bonfie.system.mail.auto.greeting", new Object[]{recipient.name}).getString(),
         class_2561.method_43471(var4 + "").getString(),
         translated(var2 + var4 % 5),
         translated(var2 + var4 % 3)
      );
      return new qf(var5, var6);
   }

   public static String resolveLegacyText(String body) {
      return body == null ? "" : LEGACY_KEYS.matcher(body).replaceAll(match -> Matcher.quoteReplacement(translated(match.group())));
   }

   private qg() {
   }
}
