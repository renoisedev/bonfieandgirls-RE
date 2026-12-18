package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_1109;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_5250;
import ru.bonfiemod.minigame.GameDifficulty;

public final class nw {
   private static final byte[] signs = new byte[6];
   private static final boolean[] sounded = new boolean[6];
   private static int wins;
   private static byte[] her = new byte[6];
   private static final boolean[] decided = new boolean[6];
   private static final int[] pressMs = new int[6];
   private static int start;
   private static boolean down3;
   private static int draws;
   private static int shakesSounded;
   private static int losses;
   private static boolean down2;
   private static int girlId = -1;
   private static GameDifficulty level = GameDifficulty.NORMAL;
   private static final byte[] outcomes = new byte[6];
   private static boolean down1;
   private static final byte[] grades = new byte[6];
   private static int seed;

   public static boolean isCurrent(GirlEntity g) {
      return g.method_5628() == girlId && g.getPattySeed() == seed && g.getPattyStart() == start;
   }

   private static void play(class_310 client, class_3414 sound, float volume, float pitch) {
      client.method_1483().method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   public static class_1799 heldItem(float ms) {
      nx var1 = ny.phase(level, ms);
      byte var2 = playerSign(var1.round());
      return var2 >= 0 && !(ms < pressAt(var1.round())) && !(ny.open(var1.thrown()) <= 0.02F) ? icon(var2) : class_1799.field_8037;
   }

   private static void decide(int round, byte sign, byte grade) {
      decided[round] = true;
      signs[round] = sign;
      grades[round] = grade;
      byte var3 = grade == 0 && sign >= 0 ? Bz.outcome(sign, her[round]) : 2;
      outcomes[round] = var3;
      if (var3 == 1) {
         wins++;
      } else if (var3 == 2) {
         losses++;
      } else {
         draws++;
      }

      class_2540 var4 = new class_2540(Unpooled.buffer());
      var4.method_10804(round);
      var4.writeByte(sign);
      var4.writeByte(grade);
      ClientPlayNetworking.send(Ev.HAND_RPS_JUDGE, var4);
   }

   public static void frame(class_310 client, GirlEntity g, float delta) {
      int var3 = (int)Fb.elapsedMs(g, delta);
      long var4 = client.method_22683().method_4490();
      boolean var6 = pressed(var4, 49, 321);
      boolean var7 = pressed(var4, 50, 322);
      boolean var8 = pressed(var4, 51, 323);
      if (client.field_1755 != null) {
         var8 = false;
         var7 = false;
         var6 = false;
      }

      if (var6 && !down1) {
         press((byte)0, var3);
      }

      if (var7 && !down2) {
         press((byte)1, var3);
      }

      if (var8 && !down3) {
         press((byte)2, var3);
      }

      down1 = var6;
      down2 = var7;
      down3 = var8;
      By var9 = Bz.level(level);

      for (int var10 = 0; var10 < 6; var10++) {
         if (!decided[var10] && var3 > Bz.throwMs(level, var10) + var9.afterMs()) {
            decide(var10, (byte)-1, (byte)2);
         }
      }

      sounds(client, var3);
   }

   private static void press(byte sign, int now) {
      int var2 = ny.phase(level, now).round();
      if (!decided[var2]) {
         if (now >= Bz.roundStart(level, var2) - Bz.level(level).beatMs() / 2) {
            pressMs[var2] = now;
            decide(var2, sign, Bz.grade(level, var2, now));
         }
      }
   }

   private static class_1799 icon(byte sign) {
      return switch (sign) {
         case 1 -> new class_1799(class_1802.field_8868);
         case 2 -> new class_1799(class_1802.field_8407);
         default -> new class_1799(class_1802.field_20412);
      };
   }

   private static boolean pressed(long window, int key, int pad) {
      return class_3675.method_15987(window, key) || class_3675.method_15987(window, pad);
   }

   public static GameDifficulty level() {
      return level;
   }

   private static void drawResult(class_332 ctx, class_327 font, GirlEntity g, int w, int h) {
      byte var5 = Fb.result(g);

      String var6 = switch (var5) {
         case 1 -> "win";
         default -> "lose";
         case 3 -> "quit";
         case 4 -> "flawless";
         case 5 -> "draw";
      };
      int var7 = var5 == 2 ? -24673 : (var5 != 3 && var5 != 5 ? -8080 : -2039584);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(w / 2.0F, h / 2.0F - 36.0F, 0.0F);
      ctx.method_51448().method_22905(2.2F, 2.2F, 1.0F);
      ctx.method_27534(
         font,
         class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.hand_rps_ui.result.">(var6)),
         0,
         0,
         var7
      );
      ctx.method_51448().method_22909();
      if (var5 != 3 && girlId == g.method_5628()) {
         ctx.method_27534(font, class_2561.method_43469("bonfie.hand_rps_ui.final", new Object[]{wins, losses, draws}), w / 2, h / 2 - 8, -1);
      }
   }

   public static float heldScale(float ms) {
      nx var1 = ny.phase(level, ms);
      float var2 = class_3532.method_15363((ms - pressAt(var1.round())) / 90.0F, 0.0F, 1.0F);
      return ny.open(var1.thrown()) * var2;
   }

   public static class_1799 girlHeldItem(GirlEntity girl, float delta) {
      if (Fb.game(girl) == 1 && Fb.phase(girl) == 2) {
         String var2 = zn.minigame(girl.girlAssetId(), girl.rigId());
         if (ny.hasFingers(var2)) {
            return class_1799.field_8037;
         } else {
            float var3 = Fb.elapsedMs(girl, delta);
            nx var4 = ny.phase(Fb.level(girl), var3);
            if (ny.open(var4.thrown()) <= 0.3F) {
               return class_1799.field_8037;
            } else {
               byte[] var5 = Bz.girlSigns(girl.getPattySeed());
               int var6 = var4.round();
               return var6 >= 0 && var6 < var5.length ? icon(var5[var6]) : class_1799.field_8037;
            }
         }
      } else {
         return class_1799.field_8037;
      }
   }

   public static void reset(GirlEntity g) {
      girlId = g.method_5628();
      seed = g.getPattySeed();
      start = g.getPattyStart();
      level = Fb.level(g);
      her = Bz.girlSigns(seed);
      Arrays.fill(signs, (byte)-1);
      Arrays.fill(pressMs, -1);
      Arrays.fill(grades, (byte)-1);
      Arrays.fill(outcomes, (byte)-1);
      Arrays.fill(decided, false);
      Arrays.fill(sounded, false);
      shakesSounded = 0;
      draws = 0;
      losses = 0;
      wins = 0;
      down3 = true;
      down2 = true;
      down1 = true;
   }

   private static void sounds(class_310 client, int now) {
      int var2 = Bz.level(level).beatMs();

      while (shakesSounded < 24) {
         int var3 = shakesSounded / 4;
         int var4 = shakesSounded % 4;
         int var5 = Bz.roundStart(level, var3) + var4 * var2;
         if (var5 > now) {
            break;
         }

         shakesSounded++;
         if (now - var5 <= 250) {
            if (var4 < 3) {
               play(client, (class_3414)class_3417.field_15204.comp_349(), 0.7F, 1.0F + var4 * 0.08F);
            } else {
               play(client, (class_3414)class_3417.field_14708.comp_349(), 0.8F, 1.1F);
            }
         }
      }

      for (int var6 = 0; var6 < 6; var6++) {
         if (!sounded[var6] && decided[var6]) {
            int var7 = Math.max(Bz.throwMs(level, var6) + 120, pressMs[var6] + 60);
            if (now >= var7) {
               sounded[var6] = true;
               switch (outcomes[var6]) {
                  case 1:
                     play(client, class_3417.field_14627, 0.6F, 1.2F);
                     break;
                  case 2:
                     play(client, (class_3414)class_3417.field_14624.comp_349(), 0.8F, 0.7F);
                     break;
                  default:
                     play(client, (class_3414)class_3417.field_14725.comp_349(), 0.6F, 0.9F);
               }
            }
         }
      }
   }

   private nw() {
   }

   public static void hud(class_332 ctx, GirlEntity g, float delta) {
      class_310 var3 = class_310.method_1551();
      class_327 var4 = var3.field_1772;
      int var5 = ctx.method_51421();
      int var6 = ctx.method_51443();
      byte var7 = Fb.phase(g);
      if (var7 == 1) {
         ctx.method_27534(var4, class_2561.method_43469("bonfie.hand_rps_ui.coming", new Object[]{g.method_5476()}), var5 / 2, var6 - 72, -1519361);
      } else if (var7 == 3) {
         drawResult(ctx, var4, g, var5, var6);
      } else {
         int var8 = (int)Fb.elapsedMs(g, delta);
         nx var9 = ny.phase(level, var8);
         int var10 = var9.round();
         int var11 = Bz.level(level).beatMs();
         int var12 = Bz.throwMs(level, var10);
         ctx.method_27534(
            var4,
            class_2561.method_43469("bonfie.hand_rps_ui.round", new Object[]{var10 + 1, 6, class_2561.method_43471(level.getNameKey())}),
            var5 / 2,
            18,
            -1
         );
         ctx.method_27534(var4, class_2561.method_43469("bonfie.hand_rps_ui.score", new Object[]{wins, losses, draws}), var5 / 2, 30, -6496);
         float var13 = var8 - Bz.roundStart(level, var10);
         int var14 = (int)Math.floor(var13 / var11 + 0.25F);
         if (var14 >= 0 && var14 <= 3 && var8 < var12 + 450) {
            float var15 = var13 - var14 * var11;
            float var16 = 2.2F + 0.6F * Math.max(0.0F, 1.0F - Math.max(0.0F, var15) / 120.0F);
            ctx.method_51448().method_22903();
            ctx.method_51448().method_46416(var5 / 2.0F, var6 / 2.0F - 52.0F, 0.0F);
            ctx.method_51448().method_22905(var16, var16, 1.0F);
            ctx.method_27534(var4, class_2561.method_43471(var14 + ""), 0, 0, var14 == 3 ? -8080 : -6414);
            ctx.method_51448().method_22909();
         }

         if (decided[var10] && var8 >= Math.max(var12, pressMs[var10]) && var8 < var12 + 1400 + 200) {
            int var28 = var6 / 2 - 20;
            class_5250 var30 = class_2561.method_43471("bonfie.hand_rps_ui.you");
            class_5250 var17 = class_2561.method_43469("bonfie.hand_rps_ui.her", new Object[]{g.method_5476()});
            ctx.method_27535(var4, var30, var5 / 2 - 70 - var4.method_27525(var30) / 2, var28 - 12, -1);
            ctx.method_27535(var4, var17, var5 / 2 + 70 - var4.method_27525(var17) / 2, var28 - 12, -1);
            if (signs[var10] >= 0) {
               ctx.method_51427(icon(signs[var10]), var5 / 2 - 78, var28);
            } else {
               ctx.method_27534(var4, class_2561.method_43470("—"), var5 / 2 - 70, var28 + 4, -4473925);
            }

            ctx.method_27534(var4, class_2561.method_43470("vs"), var5 / 2, var28 + 4, -3355444);
            ctx.method_51427(icon(her[var10]), var5 / 2 + 62, var28);

            String var18 = switch (grades[var10]) {
               case 1 -> "grade.early";
               case 2 -> "grade.late";
               default -> outcomes[var10] == 1 ? "outcome.win" : (outcomes[var10] == 2 ? "outcome.lose" : "outcome.draw");
            };
            int var19 = outcomes[var10] == 1 ? -6488164 : (outcomes[var10] == 2 ? -28785 : -8080);
            ctx.method_51448().method_22903();
            ctx.method_51448().method_46416(var5 / 2.0F, var28 + 26, 0.0F);
            ctx.method_51448().method_22905(1.6F, 1.6F, 1.0F);
            ctx.method_27534(
               var4,
               class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.hand_rps_ui.">(var18)),
               0,
               0,
               var19
            );
            ctx.method_51448().method_22909();
         }

         boolean var29 = !decided[var10] && Bz.windowOpen(level, var10, var8);
         byte var31 = 44;
         byte var32 = 10;
         int var33 = var31 * 3 + var32 * 2;
         int var34 = var5 / 2 - var33 / 2;
         int var20 = var6 - 92;
         String[] var21 = new String[]{"sign.rock", "sign.scissors", "sign.paper"};

         for (int var22 = 0; var22 < 3; var22++) {
            int var23 = var34 + var22 * (var31 + var32);
            boolean var24 = decided[var10] && signs[var10] == var22;
            int var25 = var24 ? -1059016640 : (var29 ? -1607442384 : -2013265920);
            ctx.method_25294(var23, var20, var23 + var31, var20 + 34, var25);
            if (var29) {
               ctx.method_25294(var23, var20, var23 + var31, var20 + 1, -6488164);
               ctx.method_25294(var23, var20 + 33, var23 + var31, var20 + 34, -6488164);
            }

            ctx.method_51427(icon((byte)var22), var23 + var31 / 2 - 8, var20 + 3);
            ctx.method_27534(var4, class_2561.method_43470(String.valueOf(var22 + 1)), var23 + 6, var20 + 3, -8080);
            class_5250 var26 = class_2561.method_43471(
               StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.hand_rps_ui.">(var21[var22])
            );
            float var27 = Math.min(1.0F, (var31 - 2.0F) / Math.max(1, var4.method_27525(var26)));
            ctx.method_51448().method_22903();
            ctx.method_51448().method_46416(var23 + var31 / 2.0F, var20 + 23, 0.0F);
            ctx.method_51448().method_22905(var27, var27, 1.0F);
            ctx.method_27534(var4, var26, 0, 0, -1);
            ctx.method_51448().method_22909();
         }

         class_5250 var35 = class_2561.method_43469("bonfie.hand_rps_ui.hint", new Object[]{var3.field_1690.field_1832.method_16007()});
         ctx.method_27534(var4, var35, var5 / 2, var20 + 40, -4210753);
      }
   }

   public static byte playerSign(int round) {
      return round >= 0 && round < signs.length ? signs[round] : -1;
   }

   public static void init() {
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)client -> {
         GirlEntity var1 = ok.girl();
         if (var1 != null && Fb.game(var1) == 1 && Fb.playing(var1)) {
            for (int var2 = 0; var2 < 3; var2++) {
               while (client.field_1690.field_1852[var2].method_1436()) {
               }
            }
         }
      });
   }

   public static int pressAt(int round) {
      return round >= 0 && round < pressMs.length ? pressMs[round] : -1;
   }
}
