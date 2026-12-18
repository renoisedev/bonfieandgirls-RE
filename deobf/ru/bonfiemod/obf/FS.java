package ru.bonfiemod.obf;

import java.util.Set;
import ru.bonfiemod.sound.BonfieSong;

public final class FS {
   private static final FR[] MAKIMA = build("makima", FS.NO_OWN);
   private static final FR[] RENAMON = build("renamon", FS.NO_OWN);
   private static final FR[] MIKO = build("miko", FS.NO_OWN);
   private static final FR[] FFREDDY = build("ffreddy", FS.NO_OWN);
   private static final FR[] RORRE = build("rorre", FS.NO_OWN);
   private static final FR[] ELORA = build("elora", FS.NO_OWN);
   private static final FR[] FEXA = build("fexa", FS.NO_OWN);
   private static final FR[] MALO = build("malo", FS.NO_OWN);
   private static final FR[] VILMA = build("vilma", FS.NO_OWN);
   private static final FR[] ROXY = build("roxy", FS.NO_OWN);
   private static final FR[] GOLDIE = build("goldie", FS.NO_OWN);
   private static final FR[] NILE = build("nile", FS.NO_OWN);
   private static final FR[] LOLBIT = build("lolbit", FS.NO_OWN);
   private static final FR[] ARI = build("ari", FS.NO_OWN);
   private static final FR[] SKELLIGA = build("skelliga", FS.NO_OWN);
   private static final FR[] LUCIA = build("lucia", FS.NO_OWN);
   private static final BonfieSong[] NO_OWN = new BonfieSong[]{BonfieSong.SONG_24};
   private static final FR[] TSIRA = build("tsira", NO_OWN);
   private static final FR[] MARIE = build("marie", NO_OWN);
   private static final FR[] RUBIE = build("rubie", NO_OWN);
   private static final FR[] ENNI = build("enni", NO_OWN);
   private static final FR[] FEMMI = build("femmi", NO_OWN);
   private static final FR[] BALLORA = build("ballora", NO_OWN);
   private static final FR[] CHIKU = build("chiku", NO_OWN);
   private static final FR[] CELESTIA = build("celestia", NO_OWN);
   private static final FR[] SAMMY = build("sammy", NO_OWN);
   private static final FR[] KABOOM = build("kaboom", NO_OWN);
   private static final FR[] FRENNI = build("frenni", new BonfieSong[]{BonfieSong.SONG_4, BonfieSong.SONG_5, BonfieSong.SONG_24});
   private static final FR[] ANKHA = build("ankha", NO_OWN);
   private static final FR[] NYX = build("nyx", NO_OWN);
   private static final BonfieSong[] ROAD_SONGS = new BonfieSong[]{
      BonfieSong.SONG_6,
      BonfieSong.SONG_7,
      BonfieSong.SONG_8,
      BonfieSong.SONG_9,
      BonfieSong.SONG_10,
      BonfieSong.SONG_11,
      BonfieSong.SONG_12,
      BonfieSong.SONG_13,
      BonfieSong.SONG_14,
      BonfieSong.SONG_15,
      BonfieSong.SONG_16,
      BonfieSong.SONG_17,
      BonfieSong.SONG_18,
      BonfieSong.SONG_19,
      BonfieSong.SONG_20,
      BonfieSong.SONG_21,
      BonfieSong.SONG_22,
      BonfieSong.SONG_23
   };
   private static final FR[] ELIZA = build("eliza", NO_OWN);
   private static final FR[] BONFIE = build("bonfie", new BonfieSong[]{BonfieSong.SONG_1, BonfieSong.SONG_2, BonfieSong.SONG_3, BonfieSong.SONG_24});
   private static final FR[] POPPI = build("poppi", NO_OWN);
   private static final FR[] FFOXY = build("ffoxy", NO_OWN);
   private static final FR[] FLUTTERSHY = build("fluttershy", NO_OWN);
   private static final FR[] SIERA = build("siera", NO_OWN);
   private static final FR[] TANGLE = build("tangle", NO_OWN);

   private FS() {
   }

   private static String[] keys(String girl, String track) {
      return track.startsWith("song_")
            && !track.equals("song_24")
            && Set.of(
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
                  "siera",
                  "femmi",
                  "makima",
                  "nyx",
                  "skelliga",
                  "kaboom"
               )
               .contains(girl)
         ? song24Keys(girl)
         : new String[]{girl + track, girl + track, girl + track};
   }

