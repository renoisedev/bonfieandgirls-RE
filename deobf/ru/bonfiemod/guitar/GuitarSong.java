package ru.bonfiemod.guitar;

import java.util.Arrays;
import net.minecraft.class_3414;
import ru.bonfiemod.obf.AJ;
import ru.bonfiemod.obf.AK;
import ru.bonfiemod.obf.AL;
import ru.bonfiemod.obf.AM;
import ru.bonfiemod.obf.AN;
import ru.bonfiemod.obf.AO;
import ru.bonfiemod.obf.AP;
import ru.bonfiemod.obf.AQ;
import ru.bonfiemod.obf.AR;
import ru.bonfiemod.obf.AS;
import ru.bonfiemod.obf.AT;
import ru.bonfiemod.obf.AU;
import ru.bonfiemod.obf.AV;
import ru.bonfiemod.obf.AW;
import ru.bonfiemod.obf.AX;
import ru.bonfiemod.obf.AY;
import ru.bonfiemod.obf.AZ;
import ru.bonfiemod.obf.Ba;
import ru.bonfiemod.obf.Bb;
import ru.bonfiemod.obf.Bc;
import ru.bonfiemod.obf.Bd;
import ru.bonfiemod.obf.Be;
import ru.bonfiemod.obf.Bg;
import ru.bonfiemod.obf.Hn;

