package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.sound.BonfieSong;
import net.minecraft.class_1935;
import net.minecraft.class_437;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kd;
import ru.bonfiemod.obf.pc;

public class hA extends iX {
   static final Object[][] ELORA_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.dialogue_category_screen.42", class_1802.field_17525},
      {"compliments", "bonfie.dialogue_category_screen.43", class_1802.field_17502},
      {"casual", "bonfie.dialogue_category_screen.44", class_1802.field_8674},
      {"life", "bonfie.dialogue_category_screen.45", class_1802.field_8229},
      {"stories", "bonfie.dialogue_category_screen.46", class_1802.field_8598},
      {"jokes", "bonfie.dialogue_category_screen.47", class_1802.field_8777},
      {"flirt", "bonfie.dialogue_category_screen.48", class_1802.field_8880},
      {"status", "bonfie.dialogue_category_screen.49", class_1802.field_8463},
      {"dreams", "bonfie.dialogue_category_screen.50", class_1802.field_8153},
      {"jealousy", "bonfie.dialogue_category_screen.51", class_1802.field_8070},
      {"night", "bonfie.dialogue_category_screen.52", class_1802.field_16539},
      {"tail", "bonfie.dialogue_category_screen.53", class_1802.field_8614},
      {"promises", "bonfie.dialogue_category_screen.54", class_1802.field_8397},
      {"mischief", "bonfie.dialogue_category_screen.55", class_1802.field_20414}
   };
   static final Object[][] ARI_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.topic.ari.greeting", class_1802.field_17525},
      {"compliments", "bonfie.topic.ari.compliments", class_1802.field_17502},
      {"casual", "bonfie.topic.ari.casual", class_1802.field_8674},
      {"life", "bonfie.topic.ari.life", class_1802.field_8229},
      {"stories", "bonfie.topic.ari.stories", class_1802.field_8598},
      {"jokes", "bonfie.topic.ari.jokes", class_1802.field_8777},
      {"flirt", "bonfie.topic.ari.flirt", class_1802.field_8880},
      {"status", "bonfie.topic.ari.status", class_1802.field_8463},
      {"dreams", "bonfie.topic.ari.dreams", class_1802.field_8153}
   };
   static final Object[][] MAKIMA_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.topic.makima.greeting", class_1802.field_17525},
      {"casual", "bonfie.topic.makima.casual", class_1802.field_8674},
      {"jokes", "bonfie.topic.makima.jokes", class_1802.field_8777},
      {"compliments", "bonfie.topic.makima.compliments", class_1802.field_17502},
      {"flirt", "bonfie.topic.makima.flirt", class_1802.field_8880},
      {"feelings", "bonfie.topic.makima.feelings", class_1802.field_17511},
      {"life", "bonfie.topic.makima.life", class_1802.field_8229},
      {"dreams", "bonfie.topic.makima.dreams", class_1802.field_8153},
      {"status", "bonfie.topic.makima.status", class_1802.field_8463}
   };
   static final Object[][] RUBIE_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.dialogue_category_screen.73", class_1802.field_17525},
      {"compliments", "bonfie.dialogue_category_screen.74", class_1802.field_17502},
      {"casual", "bonfie.dialogue_category_screen.75", class_1802.field_8674},
      {"life", "bonfie.dialogue_category_screen.76", class_1802.field_8229},
      {"stories", "bonfie.dialogue_category_screen.77", class_1802.field_8598},
      {"jokes", "bonfie.dialogue_category_screen.78", class_1802.field_8777},
      {"flirt", "bonfie.dialogue_category_screen.79", class_1802.field_8880},
      {"status", "bonfie.dialogue_category_screen.80", class_1802.field_8463},
      {"dreams", "bonfie.dialogue_category_screen.81", class_1802.field_8153},
      {"house", "bonfie.dialogue_category_screen.82", class_1802.field_8691},
      {"alone", "bonfie.dialogue_category_screen.83", class_1802.field_17346},
      {"suit", "bonfie.dialogue_category_screen.84", class_1802.field_8245},
      {"meadow", "bonfie.dialogue_category_screen.85", class_1802.field_17512},
      {"guest", "bonfie.dialogue_category_screen.86", class_1802.field_8179}
   };
   static final Object[][] GOLDIE_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.dialogue_category_screen.87", class_1802.field_8695},
      {"silence", "bonfie.dialogue_category_screen.88", class_1802.field_19059},
      {"observe", "bonfie.dialogue_category_screen.89", class_1802.field_27070},
      {"compliments", "bonfie.dialogue_category_screen.90", class_1802.field_8397},
      {"jokes", "bonfie.dialogue_category_screen.91", class_1802.field_8398},
      {"flirt", "bonfie.dialogue_category_screen.92", class_1802.field_8725},
      {"status", "bonfie.dialogue_category_screen.93", class_1802.field_8557},
      {"thoughts", "bonfie.dialogue_category_screen.94", class_1802.field_27063},
      {"past", "bonfie.dialogue_category_screen.95", class_1802.field_8786},
      {"creator", "bonfie.dialogue_category_screen.96", class_1802.field_8448},
      {"dark", "bonfie.dialogue_category_screen.97", class_1802.field_22016},
      {"lamps", "bonfie.dialogue_category_screen.98", class_1802.field_8601},
      {"guard", "bonfie.dialogue_category_screen.99", class_1802.field_8255},
      {"memory", "bonfie.dialogue_category_screen.100", class_1802.field_8360}
   };
   static final Object[][] LUCIA_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.dialogue_category_screen.56", class_1802.field_17525},
      {"compliments", "bonfie.dialogue_category_screen.62", class_1802.field_17502},
      {"casual", "bonfie.dialogue_category_screen.57", class_1802.field_8674},
      {"life", "bonfie.dialogue_category_screen.60", class_1802.field_8229},
      {"stories", "bonfie.dialogue_category_screen.61", class_1802.field_8598},
      {"jokes", "bonfie.dialogue_category_screen.58", class_1802.field_8777},
      {"flirt", "bonfie.dialogue_category_screen.59", class_1802.field_8880},
      {"status", "bonfie.dialogue_category_screen.63", class_1802.field_8463},
      {"dreams", "bonfie.dialogue_category_screen.64", class_1802.field_8153},
      {"hunt", "bonfie.dialogue_category_screen.68", class_1802.field_8606},
      {"trail", "bonfie.dialogue_category_screen.69", class_1802.field_8073},
      {"ears", "bonfie.dialogue_category_screen.70", class_1802.field_8614},
      {"road", "bonfie.dialogue_category_screen.71", class_1802.field_8370},
      {"trophy", "bonfie.dialogue_category_screen.72", class_1802.field_8680}
   };
   static final Object[][] SIERA_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.topic.siera.greeting", class_1802.field_17525},
      {"compliments", "bonfie.topic.siera.compliments", class_1802.field_17502},
      {"casual", "bonfie.topic.siera.casual", class_1802.field_8674},
      {"life", "bonfie.topic.siera.life", class_1802.field_8229},
      {"stories", "bonfie.topic.siera.stories", class_1802.field_8598},
      {"jokes", "bonfie.topic.siera.jokes", class_1802.field_8777},
      {"flirt", "bonfie.topic.siera.flirt", class_1802.field_8880},
      {"status", "bonfie.topic.siera.status", class_1802.field_8463},
      {"dreams", "bonfie.topic.siera.dreams", class_1802.field_8153}
   };
   static final Object[][] CATEGORIES = new Object[][]{
      {"greeting", "bonfie.dialogue_category_screen.1", class_1802.field_17525},
      {"compliments", "bonfie.dialogue_category_screen.2", class_1802.field_17502},
      {"casual", "bonfie.dialogue_category_screen.3", class_1802.field_8674},
      {"life", "bonfie.dialogue_category_screen.4", class_1802.field_8229},
      {"stories", "bonfie.dialogue_category_screen.5", class_1802.field_8598},
      {"jokes", "bonfie.dialogue_category_screen.6", class_1802.field_8777},
      {"features", "bonfie.dialogue_category_screen.7", class_1802.field_8725},
      {"achievements", "bonfie.dialogue_category_screen.8", class_1802.field_8477},
      {"flirt", "bonfie.dialogue_category_screen.9", class_1802.field_8880},
      {"home", "bonfie.dialogue_category_screen.10", class_1802.field_8789},
      {"cooking", "bonfie.dialogue_category_screen.11", class_1802.field_17534},
      {"status", "bonfie.dialogue_category_screen.12", class_1802.field_8463},
      {"gifts_talk", "bonfie.dialogue_category_screen.13", class_1802.field_8687}
   };
   static final Object[][] COMPANION_CATEGORIES = new Object[][]{
      {"greeting", "bonfie.dialogue_category_screen.14", class_1802.field_17525},
      {"casual", "bonfie.dialogue_category_screen.15", class_1802.field_8674},
      {"jokes", "bonfie.dialogue_category_screen.16", class_1802.field_8777},
      {"flirt", "bonfie.dialogue_category_screen.17", class_1802.field_8880},
      {"life", "bonfie.dialogue_category_screen.18", class_1802.field_8229},
      {"stories", "bonfie.dialogue_category_screen.19", class_1802.field_8598},
      {"compliments", "bonfie.dialogue_category_screen.20", class_1802.field_17502},
      {"status", "bonfie.dialogue_category_screen.21", class_1802.field_8463},
      {"dreams", "bonfie.dialogue_category_screen.22", class_1802.field_8153}
   };

   static BonfieSong[] songsFor(CompanionVariant variant) {
      if (variant == null) {
         return new BonfieSong[]{BonfieSong.SONG_1, BonfieSong.SONG_2, BonfieSong.SONG_3};
      } else {
         return variant == CompanionVariant.FRENNI
            ? new BonfieSong[]{BonfieSong.SONG_4, BonfieSong.SONG_5, BonfieSong.SONG_24}
            : new BonfieSong[]{BonfieSong.SONG_24};
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static Object[][] extraFor(CompanionVariant variant) {
      return switch (variant) {
         case CHIKU -> new Object[][]{
            {"recipes", "bonfie.dialogue_category_screen.23", class_1802.field_8423},
            {"bakery", "bonfie.dialogue_category_screen.24", class_1802.field_17534},
            {"fails", "bonfie.dialogue_category_screen.25", class_1802.field_8665}
         };
         case FEXA -> new Object[][]{
            {"sea", "bonfie.dialogue_category_screen.26", class_1802.field_8864},
            {"treasure", "bonfie.dialogue_category_screen.27", class_1802.field_8695},
            {"code", "bonfie.dialogue_category_screen.28", class_1802.field_8371}
         };
         case FRENNI -> new Object[][]{
            {"cozy", "bonfie.dialogue_category_screen.29", class_1802.field_27024},
            {"wisdom", "bonfie.dialogue_category_screen.30", class_1802.field_8529},
            {"music", "bonfie.dialogue_category_screen.31", class_1802.field_8344}
         };
         case MARIE -> new Object[][]{
            {"repair", "bonfie.dialogue_category_screen.36", class_1802.field_8782},
            {"care", "bonfie.dialogue_category_screen.37", class_1802.field_8463},
            {"years", "bonfie.dialogue_category_screen.38", class_1802.field_8557}
         };
         case ELORA -> new Object[][]{
            {"teasing", "bonfie.dialogue_category_screen.39", class_1802.field_42696},
            {"closeness", "bonfie.dialogue_category_screen.40", class_1802.field_8073},
            {"secrets", "bonfie.dialogue_category_screen.41", class_1802.field_27069}
         };
         case LUCIA -> new Object[][]{
            {"teasing", "bonfie.dialogue_category_screen.65", class_1802.field_8777},
            {"closeness", "bonfie.dialogue_category_screen.66", class_1802.field_19044},
            {"secrets", "bonfie.dialogue_category_screen.67", class_1802.field_27070}
         };
         case RUBIE -> new Object[0][];
         case GOLDIE -> new Object[0][];
         case MALO -> new Object[][]{
            {"photos", "bonfie.dialogue_category_screen.101", class_1802.field_8892},
            {"foundation", "bonfie.dialogue_category_screen.102", class_1802.field_19045},
            {"shadows", "bonfie.dialogue_category_screen.103", class_1802.field_27062}
         };
         case RENAMON -> new Object[][]{
            {"training", "bonfie.dialogue_category_screen.104", class_1802.field_8371},
            {"moon", "bonfie.dialogue_category_screen.105", class_1802.field_8557},
            {"honor", "bonfie.dialogue_category_screen.106", class_1802.field_8255}
         };
         case ROXY -> new Object[][]{
            {"stage", "bonfie.dialogue_category_screen.107", class_1802.field_8643},
            {"racing", "bonfie.dialogue_category_screen.108", class_1802.field_8045},
            {"mirror", "bonfie.dialogue_category_screen.109", class_1802.field_8141}
         };
         case MIKO -> new Object[][]{
            {"publishing", "bonfie.dialogue_category_screen.110", class_1802.field_8529},
            {"shrine", "bonfie.dialogue_category_screen.111", class_1802.field_16315},
            {"kitsune", "bonfie.dialogue_category_screen.112", class_1802.field_16998}
         };
         case NILE -> new Object[][]{
            {"throne", "bonfie.dialogue_category_screen.113", class_1802.field_8494},
            {"attention", "bonfie.dialogue_category_screen.114", class_1802.field_27070},
            {"pharaoh", "bonfie.dialogue_category_screen.115", class_1802.field_20384}
         };
         case SAMMY -> new Object[][]{
            {"tricks", "bonfie.dialogue.topic.sammy.tricks", class_1802.field_27063},
            {"backstage", "bonfie.dialogue.topic.sammy.backstage", class_1802.field_8407},
            {"rest", "bonfie.dialogue.topic.sammy.rest", class_1802.field_27024}
         };
         case POPPI -> new Object[][]{
            {"pace", "bonfie.dialogue.topic.poppi.pace", class_1802.field_8777},
            {"sparks", "bonfie.dialogue.topic.poppi.sparks", class_1802.field_8725},
            {"choice", "bonfie.dialogue.topic.poppi.choice", class_1802.field_8865}
         };
         case CELESTIA -> new Object[][]{
            {"crown", "bonfie.dialogue.topic.celestia.crown", class_1802.field_8862},
            {"end", "bonfie.dialogue.topic.celestia.end", class_1802.field_8449},
            {"treasure", "bonfie.dialogue.topic.celestia.treasure", class_1802.field_8687}
         };
         case BALLORA -> new Object[][]{
            {"dance", "bonfie.dialogue.topic.ballora.dance", class_1802.field_27063},
            {"music", "bonfie.dialogue.topic.ballora.music", class_1802.field_8565},
            {"silence", "bonfie.dialogue.topic.ballora.silence", class_1802.field_28101}
         };
         case FFREDDY -> new Object[][]{
            {"show", "bonfie.dialogue.topic.ffreddy.show", class_1802.field_8639},
            {"bonbon", "bonfie.dialogue.topic.ffreddy.bonbon", class_1802.field_8073},
            {"laughter", "bonfie.dialogue.topic.ffreddy.laughter", class_1802.field_17534}
         };
         case FFOXY -> new Object[][]{
            {"dark", "bonfie.dialogue.topic.ffoxy.dark", class_1802.field_19059},
            {"pranks", "bonfie.dialogue.topic.ffoxy.pranks", class_1802.field_16998},
            {"lights", "bonfie.dialogue.topic.ffoxy.lights", class_1802.field_16539}
         };
         case LOLBIT -> new Object[][]{
            {"shop", "bonfie.dialogue.topic.lolbit.shop", class_1802.field_8687},
            {"glitch", "bonfie.dialogue.topic.lolbit.glitch", class_1802.field_8725},
            {"signal", "bonfie.dialogue.topic.lolbit.signal", class_1802.field_8537}
         };
         case ANKHA -> new Object[][]{
            {"gold", "bonfie.dialogue.topic.ankha.gold", class_1802.field_8695},
            {"sun", "bonfie.dialogue.topic.ankha.sun", class_1802.field_17525},
            {"palace", "bonfie.dialogue.topic.ankha.palace", class_1802.field_20384}
         };
         case VILMA -> new Object[][]{
            {"fire", "bonfie.dialogue.topic.vilma.fire", class_1802.field_17346},
            {"vents", "bonfie.dialogue.topic.vilma.vents", class_1802.field_8076},
            {"return", "bonfie.dialogue.topic.vilma.return", class_1802.field_8557}
         };
         case ELIZA -> new Object[][]{
            {"circus", "bonfie.dialogue.topic.eliza.circus", class_1802.field_8586},
            {"icecream", "bonfie.dialogue.topic.eliza.icecream", class_1802.field_8543},
            {"father", "bonfie.dialogue.topic.eliza.father", class_1802.field_8575}
         };
         case ENNI -> new Object[][]{
            {"outside", "bonfie.dialogue.topic.enni.outside", class_1802.field_8121},
            {"voices", "bonfie.dialogue.topic.enni.voices", class_1802.field_8643},
            {"masks", "bonfie.dialogue.topic.enni.masks", class_1802.field_17519}
         };
         case FLUTTERSHY -> new Object[][]{
            {"animals", "bonfie.dialogue.topic.fluttershy.animals", class_1802.field_8179},
            {"angel", "bonfie.dialogue.topic.fluttershy.angel", class_1802.field_8073},
            {"courage", "bonfie.dialogue.topic.fluttershy.courage", class_1802.field_8880}
         };
         case RORRE -> new Object[][]{
            {"crystal", "bonfie.dialogue.topic.rorre.crystal", class_1802.field_27063},
            {"memory", "bonfie.dialogue.topic.rorre.memory", class_1802.field_8529},
            {"feelings", "bonfie.dialogue.topic.rorre.feelings", class_1802.field_17511}
         };
         case TSIRA -> new Object[][]{
            {"swamp", "bonfie.dialogue.topic.tsira.swamp", class_1802.field_17524},
            {"sun", "bonfie.dialogue.topic.tsira.sun", class_1802.field_8354},
            {"herbs", "bonfie.dialogue.topic.tsira.herbs", class_1802.field_8471}
         };
         case ARI -> new Object[][]{
            {"moonwatch", "bonfie.topic.ari.moonwatch", class_1802.field_8557},
            {"precision", "bonfie.topic.ari.precision", class_1802.field_8107},
            {"nightshift", "bonfie.topic.ari.nightshift", class_1802.field_16539},
            {"servicecode", "bonfie.topic.ari.servicecode", class_1802.field_8594},
            {"earnedtrust", "bonfie.topic.ari.earnedtrust", class_1802.field_8606}
         };
         case FEMMI -> new Object[][]{
            {"trails", "bonfie.topic.femmi.trails", class_1802.field_8370},
            {"stubbornness", "bonfie.topic.femmi.stubbornness", class_1802.field_39057},
            {"stones", "bonfie.topic.femmi.stones", class_1802.field_33400},
            {"herd", "bonfie.topic.femmi.herd", class_1802.field_8861},
            {"trust", "bonfie.topic.femmi.trust", class_1802.field_8719}
         };
         case MAKIMA -> new Object[][]{
            {"stories", "bonfie.topic.makima.stories", class_1802.field_8598},
            {"control", "bonfie.topic.makima.control", class_1802.field_23983},
            {"contracts", "bonfie.topic.makima.contracts", class_1802.field_8407},
            {"motives", "bonfie.topic.makima.motives", class_1802.field_27070},
            {"rituals", "bonfie.topic.makima.rituals", class_1802.field_8557}
         };
         case SIERA -> new Object[][]{
            {"measuredstrength", "bonfie.topic.siera.measuredstrength", class_1802.field_8773},
            {"steadyhands", "bonfie.topic.siera.steadyhands", class_1802.field_8255},
            {"sparring", "bonfie.topic.siera.sparring", class_1802.field_8370},
            {"carrying", "bonfie.topic.siera.carrying", class_1802.field_8106},
            {"grownlove", "bonfie.topic.siera.grownlove", class_1802.field_17511}
         };
         case TANGLE -> new Object[][]{
            {"button", "bonfie.dialogue.topic.tangle.button", class_1802.field_8780},
            {"stitches", "bonfie.dialogue.topic.tangle.stitches", class_1802.field_8276},
            {"upside", "bonfie.dialogue.topic.tangle.upside", class_1802.field_8121}
         };
         case NYX -> new Object[][]{
            {"wings", "bonfie.topic.nyx.wings", class_1802.field_8153},
            {"rest", "bonfie.topic.nyx.rest", class_1802.field_8262},
            {"warmth", "bonfie.topic.nyx.warmth", class_1802.field_17346}
         };
         case SKELLIGA -> new Object[][]{
            {"hearing", "bonfie.topic.skelliga.hearing", class_1802.field_28101},
            {"duty", "bonfie.topic.skelliga.duty", class_1802.field_8255},
            {"trust", "bonfie.topic.skelliga.trust", class_1802.field_17511}
         };
         case KABOOM -> new Object[][]{
            {"fireworks", "bonfie.topic.kaboom.fireworks", class_1802.field_8639},
            {"cats", "bonfie.topic.kaboom.cats", class_1802.field_8429},
            {"adventures", "bonfie.topic.kaboom.adventures", class_1802.field_8251}
         };
      };
   }

   public hA(int entityId) {
      super("bonfie.dialogue_category_screen.32", speakerName(entityId), "bonfie.dialogue_category_screen.33", entityId);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void method_25426() {
      CompanionVariant var1 = companionVariant(this.entityId);
      Object[][] var2;
      if (var1 == null) {
         var2 = CATEGORIES;
      } else {
         var2 = switch (var1) {
            case ELORA -> ELORA_CATEGORIES;
            case LUCIA -> LUCIA_CATEGORIES;
            case RUBIE -> RUBIE_CATEGORIES;
            case GOLDIE -> GOLDIE_CATEGORIES;
            default -> COMPANION_CATEGORIES;
            case ARI -> ARI_CATEGORIES;
            case MAKIMA -> MAKIMA_CATEGORIES;
            case SIERA -> SIERA_CATEGORIES;
            case NYX, SKELLIGA, KABOOM -> mobGirlCategories(var1);
         };
      }

      ArrayList<java.lang.Object[]> var3 = new ArrayList<>(Arrays.asList(var2));
      if (var1 != null) {
         var3.addAll(Arrays.asList(extraFor(var1)));
      }

      String var4 = var1 == null ? "" : (var1.getId()) + "_";
      BonfieSong[] var5 = songsFor(var1);
      this.beginPanel(var3.size() + 2 + var5.length, 240);

      for (Object[] var7 : var3) {
         String var8 = var4 + var7[0];
         this.row((String)var7[1], new class_1799((class_1792)var7[2]), b -> this.sendString(Ev.DIALOGUE_REQUEST, var8));
      }

      this.row("bonfie.dialogue_category_screen.34", new class_1799(class_1802.field_8557), b -> {
         this.sendEmpty(Ev.TELL_TIME);
         this.method_25419();
      });

      for (BonfieSong var9 : var5) {
         this.row(class_2561.method_43470("§b♪§r ").method_10852(class_2561.method_43471(var9.getNameKey())), new class_1799(class_1802.field_8075), b -> {
            pc.pause();
            pc.hush();
            this.sendString(Ev.PLAY_SONG, var9.getId());
            this.method_25419();
         });
      }

      this.row("bonfie.dialogue_category_screen.35", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new kd(this.entityId)));
   }

   static Object[][] mobGirlCategories(CompanionVariant variant) {
      return Arrays.stream(COMPANION_CATEGORIES)
         .map(category -> new Object[]{category[0], "bonfie.topic." + variant.getId() + "." + category[0], category[2]})
         .toArray(Object[][]::new);
   }
}
