package ru.bonfiemod.obf;

import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3222;
import net.minecraft.class_7923;

public final class Y {
   private static final double LOOK_WEIGHT = 12.0;
   private static final String[][] NAMES = new String[][]{
      {"zombie", "зомби"},
      {"skeleton", "скелет"},
      {"creeper", "крипер", "крипр"},
      {"spider", "паук"},
      {"enderman", "эндермен", "эндерман"},
      {"witch", "ведьм"},
      {"drowned", "утоплен"},
      {"husk", "кадавр"},
      {"stray", "стрей", "зимогор"},
      {"phantom", "фантом"},
      {"blaze", "ифрит", "блейз"},
      {"ghast", "гаст"},
      {"slime", "слизень", "слизн"},
      {"magma_cube", "магмовый куб", "лавовый куб"},
      {"piglin", "пиглин"},
      {"hoglin", "хоглин"},
      {"zombified_piglin", "зомби-пиглин", "свинозомби"},
      {"wither_skeleton", "визер-скелет", "иссушитель скелет"},
      {"pillager", "разбойник", "мародер"},
      {"vindicator", "поборник"},
      {"evoker", "заклинатель"},
      {"ravager", "разоритель"},
      {"silverfish", "чешуйниц"},
      {"endermite", "эндермит"},
      {"guardian", "страж"},
      {"shulker", "шалкер"},
      {"cow", "коров"},
      {"pig", "свин"},
      {"sheep", "овц", "баран"},
      {"chicken", "куриц", "курон", "петух"},
      {"rabbit", "кролик"},
      {"wolf", "волк"}
   };
   private static final double SEARCH_RADIUS = 32.0;

   public static class_1309 find(GirlEntity girl, class_3222 player, String id) {
      String var3 = normalize(id);
      class_243 var4 = player.method_33571();
      class_243 var5 = player.method_5828(1.0F);
      class_238 var6 = player.method_5829().method_1014(32.0);
      class_1309 var7 = null;
      double var8 = Double.NEGATIVE_INFINITY;

      for (class_1309 var11 : player.method_37908().method_8390(class_1309.class, var6, e -> allowed(e, girl, player))) {
         boolean var12 = var3.isEmpty() || typeMatches(var11, var3);
         if ((var3.isEmpty() || var12) && (!var3.isEmpty() || var11 instanceof class_1569)) {
            double var13 = Math.sqrt(var11.method_5858(player));
            class_243 var15 = var11.method_19538().method_1031(0.0, var11.method_17682() * 0.5, 0.0).method_1020(var4).method_1029();
            double var16 = var5.method_1026(var15);
            double var18 = var16 * 12.0 - var13;
            if (var18 > var8) {
               var8 = var18;
               var7 = var11;
            }
         }
      }

      return var7;
   }

   private Y() {
   }

   private static String normalize(String raw) {
      if (raw == null) {
         return "";
      } else {
         String var1 = raw.trim().toLowerCase(Locale.ROOT).replace('ё', 'е').replace('-', '_');
         return !var1.equals("nearest") && !var1.equals("any") && !var1.equals("it") && !var1.equals("mob") && !var1.equals("this") && !var1.equals("target")
            ? var1
            : "";
      }
   }

   private static boolean typeMatches(class_1297 entity, String want) {
      class_1299 var2 = entity.method_5864();
      String var3 = class_7923.field_41177.method_10221(var2).method_12832();
      if (!var3.equals(want) && !want.contains(var3)) {
         for (String[] var7 : NAMES) {
            if (var7[0].equals(var3)) {
               for (int var8 = 1; var8 < var7.length; var8++) {
                  if (want.contains(var7[var8])) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static boolean allowed(class_1309 e, GirlEntity girl, class_1657 player) {
      if (!e.method_5805() || e == girl || e == player) {
         return false;
      } else {
         return !(e instanceof class_1657) && !(e instanceof GirlEntity) ? !(e instanceof class_1321 var3 && var3.method_6181()) : false;
      }
   }
}
