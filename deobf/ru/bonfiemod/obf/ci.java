package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.memory.MemoryKind;

public final class ci {
   private static final int HERE_VARIANTS = 3;
   private static final int PLAYER_GAP = 8400;
   private static final int WHEN_VARIANTS = 3;
   private static final Map<UUID, Long> NEXT_PLAYER = new HashMap<>();
   private static final int WHEN_CHANCE = 100;
   private static final int GIRL_GAP = 19200;
   public static final double PLACE_RADIUS = 24.0;
   private static final String[] GIRL_IDS = new String[]{
      "bonfie",
      "chiku",
      "fexa",
      "frenni",
      "marie",
      "elora",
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
      "siera",
      "femmi",
      "makima",
      "nyx",
      "skelliga",
      "kaboom"
   };
   private static final Map<UUID, Long> NEXT_GIRL = new HashMap<>();
   private static final int GIRL_EXTRA = 12000;

   public static class_2561 compose(GirlEntity girl, Dk episode, boolean here) {
      String var3 = girlId(girl);
      int var4 = lineVariants(var3);
      String[] var5 = new String[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = episode.kind().lineKey(var3, var6 + 1);
      }

      String var10 = co.pick(
         girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","memory/">(episode.kind().getId()), var5
      );
      class_5250 var7 = class_2561.method_43471(var10);
      if (here) {
         String[] var8 = new String[3];

         for (int var9 = 0; var9 < 3; var9++) {
            var8[var9] = var3 + (var9 + 1);
         }

         var7 = class_2561.method_43471(co.pick(girl, "memory/here", var8)).method_27693(" ").method_10852(var7);
      }

      if (girl.method_6051().method_43048(256) < 100) {
         var7 = var7.method_27693(" ").method_10852(class_2561.method_43471(whenKey(girl, girl.getMemory().daysSince(episode))));
      }

      return var7;
   }

   private static void spend(GirlEntity girl, class_1657 owner) {
      long var2 = girl.method_37908().method_8510();
      NEXT_GIRL.put(girl.method_5667(), var2 + 19200L + girl.method_6051().method_43048(12000));
      NEXT_PLAYER.put(owner.method_5667(), var2 + 8400L);
   }

   public static boolean tryRecallAny(GirlEntity girl, class_1657 owner) {
      if (!ready(girl, owner)) {
         return false;
      } else {
         Dk var2 = girl.getMemory().recall();
         if (var2 == null) {
            return false;
         } else if (!girl.sayTo(owner, compose(girl, var2, false), SpeechPriority.AMBIENT, "memory/recall")) {
            return false;
         } else {
            spend(girl, owner);
            return true;
         }
      }
   }

   public static boolean hasAnything(GirlEntity girl) {
      return !girl.getMemory().isEmpty();
   }

   public static String girlId(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case CHIKU -> GIRL_IDS[1];
            case FEXA -> GIRL_IDS[2];
            case FRENNI -> GIRL_IDS[3];
            case MARIE -> GIRL_IDS[4];
            case ELORA -> GIRL_IDS[5];
            case LUCIA -> "lucia";
            case RUBIE -> GIRL_IDS[6];
            case GOLDIE -> GIRL_IDS[7];
            case MALO -> GIRL_IDS[8];
            case RENAMON -> GIRL_IDS[9];
            case ROXY -> GIRL_IDS[10];
            case MIKO -> GIRL_IDS[11];
            case NILE -> GIRL_IDS[12];
            case SAMMY -> GIRL_IDS[13];
            case POPPI -> GIRL_IDS[14];
            case CELESTIA -> GIRL_IDS[15];
            case BALLORA -> GIRL_IDS[16];
            case FFREDDY -> GIRL_IDS[17];
            case FFOXY -> GIRL_IDS[18];
            case LOLBIT -> GIRL_IDS[19];
            case ANKHA -> GIRL_IDS[21];
            case VILMA -> GIRL_IDS[22];
            case ELIZA -> GIRL_IDS[23];
            case ENNI -> GIRL_IDS[24];
            case FLUTTERSHY -> GIRL_IDS[25];
            case RORRE -> GIRL_IDS[26];
            case TSIRA -> GIRL_IDS[27];
            case ARI -> GIRL_IDS[28];
            case SIERA -> GIRL_IDS[29];
            case FEMMI -> GIRL_IDS[30];
            case MAKIMA -> GIRL_IDS[31];
            case TANGLE -> GIRL_IDS[20];
            case NYX -> GIRL_IDS[32];
            case SKELLIGA -> GIRL_IDS[33];
            case KABOOM -> GIRL_IDS[34];
         };
      } else {
         return GIRL_IDS[0];
      }
   }

   private ci() {
   }

   public static boolean tellScene(GirlEntity girl, class_1657 owner, Dk episode, boolean here, String tag) {
      if (episode == null) {
         return false;
      } else if (!girl.sayTo(owner, compose(girl, episode, here), SpeechPriority.RESPONSE, tag)) {
         return false;
      } else {
         spend(girl, owner);
         return true;
      }
   }

   public static boolean tryRecallPlace(GirlEntity girl, class_1657 owner) {
      if (!ready(girl, owner)) {
         return false;
      } else {
         Dk var2 = girl.getMemory().recallHere(24.0);
         if (var2 == null) {
            return false;
         } else if (!girl.sayTo(owner, compose(girl, var2, true), SpeechPriority.AMBIENT, "memory/place")) {
            return false;
         } else {
            spend(girl, owner);
            return true;
         }
      }
   }

   public static boolean ready(GirlEntity girl, class_1657 owner) {
      long var2 = girl.method_37908().method_8510();
      Long var4 = NEXT_GIRL.get(girl.method_5667());
      if (var4 != null && var2 < var4) {
         return false;
      } else {
         Long var5 = NEXT_PLAYER.get(owner.method_5667());
         return var5 == null || var2 >= var5;
      }
   }

   public static MemoryKind[] kinds() {
      return MemoryKind.values();
   }

   private static String whenKey(GirlEntity girl, long days) {
      String var3;
      if (days <= 1L) {
         var3 = "yesterday";
      } else if (days == 2L) {
         var3 = "before";
      } else if (days < 7L) {
         var3 = "recent";
      } else if (days < 25L) {
         var3 = "while";
      } else {
         var3 = "long";
      }

      String[] var4 = new String[3];

      for (int var5 = 0; var5 < 3; var5++) {
         var4[var5] = var3 + (var5 + 1);
      }

      return co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","memory/ago/">(var3), var4);
   }

   public static int lineVariants(String girlId) {
      return MemoryKind.lineVariants(girlId);
   }
}
