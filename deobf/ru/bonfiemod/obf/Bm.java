package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1294;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.mood.MoodReason;

public final class Bm {
   private final Bg notes;
   private final boolean[] hit;
   private final GirlEntity girl;
   private int shown;
   private boolean over;
   private int cursor;
   public static final int EARLY_WINDOW_MS = 90;
   private final int[] blastStarts;
   private static final float DRAW_BAND = 0.02F;
   private final boolean[] chordBilled;
   private float health = 0.5F;
   private final GuitarSong song;
   public static final int OUTCOME_DRAW = 2;
   private final Bk guitarScene;
   private final Bk playerScene;
   private static final float GIRL_PUSH = 0.0018F;
   private int perfects;
   private static final float MISS_LOSS = 0.018F;
   public static final int OUTCOME_GIRL = 0;
   private static final float HIT_GAIN = 0.005F;
   public static final float START_HEALTH = 0.5F;
   private final boolean[] blastDone;
   public static final int HIT_WINDOW_MS = 250;
   private final long startTick;
   private int maxCombo;
   private int hits;
   private static final int FINALE_TICKS = 100;
   private final class_3222 owner;
   private final Bk scene;
   private int stageComboEvent;
   private final GameDifficulty difficulty;
   private boolean combo50Said;
   private final int[] holdByLane = new int[]{-1, -1, -1, -1};
   private final boolean[] blastDirty;
   public static final int GRADE_MISS = 2;
   private int combo;
   private boolean clutchSaid;
   public static final int GRADE_GOOD = 1;
   private int goods;
   public static final int NET_SLACK_MS = 900;
   private boolean leadSaid;
   private int girlComboUntilMs;
   public static final int GRADE_PERFECT = 0;
   private boolean combo25Said;
   private int misses;
   public static final int OUTCOME_PLAYER = 1;
   private int finaleLeft = -1;

