package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import ru.bonfiemod.minigame.GameDifficulty;
import ru.bonfiemod.mood.MoodReason;

public final class Fb {
   private static final int STUCK_TICKS = 40;
   private static final int[] STREAKS = new int[]{6, 12, 20};
   private static final double FAR = 12.0;
   private static final Map<GirlEntity, Fa> RUNS = new WeakHashMap<>();
   private static final float IN_FRONT = 70.0F;
   public static final byte END = 3;
   public static final byte DRAW = 5;
   public static final int APPROACH_TICKS = 200;
   public static final byte QUIT = 3;
   public static final byte GAME_RPS = 1;
   public static final byte APPROACH = 1;
   public static final int END_TICKS = 70;
   private static final Map<GirlEntity, double[]> PROGRESS = new WeakHashMap<>();
   public static final byte WIN = 1;
   public static final byte GAME_PATTY = 0;
   private static final int LINE_GAP = 70;
   private static final float START_PITCH = 30.0F;
   public static final byte NONE = 0;
   public static final byte PLAY = 2;
   public static final byte FLAWLESS = 4;
   public static final byte RESULT_NONE = 0;
   private static final double ARRIVED = 0.2;
   public static final byte LOSE = 2;

   public static float elapsedMs(GirlEntity girl, float delta) {
      return ((int)girl.method_37908().method_8510() - girl.getPattyStart() + delta) * 50.0F;
   }

   public static boolean playing(GirlEntity girl) {
      byte var1 = phase(girl);
      return var1 == 2 || var1 == 3;
   }

   public static class_243 toWorld(GirlEntity girl, class_243 origin, double x, double y, double z) {
      double var8 = Math.toRadians(girl.getPattyYaw());
      double var10 = x / 16.0;
      double var12 = y / 16.0;
      double var14 = z / 16.0;
      return origin.method_1031(var10 * Math.cos(var8) + var14 * Math.sin(var8), var12, var10 * Math.sin(var8) - var14 * Math.cos(var8));
   }

   private static void set(GirlEntity girl, byte phase, GameDifficulty level, byte result) {
      girl.setPattyState((byte)(phase | level.ordinal() << 3 | result << 5));
   }

   private static void line(GirlEntity girl, class_3222 player, Fa run, String event) {
      if (girl.field_6012 >= run.nextLine) {
         if (Fe.say(girl, player, event)) {
            run.nextLine = girl.field_6012 + 70;
         }
      }
   }

   public static boolean active(GirlEntity girl) {
      return phase(girl) != 0;
   }

   private static void hold(GirlEntity girl) {
      girl.method_5942().method_6340();
      girl.method_18800(0.0, girl.method_18798().field_1351, 0.0);
      girl.method_36456(girl.getPattyYaw());
      girl.method_5636(girl.getPattyYaw());
      class_243 var1 = girl.getPattyAnchor();
      if (Math.hypot(girl.method_23317() - var1.field_1352, girl.method_23321() - var1.field_1350) > 0.05) {
         girl.method_5808(var1.field_1352, girl.method_23318(), var1.field_1350, girl.getPattyYaw(), girl.method_36455());
      }
   }

   public static void requestQuit(class_3222 player) {
      GirlEntity var1 = partner(player);
      if (var1 != null) {
         if (phase(var1) == 2 || phase(var1) == 1) {
            quit(var1, player, true);
         }
      }
   }

   public static GameDifficulty level(GirlEntity girl) {
      GameDifficulty[] var1 = GameDifficulty.values();
      return var1[Math.floorMod(girl.getPattyState() >> 3 & 3, var1.length)];
   }

   private static void finish(GirlEntity girl, class_3222 player, Fa run) {
      int var3 = Fi.partners(run.beats);
      float var4 = var3 == 0 ? 0.0F : (float)run.hits / var3;
      GameDifficulty var5 = run.level;
      int var6 = run.hits == var3 ? 4 : (var4 >= Fi.level(var5).winShare() ? 1 : 2);
      set(girl, (byte)3, var5, (byte)var6);
      girl.setPattyStart((int)girl.method_37908().method_8510());

      String var7 = switch (var6) {
         case 1 -> "win";
         case 4 -> "flawless";
         default -> "lose";
      };
      Fe.say(girl, player, var7);
      if (var6 != 2) {
         girl.triggerDynamicSmile();
      } else {
         girl.triggerSurpriseFace(20);
      }

      Ed.onPositiveInteraction(girl, var6 == 2 ? 5.0F : 8.0F);
      girl.setMoodReason(MoodReason.TOGETHER);
      girl.markInteraction();
      player.method_7353(class_2561.method_43469("bonfie.pattycake_ui.result", new Object[]{run.hits, var3, Math.round(var4 * 100.0F)}), true);
   }

