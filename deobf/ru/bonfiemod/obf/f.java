package ru.bonfiemod.obf;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.minigame.MiniGame;

public final class f extends class_18 {
   private static final int RUNNER_SUPER = 10000;
   private static final int MISSILE_ACE = 10;
   private final Map<UUID, Set<String>> wins = new HashMap<>();
   private final Map<UUID, Boolean> launched;
   private static final int PENTATHLON = 5;
   private final Map<UUID, Set<String>> menu;
   private static final int RUNNER_DIAMOND = 4000;
   private final Map<UUID, Integer> missileHits;
   private static final int MISSILE_SUPER = 25;
   private static final int RUNNER_IRON = 600;
   private static final String KEY = "bonfie_play_stats";
   private static final int RPS_HAT = 3;
   private final Map<UUID, Integer> rpsWins = new HashMap<>();
   private final Map<UUID, Boolean> chessHard;

   private static f fromNbt(class_2487 nbt) {
      f var1 = new f();
      class_2499 var2 = nbt.method_10554("Wins", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);

         try {
            UUID var5 = UUID.fromString(var4.method_10558("Player"));
            HashSet var6 = new HashSet();
            class_2499 var7 = var4.method_10554("Games", 8);

            for (int var8 = 0; var8 < var7.size(); var8++) {
               var6.add(var7.method_10608(var8));
            }

            var1.wins.put(var5, var6);
         } catch (IllegalArgumentException var15) {
         }
      }

      readIntMap(nbt, "Rps", var1.rpsWins);
      readIntMap(nbt, "Hits", var1.missileHits);
      class_2499 var16 = nbt.method_10554("ChessHard", 8);

      for (int var17 = 0; var17 < var16.size(); var17++) {
         try {
            var1.chessHard.put(UUID.fromString(var16.method_10608(var17)), true);
         } catch (IllegalArgumentException var13) {
         }
      }

      class_2499 var18 = nbt.method_10554("Launched", 8);

      for (int var19 = 0; var19 < var18.size(); var19++) {
         try {
            var1.launched.put(UUID.fromString(var18.method_10608(var19)), true);
         } catch (IllegalArgumentException var12) {
         }
      }

      class_2499 var20 = nbt.method_10554("Menu", 10);

      for (int var21 = 0; var21 < var20.size(); var21++) {
         class_2487 var22 = var20.method_10602(var21);

         try {
            UUID var23 = UUID.fromString(var22.method_10558("Player"));
            HashSet var9 = new HashSet();
            class_2499 var10 = var22.method_10554("Feat", 8);

            for (int var11 = 0; var11 < var10.size(); var11++) {
               var9.add(var10.method_10608(var11));
            }

            var1.menu.put(var23, var9);
         } catch (IllegalArgumentException var14) {
         }
      }