   public static int hitWindowMs(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> 320;
         case NORMAL -> 250;
         case HARD -> 180;
      };
   }

   public int songMs(class_3218 world) {
      return (int)((world.method_8510() - this.startTick) * 50L);
   }

   public boolean registerHit(class_3218 world, int index, int clientMs) {
      if (this.over || index < 0 || index >= this.notes.size()) {
         return false;
      } else if (this.notes.isHead(index) && this.notes.playersNote(index) && !this.hit[index]) {
         int var4 = this.judgedNow(world, clientMs);
         int var5 = var4 - this.notes.timeMs[index];
         int var6 = hitWindowMs(this.difficulty) + (clientMs >= 0 ? 40 : 900);
         if (var5 < -90 || var5 > var6) {
            return false;
         } else if (this.notes.isHold(index)) {
            int var7 = this.notes.lane[index] & 3;
            if (this.holdByLane[var7] >= 0) {
               return false;
            } else {
               this.playPlayerHit(this.notes.lane[index]);
               this.holdByLane[var7] = index;
               return true;
            }
         } else {
            this.playPlayerHit(this.notes.lane[index]);
            this.markHit(index, Math.abs(var5));
            return true;
         }
      } else {
         return false;
      }
   }

   private void markHit(int index, int delta) {
      this.hit[index] = true;
      this.hits++;
      this.combo++;
      if (this.combo > this.maxCombo) {
         this.maxCombo = this.combo;
      }

      boolean var3 = delta <= perfectWindowMs(this.difficulty) + 40;
      if (var3) {
         this.perfects++;
      } else {
         this.goods++;
      }

      float var4 = var3 ? 0.0069999998F : 0.005F;
      if (this.combo >= 10) {
         var4 += 0.001F * Math.min(this.combo / 10, 6);
      }

      if (var3 && this.song.echoNote(index)) {
         var4 += 0.008F;
      }

      this.health = class_3532.method_15363(this.health + var4, 0.0F, 1.0F);
      Ev.sendGuitarJudge(this.owner, var3 ? 0 : 1, this.combo);
      this.maybeCheer();
   }

   public static int perfectWindowMs(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> 90;
         case NORMAL -> 70;
         case HARD -> 50;
      };
   }

   private void reward() {
      Ed.onPositiveInteraction(this.girl, this.outcome() == 1 ? 12.0F : 9.0F);
      this.girl.setMoodReason(MoodReason.TOGETHER);

      String var1 = switch (this.outcome()) {
         case 0 -> "bonfie_win";
         case 1 -> "player_win";
         default -> "end";
      };
      class_2561 var2 = Bf.pick(this.girl, var1);
      if (var2 != null) {
         this.girl.sayTo(this.owner, var2);
      }

      this.grantMatchAdvancements();
      if (this.outcome() == 1) {
         String var3 = switch (this.song) {
            case GASMIC -> "bonfie_gutar_gasmic_prize";
            case SOULMATE -> "bonfie_gutar_soulmate_prize";
            case RABBIT_HOLE_HARD -> "bonfie_gutar_rabbit_prize";
            case MY_HEART -> "bonfie_gutar_heart_prize";
            case NEVER_LEAVE -> "bonfie_gutar_never_leave_prize";
            case BUNNY_BLAST -> "bonfie_gutar_passion_prize";
            default -> StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie_guitar_","_prize">(this.song.id());
         };
         class_1799 var4 = new class_1799(CH.guitarDisc(this.song));
         if (this.owner.method_5780(var3)) {
            if (!this.owner.method_31548().method_7394(var4)) {
               this.owner.method_7328(var4, false);
            }
            String var5 = switch (this.song) {
               case GASMIC -> "bonfie.guitar.prize";
               case SOULMATE, SOULMATE_HARD -> "bonfie.guitar.prize_soulmate";
               case RABBIT_HOLE_HARD -> "bonfie.guitar.prize_rabbit";
               case MY_HEART -> "bonfie.guitar.prize_heart";
               case NEVER_LEAVE -> "bonfie.guitar.prize_never_leave";
               case BUNNY_BLAST -> "bonfie.guitar.prize_passion";
               default -> this.song.performerId().equals("roxy") ? "bonfie.guitar.prize_roxy" : "bonfie.guitar.prize_track";
            };
            this.girl.sayTo(this.owner, class_2561.method_43469(var5, new Object[]{class_2561.method_43471(this.song.titleKey())}));
         } else {
            this.owner.method_7255(12);
            Ed.onPositiveInteraction(this.girl, 4.0F);
            class_2561 var6 = Bf.pick(this.girl, "prize_again");
            if (var6 != null) {
               this.girl.sayTo(this.owner, var6);
            }
         }
      }
   }

   public boolean isOver() {
      return this.over;
   }

   public GameDifficulty difficulty() {
      return this.difficulty;
   }

   public class_3222 owner() {
      return this.owner;
   }

   public int misses() {
      return this.misses;
   }

   private void applyMiss(int index) {
      if (index >= 0) {
         if (this.hit[index]) {
            return;
         }

         this.hit[index] = true;
         if (this.notes.isChord(index)) {
            if (this.chordAlreadyBilled(index)) {
               return;
            }

            this.chordBilled[index] = true;
         }

         int var2 = this.song.blastIndex(this.notes.timeMs[index]);
         if (var2 >= 0) {
            this.blastDirty[var2] = true;
         }
      }

      this.misses++;
      this.combo = 0;
      this.health = class_3532.method_15363(this.health - missLoss(this.difficulty) * missScale(this.notes, this.song, index), 0.0F, 1.0F);
      Ev.sendGuitarJudge(this.owner, 2, 0);
   }

   public GirlEntity girl() {
      return this.girl;
   }

   public int outcome() {
      if (this.health > 0.52F) {
         return 1;
      } else {
         return this.health < 0.48F ? 0 : 2;
      }
   }

   public int perfects() {
      return this.perfects;
   }

   public static float hitGain() {
      return 0.005F;
   }

   public static float missLoss() {
      return missLoss(GameDifficulty.NORMAL);
   }

   private void noteHardSongWin() {
      if (this.difficulty == GameDifficulty.HARD) {
         this.owner.method_5780(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie_guitar_hard_">(this.song.id()));

         for (GuitarSong var4 : GuitarSong.values()) {
            if (!this.owner
               .method_5752()
               .contains(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie_guitar_hard_">(var4.id()))) {
               return;
            }
         }

         g.celebrate(this.owner, g.HARD_TOUR, false, this.girl);
      }
   }

   public static float girlPush(GameDifficulty difficulty, boolean combo) {
      if (!combox) {
         return 0.0018F;
      } else {
         return switch (difficultyx) {
            case EASY -> 0.0036F;
            case NORMAL -> 0.0054F;
            case HARD -> 0.009F;
         };
      }
   }

   public Bm(class_3222 owner, GirlEntity girl, Bk scene, Bk playerScene, Bk guitarScene, GameDifficulty difficulty, GuitarSong song, long startTick) {
      this.owner = ownerx;
      this.girl = girlx;
      this.scene = scenex;
      this.playerScene = playerScenex;
      this.guitarScene = guitarScenex;
      this.difficulty = difficultyx;
      this.song = songx;
      this.notes = songx.notes();
      this.startTick = startTickx;
      this.hit = new boolean[this.notes.size()];
      this.chordBilled = new boolean[this.notes.size()];
      this.blastStarts = songx.blastStarts();
      this.blastDirty = new boolean[this.blastStarts.length];
      this.blastDone = new boolean[this.blastStarts.length];
   }

   public void releaseHold(class_3218 world, int index, int clientMs) {
      if (!this.over && index >= 0 && index < this.notes.size()) {
         int var4 = this.notes.lane[index] & 3;
         if (this.holdByLane[var4] == index) {
            int var5 = this.judgedNow(world, clientMs);
            int var6 = this.notes.holdEndMs(index);
            int var7 = var5 - var6;
            int var8 = hitWindowMs(this.difficulty) + 80;
            this.holdByLane[var4] = -1;
            if (var7 >= -hitWindowMs(this.difficulty) && var7 <= var8) {
               this.markHit(index, Math.abs(var7));
            } else {
               this.applyMiss(index);
            }
         }
      }
   }

   public void tick(class_3218 world) {
      if (!this.over) {
         if (!this.owner.method_31481()
            && !this.girl.method_31481()
            && !this.scene.method_31481()
            && !this.playerScene.method_31481()
            && !this.guitarScene.method_31481()
            && this.owner.method_37908() == world) {
            if (!this.girl.isHeldStill()) {
               this.girl.setFrozen(true);
            }

            int var2 = this.songMs(world);
            if (this.song.hasStageCombos()) {
               int[] var3 = this.song.comboTimes();
               byte[] var4 = this.song.comboKinds();

               for (int[] var5 = this.song.comboDurations(); this.stageComboEvent < var3.length && var3[this.stageComboEvent] <= var2; this.stageComboEvent++) {
                  this.scene.playCombo(this.song, var4[this.stageComboEvent], var5[this.stageComboEvent]);
                  this.girlComboUntilMs = Math.max(this.girlComboUntilMs, var3[this.stageComboEvent] + var5[this.stageComboEvent]);
               }
            }

            for (; this.shown < this.notes.size() && this.notes.timeMs[this.shown] <= var2; this.shown++) {
               if (this.notes.isHead(this.shown) && this.notes.girlNote(this.shown)) {
                  boolean var6 = this.song.hasStageCombos() && this.notes.timeMs[this.shown] < this.girlComboUntilMs;
                  if (!var6) {
                     this.scene.playNote(this.notes.lane[this.shown], true, this.song);
                  }

                  this.health = class_3532.method_15363(this.health - girlPush(this.difficulty, var6), 0.0F, 1.0F);
               }
            }

            for (int var7 = var2 - hitWindowMs(this.difficulty) - 900; this.cursor < this.notes.size() && this.notes.timeMs[this.cursor] < var7; this.cursor++) {
               if (this.notes.isHead(this.cursor) && this.notes.playersNote(this.cursor) && !this.hit[this.cursor] && !this.isHolding(this.cursor)) {
                  this.applyMiss(this.cursor);
               }
            }

            for (int var8 = 0; var8 < this.holdByLane.length; var8++) {
               int var9 = this.holdByLane[var8];
               if (var9 >= 0 && var2 > this.notes.holdEndMs(var9) + hitWindowMs(this.difficulty) + 900) {
                  this.holdByLane[var8] = -1;
                  this.applyMiss(var9);
               }
            }

            this.resolveBlasts(var2);
            if (world.method_8510() % 5L == 0L) {
               Ev.sendGuitarHealth(this.owner, this.health);
            }

            if (this.finaleLeft < 0 && var2 >= this.notes.songMs) {
               this.finaleLeft = 100;
               Ev.sendGuitarEnd(this.owner, this.outcome(), this.health, this.hits, this.misses, this.maxCombo, this.perfects);
               this.reward();
            }

            if (this.finaleLeft >= 0 && --this.finaleLeft <= 0) {
               this.finish(world, false);
            }
         } else {
            this.finish(world, true);
         }
      }
   }

   private boolean chordAlreadyBilled(int index) {
      int var2 = this.notes.timeMs[index];

      for (int var3 = index; var3 >= 0 && this.notes.timeMs[var3] == var2; var3--) {
         if (this.chordBilled[var3]) {
            return true;
         }
      }

      for (int var4 = index + 1; var4 < this.notes.size() && this.notes.timeMs[var4] == var2; var4++) {
         if (this.chordBilled[var4]) {
            return true;
         }
      }

      return false;
   }

   private void maybeCheer() {
      if (this.combo == 25 && !this.combo25Said) {
         this.combo25Said = true;
         class_2561 var2 = Bf.pick(this.girl, "combo");
         if (var2 != null) {
            this.girl.sayTo(this.owner, var2);
         }
      } else if (this.combo == 50 && !this.combo50Said) {
         this.combo50Said = true;
         class_2561 var1 = Bf.pick(this.girl, "combo");
         if (var1 != null) {
            this.girl.sayTo(this.owner, var1);
         }
      }

      if (!this.leadSaid && this.health >= 0.72F) {
         this.leadSaid = true;
         class_2561 var4 = Bf.pick(this.girl, "lead");
         if (var4 != null) {
            this.girl.sayTo(this.owner, var4);
         }
      } else if (!this.clutchSaid && this.health <= 0.28F) {
         this.clutchSaid = true;
         class_2561 var3 = Bf.pick(this.girl, "clutch");
         if (var3 != null) {
            this.girl.sayTo(this.owner, var3);
         }
      }
   }

   public int hits() {
      return this.hits;
   }

   public static float missScale(Bg notes, GuitarSong song, int index) {
      if (notesx == null || index < 0 || index >= notesx.size()) {
         return 1.0F;
      } else if (notesx.isHold(index)) {
         return 2.0F;
      } else if (notesx.isChord(index)) {
         return 3.0F;
      } else {
         return songx != null && songx.echoNote(index) ? 2.0F : 1.0F;
      }
   }

   private int judgedNow(class_3218 world, int clientMs) {
      int var3 = this.songMs(world);
      return clientMs >= 0 && Math.abs(clientMs - var3) <= 4000 ? clientMs : var3;
   }

   public void registerMiss() {
      this.applyMiss(-1);
   }

   public static float missLoss(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> 0.014F;
         case NORMAL -> 0.018F;
         case HARD -> 0.032F;
      };
   }

   public void releaseHold(class_3218 world, int index) {
      this.releaseHold(world, index, -1);
   }

   private void grantMatchAdvancements() {
      int var1 = this.outcome();
      if (var1 == 0) {
         e.grant(this.owner, e.GUTAR_LOSS);
      } else if (var1 == 2) {
         e.grant(this.owner, e.GUTAR_DRAW);
      } else {
         this.noteHardSongWin();
         if (this.misses == 0) {
            e.grant(this.owner, e.GUTAR_PERFECT);

            this.owner.method_5780(switch (this.song) {
               case GASMIC -> "bonfie_gutar_gasmic_clean";
               case SOULMATE, SOULMATE_HARD -> "bonfie_gutar_soulmate_clean";
               case RABBIT_HOLE_HARD -> "bonfie_gutar_rabbit_clean";
               case MY_HEART -> "bonfie_gutar_heart_clean";
               case NEVER_LEAVE -> "bonfie_gutar_never_leave_clean";
               case BUNNY_BLAST -> "bonfie_gutar_passion_clean";
               default -> StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie_gutar_","_clean">(this.song.id());
            });
            if (this.owner.method_5752().contains("bonfie_gutar_gasmic_clean") && this.owner.method_5752().contains("bonfie_gutar_soulmate_clean")) {
               e.grant(this.owner, e.GUTAR_PERFECT_DUET);
               g.maybeCelebrate(this.owner, g.STRINGS, e.GUTAR_PERFECT_DUET, e.MUSIC_LOVER);
            }
         }
      }
   }

   public boolean registerHit(class_3218 world, int index) {
      return this.registerHit(world, index, -1);
   }

   public int maxCombo() {
      return this.maxCombo;
   }

   private void playPlayerHit(int lane) {
      this.playerScene.playNote(lane, false, this.song);
      this.guitarScene.playNote(lane, false, this.song);
   }

   public Bk scene() {
      return this.scene;
   }

   public void registerWrongPress(class_3218 world, int index, int clientMs) {
      if (!this.over && this.finaleLeft < 0) {
         if (index < 0 || index >= this.notes.size()) {
            this.applyMiss(-1);
         } else if (this.notes.isHead(index) && this.notes.playersNote(index) && !this.hit[index]) {
            int var4 = this.judgedNow(world, clientMs);
            int var5 = var4 - this.notes.timeMs[index];
            int var6 = hitWindowMs(this.difficulty) + (clientMs >= 0 ? 40 : 900);
            if (var5 >= -90 && var5 <= var6) {
               int var7 = this.notes.lane[index] & 3;
               if (this.holdByLane[var7] == index) {
                  this.holdByLane[var7] = -1;
               }

               this.applyMiss(index);
            }
         }
      }
   }

   public float health() {
      return this.health;
   }

   private void resolveBlasts(int now) {
      int var2 = this.song.blastMs();
      if (var2 > 0) {
         int var3 = hitWindowMs(this.difficulty) + 900;

         for (int var4 = 0; var4 < this.blastStarts.length; var4++) {
            if (!this.blastDone[var4] && now >= this.blastStarts[var4] + var2 + var3) {
               this.blastDone[var4] = true;
               int var5 = this.blastStarts[var4];
               boolean var6 = false;

               for (int var7 = 0; var7 < this.notes.size(); var7++) {
                  int var8 = this.notes.timeMs[var7];
                  if (var8 >= var5) {
                     if (var8 >= var5 + var2) {
                        break;
                     }

                     if (this.notes.isHead(var7) && this.notes.playersNote(var7)) {
                        var6 = true;
                     }
                  }
               }

               if (var6) {
                  float var9 = this.blastDirty[var4] ? -missLoss(this.difficulty) * 1.5F : 0.04F;
                  this.health = class_3532.method_15363(this.health + var9, 0.0F, 1.0F);
               }
            }
         }
      }
   }

   private boolean isHolding(int index) {
      for (int var5 : this.holdByLane) {
         if (var5 == index) {
            return true;
         }
      }

      return false;
   }

   public void finish(class_3218 world, boolean aborted) {
      if (!this.over) {
         this.over = true;
         if (aborted && this.finaleLeft < 0) {
            Ev.sendGuitarEnd(this.owner, 2, this.health, this.hits, this.misses, this.maxCombo, this.perfects);
            class_2561 var3 = Bf.pick(this.girl, "end");
            if (var3 != null) {
               this.girl.sayTo(this.owner, var3);
            }
         }

         if (!this.scene.method_31481()) {
            this.scene.method_31472();
         }

         if (!this.playerScene.method_31481()) {
            this.playerScene.method_31472();
         }

         if (!this.guitarScene.method_31481()) {
            this.guitarScene.method_31472();
         }

         this.girl.method_6016(class_1294.field_5905);
         this.owner.method_6016(class_1294.field_5905);
         this.girl.setFrozen(false);
         class_243 var4 = this.girl.method_19538();
         this.girl.method_5808(var4.field_1352, var4.field_1351, var4.field_1350, this.girl.method_36454(), 0.0F);
      }
   }

   public static int fallMs(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> 2400;
         case NORMAL -> 1800;
         case HARD -> 920;
      };
   }
}
