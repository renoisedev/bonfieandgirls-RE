package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1263;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_2394;
import net.minecraft.class_2586;
import net.minecraft.class_2769;
import ru.bonfiemod.obf.EW;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.LB;
import ru.bonfiemod.obf.LC;
import ru.bonfiemod.obf.LD;
import ru.bonfiemod.obf.Lp;
import ru.bonfiemod.obf.Lq;
import ru.bonfiemod.obf.Lu;
import ru.bonfiemod.obf.bd;
import ru.bonfiemod.obf.bs;
import ru.bonfiemod.obf.ci;
import ru.bonfiemod.obf.e;
import ru.bonfiemod.obf.g;
import ru.bonfiemod.obf.tU;

public final class Lr {
   static final int FRESHENER_LINES = 4;
   static final Map<UUID, Lq> VISITS = new HashMap<>();
   static final int REACH_TOP = 4;
   static final int KINDRED_TICKS = 360000;
   static final Map<UUID, Integer> SPRAYED = new HashMap<>();
   static final Set<UUID> inside = new HashSet<>();
   static final int EXIT_LINES = 4;
   static final Map<UUID, String> LAST_GIRL = new HashMap<>();
   static final int LINES = 6;
   static final int FRESHENER_PERCENT = 1;
   static final int CLEAN_LINES = 4;

   static void place(class_3218 world, class_5819 rnd, class_2248 block, int y, boolean needFloor) {
      for (int var5 = 0; var5 < 20; var5++) {
         int var6 = 2 + rnd.method_43048(60);
         int var7 = 2 + rnd.method_43048(60);
         class_2338 var8 = new class_2338(var6, y, var7);
         if (world.method_8320(var8).method_26215() && (!needFloor || !world.method_8320(var8.method_10074()).method_26215())) {
            world.method_8652(var8, block.method_9564(), 2);
            return;
         }
      }
   }

   static String careKey(String kind) {
      return "bonfie.inner.care." + (kind);
   }

   static void overheat(class_3218 world, class_5819 rnd) {
      byte var2 = 32;
      byte var3 = 32;
      byte var4 = 16;
      int var5 = Lu.indexForPath(world.method_27983().method_29177().method_12832());
      int[][] var6 = new int[][]{{2, 0}, {-2, 0}, {0, 2}, {0, -2}};
      int var7 = rnd.method_43048(var6.length);

      for (int var8 = 0; var8 < var6.length; var8++) {
         int[] var9 = var6[(var7 + var8) % var6.length];
         class_2338 var10 = new class_2338(var2 + var9[0], var4, var3 + var9[1]);
         if (world.method_8320(var10).method_27852(bs.PROCESSOR_CORE[var5]) && exposed(world, var10)) {
            world.method_8652(var10, bs.OVERHEATED_CORE.method_9564(), 2);
            return;
         }
      }
   }

   static void speak(class_3218 world, class_3222 player, String girlId, String kind) {
      LC.say(world, player, careKey(kind), 6, 0.65F);
   }

   static void celebrate(class_3218 world, class_3222 player, String girlId) {
      LC.say(world, player, cleanKey(), 4, 1.0F);
      world.method_14199(EW.CONTACT_HEART, player.method_23317(), player.method_23318() + 1.6, player.method_23321(), 12, 0.8, 0.6, 0.8, 0.02);
      world.method_14199(class_2398.field_11207, player.method_23317(), player.method_23318() + 1.2, player.method_23321(), 20, 1.2, 0.8, 1.2, 0.05);
      world.method_8396(null, player.method_24515(), class_3417.field_14891, class_3419.field_15248, 0.8F, 1.4F);
      GirlEntity var3 = findGirl(world.method_8503(), girlId);
      if (var3 != null) {
         var3.getRelationship().addStory(5.0F);
      }
   }

   static void wiltAll(class_3218 world) {
      for (int var1 = 1; var1 < 63; var1++) {
         for (int var2 = 1; var2 < 63; var2++) {
            class_2338 var3 = new class_2338(var1, 11, var2);
            class_2680 var4 = world.method_8320(var3);
            if (var4.method_26204() instanceof bd && !(Boolean)var4.method_11654(bd.WILTED)) {
               world.method_8652(var3, (class_2680)var4.method_11657(bd.WILTED, true), 2);
            }
         }
      }
   }

