package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;

public final class tX {
   public static final int PER_SQUISH = 6;
   public static final String[] FAMILIES = new String[]{"shoulder", "hug", "pillow", "lap", "hand", "clean", "pet", "thighs", "squeeze"};
   public static final int PER_SPOT = 4;
   private static final int SQUEEZE_GAP = 160;
   public static final int PER_FAMILY = 8;
   private static final int AFTER_SQUEEZE = 200;
   private static final int RETRY = 40;
   private static final int SQUISH_GAP = 300;
   public static final String[] SQUISH_PARTS = new String[]{"start", "face", "ear", "end", "idle"};
   private static final int PET_GAP = 600;

   public static void squish(GirlEntity girl, String part) {
      if ("bonfie".equals(girl.girlAssetId())) {
         String var2 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","scene.squish_">(part);
         String var3 = co.pick(girl, var2, squishPool(girl, part));
         if (var3 != null) {
            boolean var4 = "face".equals(part) || "ear".equals(part);
            girl.speakToOwner(class_2561.method_43471(var3), var4 ? 300 : 0, SpeechPriority.REACTION, var4 ? "scene.squish_press" : var2);
            if (girl.nextSceneLine() < girl.field_6012 + 200) {
               girl.setNextSceneLine(girl.field_6012 + 200);
            }
         }
      }
   }

   public static void pet(GirlEntity girl, String spot) {
      boolean var2 = spot != null && (!"ear".equals(spot) || "bonfie".equals(girl.girlAssetId())) && girl.method_6051().method_43057() < 0.7F;
      String var3 = var2 ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","pet_">(spot) : "pet";
      String[] var4;
      if (var2) {
         var4 = new String[4];

         for (int var5 = 0; var5 < 4; var5++) {
            var4[var5] = girl.girlAssetId() + var3 + (var5 + 1);
         }
      } else {
         var4 = pool(girl, "pet");
      }

      String var6 = co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","scene.">(var3), var4);
      if (var6 != null) {
         girl.speakToOwner(class_2561.method_43471(var6), 600, SpeechPriority.REACTION, "scene.pet");
      }
   }

   public static void squeeze(GirlEntity girl) {
      String var1 = co.pick(girl, "scene.squeeze", pool(girl, "squeeze"));
      if (var1 != null) {
         girl.speakToOwner(class_2561.method_43471(var1), 160, SpeechPriority.REACTION, "scene.squeeze");
         if (girl.nextSceneLine() < girl.field_6012 + 200) {
            girl.setNextSceneLine(girl.field_6012 + 200);
         }
      }
   }

   public static String familyOf(byte lapKind) {
      return switch (lapKind) {
         case 1 -> "shoulder";
         case 2 -> "hug";
         case 3 -> "pillow";
         case 4 -> "thighs";
         default -> "lap";
      };
   }

   public static String familyOf(GirlEntity girl) {
      return tP.ownSit(girl) && girl.getLapKind() == 3 ? "lap" : familyOf(girl.getLapKind());
   }

   public static void squishTick(GirlEntity girl, int min, int spread) {
      if (due(girl) && "bonfie".equals(girl.girlAssetId())) {
         boolean var3 = false;
         if (girl.method_35057() instanceof class_3222 var4) {
            String var6 = co.pick(girl, "scene.squish_idle", squishPool(girl, "idle"));
            var3 = var6 != null && co.say(girl, var4, class_2561.method_43471(var6), SpeechPriority.REACTION, "scene.squish_idle");
         }

         if (var3) {
            schedule(girl, min, spread);
         } else {
            schedule(girl, 40, 20);
         }
      }
   }

   private static String[] squishPool(GirlEntity girl, String part) {
      String[] var2 = new String[6];

      for (int var3 = 0; var3 < 6; var3++) {
         var2[var3] = girl.girlAssetId() + part + (var3 + 1);
      }

      return var2;
   }

   public static boolean ambient(GirlEntity girl, String family) {
      if (girl.method_35057() instanceof class_3222 var2) {
         String var4 = co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","scene.">(family), pool(girl, family));
         return var4 == null
            ? false
            : co.say(
               girl,
               var2,
               class_2561.method_43471(var4),
               SpeechPriority.REACTION,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","scene.">(family)
            );
      } else {
         return false;
      }
   }

   public static void schedule(GirlEntity girl, int min, int spread) {
      girl.setNextSceneLine(girl.field_6012 + min + girl.method_6051().method_43048(Math.max(1, spread)));
   }

   private tX() {
   }

   public static String[] pool(GirlEntity girl, String family) {
      String[] var2 = new String[8];

      for (int var3 = 0; var3 < 8; var3++) {
         var2[var3] = girl.girlAssetId() + family + (var3 + 1);
      }

      return var2;
   }

   public static void tick(GirlEntity girl, String family, int min, int spread) {
      if (due(girl)) {
         if (ambient(girl, family)) {
            schedule(girl, min, spread);
         } else {
            schedule(girl, 40, 20);
         }
      }
   }

   public static boolean due(GirlEntity girl) {
      return girl.nextSceneLine() > 0 && girl.field_6012 >= girl.nextSceneLine();
   }
}
