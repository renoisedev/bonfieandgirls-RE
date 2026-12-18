package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_243;
import net.minecraft.class_2465;
import net.minecraft.class_2510;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5321;
import net.minecraft.class_5454;
import net.minecraft.class_7924;
import net.minecraft.class_2350.class_2351;
import net.minecraft.server.MinecraftServer;

public final class LD {
   private static final int PLATFORM_R = 5;
   private static final int MB_Z = 6;
   public static final int CEILING_Y = 70;
   private static final int PLATFORM_H = 3;
   private static final int MB_X = 40;
   public static final int ROOM = 64;
   public static final int WALL_H = 18;
   private static final String[] GIRL_IDS = new String[]{
      "bonfie",
      "chiku",
      "fexa",
      "frenni",
      "marie",
      "elora",
      "lucia",
      "rubie",
      "goldie",
      "malo",
      "renamon",
      "roxy",
      "miko",
      "nile",
      "sammy",
      "poppi",
      "celestia",
      "ballora",
      "ffreddy",
      "ffoxy",
      "lolbit",
      "tangle",
      "ankha",
      "vilma",
      "eliza",
      "enni",
      "fluttershy",
      "rorre",
      "tsira",
      "ari",
      "siera",
      "femmi",
      "makima",
      "nyx",
      "skelliga",
      "kaboom"
   };
   public static final int FLOOR_Y = 10;
   private static final int SECTOR = 16;
   private static final int MB_W = 17;
   private static final int[][] CHEST_SPOTS = new int[][]{{57, 49}, {5, 57}, {26, 41}, {57, 8}, {55, 35}, {6, 12}};

   public static class_2338 giftBox() {
      class_2338 var0 = hologramPos();
      return new class_2338(var0.method_10263() + 2, var0.method_10264(), var0.method_10260());
   }

   private static void buildHologram(class_3218 world, int x0, int z0) {
      class_2338 var3 = hologramPos();
      set(world, var3.method_10263(), var3.method_10264() - 1, var3.method_10260(), bs.CIRCUIT_BOARD_BLOCK);
      set(world, var3.method_10263(), var3.method_10264(), var3.method_10260(), bs.GIRL_HOLOGRAM);
      class_2338 var4 = giftBox();
      set(world, var4.method_10263(), var4.method_10264() - 1, var4.method_10260(), bs.CIRCUIT_BOARD_BLOCK);
      set(world, var4.method_10263(), var4.method_10264(), var4.method_10260(), bs.CYBER_BARREL);
      if (world.method_8321(var4) instanceof bb var5) {
         var5.method_17488(class_2561.method_43471("bonfie.inner.gift_box"));
      }
   }

   public static class_2248 wallBlock(class_2248 hull, int lx, int ly, int lz) {
      if (ly == 3 || ly == 4) {
         return bs.WIRE_BLOCK;
      } else if (ly <= 2) {
         return bs.ROBOT_ARMOR_BLOCK;
      } else {
         int var4 = lx + lz;
         if (var4 % 8 == 0) {
            return bs.CIRCUIT_BOARD_BLOCK;
         } else if ((ly == 6 || ly == 10) && var4 % 4 == 2) {
            return bs.MICROCHIP_BLOCK;
         } else if (var4 % 8 == 4 && ly >= 5) {
            return var4 % 24 == 4 ? bs.GLOWING_WIRE : bs.WIRE_BLOCK;
         } else {
            return hull;
         }
      }
   }