   static void checkAchievements(class_3218 world, class_3222 player, int[] counts) {
      Lq var3 = VISITS.get(player.method_5667());
      if (var3 != null) {
         if (var3.dustWeb > 0 && counts[0] + counts[1] == 0) {
            e.grant(player, e.SPRING_CLEAN);
         }

         if (var3.chips > 0 && counts[3] == 0) {
            e.grant(player, e.CHIP_SURGEON);
         }

         if (var3.plants > 0 && counts[6] == 0) {
            e.grant(player, e.GARDENER);
         }

         GirlEntity var4 = findGirl(world.method_8503(), LD.girlOfWorld(world));
         if (var4 != null && var3.durability <= 80 && var4.getDurability() >= 100) {
            e.grant(player, e.PERFECT_CARE);
            g.maybeCelebrate(player, g.CHAMBER, e.KINDRED_SPIRIT, e.PERFECT_CARE);
         }
      }
   }

   static boolean exposed(class_3218 world, class_2338 at) {
      for (class_2350 var5 : class_2350.values()) {
         if (world.method_8320(at.method_10093(var5)).method_26215()) {
            return true;
         }
      }

      return false;
   }

   public static boolean spray(class_3218 world, class_3222 player) {
      int var2 = SPRAYED.getOrDefault(player.method_5667(), 0);
      if (var2 >= 3) {
         return false;
      } else {
         SPRAYED.put(player.method_5667(), var2 + 1);
         class_243 var3 = player.method_33571();
         class_243 var4 = player.method_5828(1.0F);

         for (int var5 = 1; var5 <= 3; var5++) {
            class_243 var6 = var3.method_1019(var4.method_1021(0.6 * var5));
            world.method_14199(class_2398.field_11204, var6.field_1352, var6.field_1351, var6.field_1350, 4, 0.12, 0.12, 0.12, 0.01);
            world.method_14199(EW.CONTACT_HEART, var6.field_1352, var6.field_1351, var6.field_1350, 2, 0.2, 0.2, 0.2, 0.0);
         }

         world.method_8396(null, player.method_24515(), class_3417.field_15222, class_3419.field_15248, 0.7F, 1.8F);
         LC.say(world, player, freshenerKey(), 4, 1.0F);
         String var7 = LD.girlOfWorld(world);
         GirlEntity var8 = findGirl(world.method_8503(), var7);
         if (var8 != null) {
            var8.getDurabilityComponent().repair(1);
            var8.markInteraction();
            state(world.method_8503()).see(var7, var8.getDurability());
         } else {
            state(world.method_8503()).add(var7, 1);
         }

         LB.send(player, LB.count(world));
         return true;
      }
   }

   static void generate(class_3218 world) {
      class_5819 var1 = world.method_8409();
      int[] var2 = LB.count(world);

      for (int var6 : var2) {
         if (var6 > 0) {
            return;
         }
      }

      LD.placeRewardChests(world);
      SPRAYED.clear();
      float var13 = wearOf(world);
      top(var2[0], amount(var1, 10, 24, var13), () -> place(world, var1, bs.DUST_PILE, 11, true));
      top(var2[1], amount(var1, 2, 8, var13), () -> web(world, var1));
      List var14 = collect(world, bs.WIRE_BLOCK, 11, 14);
      Collections.shuffle(var14, new Random(var1.method_43055()));
      int var15 = 0;
      int var16 = amount(var1, 1, 4, var13);

      for (int var7 = var2[2]; var7 < var16 && var15 < var14.size(); var7++) {
         set(world, (class_2338)var14.get(var15++), bs.TANGLED_WIRE);
      }

      int var17 = amount(var1, 1, 4, var13);

      for (int var8 = var2[8]; var8 < var17 && var15 < var14.size(); var8++) {
         set(world, (class_2338)var14.get(var15++), bs.PATCH_BLOCK);
      }

      List var18 = collect(world, bs.MICROCHIP_BLOCK, 10, 14);
      Collections.shuffle(var18, new Random(var1.method_43055()));
      int var9 = amount(var1, 1, 4, var13);

      for (int var10 = var2[3]; var10 < var9 && var10 - var2[3] < var18.size(); var10++) {
         set(world, (class_2338)var18.get(var10 - var2[3]), bs.DAMAGED_CHIP);
      }

      List var19 = collect(world, bs.BATTERY_CELL, 11, 14);
      Collections.shuffle(var19, new Random(var1.method_43055()));
      int var11 = amount(var1, 2, 7, var13);

      for (int var12 = var2[5]; var12 < var11 && var12 - var2[5] < var19.size(); var12++) {
         set(world, (class_2338)var19.get(var12 - var2[5]), bs.DISCHARGED_BATTERY);
      }

      top(var2[4], amount(var1, 1, 2, var13), () -> overheat(world, var1));
      top(var2[7], amount(var1, 1, 4, var13), () -> tuner(world, var1));
      int var20 = amount(var1, 1, 4, var13);
      top(var2[9] + var2[10], var20, () -> repairPanel(world, var1));
      wiltAll(world);
   }

