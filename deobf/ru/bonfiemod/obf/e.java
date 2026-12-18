package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_161;
import net.minecraft.class_167;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import ru.bonfiemod.sound.BonfieSong;

public final class e {
   public static final class_2960 GARDENER = id("gardener");
   public static final class_2960 GAME_PENTATHLON = id("game_pentathlon");
   public static final class_2960 GUTAR_LOSS = id("gutar_loss");
   public static final class_2960 TRUE_FRIEND = id("true_friend");
   public static final class_2960 SPRING_CLEAN = id("spring_clean");
   public static final class_2960 CHIP_SURGEON = id("chip_surgeon");
   public static final class_2960 GUTAR_PERFECT = id("gutar_perfect");
   public static final class_2960 GAME_RPS_HATTRICK = id("game_rps_hattrick");
   public static final class_2960 HUNDRED_DAYS = id("hundred_days");
   public static final class_2960 RUNNER_DIAMOND = id("runner_diamond");
   private static final Map<UUID, Set<String>> HEARD = new HashMap<>();
   public static final class_2960 GAME_CHESS = id("game_chess");
   public static final class_2960 THOUSAND_DAYS = id("thousand_days");
   public static final class_2960 BELOVED_ROBOT = id("beloved_robot");
   public static final class_2960 BIRTHDAY_HERO = id("birthday_hero");
   public static final class_2960 HALF_THOUSAND = id("half_thousand");
   public static final class_2960 WORLD_TRAVEL = id("world_travel");
   public static final class_2960 CARING_CREATOR = id("caring_creator");
   public static final class_2960 TWIN_VOWS = id("twin_vows");
   public static final class_2960 FIRST_MILESTONE = id("first_milestone");
   public static final class_2960 GAME_FIRST_WIN = id("game_first_win");
   public static final class_2960 GUTAR_PERFECT_DUET = id("gutar_perfect_duet");
   public static final class_2960 PERFECT_CELEBRATION = id("perfect_celebration");
   public static final class_2960 PROGRESS = id("progress");
   public static final class_2960 FIRST_VISIT = id("first_visit");
   public static final class_2960 GUTAR_GASMIC = id("gutar_gasmic");
   public static final class_2960 PERFECT_CARE = id("perfect_care");
   public static final class_2960 VETERAN = id("veteran");
   public static final class_2960 GAME_TRIVIA_PERFECT = id("game_trivia_perfect");
   public static final class_2960 KINDRED_SPIRIT = id("kindred_spirit");
   public static final class_2960 RUNNER_IRON = id("runner_iron");
   public static final class_2960 MISSILE_LAUNCH = id("missile_launch");
   public static final class_2960 RUNNER_START = id("runner_start");
   public static final class_2960 ETERNAL_COMPANION = id("eternal_companion");
   public static final class_2960 FIRST_CELEBRATION = id("first_celebration");
   public static final class_2960 MUSIC_LOVER = id("music_lover");
   public static final class_2960 MISSILE_ACE = id("missile_ace");
   public static final class_2960 LEGEND = id("legend");
   public static final class_2960 GUTAR_DRAW = id("gutar_draw");
   public static final class_2960 GOLDEN_JUBILEE = id("golden_jubilee");
   public static final class_2960 GAME_SHELLS = id("game_shells");
   public static final class_2960 GAME_HARD_CHESS = id("game_hard_chess");

   public static void noteSongHeard(class_3222 player, BonfieSong song, GirlEntity singer) {
      Set var3 = HEARD.computeIfAbsent(player.method_5667(), k -> new HashSet<>());
      var3.add(song.getId());

      for (BonfieSong var7 : singer.songs()) {
         if (!var3.contains(var7.getId())) {
            return;
         }
      }

      if (singer.songs().length > 0) {
         grant(player, MUSIC_LOVER);
         g.maybeCelebrate(player, g.STRINGS, GUTAR_PERFECT_DUET, MUSIC_LOVER);
      }
   }

   private e() {
   }

   public static void grant(class_3222 player, class_2960 advancementId) {
      if (player.method_5682() != null) {
         class_161 var2 = player.method_5682().method_3851().method_12896(advancementId);
         if (var2 != null) {
            class_167 var3 = player.method_14236().method_12882(var2);
            if (!var3.method_740()) {
               for (String var5 : var3.method_731()) {
                  player.method_14236().method_12878(var2, var5);
               }
            }
         }
      }
   }

   private static class_2960 id(String name) {
      return new class_2960("bonfie", name);
   }
}