   private static FR[] build(String girl, BonfieSong[] songs) {
      FR[] var2 = new FR[songs.length + ROAD_SONGS.length];
      int var3 = 0;

      for (BonfieSong var7 : songs) {
         var2[var3++] = new FR(var7, null, var7 == BonfieSong.SONG_24 ? song24Keys(girl) : keys(girl, var7.getId()));
      }

      for (BonfieSong var11 : ROAD_SONGS) {
         var2[var3++] = new FR(var11, null, keys(girl, var11.getId()));
      }

      return var2;
   }

   public static FR[] playlistOf(GirlEntity girl) {
      if (girl instanceof xY var1) {
         return switch (var1.getVariant()) {
            case FRENNI -> FRENNI;
            case CHIKU -> CHIKU;
            case FEXA -> FEXA;
            case MARIE -> MARIE;
            case ELORA -> ELORA;
            case LUCIA -> LUCIA;
            case RUBIE -> RUBIE;
            case GOLDIE -> GOLDIE;
            case MALO -> MALO;
            case RENAMON -> RENAMON;
            case ROXY -> ROXY;
            case MIKO -> MIKO;
            case NILE -> NILE;
            case SAMMY -> SAMMY;
            case POPPI -> POPPI;
            case CELESTIA -> CELESTIA;
            case BALLORA -> BALLORA;
            case FFREDDY -> FFREDDY;
            case FFOXY -> FFOXY;
            case LOLBIT -> LOLBIT;
            case ANKHA -> ANKHA;
            case VILMA -> VILMA;
            case ELIZA -> ELIZA;
            case ENNI -> ENNI;
            case FLUTTERSHY -> FLUTTERSHY;
            case RORRE -> RORRE;
            case TSIRA -> TSIRA;
            case ARI -> ARI;
            case SIERA -> SIERA;
            case FEMMI -> FEMMI;
            case MAKIMA -> MAKIMA;
            case TANGLE -> TANGLE;
            case NYX -> NYX;
            case SKELLIGA -> SKELLIGA;
            case KABOOM -> KABOOM;
         };
      } else {
         return BONFIE;
      }
   }

