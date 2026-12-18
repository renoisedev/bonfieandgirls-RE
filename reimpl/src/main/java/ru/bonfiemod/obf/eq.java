package ru.bonfiemod.obf;

import ru.bonfiemod.minigame.GameDifficulty;

public class eq {
   public final rW song;
   public final GameDifficulty difficulty;
   public final rS notes;
   public final int now;
   public final int cursor;
   public final boolean[] used;
   public final int[] holding;
   public final float[] flash;
   public final boolean[] keys;
   public final float gauge;
   public final int score;
   public final int grade;
   public final long gradeNanos;
   public final int combo;
   public final int girlCombo;
   public final long comboNanos;
   public final boolean finale;
   public final int[] countdown;
   public final int countdownLength;
   public eq(rW song, GameDifficulty difficulty, rS notes, int now, int cursor, boolean[] used, int[] holding, float[] flash, boolean[] keys, float gauge, int score, int grade, long gradeNanos, int combo, int girlCombo, long comboNanos, boolean finale, int[] countdown, int countdownLength) { this.song = song; this.difficulty = difficulty; this.notes = notes; this.now = now; this.cursor = cursor; this.used = used; this.holding = holding; this.flash = flash; this.keys = keys; this.gauge = gauge; this.score = score; this.grade = grade; this.gradeNanos = gradeNanos; this.combo = combo; this.girlCombo = girlCombo; this.comboNanos = comboNanos; this.finale = finale; this.countdown = countdown; this.countdownLength = countdownLength; }
   public rW song() { return this.song; }
   public GameDifficulty difficulty() { return this.difficulty; }
   public rS notes() { return this.notes; }
   public int now() { return this.now; }
   public int cursor() { return this.cursor; }
   public boolean[] used() { return this.used; }
   public int[] holding() { return this.holding; }
   public float[] flash() { return this.flash; }
   public boolean[] keys() { return this.keys; }
   public float gauge() { return this.gauge; }
   public int score() { return this.score; }
   public int grade() { return this.grade; }
   public long gradeNanos() { return this.gradeNanos; }
   public int combo() { return this.combo; }
   public int girlCombo() { return this.girlCombo; }
   public long comboNanos() { return this.comboNanos; }
   public boolean finale() { return this.finale; }
   public int[] countdown() { return this.countdown; }
   public int countdownLength() { return this.countdownLength; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof eq)) return false; eq o = (eq) other; return java.util.Objects.equals(song, o.song) && java.util.Objects.equals(difficulty, o.difficulty) && java.util.Objects.equals(notes, o.notes) && now == o.now && cursor == o.cursor && java.util.Arrays.equals(used, o.used) && java.util.Arrays.equals(holding, o.holding) && java.util.Arrays.equals(flash, o.flash) && java.util.Arrays.equals(keys, o.keys) && gauge == o.gauge && score == o.score && grade == o.grade && gradeNanos == o.gradeNanos && combo == o.combo && girlCombo == o.girlCombo && comboNanos == o.comboNanos && finale == o.finale && java.util.Arrays.equals(countdown, o.countdown) && countdownLength == o.countdownLength; }
   @Override public int hashCode() { return java.util.Objects.hash(song, difficulty, notes, now, cursor, java.util.Arrays.hashCode(used), java.util.Arrays.hashCode(holding), java.util.Arrays.hashCode(flash), java.util.Arrays.hashCode(keys), gauge, score, grade, gradeNanos, combo, girlCombo, comboNanos, finale, java.util.Arrays.hashCode(countdown), countdownLength); }
   @Override public String toString() { return "eq[" + "song=" + song + ", " + "difficulty=" + difficulty + ", " + "notes=" + notes + ", " + "now=" + now + ", " + "cursor=" + cursor + ", " + "used=" + java.util.Arrays.toString(used) + ", " + "holding=" + java.util.Arrays.toString(holding) + ", " + "flash=" + java.util.Arrays.toString(flash) + ", " + "keys=" + java.util.Arrays.toString(keys) + ", " + "gauge=" + gauge + ", " + "score=" + score + ", " + "grade=" + grade + ", " + "gradeNanos=" + gradeNanos + ", " + "combo=" + combo + ", " + "girlCombo=" + girlCombo + ", " + "comboNanos=" + comboNanos + ", " + "finale=" + finale + ", " + "countdown=" + java.util.Arrays.toString(countdown) + ", " + "countdownLength=" + countdownLength + "]"; }

}
