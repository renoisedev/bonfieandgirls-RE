package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.mood.MoodReason;

public final class rU {
   private final GirlEntity girl;
   private float score;
   private final boolean auto;
   public static final float START_GAUGE = 0.5F;
   private int combo;
   public static final int GRADE_GOOD = 2;
   private int streakSaid;
   private final float unit;
   public static final int GRADE_PERFECT = 0;
   private int cursor;
   private int finaleLeft;
   private boolean over;
   private final boolean[] armed;
   private int comboNotes;
   private final GameDifficulty difficulty;
   private final int[] holdByLane = new int[]{-1, -1, -1, -1};
   public static final String[] RANKS = new String[]{"AAA", "AA", "A", "B", "C", "D"};
   public static final int HOLD_RELEASE_SLACK_MS = 120;
   public static final int GRADE_MISS = 3;
   private int comboEvent;
   private final long startTick;
   private final float facingYaw;
   private final boolean[] judged;
   private boolean lowSaid;
   private int maxCombo;
   private float gauge = 0.5F;
   public static final int MAX_SCORE = 1000000;
   public static final int GRADE_GREAT = 1;
   private final rS notes;
   private final rW song;
   public static final int GRADE_HOLD_NG = 5;
   private static final int FINALE_TICKS = 110;
   public static final int NET_SLACK_MS = 900;
   private final int[] counts = new int[6];
   public static final int GRADE_HOLD_OK = 4;
   private final int[] windows;
   private final class_3222 owner;
   private boolean comboClean;

   public GirlEntity girl() {
      return this.girl;
   }

   public void registerHit(class_3218 world, int index, int clientMs) {
      if (!this.auto && !this.over && this.finaleLeft < 0 && index >= 0 && index < this.notes.size() && !this.judged[index] && !this.armed[index]) {
         int var4 = this.judgedNow(world, clientMs);
         int var5 = var4 - this.notes.timeMs[index];
         int var6 = clientMs >= 0 ? 0 : 900;
         int var7 = gradeFor(this.windows, var5 > 0 ? Math.max(0, var5 - var6) : var5);
         if (var7 >= 0) {
            this.judged[index] = true;
            if (this.notes.isHold(index)) {
               this.holdByLane[this.notes.lane[index]] = index;
            }

            this.apply(var7, index);
            if (this.notes.isSpecial(index)) {
               for (int var8 = index + 1; var8 < this.notes.size() && this.notes.autoBy(var8) == index; var8++) {
                  if (!this.judged[var8]) {
                     this.armed[var8] = true;
                  }
               }
            }
         }
      }
   }

   public rU(class_3222 owner, GirlEntity girl, GameDifficulty difficulty, rW song, long startTick, float facingYaw, boolean auto) {
      this.comboEvent = -1;
      this.finaleLeft = -1;
      this.auto = autox;
      this.owner = ownerx;
      this.girl = girlx;
      this.difficulty = difficultyx;
      this.song = songx;
      this.notes = songx.notes(difficultyx);
      this.startTick = startTickx;
      this.facingYaw = facingYawx;
      this.windows = windowsMs(difficultyx);
      this.judged = new boolean[this.notes.size()];
      this.armed = new boolean[this.notes.size()];
      int var9 = 0;

      for (int var10 = 0; var10 < this.notes.size(); var10++) {
         if (this.notes.isHold(var10)) {
            var9++;
         }
      }

      this.unit = 1000000.0F / Math.max(1, this.notes.size() + var9);
   }