   static Lp state(MinecraftServer server) {
      class_3218 var1 = server.method_30002();
      return (Lp)var1.method_17983().method_17924(Lp::fromNbt, Lp::new, "bonfie_inner_care");
   }

   static void beginVisit(class_3218 world, class_3222 player, int[] counts) {
      Lq var3 = new Lq();
      var3.dustWeb = counts[0] + counts[1];
      var3.chips = counts[3];
      var3.plants = counts[6];
      GirlEntity var4 = findGirl(world.method_8503(), LD.girlOfWorld(world));
      var3.durability = var4 == null ? 100 : var4.getDurability();
      VISITS.put(player.method_5667(), var3);
      e.grant(player, e.FIRST_VISIT);
   }

   static List<class_2338> collect(class_3218 world, class_2248 what, int yFrom, int yTo) {
      ArrayList<net.minecraft.class_2338> var4 = new ArrayList();

      for (int var5 = yFrom; var5 <= yTo; var5++) {
         for (int var6 = 1; var6 < 63; var6++) {
            for (int var7 = 1; var7 < 63; var7++) {
               class_2338 var8 = new class_2338(var6, var5, var7);
               if (world.method_8320(var8).method_27852(what) && exposed(world, var8)) {
                  var4.add(var8);
               }
            }
         }
      }

      return var4;
   }

   static void panel(class_3218 world, class_5819 rnd, class_2248 block) {
      int[][] var3 = new int[][]{{48, 14}, {32, 32}, {9, 21}};
      int var4 = rnd.method_43048(var3.length);

      for (int var5 = 0; var5 < var3.length; var5++) {
         int[] var6 = var3[(var4 + var5) % var3.length];
         if (tunerNear(world, rnd, var6, block)) {
            return;
         }
      }
   }

   public static void reward(class_3218 world, class_3222 player, int percent, String kind) {
      String var4 = LD.girlOfWorld(world);
      GirlEntity var5 = findGirl(world.method_8503(), var4);
      if (var5 != null) {
         var5.getDurabilityComponent().repair(percent);
         var5.getRelationship().addStory(percent * 0.3F);
         var5.markInteraction();
         state(world.method_8503()).see(var4, var5.getDurability());
      } else {
         state(world.method_8503()).add(var4, percent);
      }

      int[] var6 = LB.count(world);
      boolean var7 = true;

      for (int var11 : var6) {
         if (var11 > 0) {
            var7 = false;
            break;
         }
      }

      if (var7) {
         celebrate(world, player, var4);
      } else {
         speak(world, player, var4, kind);
      }

      for (class_3222 var13 : world.method_18456()) {
         LB.send(var13, var6);
      }

      checkAchievements(world, player, var6);
      world.method_14199(EW.CONTACT_HEART, player.method_23317(), player.method_23318() + 1.2, player.method_23321(), 6, 0.4, 0.4, 0.4, 0.01);
      world.method_8396(null, player.method_24515(), class_3417.field_26980, class_3419.field_15245, 0.6F, 1.2F);
   }

   static String cleanKey() {
      return "bonfie.inner.spotless";
   }