public enum GuitarSong {
   GASMIC("gasmic", "bonfie.guitar.song.gasmic"),
   SOULMATE("soulmate", "bonfie.guitar.song.soulmate"),
   SOULMATE_HARD("soulmate_hard", "bonfie.guitar.song.soulmate_hard"),
   RABBIT_HOLE_HARD("rabbit_hole_hard", "bonfie.guitar.song.rabbit_hole_hard"),
   MY_HEART("my_heart", "bonfie.guitar.song.my_heart"),
   NEVER_LEAVE("never_leave", "bonfie.guitar.song.never_leave"),
   BUNNY_BLAST("bunny_blast", "bonfie.guitar.song.bunny_blast"),
   GENERAL_CONNECTION(
      "general_connection",
      AO.NOTES,
      Hn.GAME_GUITAR_GENERAL_CONNECTION,
      AO.COMBO_TIME_MS,
      AO.COMBO_KIND,
      AO.COMBO_DURATION_MS,
      "signal_bridge",
      "mirror_chord",
      "shared_finale"
   ),
   ELECTRIC_RAVE(
      "electric_rave", AL.NOTES, Hn.GAME_GUITAR_ELECTRIC_RAVE, AL.COMBO_TIME_MS, AL.COMBO_KIND, AL.COMBO_DURATION_MS, "laser_step", "neon_shuffle", "rave_drop"
   ),
   RISING_VOLTAGE(
      "rising_voltage",
      AT.NOTES,
      Hn.GAME_GUITAR_RISING_VOLTAGE,
      AT.COMBO_TIME_MS,
      AT.COMBO_KIND,
      AT.COMBO_DURATION_MS,
      "charging_slide",
      "voltage_arc",
      "lightning_strike"
   ),
   RISING_VOLTAGE_HARD(
      "rising_voltage_hard",
      AU.NOTES,
      Hn.GAME_GUITAR_RISING_VOLTAGE_HARD,
      AU.COMBO_TIME_MS,
      AU.COMBO_KIND,
      AU.COMBO_DURATION_MS,
      "overload_dash",
      "coil_spin",
      "thunder_stomp"
   ),
   FURY_STRINGS(
      "fury_in_the_strings",
      AM.NOTES,
      Hn.GAME_GUITAR_FURY_STRINGS,
      AM.COMBO_TIME_MS,
      AM.COMBO_KIND,
      AM.COMBO_DURATION_MS,
      "pick_attack",
      "string_sweep",
      "riff_break"
   ),
   FURY_STRINGS_HARD(
      "fury_in_the_strings_hard",
      AN.NOTES,
      Hn.GAME_GUITAR_FURY_STRINGS_HARD,
      AN.COMBO_TIME_MS,
      AN.COMBO_KIND,
      AN.COMBO_DURATION_MS,
      "shred_run",
      "inferno_turn",
      "steel_finish"
   ),
   SUSTAINED_FURY(
      "sustained_fury",
      Bd.NOTES,
      Hn.GAME_GUITAR_SUSTAINED_FURY,
      Bd.COMBO_TIME_MS,
      Bd.COMBO_KIND,
      Bd.COMBO_DURATION_MS,
      "feedback_wave",
      "burning_slide",
      "sustain_peak"
   ),
   SUSTAINED_NOTES(
      "sustained_notes",
      Be.NOTES,
      Hn.GAME_GUITAR_SUSTAINED_NOTES,
      Be.COMBO_TIME_MS,
      Be.COMBO_KIND,
      Be.COMBO_DURATION_MS,
      "harmonic_reach",
      "legato_turn",
      "long_echo"
   ),
   ROXY_BEST_HERE(
      "roxy_best_here",
      AV.NOTES,
      Hn.GAME_GUITAR_ROXY_BEST_HERE,
      AV.COMBO_TIME_MS,
      AV.COMBO_KIND,
      AV.COMBO_DURATION_MS,
      "victory_slide",
      "wolf_spin",
      "champion_finish"
   ),
   ROXY_STAR(
      "roxy_star",
      AY.NOTES,
      Hn.GAME_GUITAR_ROXY_STAR,
      AY.COMBO_TIME_MS,
      AY.COMBO_KIND,
      AY.COMBO_DURATION_MS,
      "starlight_reach",
      "silver_orbit",
      "stellar_sustain"
   ),
   ROXY_TRY_REPEAT(
      "roxy_try_repeat",
      AZ.NOTES,
      Hn.GAME_GUITAR_ROXY_TRY_REPEAT,
      AZ.COMBO_TIME_MS,
      AZ.COMBO_KIND,
      AZ.COMBO_DURATION_MS,
      "pick_echo",
      "shred_chase",
      "challenge_break"
   ),
   ROXY_ONE_ON_ONE(
      "roxy_one_on_one",
      AX.NOTES,
      Hn.GAME_GUITAR_ROXY_ONE_ON_ONE,
      AX.COMBO_TIME_MS,
      AX.COMBO_KIND,
      AX.COMBO_DURATION_MS,
      "answer_step",
      "mirror_duel",
      "shared_chord"
   ),
   RAVE_FOR_BONFIE(
      "rave_for_bonfie",
      AS.NOTES,
      Hn.GAME_GUITAR_RAVE_FOR_BONFIE,
      AS.COMBO_TIME_MS,
      AS.COMBO_KIND,
      AS.COMBO_DURATION_MS,
      "neon_slide",
      "syncopated_shuffle",
      "riff_arc",
      "rave_finale"
   ),
   ROXY_WILL_SELF_ESTEEM(
      "roxy_will_self_esteem",
      Ba.NOTES,
      Hn.GAME_GUITAR_ROXY_WILL_SELF_ESTEEM,
      Ba.COMBO_TIME_MS,
      Ba.COMBO_KIND,
      Ba.COMBO_DURATION_MS,
      "steady_drive",
      "answer_riff",
      "victory_cadence"
   ),
   ROXY_FAVORITO(
      "roxy_favorito",
      AW.NOTES,
      Hn.GAME_GUITAR_ROXY_FAVORITO,
      AW.COMBO_TIME_MS,
      AW.COMBO_KIND,
      AW.COMBO_DURATION_MS,
      "spotlight_step",
      "cross_rhythm",
      "encore_arc"
   );

   private final String id;
   private final String titleKey;
   private Bg extraNotes;
   private class_3414 extraSound;
   private int[] extraTimes;
   private int[] extraDurations;
   private byte[] extraKinds;
   private String[] extraCombos;
   private static final int[] EMPTY_INTS = new int[0];
   private static final byte[] EMPTY_BYTES = new byte[0];

   private GuitarSong(String var3, String var4) {
      this.id = var3;
      this.titleKey = var4;
   }

   private GuitarSong(String var3, Bg var4, class_3414 var5, int[] var6, byte[] var7, int[] var8, String... var9) {
      this(var3, "bonfie.guitar.song." + var3);
      this.extraNotes = var4;
      this.extraSound = var5;
      this.extraTimes = var6;
      this.extraKinds = var7;
      this.extraDurations = var8;
      this.extraCombos = var9;
   }

   public boolean expansionSong() {
      return this.extraNotes != null;
   }