   public static int riseMs(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> 2200;
         case NORMAL -> 1650;
         case HARD -> 1150;
      };
   }

   public float facingYaw() {
      return this.facingYaw;
   }

   public static float gaugeGain(int grade) {
      return switch (grade) {
         case 0 -> 0.01F;
         case 1 -> 0.007F;
         case 2 -> 0.002F;
         default -> 0.0F;
         case 4 -> 0.006F;
      };
   }

   public int score() {
      return Math.round(this.score);
   }

   private void reward() {
      int var1 = rank(Math.round(this.score));
      if (!this.auto) {
         b.danced(this.owner, this.song, this.difficulty, var1, this.maxCombo, this.counts[3] == 0 && this.counts[5] == 0);
      }

      if (this.auto) {
         var1 = Math.max(var1, 3);
      }

      Ed.onPositiveInteraction(this.girl, var1 <= 2 ? 12.0F : 8.0F);
      this.girl.setMoodReason(MoodReason.TOGETHER);
      String var2 = var1 <= 2 ? "result_high" : (var1 <= 4 ? "result_mid" : "result_low");
      class_2561 var3 = rR.pick(this.girl, var2);
      if (var3 != null) {
         this.girl.sayTo(this.owner, var3);
      }
   }

   public static float gaugeLoss(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> 0.035F;
         case NORMAL -> 0.05F;
         case HARD -> 0.07F;
      };
   }

   private void apply(int grade, int index) {
      this.counts[grade]++;
      boolean var3 = grade == 3 || grade == 5;
      int var4 = this.song.comboAt(this.notes.timeMs[index]);
      if (var3) {
         this.combo = 0;
         this.gauge = class_3532.method_15363(this.gauge - gaugeLoss(this.difficulty), 0.0F, 1.0F);
         if (var4 >= 0) {
            this.comboClean = false;
         }
      } else {
         if (grade != 4) {
            this.combo++;
            this.maxCombo = Math.max(this.maxCombo, this.combo);
         }

         float var5 = gaugeGain(grade) * (var4 >= 0 ? 2.0F : 1.0F);
         this.gauge = class_3532.method_15363(this.gauge + var5, 0.0F, 1.0F);
         this.score = this.score + this.unit * scoreShare(grade);
         if (var4 >= 0 && grade == 2) {
            this.comboClean = false;
         }

         if (var4 >= 0) {
            this.comboNotes++;
         }
      }

      Ev.sendDanceJudge(this.owner, grade, this.combo, this.gauge, Math.round(this.score));
      this.cheer();
   }

   public static int rank(int score) {
      if (scorex >= 990000) {
         return 0;
      } else if (scorex >= 950000) {
         return 1;
      } else if (scorex >= 900000) {
         return 2;
      } else if (scorex >= 800000) {
         return 3;
      } else {
         return scorex >= 650000 ? 4 : 5;
      }
   }

   private int judgedNow(class_3218 world, int clientMs) {
      int var3 = this.songMs(world);
      return clientMs >= 0 && Math.abs(clientMs - var3) <= 4000 ? clientMs : var3;
   }

   public void finish(class_3218 world, boolean aborted) {
      if (!this.over) {
         this.over = true;
         if (aborted && this.finaleLeft < 0) {
            Ev.sendDanceEnd(this.owner, Math.round(this.score), -1, this.maxCombo, this.counts[0], this.counts[1], this.counts[2], this.counts[3]);
            class_2561 var3 = rR.pick(this.girl, "quit");
            if (var3 != null) {
               this.girl.sayTo(this.owner, var3);
            }
         }

         this.girl.setFrozen(false);
      }
   }

   public class_3222 owner() {
      return this.owner;
   }

   public GameDifficulty difficulty() {
      return this.difficulty;
   }

   public boolean isOver() {
      return this.over;
   }

   public rW song() {
      return this.song;
   }

   public int count(int grade) {
      return this.counts[grade];
   }

   public boolean isAuto() {
      return this.auto;
   }

   public void tick(class_3218 world) {
      if (!this.over) {
         if (!this.owner.method_31481() && !this.girl.method_31481() && this.owner.method_37908() == world && !(this.owner.method_5858(this.girl) > 576.0)) {
            if (!this.girl.isHeldStill()) {
               this.girl.setFrozen(true);
            }

            int var2 = this.songMs(world);
            this.girl.method_36456(this.facingYaw);
            this.girl.method_5636(this.facingYaw);
            this.girl.method_5847(this.facingYaw);
            if (this.auto) {
               for (int var3 = this.cursor; var3 < this.notes.size() && this.notes.timeMs[var3] <= var2; var3++) {
                  if (!this.judged[var3]) {
                     this.judged[var3] = true;
                     this.armed[var3] = false;
                     this.apply(0, var3);
                     if (this.notes.isHold(var3)) {
                        this.holdByLane[this.notes.lane[var3]] = var3;
                     }
                  }
               }

               for (int var6 = 0; var6 < 4; var6++) {
                  int var4 = this.holdByLane[var6];
                  if (var4 >= 0 && var2 >= this.notes.holdEndMs(var4)) {
                     this.holdByLane[var6] = -1;
                     this.apply(4, var4);
                  }
               }
            }

            for (int var7 = this.cursor; var7 < this.notes.size() && this.notes.timeMs[var7] <= var2; var7++) {
               if (this.armed[var7] && !this.judged[var7]) {
                  this.judged[var7] = true;
                  this.armed[var7] = false;
                  this.apply(0, var7);
               }
            }

            for (int var8 = var2 - this.windows[2] - 900; this.cursor < this.notes.size() && this.notes.timeMs[this.cursor] < var8; this.cursor++) {
               if (!this.judged[this.cursor]) {
                  this.judged[this.cursor] = true;
                  this.apply(3, this.cursor);
                  if (this.notes.isHold(this.cursor)) {
                     this.counts[5]++;
                  }
               }
            }

            for (int var9 = 0; var9 < 4; var9++) {
               int var5 = this.holdByLane[var9];
               if (var5 >= 0 && var2 > this.notes.holdEndMs(var5) + 900) {
                  this.holdByLane[var9] = -1;
                  this.apply(4, var5);
               }
            }

            int var10 = this.song.comboAt(var2);
            if (var10 != this.comboEvent) {
               if (this.comboEvent >= 0 && this.comboClean && this.comboNotes > 0) {
                  class_2561 var11 = rR.pick(this.girl, "combo_clean");
                  if (var11 != null) {
                     this.girl.sayTo(this.owner, var11);
                  }
               }

               this.comboEvent = var10;
               this.comboClean = true;
               this.comboNotes = 0;
            }

            if (this.finaleLeft < 0 && var2 >= this.song.endMs + 400) {
               this.finaleLeft = 110;
               Ev.sendDanceEnd(
                  this.owner,
                  Math.round(this.score),
                  rank(Math.round(this.score)),
                  this.maxCombo,
                  this.counts[0],
                  this.counts[1],
                  this.counts[2],
                  this.counts[3]
               );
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

   public float gauge() {
      return this.gauge;
   }

   public int maxCombo() {
      return this.maxCombo;
   }

   private static float scoreShare(int grade) {
      return switch (grade) {
         case 0, 4 -> 1.0F;
         case 1 -> 0.6F;
         case 2 -> 0.2F;
         default -> 0.0F;
      };
   }

   private void cheer() {
      if (this.combo >= 50 && this.streakSaid < 50 || this.combo >= 100 && this.streakSaid < 100) {
         this.streakSaid = this.combo >= 100 ? 100 : 50;
         class_2561 var1 = rR.pick(this.girl, "streak");
         if (var1 != null) {
            this.girl.sayTo(this.owner, var1);
         }
      }

      if (!this.lowSaid && this.gauge <= 0.15F) {
         this.lowSaid = true;
         class_2561 var2 = rR.pick(this.girl, "low");
         if (var2 != null) {
            this.girl.sayTo(this.owner, var2);
         }
      }
   }

   public void releaseHold(class_3218 world, int index, int clientMs) {
      if (!this.auto && !this.over && index >= 0 && index < this.notes.size()) {
         int var4 = this.notes.lane[index];
         if (this.holdByLane[var4] == index) {
            this.holdByLane[var4] = -1;
            int var5 = this.judgedNow(world, clientMs);
            boolean var6 = var5 >= this.notes.holdEndMs(index) - 120;
            this.apply(var6 ? 4 : 5, index);
         }
      }
   }

   public static int gradeFor(int[] windows, int delta) {
      int var2 = Math.abs(delta);
      if (var2 <= windowsx[0]) {
         return 0;
      } else if (var2 <= windowsx[1]) {
         return 1;
      } else {
         return var2 <= windowsx[2] ? 2 : -1;
      }
   }

   public static int[] windowsMs(GameDifficulty difficulty) {
      return switch (difficultyx) {
         case EASY -> new int[]{55, 110, 170};
         case NORMAL -> new int[]{45, 90, 140};
         case HARD -> new int[]{35, 75, 115};
      };
   }

   public int songMs(class_3218 world) {
      return (int)((world.method_8510() - this.startTick) * 50L);
   }
}
