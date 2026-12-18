package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1792;
import net.minecraft.class_18;
import net.minecraft.class_2246;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.world.BodyFactory;
import ru.bonfiemod.world.BodyFactoryState;

public final class b extends class_18 {
   public static final class_2960 TEA_HARVEST = id("tea_harvest");
   public static final class_2960 BODY_LIFT = id("body_lift");
   public static final class_2960 DDR_COMBO = id("ddr_combo");
   public static final class_2960 VIRTUAL_TUNE = id("virtual_tune");
   public static final class_2960 BODY_ALL_LINES = id("body_all_lines");
   public static final class_2960 VIRTUAL_CAMP = id("virtual_camp");
   public static final class_2960 VIRTUAL_EXPLORER = id("virtual_explorer");
   private static final class_2960[] TEA_ALL = new class_2960[]{
      TEA_HARVEST, b.TEA_BLACK, b.TEA_FIRST_CUP, b.TEA_FOREST, b.TEA_TREAT, b.TEA_FAVORITE, b.TEA_SOMMELIER
   };
   public static final class_2960 HOME_COOK = id("home_cook");
   public static final class_2960 HOME_WALK = id("home_walk");
   public static final class_2960 VIRTUAL_ORE = id("virtual_ore");
   public static final class_2960 TEA_TREAT = id("tea_treat");
   public static final class_2960 TEA_SOMMELIER = id("tea_sommelier");
   private final Map<UUID, Set<String>> marks = new HashMap<>();
   static final int DDR_COMBO_GOAL = 100;
   public static final class_2960 VIRTUAL_STATUES = id("virtual_statues");
   public static final class_2960 TEA_FAVORITE = id("tea_favorite");
   private static final String[] PLACES = new String[]{"camp", "ruins", "statues", "circle", "garden"};
   public static final class_2960 BODY_HARVEST = id("body_harvest");
   public static final class_2960 BODY_REPAIR = id("body_repair");
   private static final class_2960[] VIRTUAL_ALL = new class_2960[]{
      b.VIRTUAL_ENTER,
      b.VIRTUAL_BRING,
      VIRTUAL_TUNE,
      b.VIRTUAL_GEYSER,
      b.VIRTUAL_MUD,
      VIRTUAL_ORE,
      VIRTUAL_CAMP,
      b.VIRTUAL_RUINS,
      VIRTUAL_STATUES,
      b.VIRTUAL_CHEST,
      VIRTUAL_EXPLORER,
      b.VIRTUAL_DIAMONDS
   };
   public static final class_2960 HOME_CHORE = id("home_chore");
   public static final class_2960 VIRTUAL_GEYSER = id("virtual_geyser");
   public static final class_2960 TEA_FOREST = id("tea_forest");
   public static final class_2960 VIRTUAL_RUINS = id("virtual_ruins");
   public static final class_2960 DDR_FIRST = id("ddr_first");
   public static final class_2960 TEA_BLACK = id("tea_black");
   public static final class_2960 HOME_SPOTLESS = id("home_spotless");
   public static final class_2960 FIRMWARE_TWO = id("firmware_two");
   private static final int CHORE_KINDS = 5;
   public static final class_2960 HOME_SLEEP = id("home_sleep");
   public static final class_2960 BODY_MAX_LEVEL = id("body_max_level");
   private final Map<UUID, Map<String, Integer>> counters = new HashMap<>();
   public static final class_2960 HOME_ROOM = id("home_room");
   public static final class_2960 VIRTUAL_MUD = id("virtual_mud");
   public static final class_2960 VIRTUAL_CHEST = id("virtual_chest");
   public static final class_2960 BODY_BOOST = id("body_boost");
   public static final class_2960 VIRTUAL_DIAMONDS = id("virtual_diamonds");
   private static final String KEY = "bonfie_branch_stats";
   public static final class_2960 VIRTUAL_BRING = id("virtual_bring");
   public static final class_2960 VIRTUAL_ENTER = id("virtual_enter");
   public static final class_2960 DDR_RANK = id("ddr_rank");
   static final int BODY_LEVEL_GOAL = 5;
   static final int VIRTUAL_DIAMOND_GOAL = 20;
   public static final class_2960 DDR_FULL_COMBO = id("ddr_full_combo");
   public static final class_2960 BODY_LEVEL = id("body_level");
   public static final class_2960 BODY_ENTER = id("body_enter");
   public static final class_2960 HOME_MARKED = id("home_marked");
   public static final class_2960 TEA_FIRST_CUP = id("tea_first_cup");

   public static void legendaryInstalled(class_3222 player, GirlEntity girl) {
      g.celebrate(player, g.LEGEND, false, girl);
   }

   private boolean has(class_3222 player, String flag) {
      Set var3 = this.marks.get(player.method_5667());
      return var3 != null && var3.contains(flag);
   }

   public static void virtualChest(class_3222 player) {
      virtual(player, VIRTUAL_CHEST);
   }

