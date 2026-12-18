package ru.bonfiemod.obf;

import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3966;

public final class l {
   private static final String[] SAMMY_NAMES = new String[]{"сэмми", "самми", "sammy"};
   private static final String[] ELIZA_NAMES = new String[]{"элизабет", "elizabeth", "элиза", "элизы", "элизе", "элизу", "элизой", "eliza", "бейби", "baby"};
   private static final String[] FEXA_NAMES = new String[]{"фекса", "фекс", "fexa"};
   private static final String[] VILMA_NAMES = new String[]{"вильма", "вильмы", "вильме", "вильму", "вильмой", "vilma", "спрингтрап", "springtrap"};
   private static final String[] TANGLE_NAMES = new String[]{"тангл", "танглик", "tangle"};
   private static final String[] NYX_NAMES = new String[]{"никс", "никса", "nyx", "nix"};
   private static final String[] MAKIMA_NAMES = new String[]{"макима", "макимы", "макиме", "макиму", "макимой", "makima"};
   private static final String[] KABOOM_NAMES = new String[]{"кабуум", "кабум", "kaboom"};
   private static final String[] GOLDIE_NAMES = new String[]{"голди", "голди", "goldie", "goldy", "тайп зеро", "type zero"};
   private static final String[] FFOXY_NAMES = new String[]{"фоксетта", "фоксетты", "фоксетту", "фоксеттой", "фокси", "foxette", "foxy", "ffoxy"};
   private static final String[] SIERA_NAMES = new String[]{"сиера", "сиеры", "сиере", "сиеру", "сиерой", "siera"};
   private static final String[] SKELLIGA_NAMES = new String[]{"скелига", "скеллига", "скели", "skelliga"};
   private static final String[] RENAMON_NAMES = new String[]{"ренамун", "ренамон", "рена", "renamon", "rena"};
   private static final String[] CELESTIA_NAMES = new String[]{"селестия", "селестии", "селестию", "селестией", "celestia", "королева"};
   private static final String[] ANKHA_NAMES = new String[]{"анкха", "анкхи", "анкхе", "анкху", "анкхой", "ankha"};
   private static final String[] BALLORA_NAMES = new String[]{"баллора", "баллоры", "баллору", "баллорой", "ballora", "балерина"};
   private static final String[] LOLBIT_NAMES = new String[]{"лола", "лолы", "лолу", "лолой", "лолбит", "lola", "lolbit"};
   private static final String[] MALO_NAMES = new String[]{"мало", "malo", "mal0", "maloo"};
   private static final String[] ELORA_NAMES = new String[]{"элора", "елора", "elora", "ellora"};
   private static final String[] MIKO_NAMES = new String[]{"мико", "яэ", "гудзи", "miko", "yae", "guuji"};
   private static final String[] RORRE_NAMES = new String[]{"роррэ", "рорре", "rorre"};
   private static final String[] BONFIE_NAMES = new String[]{"бонфи", "бони", "bonfie", "bonnie"};
   private static final String[] ARI_NAMES = new String[]{"ари", "ari"};
   private static final String[] NILE_NAMES = new String[]{"найл", "нил", "царица", "nile", "queen"};
   private static final String[] FLUTTERSHY_NAMES = new String[]{"флатершай", "флаттершай", "fluttershy"};
   private static final String[] RUBIE_NAMES = new String[]{"руби", "рубби", "rubie", "ruby"};
   private static final String[] MARIE_NAMES = new String[]{"мари", "мария", "marie", "mari"};
   private static final String[] LUCIA_NAMES = new String[]{"люсия", "люся", "лусия", "lucia", "lucy"};
   private static final String[] TSIRA_NAMES = new String[]{"тсира", "тсиры", "тсире", "тсиру", "тсирой", "tsira"};
   private static final String[] FFREDDY_NAMES = new String[]{"фредерика", "фредерики", "фредерику", "фредерикой", "фредди", "frederica", "freddy", "ffreddy"};
   private static final String[] CHIKU_NAMES = new String[]{"чику", "chiku"};
   private static final String[] ENNI_NAMES = new String[]{"энни", "enni", "энард", "ennard"};
   private static final String[] FEMMI_NAMES = new String[]{"фемми", "фэмми", "femmi", "femmy"};
   private static final String SEPARATORS = " ,.:;!?-—–";
   private static final String[] ROXY_NAMES = new String[]{"рокси", "роксана", "roxy", "roxanne"};
   private static final String[] POPPI_NAMES = new String[]{"поппи", "poppi", "poppy"};
   private static final String[] FRENNI_NAMES = new String[]{"френни", "френи", "frenni", "frenny"};

