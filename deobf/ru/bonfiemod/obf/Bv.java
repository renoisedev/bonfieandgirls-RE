package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.minigame.GameDifficulty;

public final class Bv {
   private static final Map<GirlEntity, Bu> RUNS = new WeakHashMap<>();
   private static final int LINE_GAP = 50;

   public static void begin(GirlEntity girl, class_3222 player) {
      RUNS.put(girl, new Bu(girl.getPattySeed()));
      Bw.say(girl, player, Fb.level(girl) == GameDifficulty.HARD ? "invite_hard" : "invite");
   }

   private static Bu run(GirlEntity girl) {
      return RUNS.computeIfAbsent(girl, g -> new Bu(g.getPattySeed()));
   }

   private Bv() {
   }

   public static void forget(GirlEntity girl) {
      RUNS.remove(girl);
   }

   private static void settle(GirlEntity girl, class_3222 player, Bu run, int round, byte result, byte grade) {
      run.outcome[round] = result;
      String var6;
      if (result == 1) {
         run.wins++;
         run.streak = run.streak > 0 ? run.streak + 1 : 1;
         girl.triggerSurpriseFace(14);
         var6 = run.streak >= 2 ? "round_player_again" : "round_player";
      } else if (result == 2) {
         run.losses++;
         run.streak = run.streak < 0 ? run.streak - 1 : -1;
         girl.triggerDynamicSmile();

         var6 = switch (grade) {
            case 1 -> "early";
            case 2 -> "late";
            default -> run.streak <= -2 ? "round_girl_again" : "round_girl";
         };
      } else {
         run.draws++;
         run.streak = 0;
         girl.triggerThoughtfulFace(20);
         var6 = "round_draw";
      }

      boolean var7 = grade != 0;
      if ((var7 || girl.field_6012 >= run.nextLine) && Bw.say(girl, player, var6)) {
         run.nextLine = girl.field_6012 + 50;
      }
   }

   public static byte finish(GirlEntity girl, class_3222 player) {
      Bu var2 = run(girl);

      for (int var3 = 0; var3 < 6; var3++) {
         if (!var2.judged[var3]) {
            var2.judged[var3] = true;
            var2.losses++;
         }
      }

      int var5 = var2.wins == 6 ? 4 : (var2.wins > var2.losses ? 1 : (var2.wins == var2.losses ? 5 : 2));

      String var4 = switch (var5) {
         case 1 -> "player_win";
         default -> "girl_win";
         case 4 -> "player_flawless";
         case 5 -> "draw";
      };
      Bw.say(girl, player, var4);
      if (var5 == 2) {
         girl.triggerDynamicSmile();
      } else {
         girl.triggerSurpriseFace(20);
      }

      player.method_7353(class_2561.method_43469("bonfie.hand_rps_ui.result", new Object[]{var2.wins, var2.losses, var2.draws}), true);
      RUNS.remove(girl);
      return (byte)var5;
   }

   public static void judge(class_3222 player, int round, byte sign, byte grade) {
      GirlEntity var4 = Fb.partner(player);
      if (var4 != null && Fb.phase(var4) == 2 && Fb.game(var4) == 1) {
         Bu var5 = run(var4);
         GameDifficulty var6 = Fb.level(var4);
         if (round >= 0 && round < 6 && !var5.judged[round]) {
            if (grade >= 0 && grade <= 2) {
               if (!(Bz.throwMs(var6, round) > Fb.elapsedMs(var4, 0.0F) + 1000.0F)) {
                  var5.judged[round] = true;
                  byte var7 = grade == 0 && sign >= 0 && sign <= 2 ? Bz.outcome(sign, var5.girl[round]) : 2;
                  settle(var4, player, var5, round, var7, grade);
               }
            }
         }
      }
   }

   public static void tick(GirlEntity girl, class_3222 player) {
      Bu var2 = run(girl);
      GameDifficulty var3 = Fb.level(girl);
      float var4 = Fb.elapsedMs(girl, 0.0F);

      for (int var5 = 0; var5 < 6; var5++) {
         if (!var2.judged[var5] && var4 > Bz.throwMs(var3, var5) + Bz.level(var3).afterMs() + 1500) {
            var2.judged[var5] = true;
            settle(girl, player, var2, var5, (byte)2, (byte)2);
         }
      }
   }
}
