package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Set;
import net.minecraft.class_2561;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class Du {
   public static final Set<String> COMMON = Set.of(
      "win", "lose", "draw", "quit", "bored", "stake_win", "stake_lose", "stake_draw", "stake_quit", "stake_none", "stake_refused", "stake_easy"
   );
   private static final Set<String> OWN_COMMON = Set.of("bonfie_runner.quit");

   private static class_2561 fromPool(GirlEntity girl, String scope, int count) {
      String var3 = scope + ci.girlId(girl);
      String[] var4 = new String[count];

      for (int var5 = 0; var5 < count; var5++) {
         var4[var5] = var3 + (var5 + 1);
      }

      String var6 = co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","game/">(scope), var4);
      return var6 == null ? null : class_2561.method_43471(var6);
   }

   private static int variants(MiniGame game, String event) {
      if (game == MiniGame.CHESS) {
         return switch (event) {
            case "move" -> 6;
            case "take" -> 5;
            case "check", "start" -> 4;
            case "castle", "promote", "smart", "in_check", "mate", "mated" -> 3;
            default -> 2;
         };
      } else if (game == MiniGame.BONFIE_RUNNER) {
         return switch (event) {
            case "record", "over", "quit" -> 10;
            default -> 1;
         };
      } else {
         return switch (event) {
            case "move", "right", "wrong" -> 4;
            case "take", "hit", "miss" -> 3;
            default -> 2;
         };
      }
   }

   public static class_2561 pickStakeLevel(GirlEntity girl, GameDifficulty difficulty) {
      return girl != null && difficulty != null
         ? fromPool(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","stake_level.">(difficulty.getId()), 2)
         : null;
   }

   public static class_2561 pickStakeItem(GirlEntity girl, StakeItem item) {
      return girl != null && item != null
         ? fromPool(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","stake.">(item.getId()), 2)
         : null;
   }

   private static boolean ownWords(MiniGame game, String event) {
      return OWN_COMMON.contains(game.getId() + event);
   }

   public static class_2561 pick(GirlEntity girl, MiniGame game, String event) {
      return pick(girl, game, Dt.of(event));
   }

   private Du() {
   }

   public static class_2561 pick(GirlEntity girl, MiniGame game, Dt comment) {
      if (girl != null && game != null && comment != null) {
         String var3 = comment.event();
         if (var3 == null) {
            return null;
         } else {
            String var4 = ci.girlId(girl);
            boolean var5 = COMMON.contains(var3) && !ownWords(game, var3);
            String var6 = var5 ? var3 : game.getId() + var3;
            String var7 = var6 + var4;
            int var8 = variants(game, var3);
            String[] var9 = new String[var8];

            for (int var10 = 0; var10 < var8; var10++) {
               var9[var10] = var7 + (var10 + 1);
            }

            String var11 = co.pick(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","game/">(var6), var9);
            if (var11 == null) {
               return null;
            } else {
               return comment.arg() == null ? class_2561.method_43471(var11) : class_2561.method_43469(var11, new Object[]{comment.arg()});
            }
         }
      } else {
         return null;
      }
   }
}
