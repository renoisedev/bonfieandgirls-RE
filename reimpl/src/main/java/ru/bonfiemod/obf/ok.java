package ru.bonfiemod.obf;

import io.netty.buffer.Unpooled;
import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.Start;
import net.minecraft.class_1109;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_5250;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import ru.bonfiemod.minigame.GameDifficulty;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_5348;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.Fb;
import ru.bonfiemod.obf.Fg;
import ru.bonfiemod.obf.Fh;
import ru.bonfiemod.obf.Fi;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.nw;
import ru.bonfiemod.obf.oj;

public final class ok {
   static boolean downL;
   static byte shownGrade = -1;
   static int pendingAt;
   static class_744 frozenOver;
   static boolean downR;
   static boolean active;
   static boolean[] sounded = new boolean[0];
   static int pending = -1;
   static int seed;
   static int start;
   static int best;
   static int hits;
   static long shownAt;
   static int[] pressL = new int[0];
   static List<Fg> beats = List.of();
   static boolean[] decided = new boolean[0];
   static int combo;
   static GameDifficulty level = GameDifficulty.NORMAL;
   static byte[] grades = new byte[0];
   static int girlId = -1;
   static int perfects;
   static int[] pressR = new int[0];

   static void decide(int i, byte grade) {
      if (!decided[i]) {
         decided[i] = true;
         grades[i] = grade;
         if (Fi.hit(grade)) {
            hits++;
            if (grade == 2) {
               perfects++;
            }

            best = Math.max(best, ++combo);
         } else {
            combo = 0;
         }

         shownGrade = grade;
         shownAt = System.nanoTime();
         class_2540 var2 = new class_2540(Unpooled.buffer());
         var2.method_10804(i);
         var2.writeByte(grade);
         ClientPlayNetworking.send(Ev.PATTY_JUDGE, var2);
      }
   }

   static void press(boolean left, int now) {
      Fh var2 = Fi.level(level);

      for (int var3 = 0; var3 < beats.size(); var3++) {
         Fg var4 = beats.get(var3);
         if (var4.partner() && !decided[var3] && var4.ms() + var2.goodMs() >= now) {
            if (now < var4.ms() - 2 * var2.goodMs()) {
               return;
            }

            if (left && pressL[var3] < 0) {
               pressL[var3] = now;
            }

            if (!left && pressR[var3] < 0) {
               pressR[var3] = now;
            }

            if (now < var4.ms() - var2.goodMs()) {
               decide(var3, (byte)4);
               return;
            }

            if (pending != var3) {
               pending = var3;
               pendingAt = now;
            }

            return;
         }
      }
   }

   public static boolean isMine(GirlEntity g) {
      return active && g.method_5628() == girlId;
   }