   public boolean animatedCover() {
      return this.id.endsWith("_hard") || this == ELECTRIC_RAVE || this == ROXY_BEST_HERE || this == ROXY_TRY_REPEAT || this == RAVE_FOR_BONFIE;
   }

   public boolean stageV5() {
      return this == RAVE_FOR_BONFIE || this == ROXY_WILL_SELF_ESTEEM || this == ROXY_FAVORITO;
   }

   public int comboCount() {
      return this.extraCombos != null ? this.extraCombos.length : (this.hasStageCombos() ? 3 : 0);
   }

   public String performerId() {
      return this.id.startsWith("roxy_") ? "roxy" : "bonfie";
   }

   public boolean availableFor(String girlId) {
      return this.performerId().equals(girlId);
   }

   public static boolean supportsArtist(String girlId) {
      return "bonfie".equals(girlId) || "roxy".equals(girlId);
   }

   public static GuitarSong[] forArtist(String girlId) {
      return Arrays.stream(values()).filter(song -> song.availableFor(girlId)).toArray(GuitarSong[]::new);
   }

   public String coverPath() {
      return "textures/gui/guitar/covers/" + this.id + ".png";
   }

   public String comboTitleKey(int kind) {
      return "bonfie.guitar.combo." + this.id + "." + Math.floorMod(kind, Math.max(1, this.comboCount()));
   }

   public String playerComboTriggerName(int kind) {
      return this.comboTriggerName(kind).replace("_girl_", "_player_");
   }

   public String id() {
      return this.id;
   }

   public String titleKey() {
      return this.titleKey;
   }

   public boolean altAnims() {
      return this == SOULMATE || this == SOULMATE_HARD;
   }

   public boolean hardArrangement() {
      return this == SOULMATE_HARD;
   }

   public boolean rabbitArrangement() {
      return this == RABBIT_HOLE_HARD;
   }

   public boolean heartArrangement() {
      return this == MY_HEART;
   }

   public boolean passionArrangement() {
      return this == BUNNY_BLAST;
   }

   public boolean singingArrangement() {
      return this == NEVER_LEAVE || this == BUNNY_BLAST;
   }

   public boolean hasStageCombos() {
      return this.expansionSong()
         || this == SOULMATE
         || this == SOULMATE_HARD
         || this == RABBIT_HOLE_HARD
         || this == MY_HEART
         || this == NEVER_LEAVE
         || this == BUNNY_BLAST;
   }

   public String animationPrefix() {
      if (this.expansionSong()) {
         return this.id + "_";
      } else {
         return switch (this) {
            case GASMIC -> "";
            case SOULMATE -> "soul_";
            case SOULMATE_HARD -> "hard_";
            case RABBIT_HOLE_HARD -> "rabbit_";
            case MY_HEART -> "heart_";
            case NEVER_LEAVE -> "never_";
            case BUNNY_BLAST -> "passion_";
            default -> throw new IllegalStateException("Не задана партия песни " + this.id);
         };
      }
   }

   public boolean rebuiltChoreography() {
      return this != GASMIC && this != BUNNY_BLAST;
   }

   public String idleAnimation() {
      return "animation.guitar." + (this.rebuiltChoreography() ? this.animationPrefix() : "") + "idle";
   }

   public boolean echoNote(int index) {
      return this == BUNNY_BLAST && AK.echo(index);
   }

   public int[] blastStarts() {
      return this == BUNNY_BLAST ? AK.BLAST_START_MS : EMPTY_INTS;
   }

   public int blastMs() {
      return this == BUNNY_BLAST ? 2400 : 0;
   }

   public int blastIndex(int songMs) {
      return this == BUNNY_BLAST ? AK.blastIndex(songMs) : -1;
   }

   public boolean soulmateFamily() {
      return this == SOULMATE || this == SOULMATE_HARD;
   }

   public int[] comboTimes() {
      if (this.expansionSong()) {
         return this.extraTimes;
      } else {
         return switch (this) {
            case SOULMATE -> Bb.COMBO_TIME_MS;
            case SOULMATE_HARD -> Bc.COMBO_TIME_MS;
            case RABBIT_HOLE_HARD -> AR.COMBO_TIME_MS;
            case MY_HEART -> AP.COMBO_TIME_MS;
            case NEVER_LEAVE -> AQ.COMBO_TIME_MS;
            case BUNNY_BLAST -> AK.COMBO_TIME_MS;
            default -> EMPTY_INTS;
         };
      }
   }

