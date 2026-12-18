package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import ru.bonfiemod.novel.NovelPose;

final class EA {
   final float loveDelta;
   final float affectionDelta;
   final List<String> choices;
   final boolean compliment;
   final int moodDelta;
   private static final String DIVIDER = "|||";
   final int trustDelta;
   final String line;
   final String memory;
   final NovelPose pose;
   final String milestone;

   static EA fallback() {
      return new EA(
         "Мне нужно немного времени, но я не хочу обрывать наш разговор.",
         List.of("Расскажи, что сейчас чувствуешь.", "Давай поговорим о чём-то лёгком.", "Мне хочется просто побыть рядом."),
         NovelPose.NEUTRAL,
         0,
         0.0F,
         0,
         0.0F,
         "",
         "",
         false
      );
   }

   private EA(
      String line,
      List<String> choices,
      NovelPose pose,
      int moodDelta,
      float affectionDelta,
      int trustDelta,
      float loveDelta,
      String memory,
      String milestone,
      boolean compliment
   ) {
      this.line = linex;
      this.choices = choicesx;
      this.pose = posex;
      this.moodDelta = moodDeltax;
      this.affectionDelta = affectionDeltax;
      this.trustDelta = trustDeltax;
      this.loveDelta = loveDeltax;
      this.memory = memoryx;
      this.milestone = milestonex;
      this.compliment = complimentx;
   }

   private static String field(String[] fields, int index) {
      return index < fields.length ? fields[index] : "";
   }

   private static int number(String value, int min, int max) {
      try {
         return Math.max(min, Math.min(max, Integer.parseInt(value.trim())));
      } catch (Exception var4) {
         return 0;
      }
   }

   static EA parse(String raw) {
      String[] var1 = raw == null ? new String[0] : raw.split(Pattern.quote("|||"), -1);
      String var2 = clean(field(var1, 0), 700);
      if (var2.isBlank()) {
         var2 = "Я рядом. О чём тебе хочется поговорить?";
      }

      ArrayList var3 = new ArrayList(3);

      for (int var4 = 1; var4 <= 3; var4++) {
         String var5 = clean(field(var1, var4), 160);
         if (!var5.isBlank()) {
            var3.add(var5);
         }
      }

      while (var3.size() < 3) {
         var3.add(fallback(var3.size()));
      }

      return new EA(
         var2,
         List.copyOf(var3),
         NovelPose.fromModel(field(var1, 4)),
         number(field(var1, 5), -5, 5),
         decimal(field(var1, 6), -2.0F, 2.0F),
         number(field(var1, 7), -5, 5),
         decimal(field(var1, 8), -5.0F, 5.0F),
         clean(field(var1, 9), 900),
         clean(field(var1, 10), 120),
         flag(field(var1, 11))
      );
   }

   private static boolean flag(String value) {
      String var1 = value == null ? "" : value.trim();
      return "1".equals(var1) || "true".equalsIgnoreCase(var1);
   }

   private static float decimal(String value, float min, float max) {
      try {
         return Math.max(min, Math.min(max, Float.parseFloat(value.trim())));
      } catch (Exception var4) {
         return 0.0F;
      }
   }

   private static String fallback(int index) {
      return switch (index) {
         case 0 -> "Расскажи, что сейчас чувствуешь.";
         case 1 -> "Давай поговорим о чём-то лёгком.";
         default -> "Мне хочется просто побыть рядом.";
      };
   }

   private static String clean(String value, int limit) {
      String var2 = p.sanitize(value, limit);
      return var2 == null ? "" : var2;
   }
}
