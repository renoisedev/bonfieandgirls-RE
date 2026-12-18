package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_3222;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;

public final class d {
   public static final String MUSIC = "music";
   public static final String LIVSY = "livsy";
   public static final String MODE_REST = "mode_rest";
   public static final String NOVEL = "novel";
   public static final String PROFILE = "profile";
   public static final String CHAT = "chat";
   public static final String MODE_CARETAKER = "mode_caretaker";
   public static final String GO_HOME = "go_home";
   public static final String SIT = "sit";
   public static final String MODE_RIDE = "mode_ride";
   public static final String SOUND = "sound";
   public static final String SLEEP = "sleep";
   public static final String LOOT = "loot";
   public static final String REQUEST = "request";
   public static final String STYLE = "style";
   public static final String MINE = "mine";
   public static final String DIALOGUE = "dialogue";
   public static final String SAWMILL = "sawmill";
   public static final String INVENTORY = "inventory";
   public static final String MODE_GUARD = "mode_guard";
   public static final String MODE_TREASURE = "mode_treasure";
   public static final String RADIUS = "radius";
   public static final String AI = "ai";
   public static final String INVULN = "invuln";
   public static final String WANDER_RANGE = "wander_range";
   public static final String CONVERT = "convert";
   public static final String FOLLOW_POLICY = "follow_policy";
   public static final String MODE_WANDER = "mode_wander";
   public static final String HEARTS = "hearts";
   public static final String GUITAR = "guitar";
   public static final String MINIGAME = "minigame";
   public static final String RANGED = "ranged";
   public static final String HELP = "help";
   public static final String GATHER_TASK = "gather_task";
   public static final String FREE_WILL = "free_will";
   public static final String HOME = "home";
   public static final String APPEARANCE = "appearance";
   public static final String FROZEN = "frozen";
   public static final String CARE_TASK = "care_task";
   public static final String ROUTINE = "routine";
   public static final String AUTONOMY = "autonomy";
   public static final String MODE_GATHER = "mode_gather";
   public static final String MODE_FOLLOW = "mode_follow";
   public static final String CONTACT = "contact";
   public static final String SILK = "silk";
   public static final String CHARGE = "charge";
   public static final String CANCEL = "cancel";
   public static final String MODULES = "modules";

   private static boolean isBonfie(GirlEntity girl) {
      return !(girl instanceof xY);
   }

   private static boolean isFrenni(GirlEntity girl) {
      return girl instanceof xY var1 && var1.getVariant() == CompanionVariant.FRENNI;
   }

   private d() {
   }

   public static void note(class_3222 player, GirlEntity girl, String feature) {
      if (player.method_5682() != null && girl != null && feature != null) {
         f.noteMenu(player, feature);
         if (f.hasMenu(player, required(girl))) {
            g.celebrate(player, g.USER, false);
         }
      }
   }

   static List<String> required(GirlEntity girl) {
      ArrayList var1 = new ArrayList();
      var1.add("autonomy");
      var1.add("mode_follow");
      var1.add("mode_guard");
      var1.add("mode_wander");
      var1.add("mode_caretaker");
      var1.add("mode_gather");
      var1.add("mode_treasure");
      var1.add("mode_ride");
      var1.add("mode_rest");
      var1.add("cancel");
      var1.add("sit");
      var1.add("gather_task");
      var1.add("care_task");
      var1.add("wander_range");
      var1.add("follow_policy");
      var1.add("routine");
      var1.add("dialogue");
      var1.add("help");
      var1.add("minigame");
      var1.add("music");
      var1.add("profile");
      var1.add("contact");
      var1.add("sleep");
      var1.add("request");
      var1.add("home");
      var1.add("charge");
      var1.add("mine");
      var1.add("sawmill");
      var1.add("go_home");
      var1.add("inventory");
      var1.add("sound");
      var1.add("frozen");
      var1.add("radius");
      var1.add("chat");
      var1.add("free_will");
      var1.add("invuln");
      var1.add("hearts");
      var1.add("ai");
      var1.add("novel");
      var1.add("modules");
      var1.add("loot");
      var1.add("ranged");
      if (isBonfie(girl)) {
         var1.add("guitar");
         var1.add("convert");
      }

      if (isFrenni(girl)) {
         var1.add("silk");
      }

      if (hasAppearance(girl)) {
         var1.add("appearance");
      }

      if (GirlStyle.hasChoice(girl.girlAssetId())) {
         var1.add("style");
      }

      return var1;
   }

   public static String forSetting(byte key) {
      return switch (key) {
         case 0 -> "sound";
         case 1 -> "frozen";
         case 2 -> "radius";
         case 3 -> "chat";
         case 4 -> "silk";
         case 5, 6, 7, 8 -> "appearance";
         default -> null;
         case 10, 12 -> "ai";
         case 11 -> "free_will";
         case 13 -> "hearts";
         case 14, 15 -> "style";
         case 16 -> "livsy";
      };
   }

   public static String modeFeature(BonfieMode mode) {
      return switch (mode) {
         case FOLLOW -> "mode_follow";
         case GUARD -> "mode_guard";
         case WANDER -> "mode_wander";
         case CARETAKER -> "mode_caretaker";
         case GATHER -> "mode_gather";
         case TREASURE -> "mode_treasure";
         case RIDE -> "mode_ride";
         case REST -> "mode_rest";
      };
   }

   private static boolean hasAppearance(GirlEntity girl) {
      return isBonfie(girl) ? girl.getStyle().hasAppearance() : isFrenni(girl) && !girl.getStyle().isCustom();
   }
}
