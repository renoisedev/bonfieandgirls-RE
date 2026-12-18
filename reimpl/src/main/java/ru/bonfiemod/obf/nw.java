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
import net.minecraft.class_1113;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.By;
import ru.bonfiemod.obf.Bz;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.Fb;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.nx;
import ru.bonfiemod.obf.ny;
import ru.bonfiemod.obf.ok;
import ru.bonfiemod.obf.zn;

public final class nw {
   static final byte[] signs = new byte[6];
   static final boolean[] sounded = new boolean[6];
   static int wins;
   static byte[] her = new byte[6];
   static final boolean[] decided = new boolean[6];
   static final int[] pressMs = new int[6];
   static int start;
   static boolean down3;
   static int draws;
   static int shakesSounded;
   static int losses;
   static boolean down2;
   static int girlId = -1;
   static GameDifficulty level = GameDifficulty.NORMAL;
   static final byte[] outcomes = new byte[6];
   static boolean down1;
   static final byte[] grades = new byte[6];
   static int seed;

   public static boolean isCurrent(GirlEntity g) {
      return g.method_5628() == girlId && g.getPattySeed() == seed && g.getPattyStart() == start;
   }

   static void play(class_310 client, class_3414 sound, float volume, float pitch) {
      client.method_1483().method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   public static class_1799 heldItem(float ms) {
      nx var1 = ny.phase(level, ms);
      byte var2 = playerSign(var1.round());
      return var2 >= 0 && !(ms < pressAt(var1.round())) && !(ny.open(var1.thrown()) <= 0.02F) ? icon(var2) : class_1799.field_8037;
   }

   static void decide(int round, byte sign, byte grade) {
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

   static void press(byte sign, int now) {
      int var2 = ny.phase(level, now).round();
      if (!decided[var2]) {
         if (now >= Bz.roundStart(level, var2) - Bz.level(level).beatMs() / 2) {
            pressMs[var2] = now;
            decide(var2, sign, Bz.grade(level, var2, now));
         }
      }
   }

   static class_1799 icon(byte sign) {
      return switch (sign) {
         case 1 -> new class_1799(class_1802.field_8868);
         case 2 -> new class_1799(class_1802.field_8407);
         default -> new class_1799(class_1802.field_20412);
      };
   }

   static boolean pressed(long window, int key, int pad) {
      return class_3675.method_15987(window, key) || class_3675.method_15987(window, pad);
   }

   public static GameDifficulty level() {
      return level;
   }

   static void drawResult(class_332 ctx, class_327 font, GirlEntity g, int w, int h) {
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
         class_2561.method_43471("bonfie.hand_rps_ui.result." + (var6)),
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

   static void sounds(class_310 client, int now) {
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

   nw() {
   }

   public static void hud(class_332 class_3322, GirlEntity girlEntity, float f) {
        int n;
        class_310 class_3102 = class_310.method_1551();
        class_327 class_3272 = class_3102.field_1772;
        int n2 = class_3322.method_51421();
        int n3 = class_3322.method_51443();
        byte by = Fb.phase(girlEntity);
        if (by == 1) {
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43469((String)"bonfie.hand_rps_ui.coming", (Object[])new Object[]{girlEntity.method_5476()}), n2 / 2, n3 - 72, -1519361);
            return;
        }
        if (by == 3) {
            nw.drawResult(class_3322, class_3272, girlEntity, n2, n3);
            return;
        }
        int n4 = (int)Fb.elapsedMs(girlEntity, f);
        nx nx2 = ny.phase(level, n4);
        int n5 = nx2.round();
        int n6 = Bz.level(level).beatMs();
        int n7 = Bz.throwMs(level, n5);
        class_3322.method_27534(class_3272, (class_2561)class_2561.method_43469((String)"bonfie.hand_rps_ui.round", (Object[])new Object[]{n5 + 1, 6, class_2561.method_43471((String)level.getNameKey())}), n2 / 2, 18, -1);
        class_3322.method_27534(class_3272, (class_2561)class_2561.method_43469((String)"bonfie.hand_rps_ui.score", (Object[])new Object[]{wins, losses, draws}), n2 / 2, 30, -6496);
        float f2 = n4 - Bz.roundStart(level, n5);
        int n8 = (int)Math.floor(f2 / (float)n6 + 0.25f);
        if (n8 >= 0 && n8 <= 3 && n4 < n7 + 450) {
            float f3 = f2 - (float)(n8 * n6);
            float f4 = 2.2f + 0.6f * Math.max(0.0f, 1.0f - Math.max(0.0f, f3) / 120.0f);
            class_3322.method_51448().method_22903();
            class_3322.method_51448().method_46416((float)n2 / 2.0f, (float)n3 / 2.0f - 52.0f, 0.0f);
            class_3322.method_51448().method_22905(f4, f4, 1.0f);
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43471((String)((Object)("bonfie.hand_rps_ui.count." + ((int)n8)))), 0, 0, n8 == 3 ? -8080 : -6414);
            class_3322.method_51448().method_22909();
        }
        if (decided[n5] && n4 >= Math.max(n7, pressMs[n5]) && n4 < n7 + 1400 + 200) {
            String string;
            int n9 = n3 / 2 - 20;
            class_5250 class_52502 = class_2561.method_43471((String)"bonfie.hand_rps_ui.you");
            class_5250 class_52503 = class_2561.method_43469((String)"bonfie.hand_rps_ui.her", (Object[])new Object[]{girlEntity.method_5476()});
            class_3322.method_27535(class_3272, (class_2561)class_52502, n2 / 2 - 70 - class_3272.method_27525((class_5348)class_52502) / 2, n9 - 12, -1);
            class_3322.method_27535(class_3272, (class_2561)class_52503, n2 / 2 + 70 - class_3272.method_27525((class_5348)class_52503) / 2, n9 - 12, -1);
            if (signs[n5] >= 0) {
                class_3322.method_51427(nw.icon(signs[n5]), n2 / 2 - 78, n9);
            } else {
                class_3322.method_27534(class_3272, (class_2561)class_2561.method_43470((String)"\u2014"), n2 / 2 - 70, n9 + 4, -4473925);
            }
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43470((String)"vs"), n2 / 2, n9 + 4, -3355444);
            class_3322.method_51427(nw.icon(her[n5]), n2 / 2 + 62, n9);
            string = switch (grades[n5]) {
                case 1 -> "grade.early";
                case 2 -> "grade.late";
                default -> outcomes[n5] == 1 ? "outcome.win" : (outcomes[n5] == 2 ? "outcome.lose" : "outcome.draw");
            };
            n = outcomes[n5] == 1 ? -6488164 : (outcomes[n5] == 2 ? -28785 : -8080);
            class_3322.method_51448().method_22903();
            class_3322.method_51448().method_46416((float)n2 / 2.0f, (float)(n9 + 26), 0.0f);
            class_3322.method_51448().method_22905(1.6f, 1.6f, 1.0f);
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43471((String)((Object)("bonfie.hand_rps_ui." + ((String)string)))), 0, 0, n);
            class_3322.method_51448().method_22909();
        }
        boolean bl = !decided[n5] && Bz.windowOpen(level, n5, n4);
        int n10 = 44;
        int n11 = 10;
        int n12 = n10 * 3 + n11 * 2;
        n = n2 / 2 - n12 / 2;
        int n13 = n3 - 92;
        String[] stringArray = new String[]{"sign.rock", "sign.scissors", "sign.paper"};
        for (int i = 0; i < 3; ++i) {
            boolean bl2;
            int n14 = n + i * (n10 + n11);
            boolean bl3 = bl2 = decided[n5] && signs[n5] == i;
            int n15 = bl2 ? -1059016640 : (bl ? -1607442384 : -2013265920);
            class_3322.method_25294(n14, n13, n14 + n10, n13 + 34, n15);
            if (bl) {
                class_3322.method_25294(n14, n13, n14 + n10, n13 + 1, -6488164);
                class_3322.method_25294(n14, n13 + 33, n14 + n10, n13 + 34, -6488164);
            }
            class_3322.method_51427(nw.icon((byte)i), n14 + n10 / 2 - 8, n13 + 3);
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43470((String)String.valueOf(i + 1)), n14 + 6, n13 + 3, -8080);
            class_5250 class_52504 = class_2561.method_43471((String)((Object)("bonfie.hand_rps_ui." + ((String)stringArray[i]))));
            float f5 = Math.min(1.0f, ((float)n10 - 2.0f) / (float)Math.max(1, class_3272.method_27525((class_5348)class_52504)));
            class_3322.method_51448().method_22903();
            class_3322.method_51448().method_46416((float)n14 + (float)n10 / 2.0f, (float)(n13 + 23), 0.0f);
            class_3322.method_51448().method_22905(f5, f5, 1.0f);
            class_3322.method_27534(class_3272, (class_2561)class_52504, 0, 0, -1);
            class_3322.method_51448().method_22909();
        }
        class_5250 class_52505 = class_2561.method_43469((String)"bonfie.hand_rps_ui.hint", (Object[])new Object[]{class_3102.field_1690.field_1832.method_16007()});
        class_3322.method_27534(class_3272, (class_2561)class_52505, n2 / 2, n13 + 40, -4210753);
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