   private static boolean isOwnAndClose(GirlEntity girl, class_3222 player, double range) {
      return girl.method_5805() && girl.method_6181() && girl.method_35057() == player && !girl.isDlcDormant() && girl.method_5858(player) <= range * range;
   }

   public static GirlEntity listener(class_3222 player, int hintedId) {
      if (!(player.method_37908() instanceof class_3218 var2)) {
         return null;
      } else {
         u var12 = u.get();
         if (hintedId >= 0 && var2.method_8469(hintedId) instanceof GirlEntity var4 && isOwnAndClose(var4, player, var12.getHearRange())) {
            return var4;
         } else {
            List var13 = var2.method_8390(
               GirlEntity.class,
               player.method_5829().method_1014(var12.getHearRange()),
               g -> g.method_5805() && g.method_6181() && g.method_35057() == player && !g.isDlcDormant()
            );
            if (var13.isEmpty()) {
               return null;
            } else {
               if (player.method_5682() != null) {
                  UUID var14 = y.focused(player.method_5667(), player.method_5682().method_3780());

                  for (GirlEntity var7 : var13) {
                     if (var7.method_5667().equals(var14)) {
                        return var7;
                     }
                  }
               }

               GirlEntity var15 = null;
               double var16 = Double.MAX_VALUE;

               for (GirlEntity var9 : var13) {
                  double var10 = var9.method_5858(player);
                  if (var10 < var16) {
                     var16 = var10;
                     var15 = var9;
                  }
               }

               return var15;
            }
         }
      }
   }

   private l() {
   }

   private static String findAlias(String message, String lower, String alias) {
      if (alias.isEmpty()) {
         return null;
      } else {
         int var3 = 0;

         while (true) {
            int var4 = lower.indexOf(alias, var3);
            if (var4 < 0) {
               return null;
            }

            if (isWholeWord(lower, var4, alias.length())) {
               return var4 == 0 ? stripAddress(message, alias.length()) : message;
            }

            var3 = var4 + 1;
         }
      }
   }