   public byte[] comboKinds() {
      if (this.expansionSong()) {
         return this.extraKinds;
      } else {
         return switch (this) {
            case SOULMATE -> Bb.COMBO_KIND;
            case SOULMATE_HARD -> Bc.COMBO_KIND;
            case RABBIT_HOLE_HARD -> AR.COMBO_KIND;
            case MY_HEART -> AP.COMBO_KIND;
            case NEVER_LEAVE -> AQ.COMBO_KIND;
            case BUNNY_BLAST -> AK.COMBO_KIND;
            default -> EMPTY_BYTES;
         };
      }
   }

   public int[] comboDurations() {
      if (this.expansionSong()) {
         return this.extraDurations;
      } else {
         return switch (this) {
            case SOULMATE -> Bb.COMBO_DURATION_MS;
            case SOULMATE_HARD -> Bc.COMBO_DURATION_MS;
            case RABBIT_HOLE_HARD -> AR.COMBO_DURATION_MS;
            case MY_HEART -> AP.COMBO_DURATION_MS;
            case NEVER_LEAVE -> AQ.COMBO_DURATION_MS;
            case BUNNY_BLAST -> AK.COMBO_DURATION_MS;
            default -> EMPTY_INTS;
         };
      }
   }

   public class_3414 sound() {
      if (this.expansionSong()) {
         return this.extraSound;
      } else {
         return switch (this) {
            case GASMIC -> Hn.GAME_GUITAR_GASMIC;
            case SOULMATE -> Hn.GAME_GUITAR_SOULMATE;
            case SOULMATE_HARD -> Hn.GAME_GUITAR_SOULMATE_HARD;
            case RABBIT_HOLE_HARD -> Hn.GAME_GUITAR_RABBIT_HOLE_HARD;
            case MY_HEART -> Hn.GAME_GUITAR_MY_HEART;
            case NEVER_LEAVE -> Hn.GAME_GUITAR_NEVER_LEAVE;
            case BUNNY_BLAST -> Hn.GAME_GUITAR_BUNNY_BLAST;
            default -> throw new IllegalStateException("Не задан звук песни " + this.id);
         };
      }
   }

   public Bg notes() {
      if (this.expansionSong()) {
         return this.extraNotes;
      } else {
         return switch (this) {
            case GASMIC -> AJ.NOTES;
            case SOULMATE -> Bb.NOTES;
            case SOULMATE_HARD -> Bc.NOTES;
            case RABBIT_HOLE_HARD -> AR.NOTES;
            case MY_HEART -> AP.NOTES;
            case NEVER_LEAVE -> AQ.NOTES;
            case BUNNY_BLAST -> AK.NOTES;
            default -> throw new IllegalStateException("Не задана разметка песни " + this.id);
         };
      }
   }

   public String comboTriggerName(int kind) {
      if (this.expansionSong()) {
         return this.animationPrefix() + "girl_" + this.extraCombos[Math.floorMod(kind, this.extraCombos.length)];
      } else {
         String[] var2 = switch (this) {
            case GASMIC -> throw new IllegalStateException("У первой песни нет сценических комбо");
            case SOULMATE -> new String[]{"duet_arc", "cross_step", "reunion"};
            case SOULMATE_HARD -> new String[]{"power_slide", "spin_riff", "stomp_finish"};
            case RABBIT_HOLE_HARD -> new String[]{"tunnel_dash", "corkscrew", "burst_kick"};
            case MY_HEART -> new String[]{"heart_wave", "open_sky", "crescendo"};
            case NEVER_LEAVE -> new String[]{"promise_reach", "echo_turn", "final_embrace"};
            case BUNNY_BLAST -> new String[]{"heart_pull", "bunny_hop", "close_spin"};
            default -> throw new IllegalStateException("Не задано комбо песни " + this.id);
         };
         return this.animationPrefix() + "girl_" + var2[Math.floorMod(kind, var2.length)];
      }
   }

   public GuitarSong next() {
      return values()[(this.ordinal() + 1) % values().length];
   }

   public static GuitarSong byOrdinal(int ordinal) {
      GuitarSong[] var1 = values();
      return var1[Math.floorMod(ordinal, var1.length)];
   }
}
