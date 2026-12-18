package ru.bonfiemod.obf;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.xY;

public final class FP {
   static final String[] SKELLIGA = new String[]{
      "bonfie.ride.story.skelliga.1",
      "bonfie.ride.story.skelliga.2",
      "bonfie.ride.story.skelliga.3",
      "bonfie.ride.story.skelliga.4",
      "bonfie.ride.story.skelliga.5",
      "bonfie.ride.story.skelliga.6"
   };
   static final String[] GOLDIE = build("goldie");
   static final String[] FEXA = build("fexa");
   static final String[] FFREDDY = build("ffreddy");
   static final String[] ROXY = build("roxy");
   static final String[] MAKIMA = build("makima");
   static final String[] LUCIA = build("lucia");
   static final String[] ARI = build("ari");
   static final String[] MALO = build("malo");
   static final String[] SAMMY = build("sammy");
   static final String[] FLUTTERSHY = build("fluttershy");
   static final String[] ELIZA = build("eliza");
   static final String[] NYX = new String[]{
      "bonfie.ride.story.nyx.1",
      "bonfie.ride.story.nyx.2",
      "bonfie.ride.story.nyx.3",
      "bonfie.ride.story.nyx.4",
      "bonfie.ride.story.nyx.5",
      "bonfie.ride.story.nyx.6"
   };
   static final String[] BALLORA = build("ballora");
   public static final int COUNT = 24;
   static final String[] KABOOM = new String[]{
      "bonfie.ride.story.kaboom.1",
      "bonfie.ride.story.kaboom.2",
      "bonfie.ride.story.kaboom.3",
      "bonfie.ride.story.kaboom.4",
      "bonfie.ride.story.kaboom.5",
      "bonfie.ride.story.kaboom.6"
   };
   static final String[] TSIRA = build("tsira");
   static final String[] CELESTIA = build("celestia");
   static final String[] MIKO = build("miko");
   static final String[] ANKHA = build("ankha");
   static final String[] BONFIE = build("bonfie");
   static final String[] MARIE = build("marie");
   static final String[] SIERA = build("siera");
   static final String[] NILE = build("nile");
   static final String[] FFOXY = build("ffoxy");
   static final String[] RORRE = build("rorre");
   static final String[] LOLBIT = build("lolbit");
   static final String[] VILMA = build("vilma");
   static final String[] FEMMI = build("femmi");
   static final String[] RUBIE = build("rubie");
   static final String[] POPPI = build("poppi");
   static final String[] CHIKU = build("chiku");
   static final String[] FRENNI = build("frenni");
   static final String[] RENAMON = build("renamon");
   static final String[] TANGLE = build("tangle");
   static final String[] ELORA = build("elora");
   static final String[] ENNI = build("enni");

   FP() {
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] of(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (FO.$SwitchMap$ru$bonfiemod$entity$companion$CompanionVariant[var1.getVariant().ordinal()]) {
            case 1 -> CHIKU;
            case 2 -> FEXA;
            case 3 -> FRENNI;
            case 4 -> MARIE;
            case 5 -> ELORA;
            case 6 -> LUCIA;
            case 7 -> RUBIE;
            case 8 -> GOLDIE;
            case 9 -> MALO;
            case 10 -> RENAMON;
            case 11 -> ROXY;
            case 12 -> MIKO;
            case 13 -> NILE;
            case 14 -> SAMMY;
            case 15 -> POPPI;
            case 16 -> CELESTIA;
            case 17 -> BALLORA;
            case 18 -> FFREDDY;
            case 19 -> FFOXY;
            case 20 -> LOLBIT;
            case 21 -> ANKHA;
            case 22 -> VILMA;
            case 23 -> ELIZA;
            case 24 -> ENNI;
            case 25 -> FLUTTERSHY;
            case 26 -> RORRE;
            case 27 -> TSIRA;
            case 28 -> ARI;
            case 29 -> SIERA;
            case 30 -> FEMMI;
            case 31 -> MAKIMA;
            case 32 -> TANGLE;
            case 33 -> NYX;
            case 34 -> SKELLIGA;
            case 35 -> KABOOM;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return BONFIE;
      }
   }

   static String[] build(String string) {
        String[] stringArray = new String[24];
        for (int i = 0; i < 24; ++i) {
            stringArray[i] = ("bonfie.ride.story." + ((String)string) + "." + ((int)(i + 1)));
        }
        return stringArray;
    }
}
