package ru.bonfiemod.obf;

public final class FP {
   private static final String[] SKELLIGA = new String[]{
      "bonfie.ride.story.skelliga.1",
      "bonfie.ride.story.skelliga.2",
      "bonfie.ride.story.skelliga.3",
      "bonfie.ride.story.skelliga.4",
      "bonfie.ride.story.skelliga.5",
      "bonfie.ride.story.skelliga.6"
   };
   private static final String[] GOLDIE = build("goldie");
   private static final String[] FEXA = build("fexa");
   private static final String[] FFREDDY = build("ffreddy");
   private static final String[] ROXY = build("roxy");
   private static final String[] MAKIMA = build("makima");
   private static final String[] LUCIA = build("lucia");
   private static final String[] ARI = build("ari");
   private static final String[] MALO = build("malo");
   private static final String[] SAMMY = build("sammy");
   private static final String[] FLUTTERSHY = build("fluttershy");
   private static final String[] ELIZA = build("eliza");
   private static final String[] NYX = new String[]{
      "bonfie.ride.story.nyx.1",
      "bonfie.ride.story.nyx.2",
      "bonfie.ride.story.nyx.3",
      "bonfie.ride.story.nyx.4",
      "bonfie.ride.story.nyx.5",
      "bonfie.ride.story.nyx.6"
   };
   private static final String[] BALLORA = build("ballora");
   public static final int COUNT = 24;
   private static final String[] KABOOM = new String[]{
      "bonfie.ride.story.kaboom.1",
      "bonfie.ride.story.kaboom.2",
      "bonfie.ride.story.kaboom.3",
      "bonfie.ride.story.kaboom.4",
      "bonfie.ride.story.kaboom.5",
      "bonfie.ride.story.kaboom.6"
   };
   private static final String[] TSIRA = build("tsira");
   private static final String[] CELESTIA = build("celestia");
   private static final String[] MIKO = build("miko");
   private static final String[] ANKHA = build("ankha");
   private static final String[] BONFIE = build("bonfie");
   private static final String[] MARIE = build("marie");
   private static final String[] SIERA = build("siera");
   private static final String[] NILE = build("nile");
   private static final String[] FFOXY = build("ffoxy");
   private static final String[] RORRE = build("rorre");
   private static final String[] LOLBIT = build("lolbit");
   private static final String[] VILMA = build("vilma");
   private static final String[] FEMMI = build("femmi");
   private static final String[] RUBIE = build("rubie");
   private static final String[] POPPI = build("poppi");
   private static final String[] CHIKU = build("chiku");
   private static final String[] FRENNI = build("frenni");
   private static final String[] RENAMON = build("renamon");
   private static final String[] TANGLE = build("tangle");
   private static final String[] ELORA = build("elora");
   private static final String[] ENNI = build("enni");

   private FP() {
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

   private static String[] build(String girl) {
      String[] var1 = new String[24];

      for (int var2 = 0; var2 < 24; var2++) {
         var1[var2] = girl + (var2 + 1);
      }

      return var1;
   }
}
