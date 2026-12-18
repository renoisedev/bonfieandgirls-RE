package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2383;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5321;
import net.minecraft.class_5454;
import net.minecraft.class_7924;
import net.minecraft.class_2350.class_2351;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.world.BodyFactory;
import ru.bonfiemod.world.BodyFactoryState;

public final class Lj {
   public static final int LENGTH = 63;
   public static final int[] FLOOR_LEVELS = new int[]{3, 35, 44, 69, 95, 104};
   public static final int WIDTH = 34;
   public static final int HEIGHT = 122;
   public static final int ORIGIN_Y = -48;
   public static final float SPAWN_YAW = 180.0F;
   public static final int BOTTOM_Y = -48;
   public static final int ORIGIN_Z = 0;
   public static final int SHELL_VERSION = 6;
   public static final int REST_ROOM_FLOOR = 5;
   public static final int ORIGIN_X = 0;

   public static class_2338 globalTerminal() {
      return at(17, 69, 23);
   }

   private static void clearPrevious(class_3218 world) {
      class_2338 var1 = new class_2338(0, -48, 0);
      class_2338 var2 = new class_2338(39, 160, 69);

      for (class_2338 var4 : class_2338.method_10097(var1, var2)) {
         if (!world.method_8320(var4).method_26215()) {
            world.method_8652(var4, class_2246.field_10124.method_9564(), 18);
         }
      }
   }

   public static class_2338 terminal(BodyFactory factory, int copy) {
      int[] var2 = switch (factory) {
         case CRYPTO -> copy == 0 ? new int[]{12, 4, 4} : new int[]{22, 4, 11};
         case COAL -> copy == 0 ? new int[]{4, 4, 55} : new int[]{30, 4, 55};
         case GOLD -> copy == 0 ? new int[]{27, 44, 31} : new int[]{2, 45, 31};
         case IRON -> copy == 0 ? new int[]{17, 96, 17} : new int[]{17, 96, 45};
         case DIAMOND -> copy == 0 ? new int[]{3, 96, 31} : new int[]{30, 96, 31};
      };
      return at(var2[0], var2[1], var2[2]);
   }

