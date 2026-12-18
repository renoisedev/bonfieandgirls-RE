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

public final class ok {
   private static boolean downL;
   private static byte shownGrade = -1;
   private static int pendingAt;
   private static class_744 frozenOver;
   private static boolean downR;
   private static boolean active;
   private static boolean[] sounded = new boolean[0];
   private static int pending = -1;
   private static int seed;
   private static int start;
   private static int best;
   private static int hits;
   private static long shownAt;
   private static int[] pressL = new int[0];
   private static List<Fg> beats = List.of();
   private static boolean[] decided = new boolean[0];
   private static int combo;
   private static GameDifficulty level = GameDifficulty.NORMAL;
   private static byte[] grades = new byte[0];
   private static int girlId = -1;
   private static int perfects;
   private static int[] pressR = new int[0];

   private static void decide(int i, byte grade) {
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

   private static void press(boolean left, int now) {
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

   private static void play(class_310 client, class_3414 sound, float volume, float pitch) {
      client.method_1483().method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   private static void reset(GirlEntity g) {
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

   private static void frame(class_310 client, float delta) {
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

   private ok() {
   }

   private static void settle(int now) {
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

   private static void tick(class_310 client) {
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

   private static void drawResult(class_332 ctx, class_327 font, GirlEntity g, int w, int h) {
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
         class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.pattycake_ui.result.">(var6)),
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

   private static void sounds(class_310 client, int now) {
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

   private static boolean key(long window, class_304 binding) {
      class_306 var3 = KeyBindingHelper.getBoundKeyOf(binding);
      return var3.method_1442() == class_307.field_1668 && var3.method_1444() > 0 && class_3675.method_15987(window, var3.method_1444());
   }

   private static void hud(class_332 ctx, float delta) {
      class_310 var2 = class_310.method_1551();
      GirlEntity var3 = girl();
      if (var3 != null && !var2.field_1690.field_1842) {
         if (Fb.game(var3) == 1) {
            nw.hud(ctx, var3, delta);
         } else {
            class_327 var4 = var2.field_1772;
            int var5 = ctx.method_51421();
            int var6 = ctx.method_51443();
            byte var7 = Fb.phase(var3);
            if (var7 == 1) {
               ctx.method_27534(var4, class_2561.method_43469("bonfie.pattycake_ui.coming", new Object[]{var3.method_5476()}), var5 / 2, var6 - 72, -1519361);
            } else if (var7 == 3) {
               drawResult(ctx, var4, var3, var5, var6);
            } else if (!beats.isEmpty()) {
               int var8 = (int)ms(var3, delta);
               Fh var9 = Fi.level(level);
               short var10 = 260;
               int var11 = var5 / 2 - var10 / 2;
               int var12 = var6 - 84;
               byte var13 = 26;
               int var14 = var11 + 46;
               ctx.method_25294(var11, var12, var11 + var10, var12 + var13, -2013265920);
               ctx.method_25294(var14 - 1, var12 - 3, var14 + 1, var12 + var13 + 3, -8054);
               float var15 = 0.11F;
               String var16 = keyName(var2.field_1690.field_1913, "A");
               String var17 = keyName(var2.field_1690.field_1849, "D");

               for (int var18 = 0; var18 < beats.size(); var18++) {
                  Fg var19 = beats.get(var18);
                  float var20 = var14 + (var19.ms() - var8) * var15;
                  if (!(var20 < var11 - 20) && !(var20 > var11 + var10 + 20)) {
                     int var21 = var12 + var13 / 2;
                     if (!var19.partner()) {
                        ctx.method_25294((int)var20 - 2, var21 - 2, (int)var20 + 2, var21 + 2, -1426063361);
                     } else {
                        String var22 = switch (var19.type()) {
                           case 1 -> var16;
                           case 2 -> var17;
                           default -> var16 + var17;
                        };

                        int var23 = switch (var19.type()) {
                           case 1 -> -32840;
                           case 2 -> -8398593;
                           default -> -14262;
                        };
                        if (decided[var18]) {
                           var23 = Fi.hit(grades[var18]) ? 1616969600 : 1627344976;
                        }

                        int var24 = Math.max(16, var4.method_1727(var22) + 8);
                        int var25 = (int)var20 - var24 / 2;
                        ctx.method_25294(var25, var21 - 9, var25 + var24, var21 + 9, var23);
                        ctx.method_27534(var4, class_2561.method_43470(var22), (int)var20, var21 - 4, -1);
                     }
                  }
               }

               int var26 = 0;

               for (Fg var30 : beats) {
                  if (!var30.partner() && var30.ms() <= var8) {
                     var26++;
                  } else if (var30.partner()) {
                     break;
                  }
               }

               if (var26 < 4 && var8 >= 1200 - var9.countMs()) {
                  int var28 = class_3532.method_15340(var26, 0, 3);
                  ctx.method_51448().method_22903();
                  ctx.method_51448().method_46416(var5 / 2.0F, var6 / 2.0F - 40.0F, 0.0F);
                  ctx.method_51448().method_22905(2.5F, 2.5F, 1.0F);
                  ctx.method_27534(var4, class_2561.method_43471(var28 + ""), 0, 0, -6414);
                  ctx.method_51448().method_22909();
               }

               float var29 = (float)(System.nanoTime() - shownAt) / 1.0E9F;
               if (shownGrade >= 0 && var29 < 0.7F) {
                  int var31 = (int)(255.0F * class_3532.method_15363(1.0F - (var29 - 0.4F) / 0.3F, 0.0F, 1.0F));

                  int var33 = switch (shownGrade) {
                     case 1 -> 10289052;
                     case 2 -> 16769136;
                     default -> 16744576;
                  };
                  float var35 = 1.6F + 0.4F * Math.max(0.0F, 1.0F - var29 * 6.0F);
                  ctx.method_51448().method_22903();
                  ctx.method_51448().method_46416(var5 / 2.0F, var12 - 26, 0.0F);
                  ctx.method_51448().method_22905(var35, var35, 1.0F);
                  ctx.method_27534(var4, class_2561.method_43471(shownGrade + ""), 0, 0, Math.max(var31, 8) << 24 | var33);
                  ctx.method_51448().method_22909();
               }

               int var32 = Fi.partners(beats);
               int var34 = 0;

               for (int var36 = 0; var36 < beats.size(); var36++) {
                  if (beats.get(var36).partner() && decided[var36]) {
                     var34++;
                  }
               }

               ctx.method_27535(var4, class_2561.method_43469("bonfie.pattycake_ui.combo", new Object[]{combo}), var11, var12 - 12, -1);
               class_5250 var37 = class_2561.method_43469(
                  "bonfie.pattycake_ui.progress", new Object[]{hits, var34, var32, class_2561.method_43471(level.getNameKey())}
               );
               ctx.method_27535(var4, var37, var11 + var10 - var4.method_27525(var37), var12 - 12, -2565928);
               class_5250 var38 = class_2561.method_43469("bonfie.pattycake_ui.hint", new Object[]{var16, var17, var2.field_1690.field_1832.method_16007()});
               ctx.method_27534(var4, var38, var5 / 2, var12 + var13 + 6, -4210753);
            }
         }
      }
   }

   private static String keyName(class_304 binding, String fallback) {
      String var2 = binding.method_16007().getString();
      return var2.isEmpty() ? fallback : (var2.length() > 6 ? fallback : var2.toUpperCase(Locale.ROOT));
   }

   private static void release(class_746 player) {
      if (player != null && player.field_3913 instanceof oj var1) {
         player.field_3913 = var1.inner;
      }

      frozenOver = null;
      active = false;
      girlId = -1;
      seed = 0;
   }
}