   public static boolean isInside(class_1657 player) {
      String var1 = player.method_37908().method_27983().method_29177().method_12832();
      if (!player.method_37908().method_27983().method_29177().method_12836().equals("bonfie")) {
         return false;
      } else {
         for (String var5 : GIRL_IDS) {
            if (var1.equals(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","inner_">(var5))) {
               return true;
            }
         }

         return false;
      }
   }

   private static void buildDevices(class_3218 world, int x0, int z0) {
      byte var3 = 7;
      byte var4 = 20;
      set(world, x0 + var3 + 5, 11, z0 + var4, bs.MUSIC_CENTER);
   }

   public static class_2248 hullFor(GirlEntity girl) {
      return hullForId(ci.girlId(girl));
   }

   private static void buildCooling(class_3218 world, int x0, int z0) {
      byte var3 = 44;
      byte var4 = 44;

      for (int var5 = 0; var5 < 3; var5++) {
         int var6 = var3 + var5 * 5;

         for (int var7 = 0; var7 <= 1; var7++) {
            for (int var8 = 0; var8 <= 1; var8++) {
               for (int var9 = 11; var9 <= 14; var9++) {
                  set(world, x0 + var6 + var7, var9, z0 + var4 + var8, bs.COOLANT_TANK);
               }
            }
         }

         for (int var12 = 15; var12 <= 27; var12++) {
            set(world, x0 + var6, var12, z0 + var4, (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11052));
         }

         for (int var13 = var4 - 3; var13 < var4; var13++) {
            set(world, x0 + var6, 27, z0 + var13, (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11051));
         }
      }

      for (int var10 = var3 - 1; var10 <= var3 + 12; var10++) {
         for (int var11 = 11; var11 <= 15; var11++) {
            set(world, x0 + var10, var11, z0 + var4 + 3, bs.HEAT_SINK);
         }
      }
   }

   private static void buildCopperCables(class_3218 world, int x0, int z0) {
      int var3 = x0 + 32;
      int var4 = z0 + 32;
      byte var5 = 17;
      int[][] var6 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

      for (int[] var10 : var6) {
         class_2351 var11 = var10[0] != 0 ? class_2351.field_11048 : class_2351.field_11051;
         int var12 = var5;

         for (int var13 = 3; var13 < 31; var13++) {
            int var14 = var3 + var10[0] * var13;
            int var15 = var4 + var10[1] * var13;
            double var16 = var13 / 32.0;
            int var18 = var5 + (int)Math.round(2.0 * Math.sin(var16 * 5.0));

            for (int var19 = Math.min(var12, var18); var19 <= Math.max(var12, var18); var19++) {
               set(world, var14, var19, var15, (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11052));
            }

            set(world, var14, var18, var15, (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, var11));
            var12 = var18;
         }
      }
   }

   private static void buildMotherboard(class_3218 world, int x0, int z0) {
      byte var3 = 40;
      byte var4 = 6;
      byte var5 = 17;
      byte var6 = 11;

      for (int var7 = 0; var7 < var5; var7++) {
         for (int var8 = 0; var8 < var5; var8++) {
            boolean var9 = var7 == 0 || var8 == 0 || var7 == var5 - 1 || var8 == var5 - 1;
            set(world, x0 + var3 + var7, 11, z0 + var4 + var8, var9 ? bs.ROBOT_ARMOR_BLOCK : bs.MOTHERBOARD_BLOCK);
         }
      }

      int var14 = var3 + var5 / 2;
      int var15 = var4 + var5 / 2;

      for (int var16 = -2; var16 <= 2; var16++) {
         for (int var10 = -2; var10 <= 2; var10++) {
            set(world, x0 + var14 + var16, var6 + 1, z0 + var15 + var10, bs.CIRCUIT_BOARD_BLOCK);
         }
      }

      for (int var17 = -1; var17 <= 1; var17++) {
         for (int var22 = -1; var22 <= 1; var22++) {
            set(world, x0 + var14 + var17, var6 + 2, z0 + var15 + var22, bs.MICROCHIP_BLOCK);
            set(world, x0 + var14 + var17, var6 + 3, z0 + var15 + var22, bs.HEAT_SINK);
         }
      }

      set(world, x0 + var14, var6 + 4, z0 + var15, bs.GLOWING_WIRE);

      for (int var12 : new int[]{var14 - 5, var14 - 3, var14 + 3, var14 + 5}) {
         for (int var13 = -2; var13 <= 2; var13++) {
            if (var13 != 0) {
               set(
                  world,
                  x0 + var12,
                  var6 + 1,
                  z0 + var15 + var13,
                  (class_2680)bs.RAM_STICK.method_9564().method_11657(class_2383.field_11177, class_2350.field_11043)
               );
            }
         }
      }

      for (int var19 = 0; var19 < 6; var19++) {
         set(world, x0 + var3 + 2 + var19, var6 + 1, z0 + var4 + 2, bs.CAPACITOR);
         set(world, x0 + var3 + 2 + var19, var6 + 1, z0 + var4 + var5 - 3, bs.TRANSISTOR);
      }

      for (int var20 = 0; var20 < 4; var20++) {
         set(world, x0 + var14 - 4, var6 + 1, z0 + var15 - 3 + var20 * 2, bs.TRANSISTOR);
      }

      for (int var21 = 3; var21 < var5 / 2; var21++) {
         set(
            world,
            x0 + var14 - var21,
            var6 + 1,
            z0 + var15,
            (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11048)
         );
         set(
            world,
            x0 + var14,
            var6 + 1,
            z0 + var15 + var21,
            (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11051)
         );
      }
   }

   private static void buildDiagnosticPost(class_3218 world, int x0, int z0, int idx) {
      byte var4 = 7;
      byte var5 = 20;

      for (int var6 = 0; var6 < 5; var6++) {
         set(world, x0 + var4 + var6, 11, z0 + var5, bs.ROBOT_ARMOR_BLOCK);
      }

      for (int var10 = 1; var10 < 4; var10++) {
         set(world, x0 + var4 + var10, 12, z0 + var5, (class_2680)bs.CONTROL_PANEL.method_9564().method_11657(class_2383.field_11177, class_2350.field_11035));
      }

      for (int var9 : new int[]{1, 3}) {
         set(
            world,
            x0 + var4 + var9,
            11,
            z0 + var5 + 2,
            (class_2680)class_2246.field_28893.method_9564().method_11657(class_2510.field_11571, class_2350.field_11035)
         );
      }

      set(world, x0 + var4 + 2, 11, z0 + var5 - 2, bs.CONSCIOUSNESS[idx]);

      for (int var12 = 0; var12 < 5; var12++) {
         for (int var13 = 11; var13 <= 13; var13++) {
            if (var12 != 2 || var13 != 11) {
               set(world, x0 + var4 + var12, var13, z0 + var5 - 3, bs.HEAT_SINK);
            }
         }
      }
   }

   public static void ensureBuilt(class_3218 world, GirlEntity girl) {
      class_2338 var2 = origin();
      class_2338 var3 = new class_2338(var2.method_10263() + 32, 10, var2.method_10260() + 32);
      if (world.method_8320(var3).method_26215()) {
         build(world, var2, ci.girlId(girl));
      }
   }

   private static void buildVerticalWires(class_3218 world, int x0, int z0) {
      byte var3 = 27;

      for (int var4 = 0; var4 < 10; var4++) {
         int var5 = 6 + (var4 * 13 + 3) % 52;
         int var6 = 6 + (var4 * 23 + 7) % 52;
         if (Math.abs(var5 - 32) >= 10 || Math.abs(var6 - 32) >= 10) {
            double var7 = var4 * 1.9;

            for (int var9 = 11; var9 <= var3; var9++) {
               int var10 = clampInside(var5 + (int)Math.round(2.0 * Math.sin(var9 * 0.55 + var7)));
               int var11 = clampInside(var6 + (int)Math.round(2.0 * Math.sin(var9 * 0.31 + var7 * 1.7)));
               boolean var12 = (var9 + var4) % 5 == 0;
               set(world, x0 + var10, var9, z0 + var11, var12 ? bs.GLOWING_WIRE : bs.WIRE_BLOCK);
            }
         }
      }
   }

   private static void scatterComponents(class_3218 world, int x0, int z0) {
      for (int var3 = 2; var3 < 62; var3++) {
         for (int var4 = 2; var4 < 62; var4++) {
            int var5 = var3 * 73856093 ^ var4 * 19349663;
            var5 = (var5 ^ var5 >>> 13) * 1274126177;
            int var6 = Math.abs(var5) % 70;
            if (var6 <= 1) {
               class_2338 var7 = new class_2338(x0 + var3, 11, z0 + var4);
               if (world.method_8320(var7).method_26215()) {
                  class_2248 var8 = var6 == 0 ? bs.TRANSISTOR : bs.CAPACITOR;
                  set(world, var7.method_10263(), var7.method_10264(), var7.method_10260(), var8);
               }
            }
         }
      }
   }

   private static void buildSecondCooling(class_3218 world, int x0, int z0) {
      byte var3 = 9;
      byte var4 = 9;

      for (int var5 = 0; var5 < 2; var5++) {
         int var6 = var3 + var5 * 4;

         for (int var7 = 0; var7 <= 1; var7++) {
            for (int var8 = 0; var8 <= 1; var8++) {
               for (int var9 = 11; var9 <= 13; var9++) {
                  set(world, x0 + var6 + var7, var9, z0 + var4 + var8, bs.COOLANT_TANK);
               }
            }
         }

         for (int var12 = 14; var12 <= 27; var12++) {
            set(world, x0 + var6, var12, z0 + var4, (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11052));
         }
      }

      for (int var10 = var3 - 1; var10 <= var3 + 6; var10++) {
         for (int var11 = 11; var11 <= 14; var11++) {
            set(world, x0 + var10, var11, z0 + var4 - 2, bs.HEAT_SINK);
         }
      }
   }

   public static class_243 spawn() {
      class_2338 var0 = origin();
      return new class_243(var0.method_10263() + 32.0, 11.0, var0.method_10260() + 6.5);
   }

   public static String girlOfWorld(class_1937 world) {
      String var1 = world.method_27983().method_29177().method_12832();
      return var1.startsWith("inner_") ? var1.substring("inner_".length()) : "bonfie";
   }

   private static void buildShell(class_3218 world, int x0, int z0) {
      byte var3 = 9;
      byte var4 = 29;

      for (int var5 = x0 - 1; var5 <= x0 + 64; var5++) {
         for (int var6 = z0 - 1; var6 <= z0 + 64; var6++) {
            boolean var7 = var5 == x0 - 1 || var5 == x0 + 64 || var6 == z0 - 1 || var6 == z0 + 64;
            set(world, var5, var3, var6, class_2246.field_9987);
            set(world, var5, var4, var6, class_2246.field_9987);
            if (var7) {
               for (int var8 = var3; var8 <= var4; var8++) {
                  set(world, var5, var8, var6, class_2246.field_9987);
               }
            }
         }
      }
   }

   private static void build(class_3218 world, class_2338 o, String girlId) {
      class_2248 var3 = hullForId(girlId);
      int var4 = bs.girlIndex(girlId);
      int var5 = o.method_10263();
      int var6 = o.method_10260();
      int var7 = var5 + 64 - 1;
      int var8 = var6 + 64 - 1;

      for (int var9 = var5; var9 <= var7; var9++) {
         for (int var10 = var6; var10 <= var8; var10++) {
            boolean var11 = var9 == var5 || var9 == var7 || var10 == var6 || var10 == var8;
            set(world, var9, 10, var10, var11 ? bs.ROBOT_PLATE : floorBlock(var9 - var5, var10 - var6));
            set(world, var9, 28, var10, bs.ROBOT_PANEL);
            if (var11) {
               for (int var12 = 11; var12 < 28; var12++) {
                  set(world, var9, var12, var10, wallBlock(var3, var9 - var5, var12 - 10, var10 - var6));
               }
            }
         }
      }

      buildProcessor(world, var5, var6, var4);
      buildCopperCables(world, var5, var6);
      buildWires(world, var5, var6);
      buildVerticalWires(world, var5, var6);
      buildServerHall(world, var5, var6);
      buildCooling(world, var5, var6);
      buildMotherboard(world, var5, var6);
      buildDiagnosticPost(world, var5, var6, var4);
      buildBackupBattery(world, var5, var6);
      buildSecondCooling(world, var5, var6);
      buildDevices(world, var5, var6);
      buildPlants(world, var5, var6);
      placeRewardChests(world);
      buildServerMaze(world, var5, var6);
      buildShell(world, var5, var6);
      buildHologram(world, var5, var6);
      buildExitPortal(world, var5, var6, var4);
      scatterComponents(world, var5, var6);
   }

   private static int clampInside(int v) {
      return Math.max(2, Math.min(61, v));
   }

   public static class_2248 floorBlock(int lx, int lz) {
      int var2 = lx % 16;
      int var3 = lz % 16;
      if (var2 != 0 && var3 != 0) {
         boolean var4 = var2 >= 4 && var2 <= 12 && var3 >= 4 && var3 <= 12;
         if (!var4) {
            return bs.ROBOT_PLATE;
         } else {
            switch ((lx / 16 * 2 + lz / 16 * 3) % 3) {
               case 1:
                  return bs.MICROCHIP_BLOCK_BLUE;
               case 2:
                  return bs.MICROCHIP_BLOCK_RED;
               default:
                  return bs.MICROCHIP_BLOCK;
            }
         }
      } else {
         return bs.CIRCUIT_BOARD_BLOCK;
      }
   }

   private static class_5321<class_1937> keyFor(GirlEntity girl) {
      return class_5321.method_29179(
         class_7924.field_41223,
         new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","inner_">(ci.girlId(girl)))
      );
   }

   public static class_2248 hullForId(String girlId) {
      return switch (girlId) {
         case "fexa" -> bs.ROBOT_HULL_FEXA;
         case "chiku" -> bs.ROBOT_HULL_CHIKU;
         case "frenni" -> bs.ROBOT_HULL_FRENNI;
         case "marie" -> bs.ROBOT_HULL_MARIE;
         case "elora" -> bs.ROBOT_HULL_ELORA;
         case "lucia" -> bs.ROBOT_HULL_LUCIA;
         case "rubie" -> bs.ROBOT_HULL_RUBIE;
         case "goldie" -> bs.ROBOT_HULL_GOLDIE;
         case "malo" -> bs.ROBOT_HULL_MALO;
         case "renamon" -> bs.ROBOT_HULL_RENAMON;
         case "roxy" -> bs.ROBOT_HULL_ROXY;
         case "miko" -> bs.ROBOT_HULL_MIKO;
         case "nile" -> bs.ROBOT_HULL_NILE;
         case "sammy" -> bs.ROBOT_HULL_SAMMY;
         case "poppi" -> bs.ROBOT_HULL_POPPI;
         case "celestia" -> bs.ROBOT_HULL_CELESTIA;
         case "nyx" -> bs.ROBOT_HULL_NYX;
         case "skelliga" -> bs.ROBOT_HULL_SKELLIGA;
         case "kaboom" -> bs.ROBOT_HULL_KABOOM;
         case "ballora" -> bs.ROBOT_HULL_BALLORA;
         case "ffreddy" -> bs.ROBOT_HULL_FFREDDY;
         case "ffoxy" -> bs.ROBOT_HULL_FFOXY;
         case "lolbit" -> bs.ROBOT_HULL_LOLBIT;
         case "ankha" -> bs.ROBOT_HULL_ANKHA;
         case "vilma" -> bs.ROBOT_HULL_VILMA;
         case "eliza" -> bs.ROBOT_HULL_ELIZA;
         case "enni" -> bs.ROBOT_HULL_ENNI;
         case "fluttershy" -> bs.ROBOT_HULL_FLUTTERSHY;
         case "rorre" -> bs.ROBOT_HULL_RORRE;
         case "tsira" -> bs.ROBOT_HULL_TSIRA;
         case "ari" -> bs.ROBOT_HULL_ARI;
         case "siera" -> bs.ROBOT_HULL_SIERA;
         case "femmi" -> bs.ROBOT_HULL_FEMMI;
         case "makima" -> bs.ROBOT_HULL_MAKIMA;
         case "tangle" -> bs.ROBOT_HULL_TANGLE;
         default -> bs.ROBOT_HULL_BONFIE;
      };
   }

   private static void buildControlPanels(class_3218 world, int cx, int cz, int floorOfDeck) {
      int[][] var4 = new int[][]{{0, -2}, {0, 2}, {-2, 0}, {2, 0}};
      class_2350[] var5 = new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034};

      for (int var6 = 0; var6 < var4.length; var6++) {
         set(
            world,
            cx + var4[var6][0],
            floorOfDeck + 1,
            cz + var4[var6][1],
            (class_2680)bs.CONTROL_PANEL.method_9564().method_11657(class_2383.field_11177, var5[var6])
         );
      }
   }