   static void play(class_310 client, class_3414 sound, float volume, float pitch) {
      client.method_1483().method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   static void reset(GirlEntity g) {
      girlId = g.method_5628();
      seed = g.getPattySeed();
      start = g.getPattyStart();
      level = Fb.level(g);
      beats = Fi.build(seed, level);
      int var1 = beats.size();
      grades = new byte[var1];
      decided = new boolean[var1];
      sounded = new boolean[var1];
      pressL = new int[var1];
      pressR = new int[var1];
      Arrays.fill(pressL, -1);
      Arrays.fill(pressR, -1);
      pending = -1;
      perfects = 0;
      hits = 0;
      best = 0;
      combo = 0;
      shownGrade = -1;
      downR = true;
      downL = true;
   }

   public static int[] pressesLeft() {
      return pressL;
   }

   static void frame(class_310 client, float delta) {
      GirlEntity var2 = girl();
      if (var2 != null && client.field_1724 != null && Fb.phase(var2) == 2) {
         if (Fb.game(var2) == 1) {
            nw.frame(client, var2, delta);
         } else if (!beats.isEmpty()) {
            int var3 = (int)ms(var2, delta);
            long var4 = client.method_22683().method_4490();
            boolean var6 = key(var4, client.field_1690.field_1913) || class_3675.method_15987(var4, 263);
            boolean var7 = key(var4, client.field_1690.field_1849) || class_3675.method_15987(var4, 262);
            if (client.field_1755 != null) {
               var6 = false;
               var7 = false;
            }

            if (var6 && !downL) {
               press(true, var3);
            }

            if (var7 && !downR) {
               press(false, var3);
            }

            downL = var6;
            downR = var7;
            settle(var3);
            sounds(client, var3);
         }
      }
   }

   public static GameDifficulty level() {
      return level;
   }

   public static int[] arrivals(boolean hisLeft) {
      int[] var1 = hisLeft ? pressL : pressR;
      int[] var2 = new int[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         boolean var4 = var3 < decided.length && decided[var3] && Fi.hit(grades[var3]);
         var2[var3] = var4 && var1[var3] >= 0 ? var1[var3] + 80 : -1;
      }

      return var2;
   }

   ok() {
   }

   static void settle(int now) {
      Fh var1 = Fi.level(level);
      if (pending >= 0 && !decided[pending]) {
         Fg var2 = beats.get(pending);
         boolean var3 = pressL[pending] >= 0;
         boolean var4 = pressR[pending] >= 0;
         if (var3 && var4 || now - pendingAt >= 110) {
            byte var5;
            if (var2.type() == 3) {
               var5 = var3 && var4 ? Fi.grade((pressL[pending] + pressR[pending]) / 2 - var2.ms(), level) : 3;
            } else if (var3 && var4) {
               var5 = 3;
            } else if (var2.type() == 1 ? var3 : var4) {
               var5 = Fi.grade((var3 ? pressL[pending] : pressR[pending]) - var2.ms(), level);
            } else {
               var5 = 3;
            }

            decide(pending, var5);
            pending = -1;
         }
      } else {
         pending = -1;
      }

      for (int var6 = 0; var6 < beats.size(); var6++) {
         Fg var7 = beats.get(var6);
         if (var7.partner() && !decided[var6] && var6 != pending && now > var7.ms() + var1.goodMs()) {
            decide(var6, (byte)0);
         }
      }
   }

   public static List<Fg> beats() {
      return beats;
   }

   static void tick(class_310 client) {
      class_746 var1 = client.field_1724;
      GirlEntity var2 = var1 == null ? null : Fb.partner(var1);
      if (var2 != null && Fb.active(var2)) {
         if (var2.method_5628() != girlId || var2.getPattySeed() != seed || Fb.phase(var2) == 2 && var2.getPattyStart() != start) {
            if (Fb.phase(var2) == 2) {
               if (Fb.game(var2) == 1) {
                  reset(var2);
                  beats = List.of();
                  nw.reset(var2);
               } else {
                  reset(var2);
               }
            } else {
               girlId = var2.method_5628();
            }
         }

         active = true;
         if (!(var1.field_3913 instanceof oj)) {
            frozenOver = var1.field_3913;
            var1.field_3913 = new oj(var1.field_3913);
         }
      } else {
         release(var1);
      }
   }

   public static int[] pressesRight() {
      return pressR;
   }

   static void drawResult(class_332 ctx, class_327 font, GirlEntity g, int w, int h) {
      byte var5 = Fb.result(g);

      String var6 = switch (var5) {
         case 1 -> "win";
         default -> "lose";
         case 3 -> "quit";
         case 4 -> "flawless";
      };
      int var7 = var5 == 2 ? -24673 : (var5 == 3 ? -3092272 : -8080);
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(w / 2.0F, h / 2.0F - 36.0F, 0.0F);
      ctx.method_51448().method_22905(2.2F, 2.2F, 1.0F);
      ctx.method_27534(
         font,
         class_2561.method_43471("bonfie.pattycake_ui.result." + (var6)),
         0,
         0,
         var7
      );
      ctx.method_51448().method_22909();
      if (var5 != 3 && !beats.isEmpty()) {
         ctx.method_27534(
            font, class_2561.method_43469("bonfie.pattycake_ui.score", new Object[]{hits, Fi.partners(beats), perfects, best}), w / 2, h / 2 - 8, -1
         );
      }
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(ok::tick);
      nw.init();
      WorldRenderEvents.START.register((Start)context -> frame(class_310.method_1551(), context.tickDelta()));
      HudRenderCallback.EVENT.register(ok::hud);
   }

   public static GirlEntity girl() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 != null && girlId >= 0) {
         return var0.field_1687.method_8469(girlId) instanceof GirlEntity var1 && Fb.active(var1) ? var1 : null;
      } else {
         return null;
      }
   }

   public static float ms(GirlEntity g, float delta) {
      return Fb.elapsedMs(g, delta);
   }

   static void sounds(class_310 client, int now) {
      for (int var2 = 0; var2 < beats.size(); var2++) {
         if (!sounded[var2]) {
            Fg var3 = beats.get(var2);
            if (var3.ms() > now) {
               break;
            }

            if (!var3.partner()) {
               sounded[var2] = true;
               play(client, Hn.PATTY_SELF, 0.55F, 0.95F + var2 % 3 * 0.04F);
            } else if (decided[var2]) {
               if (Fi.hit(grades[var2])) {
                  int var4 = Math.max(pressL[var2], pressR[var2]) + 80;
                  if (now >= Math.max(var3.ms(), var4)) {
                     sounded[var2] = true;
                     play(client, Hn.PATTY_CLAP, grades[var2] == 2 ? 1.0F : 0.8F, 0.96F + var2 % 4 * 0.03F);
                  }
               } else {
                  sounded[var2] = true;
                  play(client, Hn.PATTY_WHIFF, 0.6F, 1.0F);
               }
            }
         }
      }
   }

   static boolean key(long window, class_304 binding) {
      class_306 var3 = KeyBindingHelper.getBoundKeyOf(binding);
      return var3.method_1442() == class_307.field_1668 && var3.method_1444() > 0 && class_3675.method_15987(window, var3.method_1444());
   }

   static void hud(class_332 class_3322, float f) {
        int n;
        int n2;
        class_310 class_3102 = class_310.method_1551();
        GirlEntity girlEntity = ok.girl();
        if (girlEntity == null || class_3102.field_1690.field_1842) {
            return;
        }
        if (Fb.game(girlEntity) == 1) {
            nw.hud(class_3322, girlEntity, f);
            return;
        }
        class_327 class_3272 = class_3102.field_1772;
        int n3 = class_3322.method_51421();
        int n4 = class_3322.method_51443();
        byte by = Fb.phase(girlEntity);
        if (by == 1) {
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43469((String)"bonfie.pattycake_ui.coming", (Object[])new Object[]{girlEntity.method_5476()}), n3 / 2, n4 - 72, -1519361);
            return;
        }
        if (by == 3) {
            ok.drawResult(class_3322, class_3272, girlEntity, n3, n4);
            return;
        }
        if (beats.isEmpty()) {
            return;
        }
        int n5 = (int)ok.ms(girlEntity, f);
        Fh fh = Fi.level(level);
        int n6 = 260;
        int n7 = n3 / 2 - n6 / 2;
        int n8 = n4 - 84;
        int n9 = 26;
        int n10 = n7 + 46;
        class_3322.method_25294(n7, n8, n7 + n6, n8 + n9, -2013265920);
        class_3322.method_25294(n10 - 1, n8 - 3, n10 + 1, n8 + n9 + 3, -8054);
        float f2 = 0.11f;
        String string = ok.keyName(class_3102.field_1690.field_1913, "A");
        String string2 = ok.keyName(class_3102.field_1690.field_1849, "D");
        for (n2 = 0; n2 < beats.size(); ++n2) {
            int n11;
            Fg fg = beats.get(n2);
            float f3 = (float)n10 + (float)(fg.ms() - n5) * f2;
            if (f3 < (float)(n7 - 20) || f3 > (float)(n7 + n6 + 20)) continue;
            n = n8 + n9 / 2;
            if (!fg.partner()) {
                class_3322.method_25294((int)f3 - 2, n - 2, (int)f3 + 2, n + 2, -1426063361);
                continue;
            }
            String string3 = switch (fg.type()) {
                case 1 -> string;
                case 2 -> string2;
                default -> (((String)string) + "+" + (string2));
            };
            n11 = switch (fg.type()) {
                case 1 -> -32840;
                case 2 -> -8398593;
                default -> -14262;
            };
            if (decided[n2]) {
                n11 = Fi.hit(grades[n2]) ? 1616969600 : 1627344976;
            }
            int n13 = Math.max(16, class_3272.method_1727(string3) + 8);
            int n14 = (int)f3 - n13 / 2;
            class_3322.method_25294(n14, n - 9, n14 + n13, n + 9, n11);
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43470((String)string3), (int)f3, n - 4, -1);
        }
        n2 = 0;
        for (Fg fg : beats) {
            if (!fg.partner() && fg.ms() <= n5) {
                ++n2;
                continue;
            }
            if (!fg.partner()) continue;
            break;
        }
        if (n2 < 4 && n5 >= 1200 - fh.countMs()) {
            int n15 = class_3532.method_15340((int)n2, (int)0, (int)3);
            class_3322.method_51448().method_22903();
            class_3322.method_51448().method_46416((float)n3 / 2.0f, (float)n4 / 2.0f - 40.0f, 0.0f);
            class_3322.method_51448().method_22905(2.5f, 2.5f, 1.0f);
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43471((String)((Object)("bonfie.pattycake_ui.count." + ((int)n15)))), 0, 0, -6414);
            class_3322.method_51448().method_22909();
        }
        float f4 = (float)(System.nanoTime() - shownAt) / 1.0E9f;
        if (shownGrade >= 0 && f4 < 0.7f) {
            int n16 = (int)(255.0f * class_3532.method_15363((float)(1.0f - (f4 - 0.4f) / 0.3f), (float)0.0f, (float)1.0f));
            n = switch (shownGrade) {
                case 2 -> 16769136;
                case 1 -> 0x9CFF9C;
                default -> 0xFF8080;
            };
            float f5 = 1.6f + 0.4f * Math.max(0.0f, 1.0f - f4 * 6.0f);
            class_3322.method_51448().method_22903();
            class_3322.method_51448().method_46416((float)n3 / 2.0f, (float)(n8 - 26), 0.0f);
            class_3322.method_51448().method_22905(f5, f5, 1.0f);
            class_3322.method_27534(class_3272, (class_2561)class_2561.method_43471((String)((Object)("bonfie.pattycake_ui.grade." + ((byte)shownGrade)))), 0, 0, Math.max(n16, 8) << 24 | n);
            class_3322.method_51448().method_22909();
        }
        int n17 = Fi.partners(beats);
        n = 0;
        for (int i = 0; i < beats.size(); ++i) {
            if (!beats.get(i).partner() || !decided[i]) continue;
            ++n;
        }
        class_3322.method_27535(class_3272, (class_2561)class_2561.method_43469((String)"bonfie.pattycake_ui.combo", (Object[])new Object[]{combo}), n7, n8 - 12, -1);
        class_5250 class_52502 = class_2561.method_43469((String)"bonfie.pattycake_ui.progress", (Object[])new Object[]{hits, n, n17, class_2561.method_43471((String)level.getNameKey())});
        class_3322.method_27535(class_3272, (class_2561)class_52502, n7 + n6 - class_3272.method_27525((class_5348)class_52502), n8 - 12, -2565928);
        class_5250 class_52503 = class_2561.method_43469((String)"bonfie.pattycake_ui.hint", (Object[])new Object[]{string, string2, class_3102.field_1690.field_1832.method_16007()});
        class_3322.method_27534(class_3272, (class_2561)class_52503, n3 / 2, n8 + n9 + 6, -4210753);
    }

   static String keyName(class_304 binding, String fallback) {
      String var2 = binding.method_16007().getString();
      return var2.isEmpty() ? fallback : (var2.length() > 6 ? fallback : var2.toUpperCase(Locale.ROOT));
   }

   static void release(class_746 player) {
      if (player != null && player.field_3913 instanceof oj var1) {
         player.field_3913 = var1.inner;
      }

      frozenOver = null;
      active = false;
      girlId = -1;
      seed = 0;
   }
}
