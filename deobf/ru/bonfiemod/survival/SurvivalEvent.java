package ru.bonfiemod.survival;

import ru.bonfiemod.obf.HH;

public enum SurvivalEvent {
   DAY_50(50, "half_year", 6, 0, 3.0F, 5.0F, false),
   DAY_100(100, "hundred", 8, 5, 5.0F, 5.0F, false),
   DAY_150(150, "turning_point", 6, 0, 5.0F, 3.0F, false),
   DAY_200(200, "home", 7, 0, 5.0F, 3.0F, false),
   DAY_250(250, "memories", 7, 3, 3.0F, 5.0F, false),
   DAY_300(300, "future", 7, 0, 5.0F, 5.0F, true),
   DAY_350(350, "growth", 6, 0, 4.0F, 4.0F, false),
   DAY_400(400, "growth", 6, 0, 4.0F, 4.0F, false),
   DAY_450(450, "growth", 6, 0, 4.0F, 4.0F, false),
   DAY_500(500, "jubilee", 24, 3, 10.0F, 10.0F, false),
   DAY_550(550, "journey", 6, 2, 4.0F, 4.0F, false),
   DAY_600(600, "journey", 6, 2, 4.0F, 4.0F, true),
   DAY_650(650, "journey", 6, 2, 4.0F, 4.0F, false),
   DAY_700(700, "harmony", 6, 0, 4.0F, 4.0F, false),
   DAY_750(750, "harmony", 6, 0, 4.0F, 4.0F, false),
   DAY_800(800, "harmony", 6, 0, 4.0F, 4.0F, false),
   DAY_850(850, "harmony", 6, 0, 4.0F, 4.0F, false),
   DAY_900(900, "gratitude", 6, 0, 4.0F, 4.0F, true),
   DAY_950(950, "gratitude", 6, 0, 4.0F, 4.0F, false),
   DAY_1000(1000, "thousand", 34, 5, 15.0F, 15.0F, false);

   private final int day;
   private final String script;
   private final int lines;
   private final int recalls;
   private final float affection;
   private final float mood;
   private final boolean prophecy;

   private SurvivalEvent(int var3, String var4, int var5, int var6, float var7, float var8, boolean var9) {
      this.day = var3;
      this.script = var4;
      this.lines = var5;
      this.recalls = var6;
      this.affection = var7;
      this.mood = var8;
      this.prophecy = var9;
   }

   public int day() {
      return this.day;
   }

   public String scriptId() {
      return this.script;
   }

   public int lines() {
      return this.lines;
   }

   public int recalls() {
      return this.recalls;
   }

   public float affection() {
      return this.affection;
   }

   public float mood() {
      return this.mood;
   }

   public boolean prophecy() {
      return this.prophecy;
   }

   public boolean isGrand() {
      return this == DAY_500 || this == DAY_1000;
   }

   public boolean hasQuest() {
      return this == DAY_100 || this == DAY_500 || this == DAY_1000;
   }

   public HH script() {
      return new HH(this.script, this.day, this.lines, this.recalls, this.prophecy);
   }

   public static SurvivalEvent byDay(int day) {
      for (SurvivalEvent var4 : values()) {
         if (var4.day == dayx) {
            return var4;
         }
      }

      return null;
   }

   public static SurvivalEvent after(int day) {
      for (SurvivalEvent var4 : values()) {
         if (var4.day > dayx) {
            return var4;
         }
      }

      return null;
   }
}