   private static void buildWires(class_3218 world, int x0, int z0) {
      byte var3 = 27;

      for (int var4 = 0; var4 < 6; var4++) {
         int var5 = 8 + var4 * 9;
         double var6 = var4 * 1.7;

         for (int var8 = 1; var8 < 63; var8++) {
            double var9 = var8 / 64.0;
            int var11 = (int)Math.round(3.0 * Math.sin(Math.PI * var9));
            int var12 = (int)Math.round(2.0 * Math.sin(var6 + var9 * 4.0));
            int var13 = var3 - 1 - var11;
            int var14 = clampInside(var5 + var12);
            boolean var15 = (var8 / 3 + var4) % 4 == 0;
            set(world, x0 + var8, var13, z0 + var14, var15 ? bs.GLOWING_WIRE : bs.WIRE_BLOCK);
            if (var8 % 12 == var4 * 3 % 12) {
               set(world, x0 + var8, var13 - 1, z0 + var14, bs.WIRE_BLOCK);
               set(world, x0 + var8, var13 - 2, z0 + var14, bs.WIRE_BLOCK);
            }
         }
      }

      for (int var16 = 0; var16 < 4; var16++) {
         int var17 = 12 + var16 * 13;
         double var18 = 0.6 + var16 * 2.1;

         for (int var19 = 1; var19 < 63; var19++) {
            double var20 = var19 / 64.0;
            int var21 = (int)Math.round(2.0 * Math.sin(Math.PI * var20));
            int var22 = (int)Math.round(2.0 * Math.sin(var18 + var20 * 3.0));
            int var23 = var3 - 3 - var21;
            int var24 = clampInside(var17 + var22);
            set(world, x0 + var24, var23, z0 + var19, bs.WIRE_BLOCK);
         }
      }
   }