      return var1;
   }

   private static void writeIntMap(class_2487 nbt, String key, Map<UUID, Integer> from) {
      class_2499 var3 = new class_2499();

      for (Entry var5 : from.entrySet()) {
         class_2487 var6 = new class_2487();
         var6.method_10582("Player", ((UUID)var5.getKey()).toString());
         var6.method_10569("N", (Integer)var5.getValue());
         var3.add(var6);
      }

      nbt.method_10566(key, var3);
   }

   public f() {
      this.missileHits = new HashMap<>();
      this.chessHard = new HashMap<>();
      this.launched = new HashMap<>();
      this.menu = new HashMap<>();
   }

   private void noteWin(class_3222 player, MiniGame game, GameDifficulty difficulty, Dv rules) {
      UUID var5 = player.method_5667();
      Set var6 = this.wins.computeIfAbsent(var5, k -> new HashSet<>());
      boolean var7 = var6.add(game.getId());
      this.method_80();
      if (var7) {
         e.grant(player, e.GAME_FIRST_WIN);
      }

      if (game == MiniGame.CHESS) {
         e.grant(player, e.GAME_CHESS);
         if (difficulty == GameDifficulty.HARD) {
            this.chessHard.put(var5, true);
            e.grant(player, e.GAME_HARD_CHESS);
         }
      }

      if (game == MiniGame.SHELLS) {
         e.grant(player, e.GAME_SHELLS);
      }

      if (game == MiniGame.TRIVIA && rules instanceof Ec var8 && var8.correct() >= 21) {
         e.grant(player, e.GAME_TRIVIA_PERFECT);
      }

      if (game == MiniGame.RPS) {
         int var9 = this.rpsWins.getOrDefault(var5, 0) + 1;
         this.rpsWins.put(var5, var9);
         if (var9 >= 3) {
            e.grant(player, e.GAME_RPS_HATTRICK);
         }
      }

      if (var6.size() >= 5) {
         e.grant(player, e.GAME_PENTATHLON);
         if (Boolean.TRUE.equals(this.chessHard.get(var5))) {
            g.celebrate(player, g.SALON, false);
         }
      }
   }

   public static void noteMissileHit(class_3222 player) {
      if (player.method_5682() != null) {
         f var1 = get(player.method_5682());
         int var2 = var1.missileHits.getOrDefault(player.method_5667(), 0) + 1;
         var1.missileHits.put(player.method_5667(), var2);
         var1.method_80();
         if (var2 >= 10) {
            e.grant(player, e.MISSILE_ACE);
         }

         if (var2 >= 25) {
            g.celebrate(player, g.SKYWALTZ, false);
         }
      }
   }

   public static boolean hasMenu(class_3222 player, Collection<String> required) {
      if (player.method_5682() != null && required != null && !required.isEmpty()) {
         Set var2 = get(player.method_5682()).menu.get(player.method_5667());
         return var2 != null && var2.containsAll(required);
      } else {
         return false;
      }
   }

   public static void noteMenu(class_3222 player, String feature) {
      if (player.method_5682() != null && feature != null && !feature.isEmpty()) {
         f var2 = get(player.method_5682());
         Set var3 = var2.menu.computeIfAbsent(player.method_5667(), k -> new HashSet<>());
         if (var3.add(feature)) {
            var2.method_80();
         }
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (Entry var4 : this.wins.entrySet()) {
         class_2487 var5 = new class_2487();
         var5.method_10582("Player", ((UUID)var4.getKey()).toString());
         class_2499 var6 = new class_2499();

         for (String var8 : (Set)var4.getValue()) {
            var6.add(class_2519.method_23256(var8));
         }

         var5.method_10566("Games", var6);
         var2.add(var5);
      }

      nbt.method_10566("Wins", var2);
      writeIntMap(nbt, "Rps", this.rpsWins);
      writeIntMap(nbt, "Hits", this.missileHits);
      class_2499 var12 = new class_2499();

      for (UUID var15 : this.chessHard.keySet()) {
         var12.add(class_2519.method_23256(var15.toString()));
      }

      nbt.method_10566("ChessHard", var12);
      class_2499 var14 = new class_2499();

      for (UUID var18 : this.launched.keySet()) {
         var14.add(class_2519.method_23256(var18.toString()));
      }

      nbt.method_10566("Launched", var14);
      class_2499 var17 = new class_2499();

      for (Entry var20 : this.menu.entrySet()) {
         class_2487 var21 = new class_2487();
         var21.method_10582("Player", ((UUID)var20.getKey()).toString());
         class_2499 var9 = new class_2499();

         for (String var11 : (Set)var20.getValue()) {
            var9.add(class_2519.method_23256(var11));
         }

         var21.method_10566("Feat", var9);
         var17.add(var21);
      }

      nbt.method_10566("Menu", var17);
      return nbt;
   }

   private static void readIntMap(class_2487 nbt, String key, Map<UUID, Integer> into) {
      class_2499 var3 = nbt.method_10554(key, 10);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         class_2487 var5 = var3.method_10602(var4);

         try {
            into.put(UUID.fromString(var5.method_10558("Player")), var5.method_10550("N"));
         } catch (IllegalArgumentException var7) {
         }
      }
   }

   private void noteRunner(class_3222 player, int score) {
      e.grant(player, e.RUNNER_START);
      if (score >= 600) {
         e.grant(player, e.RUNNER_IRON);
      }

      if (score >= 4000) {
         e.grant(player, e.RUNNER_DIAMOND);
      }

      if (score >= 10000) {
         g.celebrate(player, g.ENDLESS, false);
      }
   }

   public static void noteRelics(class_3222 player, boolean ring, boolean amulet) {
      if (ring && amulet) {
         e.grant(player, e.TWIN_VOWS);
      }
   }

   public static f get(MinecraftServer server) {
      return (f)server.method_30002().method_17983().method_17924(f::fromNbt, f::new, "bonfie_play_stats");
   }

   public static void onMiniGameOver(class_3222 player, Dw session) {
      if (player.method_5682() != null) {
         f var2 = get(player.method_5682());
         MiniGame var3 = session.getGame();
         if (var3 == MiniGame.BONFIE_RUNNER) {
            int var4 = 0;
            if (session.getRules() instanceof DL var5) {
               var4 = var5.score();
            }

            var2.noteRunner(player, var4);
         } else if (session.outcome() == 1) {
            var2.noteWin(player, var3, session.getDifficulty(), session.getRules());
         }
      }
   }

   public static void noteMissileLaunch(class_3222 player) {
      if (player.method_5682() != null) {
         f var1 = get(player.method_5682());
         if (!Boolean.TRUE.equals(var1.launched.get(player.method_5667()))) {
            var1.launched.put(player.method_5667(), true);
            var1.method_80();
            e.grant(player, e.MISSILE_LAUNCH);
         }
      }
   }
}