   private static void tea(class_3222 player, class_2960 id) {
      e.grant(player, id);
      g.maybeCelebrate(player, g.TEA, TEA_ALL);
   }

   public static void bodyEntered(class_3222 player) {
      e.grant(player, BODY_ENTER);
   }

   public static void virtualEntered(class_3222 player) {
      virtual(player, VIRTUAL_ENTER);
   }

   public static void bodyFactoryChanged(class_3222 player, BodyFactoryState state) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (BodyFactory var9 : BodyFactory.values()) {
         for (int var10 = 0; var10 < 2; var10++) {
            BodyFactoryState.FactoryData var11 = state.data(var9, var10);
            var5++;
            if (var11.repaired()) {
               var2++;
               var3 = Math.max(var3, var11.level());
               if (var11.level() >= 12) {
                  var4++;
               }
            }
         }
      }

      if (var2 > 0) {
         e.grant(player, BODY_REPAIR);
      }

      if (var3 >= 5) {
         e.grant(player, BODY_LEVEL);
      }

      if (var2 == var5) {
         e.grant(player, BODY_ALL_LINES);
      }

      if (var3 >= 12) {
         e.grant(player, BODY_MAX_LEVEL);
      }

      if (var4 == var5) {
         g.maybeCelebrate(player, g.BODY, BODY_ALL_LINES, BODY_MAX_LEVEL);
      }
   }

   public static void firmwareInstalled(class_3222 player, int version) {
      if (version >= 2) {
         e.grant(player, FIRMWARE_TWO);
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();
      HashSet var3 = new HashSet<>(this.marks.keySet());
      var3.addAll(this.counters.keySet());

      for (UUID var5 : var3) {
         class_2487 var6 = new class_2487();
         var6.method_25927("Player", var5);
         class_2499 var7 = new class_2499();

         for (String var9 : this.marks.getOrDefault(var5, Set.of())) {
            var7.add(class_2519.method_23256(var9));
         }

         var6.method_10566("Marks", var7);
         class_2487 var10 = new class_2487();
         this.counters.getOrDefault(var5, Map.of()).forEach(var10::method_10569);
         var6.method_10566("Counters", var10);
         var2.add(var6);
      }

      nbt.method_10566("Players", var2);
      return nbt;
   }

   public static void danced(class_3222 player, rW song, GameDifficulty difficulty, int rank, int maxCombo, boolean fullCombo) {
      e.grant(player, DDR_FIRST);
      if (maxCombo >= 100) {
         e.grant(player, DDR_COMBO);
      }

      if (rank <= 1) {
         e.grant(player, DDR_RANK);
      }

      if (fullCombo && difficulty == GameDifficulty.HARD) {
         e.grant(player, DDR_FULL_COMBO);
      }

      b var6 = of(player);
      if (var6 != null && rank == 0 && difficulty == GameDifficulty.HARD) {
         var6.mark(player, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ddr.aaa.">(song.name()));

         for (rW var10 : rW.values()) {
            if (!var6.has(player, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","ddr.aaa.">(var10.name()))) {
               return;
            }
         }

         g.maybeCelebrate(player, g.DANCE, DDR_FULL_COMBO, DDR_RANK);
      }
   }

   public static void virtualTuned(class_3222 player) {
      virtual(player, VIRTUAL_TUNE);
   }

   public static void teaServed(class_3222 player, boolean favorite) {
      tea(player, TEA_TREAT);
      if (favorite) {
         tea(player, TEA_FAVORITE);
      }
   }

   public static void homeWalked(class_3222 player) {
      e.grant(player, HOME_WALK);
   }

   private int add(class_3222 player, String counter, int delta) {
      Map var4 = this.counters.computeIfAbsent(player.method_5667(), k -> new HashMap<>());
      int var5 = var4.getOrDefault(counter, 0) + delta;
      var4.put(counter, var5);
      this.method_80();
      return var5;
   }

   public static void bodyLift(class_3222 player) {
      e.grant(player, BODY_LIFT);
   }

   public static void virtualOre(class_3222 player, class_2680 state) {
      virtual(player, VIRTUAL_ORE);
      if (state.method_27852(class_2246.field_10442) || state.method_27852(class_2246.field_29029)) {
         b var2 = of(player);
         if (var2 != null && var2.add(player, "virtual.diamonds", 1) >= 20) {
            virtual(player, VIRTUAL_DIAMONDS);
         }
      }
   }

   public static void virtualTick(class_3222 player) {
      if (player.field_6012 % 20 == 0 && player.method_37908() instanceof class_3218 var1) {
         if (var1.method_14178().method_12129() instanceof Ju var5) {
            Kd var6 = var5.terrain();
            JW var4 = var6.layout;
            if (var4 != null) {
               visit(player, var6, var4.camps, "camp", VIRTUAL_CAMP);
               visit(player, var6, var4.ruins, "ruins", VIRTUAL_RUINS);
               visit(player, var6, var4.statues, "statues", VIRTUAL_STATUES);
               visit(player, var6, var4.stoneCircles, "circle", null);
               visit(player, var6, var4.rockGardens, "garden", null);
            }
         }
      }
   }

   public static b get(MinecraftServer server) {
      return (b)server.method_30002().method_17983().method_17924(b::fromNbt, b::new, "bonfie_branch_stats");
   }

   public static void bodyBoost(class_3222 player) {
      e.grant(player, BODY_BOOST);
   }

   public static void teaDrunk(class_3222 player, class_1792 drink) {
      tea(player, TEA_FIRST_CUP);
      if (drink == Ku.FOREST_TEA) {
         tea(player, TEA_FOREST);
      }

      b var2 = of(player);
      if (var2 != null) {
         var2.mark(
            player,
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","tea.drink.">(
               class_7923.field_41178.method_10221(drink).method_12832()
            )
         );

         for (Kn var4 : Ku.DRINKS) {
            if (!var2.has(
               player,
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","tea.drink.">(
                  class_7923.field_41178.method_10221(var4).method_12832()
               )
            )) {
               return;
            }
         }

         tea(player, TEA_SOMMELIER);
      }
   }

   private static void visit(class_3222 player, Kd terrain, List<JS> spots, String place, class_2960 advancement) {
      for (JS var6 : spots) {
         double var7 = player.method_23317() - var6.x();
         double var9 = player.method_23321() - var6.z();
         if (!(var7 * var7 + var9 * var9 > (var6.radius() + 2.0) * (var6.radius() + 2.0))
            && !(Math.abs(player.method_23318() - terrain.at(var6.x(), var6.z()).ground) > 12.0)) {
            b var11 = of(player);
            if (var11 == null) {
               return;
            }

            if (advancement != null) {
               virtual(player, advancement);
            }

            if (!var11.mark(player, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.place.">(place))) {
               return;
            }

            for (String var15 : PLACES) {
               if (!var11.has(player, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","virtual.place.">(var15))) {
                  return;
               }
            }

            virtual(player, VIRTUAL_EXPLORER);
            return;
         }
      }
   }

   private static b fromNbt(class_2487 nbt) {
      b var1 = new b();
      class_2499 var2 = nbt.method_10554("Players", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         class_2487 var4 = var2.method_10602(var3);
         if (var4.method_25928("Player")) {
            UUID var5 = var4.method_25926("Player");
            HashSet var6 = new HashSet();
            class_2499 var7 = var4.method_10554("Marks", 8);

            for (int var8 = 0; var8 < var7.size(); var8++) {
               var6.add(var7.method_10608(var8));
            }

            var1.marks.put(var5, var6);
            class_2487 var12 = var4.method_10562("Counters");
            HashMap var9 = new HashMap();

            for (String var11 : var12.method_10541()) {
               var9.put(var11, var12.method_10550(var11));
            }

            var1.counters.put(var5, var9);
         }
      }

      return var1;
   }

   public static void homeMarked(class_3222 player) {
      e.grant(player, HOME_MARKED);
   }

   public static void teaDried(class_3222 player) {
      tea(player, TEA_BLACK);
   }

   public static void homeRoom(class_3222 player) {
      e.grant(player, HOME_ROOM);
   }

   public static void virtualGeyser(class_3222 player) {
      virtual(player, VIRTUAL_GEYSER);
   }

   private static class_2960 id(String path) {
      return new class_2960("bonfie", path);
   }

   public static void teaHarvested(class_3222 player) {
      tea(player, TEA_HARVEST);
   }

   public static void bodyHarvest(class_3222 player) {
      e.grant(player, BODY_HARVEST);
   }

   private static void virtual(class_3222 player, class_2960 id) {
      e.grant(player, id);
      g.maybeCelebrate(player, g.VIRTUAL, VIRTUAL_ALL);
   }

   private boolean mark(class_3222 player, String flag) {
      boolean var3 = this.marks.computeIfAbsent(player.method_5667(), k -> new HashSet<>()).add(flag);
      if (var3) {
         this.method_80();
      }

      return var3;
   }

   private static b of(class_3222 player) {
      return player.method_5682() == null ? null : get(player.method_5682());
   }

   public static void homeSlept(class_3222 player) {
      e.grant(player, HOME_SLEEP);
   }

   public static void homeCooked(class_3222 player) {
      e.grant(player, HOME_COOK);
   }

   public static void virtualBrought(class_3222 player) {
      virtual(player, VIRTUAL_BRING);
   }

   public static void virtualMud(class_3222 player) {
      virtual(player, VIRTUAL_MUD);
   }

   public static void homeChore(class_3222 player, byte chore) {
      e.grant(player, HOME_CHORE);
      b var2 = of(player);
      if (var2 != null && chore > 0) {
         var2.mark(player, chore + "");

         for (int var3 = 1; var3 <= 5; var3++) {
            if (!var2.has(player, var3 + "")) {
               return;
            }
         }

         e.grant(player, HOME_SPOTLESS);
      }
   }
}