   private static void buildPlants(class_3218 world, int x0, int z0) {
      for (int var3 = 0; var3 < 8; var3++) {
         int var4 = 5 + (var3 * 17 + 3) % 54;
         int var5 = 5 + (var3 * 29 + 11) % 54;
         class_2338 var6 = new class_2338(x0 + var4, 11, z0 + var5);
         if (world.method_8320(var6).method_26215() && !world.method_8320(var6.method_10074()).method_26215()) {
            set(world, var6.method_10263(), var6.method_10264(), var6.method_10260(), bs.PLANTS[var3 % bs.PLANTS.length]);
         }
      }
   }

   private static void buildServerHall(class_3218 world, int x0, int z0) {
      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = 42 + var3 * 4;

         for (int var5 = 6; var5 <= 20; var5++) {
            if (var5 % 5 != 0) {
               for (int var6 = 11; var6 <= 13; var6++) {
                  set(world, x0 + var5, var6, z0 + var4, (class_2680)bs.MEMORY_BANK.method_9564().method_11657(class_2465.field_11459, class_2351.field_11052));
               }

               set(world, x0 + var5, 14, z0 + var4, bs.GLOWING_WIRE);
            }
         }
      }
   }

   private LD() {
   }

   private static void set(class_3218 world, int x, int y, int z, class_2680 state) {
      world.method_8652(new class_2338(x, y, z), state, 2);
   }

   private static void buildProcessor(class_3218 world, int x0, int z0, int idx) {
      class_2248 var4 = bs.PROCESSOR_CORE[idx];
      class_2248 var5 = bs.PROCESSOR_CASING[idx];
      int var6 = x0 + 32;
      int var7 = z0 + 32;
      byte var8 = 13;
      int var9 = var8 + 1;

      for (int var10 = 11; var10 <= var8; var10++) {
         for (int var11 = -5; var11 <= 5; var11++) {
            for (int var12 = -5; var12 <= 5; var12++) {
               if (Math.abs(var11) + Math.abs(var12) <= 7) {
                  boolean var13 = Math.abs(var11) == 5 || Math.abs(var12) == 5 || Math.abs(var11) + Math.abs(var12) > 6;
                  set(world, var6 + var11, var10, var7 + var12, var13 ? bs.ROBOT_ARMOR_BLOCK : var5);
               }
            }
         }
      }

      buildPlatformStairs(world, var6, var7, var8);

      for (int var18 = -2; var18 <= 2; var18++) {
         for (int var22 = -2; var22 <= 2; var22++) {
            if (Math.abs(var18) + Math.abs(var22) <= 3) {
               set(world, var6 + var18, var9, var7 + var22, var5);
            }
         }
      }

      for (int var19 = var9 + 1; var19 <= var9 + 6; var19++) {
         set(world, var6, var19, var7, var4);

         for (int[] var14 : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
            set(world, var6 + var14[0], var19, var7 + var14[1], var5);
         }
      }

      for (int var30 : new int[]{var9 + 2, var9 + 5}) {
         for (int[] var17 : new int[][]{{2, 0}, {-2, 0}, {0, 2}, {0, -2}}) {
            set(world, var6 + var17[0], var30, var7 + var17[1], var4);
         }

         for (int[] var36 : new int[][]{{2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {-1, 2}, {1, -2}, {-1, -2}}) {
            set(world, var6 + var36[0], var30, var7 + var36[1], var5);
         }
      }

      set(world, var6, var9 + 7, var7, var4);

      for (int[] var31 : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
         set(world, var6 + var31[0], var9 + 7, var7 + var31[1], var4);
      }

      buildControlPanels(world, var6, var7, var9);
   }

   public static void ensureBuiltFor(class_3218 world) {
      String var1 = world.method_27983().method_29177().method_12832();
      if (var1.startsWith("inner_")) {
         class_2338 var2 = origin();
         class_2338 var3 = new class_2338(var2.method_10263() + 32, 10, var2.method_10260() + 32);
         if (world.method_8320(var3).method_26215()) {
            build(world, var2, var1.substring("inner_".length()));
         }
      }
   }

   private static void buildExitPortal(class_3218 world, int x0, int z0, int idx) {
      class_2248 var4 = bs.CONSCIOUSNESS[idx];
      class_2248 var5 = bs.MIND_PORTAL[idx];
      class_2338 var6 = exitPortal();
      int var7 = var6.method_10263();
      int var8 = var6.method_10260();
      byte var9 = 11;

      for (int var10 = -1; var10 <= 4; var10++) {
         for (int var11 = -2; var11 <= 2; var11++) {
            boolean var12 = Math.abs(var11) <= 1 && var10 >= 0 && var10 <= 2;
            boolean var13 = Math.abs(var11) == 2 || var10 == -1 || var10 == 3;
            if (var13) {
               set(world, var7 + var11, var9 + var10, var8, var4);
            } else if (var12) {
               set(world, var7 + var11, var9 + var10, var8, var5);
            }
         }
      }

      for (int var14 = -1; var14 <= 1; var14++) {
         set(world, var7 + var14, var9 - 1, var8, var4);
         set(world, var7 + var14, var9 - 1, var8 + 1, var4);
      }
   }

   public static class_2338 exitPortal() {
      class_2338 var0 = origin();
      return new class_2338(var0.method_10263() + 32, 12, var0.method_10260() + 1);
   }

   public static boolean inExitPortal(class_3222 player) {
      return player.method_24515().method_19771(exitPortal(), 1.5);
   }

   public static boolean enter(class_3222 player, GirlEntity girl) {
      MinecraftServer var2 = player.method_5682();
      if (var2 == null) {
         return false;
      } else {
         class_3218 var3 = world(var2, girl);
         if (var3 == null) {
            return false;
         } else {
            ensureBuilt(var3, girl);
            class_243 var4 = spawn();
            FabricDimensions.teleport(player, var3, new class_5454(var4, class_243.field_1353, player.method_36454(), 0.0F));
            return true;
         }
      }
   }

   public static boolean isInner(class_1937 world) {
      class_2960 var1 = world.method_27983().method_29177();
      return var1.method_12836().equals("bonfie") && var1.method_12832().startsWith("inner_");
   }

   public static class_2338 hologramPos() {
      class_2338 var0 = exitPortal();
      return new class_2338(var0.method_10263(), 12, var0.method_10260() + 15);
   }

   private static void buildBackupBattery(class_3218 world, int x0, int z0) {
      byte var3 = 50;
      byte var4 = 30;

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 3; var6++) {
            for (int var7 = 11; var7 <= 14; var7++) {
               set(world, x0 + var3 + var5, var7, z0 + var4 + var6, bs.BATTERY_CELL);
            }
         }
      }

      for (int[] var8 : new int[][]{{0, 0}, {2, 0}, {0, 2}, {2, 2}}) {
         for (int var9 = 15; var9 <= 27; var9++) {
            set(
               world,
               x0 + var3 + var8[0],
               var9,
               z0 + var4 + var8[1],
               (class_2680)bs.COPPER_CABLE.method_9564().method_11657(class_2465.field_11459, class_2351.field_11052)
            );
         }
      }

      set(world, x0 + var3 - 1, 11, z0 + var4 - 1, bs.COOLANT_TANK);
      set(world, x0 + var3 + 3, 11, z0 + var4 + 3, bs.COOLANT_TANK);

      for (int var11 = -1; var11 <= 3; var11++) {
         set(world, x0 + var3 + var11, 11, z0 + var4 - 1, bs.GLOWING_WIRE);
         set(world, x0 + var3 + var11, 11, z0 + var4 + 3, bs.GLOWING_WIRE);
      }
   }

   private static void set(class_3218 world, int x, int y, int z, class_2248 block) {
      set(world, x, y, z, block.method_9564());
   }

   public static class_3218 world(MinecraftServer server, GirlEntity girl) {
      return server.method_3847(keyFor(girl));
   }

   private static void buildServerMaze(class_3218 world, int x0, int z0) {
      byte var3 = 40;
      byte var4 = 50;
      byte var5 = 20;
      byte var6 = 12;

      for (int var7 = 0; var7 < var5; var7++) {
         for (int var8 = 0; var8 < var6; var8++) {
            int var9 = x0 + var3 + var7;
            int var10 = z0 + var4 + var8;
            if (var3 + var7 < 63 && var4 + var8 < 63) {
               boolean var11 = var7 % 4 == 0 && var8 % 7 != 3 || var8 % 5 == 0 && var7 % 6 != 2;
               if (var11) {
                  for (int var12 = 11; var12 <= 13; var12++) {
                     if (world.method_8320(new class_2338(var9, var12, var10)).method_26215()) {
                        set(world, var9, var12, var10, (class_2680)bs.MEMORY_BANK.method_9564().method_11657(class_2465.field_11459, class_2351.field_11052));
                     }
                  }

                  if ((var7 + var8) % 3 == 0) {
                     set(world, var9, 14, var10, bs.GLOWING_WIRE);
                  }
               }
            }
         }
      }
   }

   public static void placeRewardChests(class_3218 world) {
      ArrayList var1 = new ArrayList<>(Arrays.asList(CHEST_SPOTS));
      Collections.shuffle(var1, new Random(world.method_8409().method_43055()));

      for (int[] var5 : CHEST_SPOTS) {
         class_2338 var6 = new class_2338(var5[0], 11, var5[1]);
         if (world.method_8321(var6) instanceof bb var7 && var7.method_5442()) {
            world.method_8652(var6, class_2246.field_10124.method_9564(), 2);
         }
      }

      int var9 = 1 + world.method_8409().method_43048(3);
      int var10 = 0;

      for (int[] var12 : var1) {
         if (var10 >= var9) {
            break;
         }

         class_2338 var13 = new class_2338(var12[0], 11, var12[1]);
         if (world.method_8320(var13).method_26215() && !world.method_8320(var13.method_10074()).method_26215()) {
            world.method_8652(var13, (class_2680)bs.CYBER_CHEST.method_9564().method_11657(ba.FACING, class_2350.field_11043), 2);
            if (world.method_8321(var13) instanceof bb var14) {
               var14.method_11285(new class_2960("bonfie", "chests/inner_reward"), world.method_8409().method_43055());
            }

            var10++;
         }
      }
   }

   private static void buildPlatformStairs(class_3218 world, int cx, int cz, int deck) {
      class_2248 var4 = class_2246.field_28893;
      int[][] var5 = new int[][]{{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
      class_2350[] var6 = new class_2350[]{class_2350.field_11035, class_2350.field_11043, class_2350.field_11034, class_2350.field_11039};

      for (int var7 = 0; var7 < var5.length; var7++) {
         int var8 = var5[var7][0];
         int var9 = var5[var7][1];
         int var10 = -var9;
         int var11 = var8;

         for (int var12 = 0; var12 < 3; var12++) {
            int var13 = 6 + var12;
            int var14 = deck - var12;

            for (int var15 = -1; var15 <= 1; var15++) {
               int var16 = cx + var8 * var13 + var10 * var15;
               int var17 = cz + var9 * var13 + var11 * var15;
               set(world, var16, var14, var17, (class_2680)var4.method_9564().method_11657(class_2510.field_11571, var6[var7]));

               for (int var18 = 11; var18 < var14; var18++) {
                  set(world, var16, var18, var17, bs.ROBOT_ARMOR_BLOCK);
               }
            }
         }
      }
   }

   private static class_2338 origin() {
      return new class_2338(0, 10, 0);
   }
}