   static void titleCard(class_3222 player, int kind, String titleKey, String nameKey) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeByte(kind);
      var4.method_10814(titleKey);
      var4.method_10814(nameKey);
      ServerPlayNetworking.send(player, Ev.INNER_TITLE, var4);
   }

   public static class_2680 coolCore(class_1937 world, class_2338 pos) {
      int var2 = Lu.indexForPath(world.method_27983().method_29177().method_12832());
      return bs.PROCESSOR_CORE[var2].method_9564();
   }

   static String exitKey(String string, int n) {
        return ("bonfie.inner.exit." + ((String)string) + "." + ((int)n));
    }

   static GirlEntity findGirl(MinecraftServer server, String girlId) {
      class_1299<?> var2 = switch (girlId) {
         case "chiku" -> tU.CHIKU;
         case "fexa" -> tU.FEXA;
         case "frenni" -> tU.FRENNI;
         case "marie" -> tU.MARIE;
         case "elora" -> tU.ELORA;
         case "lucia" -> tU.LUCIA;
         case "rubie" -> tU.RUBIE;
         case "goldie" -> tU.GOLDIE;
         case "malo" -> tU.MALO;
         case "renamon" -> tU.RENAMON;
         case "roxy" -> tU.ROXY;
         case "miko" -> tU.MIKO;
         case "nile" -> tU.NILE;
         case "sammy" -> tU.SAMMY;
         case "poppi" -> tU.POPPI;
         case "celestia" -> tU.CELESTIA;
         case "nyx" -> tU.NYX;
         case "skelliga" -> tU.SKELLIGA;
         case "kaboom" -> tU.KABOOM;
         case "ballora" -> tU.BALLORA;
         case "ffreddy" -> tU.FFREDDY;
         case "ffoxy" -> tU.FFOXY;
         case "lolbit" -> tU.LOLBIT;
         case "ankha" -> tU.ANKHA;
         case "vilma" -> tU.VILMA;
         case "eliza" -> tU.ELIZA;
         case "enni" -> tU.ENNI;
         case "fluttershy" -> tU.FLUTTERSHY;
         case "rorre" -> tU.RORRE;
         case "tsira" -> tU.TSIRA;
         case "ari" -> tU.ARI;
         case "siera" -> tU.SIERA;
         case "tangle" -> tU.TANGLE;
         default -> tU.BONFIE;
      };

      for (class_3218 var8 : server.method_3738()) {
         for (class_1297 var6 : var8.method_27909()) {
            if (var6.method_5864() == var2 && var6 instanceof GirlEntity var7 && var7.method_5805()) {
               return var7;
            }
         }
      }

      return null;
   }

   public static int shownDurability(class_3218 world) {
      String var1 = LD.girlOfWorld(world);
      GirlEntity var2 = findGirl(world.method_8503(), var1);
      if (var2 != null) {
         state(world.method_8503()).see(var1, var2.getDurability());
         return var2.getDurability();
      } else {
         Lp var3 = state(world.method_8503());
         int var4 = var3.seen(var1);
         return var4 < 0 ? -1 : Math.max(0, Math.min(100, var4 + var3.owedPeek(var1)));
      }
   }

   static void web(class_3218 world, class_5819 rnd) {
      for (int var2 = 0; var2 < 30; var2++) {
         int var3 = 2 + rnd.method_43048(60);
         int var4 = 2 + rnd.method_43048(60);
         int var5 = 11 + rnd.method_43048(3);
         class_2338 var6 = new class_2338(var3, var5, var4);
         if (canWeb(world, var6)) {
            world.method_8652(var6, bs.GLOWING_WEB.method_9564(), 2);
            int var7 = 1 + rnd.method_43048(3);

            for (int var8 = 0; var8 < 12 && var7 > 0; var8++) {
               class_2338 var9 = var6.method_10069(rnd.method_43048(3) - 1, rnd.method_43048(3) - 1, rnd.method_43048(3) - 1);
               if (!var9.equals(var6) && canWeb(world, var9)) {
                  world.method_8652(var9, bs.GLOWING_WEB.method_9564(), 2);
                  var7--;
               }
            }

            return;
         }
      }
   }

   static void tuner(class_3218 world, class_5819 rnd) {
      panel(world, rnd, bs.TUNER_BLOCK);
   }

   static void set(class_3218 world, class_2338 at, class_2248 block) {
      world.method_8652(at, block.method_9564(), 2);
   }

   public static int amount(class_5819 rnd, int min, int max, float wear) {
      double var4 = wear * 0.8 + rnd.method_43058() * 0.4 - 0.1;
      var4 = Math.max(0.0, Math.min(1.0, var4));
      return min + (int)Math.round((max - min) * var4);
   }

   static boolean canWeb(class_3218 world, class_2338 at) {
      if (at.method_10264() >= 11 && at.method_10264() <= 14) {
         if (!world.method_8320(at).method_26215()) {
            return false;
         } else {
            for (class_2350 var5 : class_2350.values()) {
               class_2680 var6 = world.method_8320(at.method_10093(var5));
               if (!var6.method_27852(bs.GLOWING_WEB) && var6.method_26212(world, at.method_10093(var5))) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   static void top(int have, int want, Runnable add) {
      for (int var3 = have; var3 < want; var3++) {
         add.run();
      }
   }

   public static void tick(MinecraftServer server) {
      if (server.method_3780() % 20 == 0) {
         for (class_3222 var2 : server.method_3760().method_14571()) {
            boolean var3 = LD.isInside(var2);
            boolean var4 = inside.contains(var2.method_5667());
            if (var3) {
               Lp var5 = state(server);
               int var6 = var5.addInside(var2.method_5667(), 20);
               if (var6 >= 360000) {
                  e.grant(var2, e.KINDRED_SPIRIT);
                  g.maybeCelebrate(var2, g.CHAMBER, e.KINDRED_SPIRIT, e.PERFECT_CARE);
               }
            }

            if (var3) {
               gifts(server, (class_3218)var2.method_37908(), var2);
            }

            if (var3 && !var4) {
               inside.add(var2.method_5667());
               class_3218 var10 = (class_3218)var2.method_37908();
               LD.ensureBuiltFor(var10);
               generate(var10);
               int[] var13 = LB.count(var10);
               LB.send(var2, var13);
               beginVisit(var10, var2, var13);
               LAST_GIRL.put(var2.method_5667(), LD.girlOfWorld(var10));
               titleCard(
                  var2,
                  0,
                  "bonfie.inner.title.mind",
                  "entity.bonfie." + (LD.girlOfWorld(var10))
               );
            } else if (!var3 && var4) {
               inside.remove(var2.method_5667());
               VISITS.remove(var2.method_5667());
               LB.clear(var2);
               String var9 = LAST_GIRL.remove(var2.method_5667());
               if (var9 != null) {
                  GirlEntity var11 = findGirl(server, var9);
                  if (var11 != null && var2.method_6051().method_43057() < 0.9F) {
                     int var7 = 1 + var2.method_6051().method_43048(4);
                     var11.sayTo(var2, exitKey(var9, var7));
                  }
               }

               class_2960 var12 = var2.method_37908().method_27983().method_29177();
               byte var14 = 1;
               String var8 = "bonfie.inner.title.overworld";
               if (var12.method_12832().contains("nether")) {
                  var14 = 2;
                  var8 = "bonfie.inner.title.nether";
               } else if (var12.method_12832().contains("end")) {
                  var14 = 3;
                  var8 = "bonfie.inner.title.end";
               }

               titleCard(var2, var14, var8, "");
            }
         }
      }
   }

   static void gifts(MinecraftServer server, class_3218 world, class_3222 player) {
      if (server.method_3780() % 100 == 0) {
         if (world.method_8321(LD.giftBox()) instanceof class_1263 var4) {
            String var5 = LD.girlOfWorld(world);
            Lp var6 = state(server);
            long var7 = server.method_30002().method_8532() / 24000L;
            long var9 = var6.giftDay(var5);
            if (var4.method_5442()) {
               if (var9 >= 0L) {
                  var6.setGiftDay(var5, -1L);
               }
            } else if (var9 < 0L) {
               var6.setGiftDay(var5, var7);
            } else if (var7 > var9) {
               var4.method_5448();
               var6.setGiftDay(var5, -1L);
               GirlEntity var11 = findGirl(server, var5);
               if (var11 != null) {
                  var11.getRelationship().addStory(4.0F);
               }

               speak(world, player, var5, "gift");
               world.method_14199(
                  EW.CONTACT_HEART,
                  LD.giftBox().method_10263() + 0.5,
                  LD.giftBox().method_10264() + 1.2,
                  LD.giftBox().method_10260() + 0.5,
                  5,
                  0.4,
                  0.4,
                  0.4,
                  0.02
               );
            }
         }
      }
   }

   public static void syncWithGirl(GirlEntity girl) {
      MinecraftServer var1 = girl.method_5682();
      if (var1 != null) {
         Lp var2 = state(var1);
         String var3 = ci.girlId(girl);
         int var4 = var2.take(var3);
         if (var4 > 0) {
            girl.getDurabilityComponent().repair(var4);
            girl.getRelationship().addStory(var4 * 0.3F);
         }

         var2.see(var3, girl.getDurability());
      }
   }

   static void repairPanel(class_3218 world, class_5819 rnd) {
      panel(world, rnd, rnd.method_43056() ? bs.FUSE_BLOCK : bs.LOAD_BLOCK);
   }

   public static GirlEntity findGirlOf(class_3218 world) {
      return findGirl(world.method_8503(), LD.girlOfWorld(world));
   }

   static float wearOf(class_3218 world) {
      GirlEntity var1 = findGirlOf(world);
      return var1 == null ? 0.5F : 1.0F - var1.getDurability() / 100.0F;
   }

   static String freshenerKey() {
      return "bonfie.inner.freshener";
   }

   Lr() {
   }

   static boolean tunerNear(class_3218 world, class_5819 rnd, int[] near, class_2248 block) {
      for (int var4 = 0; var4 < 30; var4++) {
         int var5 = near[0] + rnd.method_43048(13) - 6;
         int var6 = near[1] + rnd.method_43048(13) - 6;
         if (var5 >= 2 && var6 >= 2 && var5 <= 61 && var6 <= 61) {
            class_2338 var7 = new class_2338(var5, 11, var6);
            if (world.method_8320(var7).method_26215() && !world.method_8320(var7.method_10074()).method_26215()) {
               world.method_8652(var7, block.method_9564(), 2);
               return true;
            }
         }
      }

      return false;
   }
}
