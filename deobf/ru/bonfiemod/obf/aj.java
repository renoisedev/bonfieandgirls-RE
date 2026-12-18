package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_7923;
import ru.bonfiemod.memory.MemoryKind;

public final class aj {
   private static final int MAX_FACTS = 4;
   private static final long JUST_NOW_TICKS = 24000L;
   private static final int MAX_JUST_NOW = 3;
   private final List<String> lines = new ArrayList<>(6);
   public static final int MAX_EPISODES = 5;

   public boolean isEmpty() {
      return this.lines.isEmpty();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String goal(KP wish) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lru/bonfiemod/obf/KO; with value 13
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:356)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1014)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:891)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:91)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:258)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1326)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokevirtual ru/bonfiemod/obf/KP.kind ()Lru/bonfiemod/obf/KN;
      // 004: getstatic ru/bonfiemod/obf/KN.BRING Lru/bonfiemod/obf/KN;
      // 007: if_acmpne 026
      // 00a: aload 0
      // 00b: invokevirtual ru/bonfiemod/obf/KP.item ()Lnet/minecraft/class_1792;
      // 00e: ifnull 026
      // 011: getstatic net/minecraft/class_7923.field_41178 Lnet/minecraft/class_7922;
      // 014: aload 0
      // 015: invokevirtual ru/bonfiemod/obf/KP.item ()Lnet/minecraft/class_1792;
      // 018: invokeinterface net/minecraft/class_7922.method_10221 (Ljava/lang/Object;)Lnet/minecraft/class_2960; 2
      // 01d: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 020: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0002\u0001", "bring you " ]
      // 025: areturn
      // 026: getstatic ru/bonfiemod/obf/ai.$SwitchMap$ru$bonfiemod$wish$Wish$Target [I
      // 029: aload 0
      // 02a: invokevirtual ru/bonfiemod/obf/KP.target ()Lru/bonfiemod/obf/KO;
      // 02d: invokevirtual ru/bonfiemod/obf/KO.ordinal ()I
      // 030: iaload
      // 031: tableswitch 67 1 13 75 105 110 140 145 150 155 160 165 170 175 180 215
      // 074: new java/lang/IncompatibleClassChangeError
      // 077: dup
      // 078: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 07b: athrow
      // 07c: aload 0
      // 07d: invokevirtual ru/bonfiemod/obf/KP.biome ()Lnet/minecraft/class_5321;
      // 080: ifnonnull 088
      // 083: ldc "take you somewhere far away"
      // 085: goto 10a
      // 088: aload 0
      // 089: invokevirtual ru/bonfiemod/obf/KP.biome ()Lnet/minecraft/class_5321;
      // 08c: invokevirtual net/minecraft/class_5321.method_29177 ()Lnet/minecraft/class_2960;
      // 08f: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 092: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0002\u0001", "take you to a " ]
      // 097: goto 10a
      // 09a: ldc "take you to a village"
      // 09c: goto 10a
      // 09f: aload 0
      // 0a0: invokevirtual ru/bonfiemod/obf/KP.dimension ()Lnet/minecraft/class_5321;
      // 0a3: ifnonnull 0ab
      // 0a6: ldc "take you to another world"
      // 0a8: goto 10a
      // 0ab: aload 0
      // 0ac: invokevirtual ru/bonfiemod/obf/KP.dimension ()Lnet/minecraft/class_5321;
      // 0af: invokevirtual net/minecraft/class_5321.method_29177 ()Lnet/minecraft/class_2960;
      // 0b2: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 0b5: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0002\u0001", "take you to " ]
      // 0ba: goto 10a
      // 0bd: ldc "take you somewhere very high up"
      // 0bf: goto 10a
      // 0c2: ldc "take you deep underground"
      // 0c4: goto 10a
      // 0c7: ldc "stand out in the rain with you"
      // 0c9: goto 10a
      // 0cc: ldc "sit with you by a campfire at night"
      // 0ce: goto 10a
      // 0d1: ldc "get a tamed dog"
      // 0d3: goto 10a
      // 0d6: ldc "get a tamed cat"
      // 0d8: goto 10a
      // 0db: ldc "furnish your home properly"
      // 0dd: goto 10a
      // 0e0: ldc "carry you a long way with your music playing"
      // 0e2: goto 10a
      // 0e5: aload 0
      // 0e6: invokevirtual ru/bonfiemod/obf/KP.boss ()Lnet/minecraft/class_1299;
      // 0e9: ifnonnull 0f1
      // 0ec: ldc "defeat something huge"
      // 0ee: goto 10a
      // 0f1: getstatic net/minecraft/class_7923.field_41177 Lnet/minecraft/class_7922;
      // 0f4: aload 0
      // 0f5: invokevirtual ru/bonfiemod/obf/KP.boss ()Lnet/minecraft/class_1299;
      // 0f8: invokeinterface net/minecraft/class_7922.method_10221 (Ljava/lang/Object;)Lnet/minecraft/class_2960; 2
      // 0fd: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 100: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0002\u0001", "defeat a " ]
      // 105: goto 10a
      // 108: ldc "do what you asked"
      // 10a: areturn
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String question(Dp topic) {
      return switch (topic) {
         case PLACE -> "places he loves";
         case DREAM -> "what he wants out of life";
         case ABOUT_ME -> "what he likes about you";
         case FEAR -> "what he is afraid of";
         case FOOD -> "food he likes";
         case EVENING -> "how he spends his evenings";
         case HOME -> "what a home should be like";
         case DANGER -> "how he feels about danger";
         case LONELY -> "whether he gets lonely";
         case WHY -> "why he built you";
      };
   }

   public static aj capture(GirlEntity girl) {
      aj var1 = new aj();
      Dm var2 = girl.getMemory();
      long var3 = var2.firstDayOf(MemoryKind.FIRST_MEETING);
      if (var3 >= 0L) {
         var1.put("days_together", Math.max(0L, var2.today() - var3));
      }

      String var5 = describeEpisodes(var2);
      if (!var5.isEmpty()) {
         var1.put("you_lived_through", var5);
      }

      String var6 = describeFacts(girl.getFacts());
      if (!var6.isEmpty()) {
         var1.put("what_he_told_you_about_himself", var6);
      }

      List var7 = girl.getTalkNotes().recent(8);
      if (!var7.isEmpty()) {
         var1.put("what_he_told_you_in_past_talks", String.join("; ", var7));
      }

      String var8 = describeWish(girl.getWishes());
      if (!var8.isEmpty()) {
         var1.put("your_own_request", var8);
      }

      List var9 = girl.getThoughts().recent(3);
      if (!var9.isEmpty()) {
         var1.put("what_you_have_been_thinking", String.join(" | ", var9));
      }

      return var1;
   }

   public static String justHappened(GirlEntity girl) {
      ArrayList var1 = new ArrayList();

      for (Dl var3 : girl.getMemory().recentWithin(24000L)) {
         if (isMoment(var3.kind())) {
            long var4 = Math.max(0L, girl.method_37908().method_8510() - var3.worldTime()) / 1200L;
            var1.add(describe(var3.kind()) + (var4 < 1L ? "just now" : var4 + ""));
            if (var1.size() >= 3) {
               break;
            }
         }
      }

      return String.join("; ", var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean isMoment(MemoryKind kind) {
      return switch (kind) {
         case FIRST_MEETING, CAVE, RAID, NETHER, END, RESCUE, GIFT, ACHIEVEMENT, ABANDONED, BOSS, DRAGON, RIDE, SLEEP, CLOSE_CALL, FIRST_DIAMOND, PLAYER_DEATH, WISH, NIGHT_HORDE, DEEP_MINING, STORM, NETHERITE, ELYTRA, TOTEM, BIRTHDAY -> true;
         case NO_DEATHS, TOGETHER_WEEK, TOGETHER_FORTNIGHT, TOGETHER_MONTH, TOGETHER_HUNDRED, TALKS, CURIOUS, RIDE_MUSIC, SURVIVAL, JUBILEE -> false;
      };
   }

   public String asPromptBlock() {
      return String.join("\n", this.lines);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String describeWish(KR wishes) {
      KP var1 = wishes.getCurrent();
      if (var1 == null) {
         return "";
      } else {
         return switch (wishes.getState()) {
            case NONE -> "";
            case OFFERED -> StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","you have just asked him for something: "," — he has not answered yet">(
               goal(var1)
            );
            case ACTIVE -> goal(var1) + wishes.secondsLeft() / 60;
            case FULFILLED -> StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","he has just done what you asked: "," — you owe him a thank-you">(
               goal(var1)
            );
         };
      }
   }

   private static String when(long days) {
      if (days <= 0L) {
         return "today";
      } else {
         return days == 1L ? "yesterday" : days + "";
      }
   }

   private void put(String key, Object value) {
      this.lines.add(key + value);
   }

   private static String describeEpisodes(Dm memory) {
      EnumMap var1 = new EnumMap<>(MemoryKind.class);

      for (Dk var3 : memory.all()) {
         Dk var4 = (Dk)var1.get(var3.kind());
         if (var4 == null || var3.day() > var4.day()) {
            var1.put(var3.kind(), var3);
         }
      }

      var1.remove(MemoryKind.FIRST_MEETING);
      ArrayList var7 = new ArrayList(var1.values());
      var7.sort((a, b) -> {
         int var2 = Integer.compare(b.weight(), a.weight());
         return var2 != 0 ? var2 : Long.compare(b.day(), a.day());
      });
      StringBuilder var8 = new StringBuilder();
      int var9 = 0;

      for (Dk var6 : var7) {
         if (var9 >= 5) {
            break;
         }

         if (var9 > 0) {
            var8.append("; ");
         }

         var8.append(describe(var6.kind())).append(" (").append(when(memory.daysSince(var6))).append(')');
         var9++;
      }

      return var8.toString();
   }

   private static String describeFacts(Dq facts) {
      ArrayList var1 = new ArrayList();

      for (Dp var5 : Dp.values()) {
         int var6 = facts.answerIndex(var5);
         if (var6 >= 0) {
            String var7 = class_2561.method_43471(var5.answerKey(var6)).getString();
            if (!var7.isBlank()) {
               var1.add(question(var5) + var7.toLowerCase(Locale.ROOT));
               if (var1.size() >= 4) {
                  break;
               }
            }
         }
      }

      return String.join("; ", var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String describe(MemoryKind kind) {
      return switch (kind) {
         case FIRST_MEETING -> "the day he built you and switched you on";
         case CAVE -> "sitting deep underground together";
         case RAID -> "a raid on a village you two lived through";
         case NETHER -> "your trip to the Nether";
         case END -> "your trip to the End";
         case RESCUE -> "you pulling him back when he nearly died";
         case GIFT -> "something he gave you";
         case ACHIEVEMENT -> "an achievement he earned in front of you";
         case ABANDONED -> "being left alone for a long time";
         case BOSS -> "a big monster the two of you brought down";
         case DRAGON -> "the Ender Dragon falling in front of you";
         case RIDE -> "carrying him on your shoulders";
         case SLEEP -> "sleeping side by side";
         case CLOSE_CALL -> "your own brush with death";
         case FIRST_DIAMOND -> "his first diamonds";
         case PLAYER_DEATH -> "the time he died";
         case NO_DEATHS -> "how long he has gone without dying";
         case WISH -> "a request of yours that he granted";
         case TOGETHER_WEEK -> "your first week together";
         case TOGETHER_FORTNIGHT -> "two weeks together";
         case TOGETHER_MONTH -> "a whole month together";
         case TOGETHER_HUNDRED -> "a hundred days together";
         case NIGHT_HORDE -> "the night a horde nearly finished him";
         case DEEP_MINING -> "his long trip down in the mines";
         case STORM -> "a thunderstorm you sat out together";
         case NETHERITE -> "his first netherite";
         case ELYTRA -> "his first elytra";
         case TOTEM -> "his first totem of undying";
         case TALKS -> "how much he talks to you";
         case CURIOUS -> "how much he asks about you";
         case RIDE_MUSIC -> "long roads ridden together with your music playing";
         case BIRTHDAY -> "a birthday the two of you spent together";
         case SURVIVAL -> "another milestone of days you have lived through together";
         case JUBILEE -> "a great anniversary of your life together";
      };
   }

   private aj() {
   }
}