   public static k resolve(class_3222 player, String raw) {
      if (raw == null) {
         return null;
      } else {
         String var2 = raw.trim();
         if (var2.isEmpty()) {
            return null;
         } else if (!(player.method_37908() instanceof class_3218 var3)) {
            return null;
         } else {
            u var10 = u.get();
            List var5 = var3.method_8390(
               GirlEntity.class,
               player.method_5829().method_1014(var10.getHearRange()),
               g -> g.method_5805() && g.method_6181() && g.method_35057() == player && !g.isDlcDormant()
            );
            if (var5.isEmpty()) {
               return null;
            } else {
               for (GirlEntity var7 : var5) {
                  String var8 = afterName(var7, var2);
                  if (var8 != null) {
                     return new k(var7, var8);
                  }
               }

               GirlEntity var11 = lookedAt(player, var10.getLookRange());
               if (var11 != null && var11.method_6181() && var11.method_35057() == player) {
                  return new k(var11, var2);
               } else {
                  if (player.method_5682() != null) {
                     UUID var12 = y.focused(player.method_5667(), player.method_5682().method_3780());
                     if (var12 != null) {
                        for (GirlEntity var9 : var5) {
                           if (var9.method_5667().equals(var12)) {
                              return new k(var9, var2);
                           }
                        }
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private static String[] aliases(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> CHIKU_NAMES;
            case FEXA -> FEXA_NAMES;
            case FRENNI -> FRENNI_NAMES;
            case MARIE -> MARIE_NAMES;
            case ELORA -> ELORA_NAMES;
            case LUCIA -> LUCIA_NAMES;
            case RUBIE -> RUBIE_NAMES;
            case GOLDIE -> GOLDIE_NAMES;
            case MALO -> MALO_NAMES;
            case RENAMON -> RENAMON_NAMES;
            case ROXY -> ROXY_NAMES;
            case MIKO -> MIKO_NAMES;
            case NILE -> NILE_NAMES;
            case SAMMY -> SAMMY_NAMES;
            case POPPI -> POPPI_NAMES;
            case CELESTIA -> CELESTIA_NAMES;
            case BALLORA -> BALLORA_NAMES;
            case FFREDDY -> FFREDDY_NAMES;
            case FFOXY -> FFOXY_NAMES;
            case LOLBIT -> LOLBIT_NAMES;
            case ANKHA -> ANKHA_NAMES;
            case VILMA -> VILMA_NAMES;
            case ELIZA -> ELIZA_NAMES;
            case ENNI -> ENNI_NAMES;
            case FLUTTERSHY -> FLUTTERSHY_NAMES;
            case RORRE -> RORRE_NAMES;
            case TSIRA -> TSIRA_NAMES;
            case ARI -> ARI_NAMES;
            case SIERA -> SIERA_NAMES;
            case FEMMI -> FEMMI_NAMES;
            case MAKIMA -> MAKIMA_NAMES;
            case TANGLE -> TANGLE_NAMES;
            case NYX -> NYX_NAMES;
            case SKELLIGA -> SKELLIGA_NAMES;
            case KABOOM -> KABOOM_NAMES;
         };
      } else {
         return BONFIE_NAMES;
      }
   }

   private static String stripAddress(String message, int cut) {
      String var2 = message.substring(cut);
      int var3 = 0;

      while (var3 < var2.length() && " ,.:;!?-—–".indexOf(var2.charAt(var3)) >= 0) {
         var3++;
      }

      var2 = var2.substring(var3).trim();
      return var2.isEmpty() ? message : var2;
   }

   private static GirlEntity lookedAt(class_3222 player, double range) {
      class_243 var3 = player.method_33571();
      class_243 var4 = player.method_5828(1.0F);
      class_243 var5 = var3.method_1019(var4.method_1021(range));
      class_238 var6 = player.method_5829().method_18804(var4.method_1021(range)).method_1014(1.0);
      class_3966 var7 = class_1675.method_18075(player, var3, var5, var6, e -> e instanceof GirlEntity && e.method_5805(), range * range);
      return var7 != null && var7.method_17782() instanceof GirlEntity var8 ? var8 : null;
   }

   private static boolean isWholeWord(String lower, int at, int length) {
      if (at > 0 && " ,.:;!?-—–".indexOf(lower.charAt(at - 1)) < 0) {
         return false;
      } else {
         int var3 = at + length;
         return var3 >= lower.length() || " ,.:;!?-—–".indexOf(lower.charAt(var3)) >= 0;
      }
   }

   public static String afterName(GirlEntity girl, String rawMessage) {
      if (girl != null && rawMessage != null) {
         String var2 = rawMessage.trim();
         String var3 = var2.toLowerCase(Locale.ROOT);
         if (girl.method_16914() && girl.method_5797() != null) {
            String var4 = findAlias(var2, var3, girl.method_5797().getString().toLowerCase(Locale.ROOT));
            if (var4 != null) {
               return var4;
            }
         }

         for (String var7 : aliases(girl)) {
            String var8 = findAlias(var2, var3, var7);
            if (var8 != null) {
               return var8;
            }
         }

         return null;
      } else {
         return null;
      }
   }
}