   private static void begin(GirlEntity girl, class_3222 player) {
      PROGRESS.remove(girl);
      class_243 var2 = girl.getPattyAnchor();
      girl.method_5808(var2.field_1352, var2.field_1351, var2.field_1350, girl.getPattyYaw(), 0.0F);
      girl.method_5636(girl.getPattyYaw());
      girl.method_5847(girl.getPattyYaw());
      girl.method_5942().method_6340();
      class_243 var3 = playerSpot(girl);
      float var4 = class_3532.method_15393(girl.getPattyYaw() + 180.0F);
      player.field_13987.method_14363(var3.field_1352, player.method_23318(), var3.field_1350, var4, 30.0F);
      girl.setPattyStart((int)girl.method_37908().method_8510());
      GameDifficulty var5 = level(girl);
      set(girl, (byte)2, var5, (byte)0);
      if (game(girl) == 1) {
         Bv.begin(girl, player);
      } else {
         RUNS.put(girl, new Fa(Fi.build(girl.getPattySeed(), var5), var5));
         Fe.say(girl, player, var5 == GameDifficulty.HARD ? "invite_hard" : "invite");
      }
   }

   private static boolean roomFor(GirlEntity girl, class_243 spot) {
      class_1937 var2 = girl.method_37908();
      class_243 var3 = spot.method_1031(0.0, 0.05, 0.0);
      class_2338 var4 = class_2338.method_49638(var3);
      return var2.method_8320(var4.method_10074()).method_26220(var2, var4.method_10074()).method_1110()
            && var2.method_8320(var4).method_26220(var2, var4).method_1110()
         ? false
         : var2.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(spot.method_1031(0.0, 0.02, 0.0)).method_1011(0.05));
   }

   public static byte result(GirlEntity girl) {
      return (byte)(girl.getPattyState() >> 5 & 7);
   }

   public static String refusal(GirlEntity girl, class_1657 player) {
      return refusal(girl, player, (byte)0);
   }

   private static void finishRps(GirlEntity girl, class_3222 player) {
      GameDifficulty var2 = level(girl);
      byte var3 = Bv.finish(girl, player);
      set(girl, (byte)3, var2, var3);
      girl.setPattyStart((int)girl.method_37908().method_8510());
      Ed.onPositiveInteraction(girl, var3 == 2 ? 5.0F : 8.0F);
      girl.setMoodReason(MoodReason.TOGETHER);
      girl.markInteraction();
   }

   public static boolean start(GirlEntity girl, class_3222 player, GameDifficulty level, byte game) {
      if (girl.method_37908().field_9236) {
         return false;
      } else {
         String var4 = refusal(girl, player, game);
         if ("".equals(var4)) {
            var4 = ui(game, "bonfie.pattycake_ui.wait", "bonfie.hand_rps_ui.wait");
         }

         if (var4 != null) {
            girl.refuseWithMessage(var4);
            return false;
         } else {
            float var5 = spotSide(player, girl);
            if (Float.isNaN(var5)) {
               girl.refuseWithMessage(ui(game, "bonfie.pattycake_ui.space", "bonfie.hand_rps_ui.space"));
               return false;
            } else {
               float var6 = class_3532.method_15393(var5 + 180.0F);
               girl.setPattyYaw(var6);
               class_243 var7 = spotAt(player, girl, var5);
               if (girl.getHandHolderId() >= 0) {
                  tL.stop(girl);
               }

               girl.cancelAllTasks(false);
               girl.method_5942().method_6340();
               girl.setPattyAnchor(var7);
               girl.setPattySeed(player.method_6051().method_43054());
               girl.setPattyPlayer(player.method_5628());
               girl.setPattyGame(game);
               girl.setPattyStart((int)girl.method_37908().method_8510());
               set(girl, (byte)1, level, (byte)0);
               RUNS.remove(girl);
               PROGRESS.remove(girl);
               girl.triggerDynamicSmile();
               girl.markInteraction();
               return true;
            }
         }
      }
   }

   public static byte phase(GirlEntity girl) {
      return (byte)(girl.getPattyState() & 7);
   }

   public static void stop(GirlEntity girl) {
      PROGRESS.remove(girl);
      if (!girl.method_37908().field_9236 && active(girl)) {
         girl.setPattyPlayer(-1);
         girl.setPattyState((byte)0);
         RUNS.remove(girl);
         Bv.forget(girl);
      }
   }

   private static float spotSide(class_1657 player, GirlEntity girl) {
      float var2 = player.method_36454();
      double var3 = girl.method_23317() - player.method_23317();
      double var5 = girl.method_23321() - player.method_23321();
      float var7 = var3 * var3 + var5 * var5 < 1.0E-4 ? var2 : (float)(class_3532.method_15349(var5, var3) * 180.0F / (float)Math.PI) - 90.0F;
      float var8 = Math.abs(class_3532.method_15393(var7 - var2)) <= 70.0F ? var2 : var7;

      for (float var12 : new float[]{0.0F, 45.0F, -45.0F, 90.0F, -90.0F, 135.0F, -135.0F, 180.0F}) {
         float var13 = class_3532.method_15393(var8 + var12);
         if (roomFor(girl, spotAt(player, girl, var13))) {
            return var13;
         }
      }

      return Float.NaN;
   }

   public static String refusal(GirlEntity girl, class_1657 player, byte game) {
      if (!available(girl)) {
         return ui(game, "bonfie.pattycake_ui.not_her", "bonfie.hand_rps_ui.not_her");
      } else if (girl.method_6181() && girl.method_6171(player)) {
         if (girl.method_37908() != player.method_37908() || girl.method_5858(player) > 144.0) {
            return ui(game, "bonfie.pattycake_ui.far", "bonfie.hand_rps_ui.far");
         } else if (partner(player) != null || active(girl)) {
            return ui(game, "bonfie.pattycake_ui.busy", "bonfie.hand_rps_ui.busy");
         } else {
            return player.method_24828() && !player.method_5799()
               ? tM.reason(girl, player, ui(game, "bonfie.pattycake_ui.busy", "bonfie.hand_rps_ui.busy"), false)
               : ui(game, "bonfie.pattycake_ui.ground", "bonfie.hand_rps_ui.ground");
         }
      } else {
         return ui(game, "bonfie.pattycake_ui.owner", "bonfie.hand_rps_ui.owner");
      }
   }

   public static boolean start(GirlEntity girl, class_3222 player, GameDifficulty level) {
      return start(girl, player, level, (byte)0);
   }

   private Fb() {
   }

   public static byte game(GirlEntity girl) {
      return girl.getPattyGame();
   }

   private static void quit(GirlEntity girl, class_3222 player, boolean byPlayer) {
      if (phase(girl) == 1) {
         stop(girl);
      } else {
         if (phase(girl) == 2 && byPlayer) {
            if (game(girl) == 1) {
               Bw.say(girl, player, "quit");
            } else {
               Fe.say(girl, player, "quit");
            }
         }

         Bv.forget(girl);
         set(girl, (byte)3, level(girl), (byte)3);
         girl.setPattyStart((int)girl.method_37908().method_8510());
         RUNS.remove(girl);
      }
   }

   private static String ui(byte game, String patty, String rps) {
      return game == 1 ? rps : patty;
   }

   public static class_243 playerSpot(GirlEntity girl) {
      return toWorld(girl, girl.method_19538(), 0.0, 0.0, -Fc.distancePx(girl.rigId()));
   }

   public static boolean available(GirlEntity girl) {
      return Fe.GIRLS.contains(girl.girlAssetId());
   }

   public static void judge(class_3222 player, int index, byte grade) {
      GirlEntity var3 = partner(player);
      if (var3 != null && phase(var3) == 2 && game(var3) == 0) {
         Fa var4 = run(var3);
         if (index >= 0 && index < var4.beats.size() && var4.beats.get(index).partner() && !var4.judged[index]) {
            if (grade >= 0 && grade <= 4) {
               if (!(var4.beats.get(index).ms() > elapsedMs(var3, 0.0F) + 1000.0F)) {
                  var4.judged[index] = true;
                  var4.grades[index] = grade;
                  if (Fi.hit(grade)) {
                     var4.hits++;
                     if (grade == 2) {
                        var4.perfects++;
                     }

                     var4.streak++;

                     for (int var8 : STREAKS) {
                        if (var4.streak == var8) {
                           var3.triggerDynamicSmile();
                           line(var3, player, var4, "streak");
                        }
                     }
                  } else {
                     var4.misses++;
                     boolean var9 = var4.streak >= 4;
                     var4.streak = 0;
                     var3.triggerSurpriseFace(10);

                     String var10 = switch (grade) {
                        case 3 -> "wrong";
                        case 4 -> "early";
                        default -> var9 ? "broke" : "miss";
                     };
                     line(var3, player, var4, var10);
                  }
               }
            }
         }
      }
   }

   private static Fa run(GirlEntity girl) {
      return RUNS.computeIfAbsent(girl, g -> new Fa(Fi.build(g.getPattySeed(), level(g)), level(g)));
   }

   public static GirlEntity partner(class_1657 player) {
      for (class_1297 var2 : player.method_37908()
         .method_8333(player, player.method_5829().method_1014(10.0), e -> e instanceof GirlEntity var2x && var2x.getPattyPlayer() == player.method_5628())) {
         if (var2 instanceof GirlEntity var3 && var3.method_5805() && active(var3)) {
            return var3;
         }
      }

      return null;
   }

   public static void tick(GirlEntity girl) {
      byte var1 = phase(girl);
      if (var1 != 0) {
         class_3222 var3 = girl.method_37908().method_8469(girl.getPattyPlayer()) instanceof class_3222 var4 ? var4 : null;
         if (var3 != null
            && var3.method_5805()
            && !var3.method_31481()
            && var3.method_37908() == girl.method_37908()
            && girl.method_5805()
            && !girl.isPoweredOff()
            && !girl.isDlcDormant()) {
            boolean var10 = girl.method_5968() != null || girl.field_6235 > 0 || var3.field_6235 > 0 || var3.method_5765() || girl.method_5858(var3) > 144.0;
            int var5 = (int)girl.method_37908().method_8510() - girl.getPattyStart();
            switch (var1) {
               case 1:
                  if (var10 || var3.method_5715()) {
                     quit(girl, var3, false);
                     return;
                  }

                  class_243 var11 = girl.getPattyAnchor();
                  double var7 = Math.hypot(girl.method_23317() - var11.field_1352, girl.method_23321() - var11.field_1350);
                  if (var7 < 0.2 && Math.abs(girl.method_23318() - var11.field_1351) < 0.6) {
                     begin(girl, var3);
                     return;
                  }

                  double[] var9 = PROGRESS.computeIfAbsent(girl, g -> new double[]{var7, var5});
                  if (var7 < var9[0] - 0.05) {
                     var9[0] = var7;
                     var9[1] = var5;
                  }

                  if (var5 - var9[1] >= 40.0 || var5 >= 200) {
                     if (var7 < 4.0 && Math.abs(girl.method_23318() - var11.field_1351) < 1.2) {
                        girl.method_5808(var11.field_1352, var11.field_1351, var11.field_1350, girl.getPattyYaw(), 0.0F);
                        begin(girl, var3);
                     } else {
                        girl.refuseWithMessage(ui(game(girl), "bonfie.pattycake_ui.space", "bonfie.hand_rps_ui.space"));
                        quit(girl, var3, false);
                     }
                  }
                  break;
               case 2:
                  hold(girl);
                  if (var3.method_5715()) {
                     quit(girl, var3, true);
                     return;
                  }

                  if (var10) {
                     quit(girl, var3, false);
                     return;
                  }

                  if (game(girl) == 1) {
                     Bv.tick(girl, var3);
                     if (elapsedMs(girl, 0.0F) >= Bz.endMs(level(girl))) {
                        finishRps(girl, var3);
                     }

                     return;
                  }

                  Fa var6 = run(girl);
                  if (elapsedMs(girl, 0.0F) >= Fi.endMs(var6.beats)) {
                     finish(girl, var3, var6);
                  }
                  break;
               case 3:
                  hold(girl);
                  if (var5 >= 70) {
                     stop(girl);
                  }
                  break;
               default:
                  stop(girl);
            }
         } else {
            stop(girl);
         }
      }
   }

   private static class_243 spotAt(class_1657 player, GirlEntity girl, float side) {
      double var3 = Fc.distancePx(girl.rigId()) / 16.0;
      double var5 = Math.toRadians(side);
      return player.method_19538().method_1031(-Math.sin(var5) * var3, 0.0, Math.cos(var5) * var3);
   }
}