   public static boolean isTeleporterPosition(class_2338 pos) {
      int var1 = pos.method_10263() - 0;
      int var2 = pos.method_10264() - -48;
      int var3 = pos.method_10260() - 0;
      if ((var1 == 16 || var1 == 18) && (var3 == 3 || var3 == 59)) {
         if (var2 == FLOOR_LEVELS[5]) {
            return var3 == 3;
         } else {
            for (int var4 = 0; var4 < 5; var4++) {
               if (var2 == FLOOR_LEVELS[var4]) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private static void placeTeleporter(class_3218 world, class_2338 pos, boolean up) {
      world.method_8652(pos, (class_2680)bs.BODY_TELEPORTER.method_9564().method_11657(aQ.UP, up), 3);
   }

   private static void placeGlobalTerminal(class_3218 world, class_2338 pos, class_2350 facing) {
      world.method_8652(pos, (class_2680)bs.GLOBAL_TERMINAL.method_9564().method_11657(class_2383.field_11177, facing), 3);
   }

   public static class_2338 at(int x, int y, int z) {
      return new class_2338(0 + x, -48 + y, 0 + z);
   }

   public static class_2338[] heartCores() {
      return new class_2338[]{at(16, 73, 31), at(18, 73, 31)};
   }

   private static class_5321<class_1937> keyFor(GirlEntity girl) {
      return class_5321.method_29179(
         class_7924.field_41223,
         new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","body_">(ci.girlId(girl)))
      );
   }

   private static void installTeleporters(class_3218 world) {
      for (int var1 = 0; var1 < 5; var1++) {
         int var2 = FLOOR_LEVELS[var1];
         placeTeleporter(world, at(16, var2, 3), true);
         placeTeleporter(world, at(18, var2, 3), false);
         placeTeleporter(world, at(18, var2, 59), true);
         placeTeleporter(world, at(16, var2, 59), false);
      }

      placeTeleporter(world, at(16, FLOOR_LEVELS[5], 3), false);
      placeTeleporter(world, at(18, FLOOR_LEVELS[5], 3), false);
   }

   public static boolean isGlobalTerminalPosition(class_2338 pos) {
      return globalTerminal().equals(pos) || restGlobalTerminal().equals(pos);
   }

   public static class_243 portalCenter() {
      class_2338 var0 = at(17, 4, 15);
      return new class_243(var0.method_10263() + 0.5, var0.method_10264(), var0.method_10260() + 0.5);
   }

   public static class_3218 world(MinecraftServer server, GirlEntity girl) {
      return server.method_3847(keyFor(girl));
   }

   private static void placeExitPortal(class_3218 world) {
      class_2680 var1 = bs.BODY_PORTAL_FRAME.method_9564();
      class_2680 var2 = (class_2680)bs.BODY_PORTAL.method_9564().method_11657(aP.AXIS, class_2351.field_11048);

      for (int var3 = 15; var3 <= 19; var3++) {
         for (int var4 = 2; var4 <= 6; var4++) {
            boolean var5 = var3 == 15 || var3 == 19 || var4 == 2 || var4 == 6;
            world.method_8652(at(var3, var4, 15), var5 ? var1 : var2, 18);
         }
      }
   }

   public static void ensureBuiltFor(class_3218 world) {
      if (isBody(world)) {
         ensureBuilt(world);
      }
   }

   public static class_2338[] reactorCores() {
      return new class_2338[]{at(17, 8, 29), at(15, 8, 31), at(19, 8, 31), at(17, 8, 33)};
   }

   public static class_2338 restGlobalTerminal() {
      return at(14, 104, 12);
   }

   public static int floorIndex(class_2338 pos) {
      int var1 = pos.method_10264() - -48;
      int var2 = 0;
      int var3 = Integer.MAX_VALUE;

      for (int var4 = 0; var4 < FLOOR_LEVELS.length; var4++) {
         int var5 = Math.abs(FLOOR_LEVELS[var4] - var1);
         if (var5 < var3) {
            var2 = var4;
            var3 = var5;
         }
      }

      return var2;
   }

   private static void ensureBuilt(class_3218 world) {
      BodyFactoryState var1 = BodyFactoryState.get(world);
      if (var1.shellVersion() < 6) {
         if (var1.shellBuilt()) {
            clearPrevious(world);
         }

         Lh.paste(world);
         installTeleporters(world);
         placeGlobalTerminal(world, globalTerminal(), class_2350.field_11043);
         placeGlobalTerminal(world, restGlobalTerminal(), class_2350.field_11035);
         placeExitPortal(world);
         var1.markShellBuilt();
      }
   }

   private Lj() {
   }

   public static boolean isInside(class_3222 player) {
      return isBody(player.method_37908());
   }

   public static boolean isBody(class_1937 world) {
      class_2960 var1 = world.method_27983().method_29177();
      return var1.method_12836().equals("bonfie") && var1.method_12832().startsWith("body_");
   }

   public static class_243 teleporterDestination(int floor, boolean southSide) {
      int var2 = Math.max(0, Math.min(FLOOR_LEVELS.length - 1, floor));
      if (var2 == 5) {
         class_2338 var4 = at(17, FLOOR_LEVELS[var2], 5);
         return new class_243(var4.method_10263() + 0.5, var4.method_10264(), var4.method_10260() + 0.5);
      } else {
         class_2338 var3 = at(17, FLOOR_LEVELS[var2], southSide ? 57 : 5);
         return new class_243(var3.method_10263() + 0.5, var3.method_10264(), var3.method_10260() + 0.5);
      }
   }

   public static class_243 reactorCenter() {
      class_2338 var0 = at(17, 8, 31);
      return var0.method_46558();
   }

   public static Ln lineAt(class_2338 pos) {
      for (BodyFactory var4 : BodyFactory.values()) {
         for (int var5 = 0; var5 < 2; var5++) {
            if (terminal(var4, var5).equals(pos)) {
               return new Ln(var4, var5);
            }
         }
      }

      return null;
   }

   public static class_243 spawn() {
      class_2338 var0 = at(17, 3, 18);
      return new class_243(var0.method_10263() + 0.5, var0.method_10264(), var0.method_10260() + 0.5);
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
            ensureBuilt(var3);
            FabricDimensions.teleport(player, var3, new class_5454(spawn(), class_243.field_1353, 180.0F, 0.0F));
            b.bodyEntered(player);
            return true;
         }
      }
   }

   public static String girlOfWorld(class_1937 world) {
      String var1 = world.method_27983().method_29177().method_12832();
      return var1.startsWith("body_") ? var1.substring("body_".length()) : "bonfie";
   }

   public static boolean inExitPortal(class_3222 player) {
      class_2338 var1 = player.method_24515();
      class_2338 var2 = at(16, 3, 14);
      class_2338 var3 = at(18, 5, 16);
      return var1.method_10263() >= var2.method_10263()
         && var1.method_10263() <= var3.method_10263()
         && var1.method_10264() >= var2.method_10264()
         && var1.method_10264() <= var3.method_10264()
         && var1.method_10260() >= var2.method_10260()
         && var1.method_10260() <= var3.method_10260();
   }
}