   private static String[] song24Keys(String girl) {
      return switch (girl) {
         case "nyx" -> new String[]{"bonfie.ride.music.nyx.song_24.1", "bonfie.ride.music.nyx.song_24.2", "bonfie.ride.music.nyx.song_24.3"};
         case "skelliga" -> new String[]{
            "bonfie.ride.music.skelliga.song_24.1", "bonfie.ride.music.skelliga.song_24.2", "bonfie.ride.music.skelliga.song_24.3"
         };
         case "kaboom" -> new String[]{"bonfie.ride.music.kaboom.song_24.1", "bonfie.ride.music.kaboom.song_24.2", "bonfie.ride.music.kaboom.song_24.3"};
         case "bonfie" -> new String[]{"bonfie.ride.music.bonfie.song_24.1", "bonfie.ride.music.bonfie.song_24.2", "bonfie.ride.music.bonfie.song_24.3"};
         case "chiku" -> new String[]{"bonfie.ride.music.chiku.song_24.1", "bonfie.ride.music.chiku.song_24.2", "bonfie.ride.music.chiku.song_24.3"};
         case "fexa" -> new String[]{"bonfie.ride.music.fexa.song_24.1", "bonfie.ride.music.fexa.song_24.2", "bonfie.ride.music.fexa.song_24.3"};
         case "frenni" -> new String[]{"bonfie.ride.music.frenni.song_24.1", "bonfie.ride.music.frenni.song_24.2", "bonfie.ride.music.frenni.song_24.3"};
         case "marie" -> new String[]{"bonfie.ride.music.marie.song_24.1", "bonfie.ride.music.marie.song_24.2", "bonfie.ride.music.marie.song_24.3"};
         case "elora" -> new String[]{"bonfie.ride.music.elora.song_24.1", "bonfie.ride.music.elora.song_24.2", "bonfie.ride.music.elora.song_24.3"};
         case "lucia" -> new String[]{"bonfie.ride.music.lucia.song_24.1", "bonfie.ride.music.lucia.song_24.2", "bonfie.ride.music.lucia.song_24.3"};
         case "rubie" -> new String[]{"bonfie.ride.music.rubie.song_24.1", "bonfie.ride.music.rubie.song_24.2", "bonfie.ride.music.rubie.song_24.3"};
         case "goldie" -> new String[]{"bonfie.ride.music.goldie.song_24.1", "bonfie.ride.music.goldie.song_24.2", "bonfie.ride.music.goldie.song_24.3"};
         case "malo" -> new String[]{"bonfie.ride.music.malo.song_24.1", "bonfie.ride.music.malo.song_24.2", "bonfie.ride.music.malo.song_24.3"};
         case "renamon" -> new String[]{"bonfie.ride.music.renamon.song_24.1", "bonfie.ride.music.renamon.song_24.2", "bonfie.ride.music.renamon.song_24.3"};
         case "roxy" -> new String[]{"bonfie.ride.music.roxy.song_24.1", "bonfie.ride.music.roxy.song_24.2", "bonfie.ride.music.roxy.song_24.3"};
         case "miko" -> new String[]{"bonfie.ride.music.miko.song_24.1", "bonfie.ride.music.miko.song_24.2", "bonfie.ride.music.miko.song_24.3"};
         case "nile" -> new String[]{"bonfie.ride.music.nile.song_24.1", "bonfie.ride.music.nile.song_24.2", "bonfie.ride.music.nile.song_24.3"};
         case "sammy" -> new String[]{"bonfie.ride.music.sammy.song_24.1", "bonfie.ride.music.sammy.song_24.2", "bonfie.ride.music.sammy.song_24.3"};
         case "poppi" -> new String[]{"bonfie.ride.music.poppi.song_24.1", "bonfie.ride.music.poppi.song_24.2", "bonfie.ride.music.poppi.song_24.3"};
         case "celestia" -> new String[]{
            "bonfie.ride.music.celestia.song_24.1", "bonfie.ride.music.celestia.song_24.2", "bonfie.ride.music.celestia.song_24.3"
         };
         case "ballora" -> new String[]{"bonfie.ride.music.ballora.song_24.1", "bonfie.ride.music.ballora.song_24.2", "bonfie.ride.music.ballora.song_24.3"};
         case "ffreddy" -> new String[]{"bonfie.ride.music.ffreddy.song_24.1", "bonfie.ride.music.ffreddy.song_24.2", "bonfie.ride.music.ffreddy.song_24.3"};
         case "ffoxy" -> new String[]{"bonfie.ride.music.ffoxy.song_24.1", "bonfie.ride.music.ffoxy.song_24.2", "bonfie.ride.music.ffoxy.song_24.3"};
         case "lolbit" -> new String[]{"bonfie.ride.music.lolbit.song_24.1", "bonfie.ride.music.lolbit.song_24.2", "bonfie.ride.music.lolbit.song_24.3"};
         case "ankha" -> new String[]{"bonfie.ride.music.ankha.song_24.1", "bonfie.ride.music.ankha.song_24.2", "bonfie.ride.music.ankha.song_24.3"};
         case "vilma" -> new String[]{"bonfie.ride.music.vilma.song_24.1", "bonfie.ride.music.vilma.song_24.2", "bonfie.ride.music.vilma.song_24.3"};
         case "eliza" -> new String[]{"bonfie.ride.music.eliza.song_24.1", "bonfie.ride.music.eliza.song_24.2", "bonfie.ride.music.eliza.song_24.3"};
         case "enni" -> new String[]{"bonfie.ride.music.enni.song_24.1", "bonfie.ride.music.enni.song_24.2", "bonfie.ride.music.enni.song_24.3"};
         case "fluttershy" -> new String[]{
            "bonfie.ride.music.fluttershy.song_24.1", "bonfie.ride.music.fluttershy.song_24.2", "bonfie.ride.music.fluttershy.song_24.3"
         };
         case "rorre" -> new String[]{"bonfie.ride.music.rorre.song_24.1", "bonfie.ride.music.rorre.song_24.2", "bonfie.ride.music.rorre.song_24.3"};
         case "tsira" -> new String[]{"bonfie.ride.music.tsira.song_24.1", "bonfie.ride.music.tsira.song_24.2", "bonfie.ride.music.tsira.song_24.3"};
         case "ari" -> new String[]{"bonfie.ride.music.ari.song_24.1", "bonfie.ride.music.ari.song_24.2", "bonfie.ride.music.ari.song_24.3"};
         case "siera" -> new String[]{"bonfie.ride.music.siera.song_24.1", "bonfie.ride.music.siera.song_24.2", "bonfie.ride.music.siera.song_24.3"};
         case "femmi" -> new String[]{"bonfie.ride.music.femmi.song_24.1", "bonfie.ride.music.femmi.song_24.2", "bonfie.ride.music.femmi.song_24.3"};
         case "makima" -> new String[]{"bonfie.ride.music.makima.song_24.1", "bonfie.ride.music.makima.song_24.2", "bonfie.ride.music.makima.song_24.3"};
         case "tangle" -> new String[]{"bonfie.ride.music.tangle.song_24.1", "bonfie.ride.music.tangle.song_24.2", "bonfie.ride.music.tangle.song_24.3"};
         default -> new String[0];
      };
   }
}
