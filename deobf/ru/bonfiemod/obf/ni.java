package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1041;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_5498;
import net.minecraft.class_744;
import net.minecraft.class_7833;
import net.minecraft.class_8251;
import org.joml.Matrix4f;
import ru.bonfiemod.guitar.GuitarSong;
import ru.bonfiemod.minigame.GameDifficulty;

@Environment(EnvType.CLIENT)
public final class ni {
   private static final int COUNTDOWN_STEPS = 4;
   private static final double PAIR_FORWARD = 1.94;
   private static boolean[] used;
   private static int statsMisses;
   private static long startNanos;
   private static int maxCombo;
   private static final double PAIR_SIDE = 0.94;
   private static final int[] HOLDING = new int[]{-1, -1, -1, -1};
   private static int girlId;
   private static final int ARROW = 26;
   private static class_1113 music;
   private static int countdownLeftMs;
   private static int gradeAge;
   private static final ArrayList<nh> SPARKS = new ArrayList<>();
   private static final int SCENE_WAIT_TICKS = 40;
   private static final int[] COUNTDOWN_CUE_MS = new int[]{0, 500, 1000, 1470};
   private static float health = 0.5F;
   private static final int[] KEY_UP_TICKS = new int[4];
   private static boolean active;
   private static int countdownDurationMs;
   private static class_2561 countdownText;
   private static final class_2960 DUET_HEART = new class_2960("bonfie", "textures/gui/guitar/duet_heart.png");
   private static float shakeMag;
   private static final double CAMERA_EASE = 0.1;
   private static class_1113 countdownSound;
   private static int combo;
   private static Bg notes = GuitarSong.GASMIC.notes();
   private static final int LONG_INTRO_MS = 16000;
   private static int sceneWaitTicks;
   private static Bi playerStrike;
   private static int shakeTicks;
   private static int countdownShown = -1;
   private static final int GIRL_COLOR = -2080646;
   private static int lastAdvantageDirection;
   private static final int HOLD_RELEASE_TICKS = 4;
   private static final int FLASH_TICKS = 4;
   private static GuitarSong song = GuitarSong.GASMIC;
   private static int statsPerfects;
   private static dR camera;
   private static final int[] KEY_UP_AT_MS = new int[]{-1, -1, -1, -1};
   private static float shownHealth = health;
   private static final int[] FLASH = new int[4];
   private static int flashRgb = 16777215;
   private static final int INTRO_GIRL_MS = 5200;
   private static final int FINALE_MS = 4200;
   private static long finaleUntilNanos;
   private static final int LANE_STEP = 34;
   private static final int PLAYER_COLOR = -12328988;
   private static float flashAlpha;
   private static int outcome = -1;
   private static int cursor;
   private static GameDifficulty difficulty = GameDifficulty.NORMAL;
   private static final int INTRO_WIDE_MS = 2600;
   private static int lastGrade = -1;
   private static final int[] LANE_COLOR = new int[]{-4043777, -12596993, -11804597, -46244};
   private static final int DUET_HOLD_MS = 7000;
   private static int sceneId;
   private static int statsHits;
   private static boolean savedHudHidden;
   private static class_744 savedInput;
   private static class_5498 savedPerspective;
   private static final boolean[] KEY_DOWN = new boolean[4];

   private ni() {
   }

   private static void shake(int ticks, float mag) {
      if (ticks >= shakeTicks) {
         shakeTicks = ticks;
         shakeMag = mag;
      }
   }

   private static void drawJudge(class_332 ctx, class_310 client, int width, int height) {
      if (lastGrade >= 0 && gradeAge > 0 && outcome < 0) {
         String var4 = lastGrade == 0 ? "bonfie.guitar.judge.perfect" : (lastGrade == 1 ? "bonfie.guitar.judge.good" : "bonfie.guitar.judge.miss");
         int var5 = lastGrade == 0 ? -8054 : (lastGrade == 1 ? -7536700 : -38006);
         float var6 = class_3532.method_15363(gradeAge / 14.0F, 0.0F, 1.0F);
         float var7 = 1.35F + (1.0F - var6) * 0.25F;
         dQ.drawStyled(
            ctx, client.field_1772, class_2561.method_43471(var4).method_27692(class_124.field_1067), width * 0.72F, height * 0.52F, var7, var5, var6, true
         );
      }
   }

   private static void moveCamera(class_310 client, int now) {
      if (camera != null) {
         class_243 var2 = shotPosition(client, now);
         class_243 var3 = shotTarget(client, now);
         if (shakeTicks > 0) {
            double var4 = shakeMag * (shakeTicks / 6.0);
            var2 = var2.method_1031((Math.random() - 0.5) * var4, (Math.random() - 0.5) * var4 * 0.55, (Math.random() - 0.5) * var4);
         }

         class_243 var8 = camera.method_19538().method_1019(var2.method_1020(camera.method_19538()).method_1021(0.1));
         class_241 var5 = anglesTo(var8, var3);
         float var6 = class_3532.method_17821(0.2F, camera.method_36454(), var5.field_1343);
         float var7 = class_3532.method_16439(0.2F, camera.method_36455(), var5.field_1342);
         camera.moveTo(var8, var6, var7);
      }
   }

   private static void burstSparks(boolean tight) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_22683() != null) {
         int var2 = var1.method_22683().method_4486();
         int var3 = var1.method_22683().method_4502();
         int var4 = laneX(var2, true, 1) + 34;
         int var5 = receptorY(var3);
         int var6 = tight ? 10 : 16;

         for (int var7 = 0; var7 < var6 && SPARKS.size() < 48; var7++) {
            float var8 = (float)(Math.random() * Math.PI * 2.0);
            float var9 = tight ? 1.6F : 2.8F;
            SPARKS.add(
               new nh(var4, var5, (float)Math.cos(var8) * var9, (float)Math.sin(var8) * var9 - 1.2F, 14 + (int)(Math.random() * 8.0), LANE_COLOR[var7 & 3])
            );
         }
      }
   }

   private static void drawChordLinks(class_332 ctx, int width, int now, int fall, int line) {
      int var5 = 0;

      while (var5 < notes.size()) {
         int var6 = notes.timeMs[var5];
         int var7 = var5 + 1;

         while (var7 < notes.size() && notes.timeMs[var7] == var6) {
            var7++;
         }

         if (var7 - var5 > 1 && var6 >= now - 220 && var6 <= now + fall) {
            int var8 = Integer.MAX_VALUE;
            int var9 = Integer.MIN_VALUE;
            int var10 = 0;

            for (int var11 = var5; var11 < var7; var11++) {
               if (notes.isHead(var11) && notes.playersNote(var11) && !used[var11]) {
                  int var12 = laneX(width, true, notes.lane[var11]);
                  var8 = Math.min(var8, var12);
                  var9 = Math.max(var9, var12);
                  var10++;
               }
            }

            if (var10 > 1) {
               int var13 = noteY(var6, now, fallFor(var6), line);
               ctx.method_25294(var8, var13 - 4, var9, var13 + 4, 1712328728);
               ctx.method_25294(var8, var13 - 2, var9, var13 + 2, -12198);
               int var14 = (var8 + var9) / 2;
               ctx.method_25294(var14 - 3, var13 - 3, var14 + 3, var13 + 3, -1);
            }
         }

         var5 = var7;
      }
   }

   private static void onJudge(int grade, int chain) {
      lastGrade = grade;
      gradeAge = 18;
      combo = chain;
      if (chain > maxCombo) {
         maxCombo = chain;
      }

      if (grade == 0) {
         health = class_3532.method_15363(health + Bm.hitGain() * 1.4F, 0.0F, 1.0F);
         lastAdvantageDirection = 1;
         shake(3, 0.12F);
         flash(16775144, 0.28F);
         burstSparks(true);
      } else if (grade == 1) {
         health = class_3532.method_15363(health + Bm.hitGain(), 0.0F, 1.0F);
         lastAdvantageDirection = 1;
         shake(2, 0.06F);
         flash(13172735, 0.14F);
      } else {
         health = class_3532.method_15363(health - Bm.missLoss(difficulty), 0.0F, 1.0F);
         lastAdvantageDirection = -1;
         shake(6, 0.28F);
         flash(16728160, 0.32F);
      }

      if (chain > 0 && chain % 25 == 0) {
         shake(8, 0.22F);
         flash(16777215, 0.4F);
         burstSparks(false);
      }
   }

   private static void drawSparks(class_332 ctx) {
      for (nh var2 : SPARKS) {
         int var3 = Math.min(255, var2.life * 16);
         drawSparkle(ctx, Math.round(var2.x), Math.round(var2.y), 2, var3);
      }
   }

   private static void drawFlash(class_332 ctx, int width, int height) {
      if (!(flashAlpha < 0.02F)) {
         int var3 = Math.round(class_3532.method_15363(flashAlpha, 0.0F, 0.55F) * 255.0F);
         ctx.method_25294(0, 0, width, height, var3 << 24 | flashRgb & 16777215);
      }
   }

   private static void press(int lane, int now) {
      int var2 = closestPlayerNote(now, lane);
      if (var2 < 0) {
         int var4 = closestPlayerNote(now, -1);
         if (var4 >= 0) {
            used[var4] = true;
            sendHitPacket(~var4, false, now);
         }
      } else {
         used[var2] = true;
         recordPlayerStrike(var2, lane, now);
         if (notes.isHold(var2)) {
            HOLDING[lane] = var2;
         }

         class_310 var3 = class_310.method_1551();
         if (var3.field_1724 != null) {
            var3.field_1724.method_6104(class_1268.field_5808);
         }

         sendHitPacket(var2, false, now);
      }
   }

   private static int mixColor(int first, int second, float amount) {
      float var3 = class_3532.method_15363(amount, 0.0F, 1.0F);
      int var4 = Math.round((first >>> 24 & 0xFF) * (1.0F - var3) + (second >>> 24 & 0xFF) * var3);
      int var5 = Math.round((first >>> 16 & 0xFF) * (1.0F - var3) + (second >>> 16 & 0xFF) * var3);
      int var6 = Math.round((first >>> 8 & 0xFF) * (1.0F - var3) + (second >>> 8 & 0xFF) * var3);
      int var7 = Math.round((first & 0xFF) * (1.0F - var3) + (second & 0xFF) * var3);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   private static void drawUpArrow(class_332 ctx, int radius, int stemHalf, int tail, int color) {
      for (int var5 = 0; var5 <= radius; var5++) {
         int var6 = Math.max(1, var5);
         int var7 = -radius + var5;
         ctx.method_25294(-var6, var7, var6 + 1, var7 + 1, color);
      }

      ctx.method_25294(-stemHalf, -1, stemHalf + 1, tail, color);
   }

   private static int hitWindowMs() {
      return Bm.hitWindowMs(difficulty);
   }

   private static int laneX(int width, boolean player, int lane) {
      int var3 = player ? Math.round(width * 0.72F) : Math.round(width * 0.28F);
      return var3 + (lane - 2) * 34 + 17;
   }

   private static boolean stageComboActive(int now) {
      int[] var1 = song.comboTimes();
      int[] var2 = song.comboDurations();

      for (int var3 = 0; var3 < var1.length; var3++) {
         if (now >= var1[var3] && now < var1[var3] + var2[var3]) {
            return true;
         }
      }

      return false;
   }

   private static void tick(class_310 client) {
      if (active) {
         if (client.field_1724 != null && client.field_1687 != null) {
            boolean var1 = client.field_1687.method_8469(sceneId) != null;
            if (!var1) {
               if (++sceneWaitTicks >= 40) {
                  stop(client, false);
               }
            } else {
               sceneWaitTicks = 0;
               if (finaleUntilNanos > 0L && System.nanoTime() >= finaleUntilNanos) {
                  stop(client, false);
               } else {
                  for (int var2 = 0; var2 < 4; var2++) {
                     if (FLASH[var2] > 0) {
                        FLASH[var2]--;
                     }
                  }

                  if (gradeAge > 0) {
                     gradeAge--;
                  }

                  if (shakeTicks > 0) {
                     shakeTicks--;
                  }

                  flashAlpha *= 0.82F;
                  int var3 = songMs();
                  countdown(var3);
                  readKeys(client, var3);
                  dropMissed(var3);
                  expireHolds(var3);
                  tickSparks();
                  moveCamera(client, var3);
                  shownHealth = shownHealth + (health - shownHealth) * 0.25F;
               }
            }
         } else {
            stop(client, false);
         }
      }
   }

   private static void drawSongPlate(class_332 ctx, class_310 client, int width, int now) {
      if (outcome < 0) {
         int var4 = Math.max(150, Math.min(240, width / 3));
         int var5 = width / 2 - var4 / 2;
         int var6 = var5 + var4;
         byte var7 = 7;
         byte var8 = 31;
         ctx.method_25294(var5 - 2, var7 + 2, var6 + 2, var8 + 2, 1426063360);
         ctx.method_25294(var5, var7, var6, var8, -1207300840);
         ctx.method_25294(var5, var7, width / 2, var7 + 2, alphaColor(-2080646, 0.9F));
         ctx.method_25294(width / 2, var7, var6, var7 + 2, alphaColor(-12328988, 0.9F));
         class_5250 var9 = class_2561.method_43471(song.titleKey()).method_27661().method_27692(class_124.field_1067);
         int var10 = client.field_1772.method_27525(var9);
         float var11 = Math.min(1.0F, (float)(var4 - 18) / Math.max(1, var10));
         class_4587 var12 = ctx.method_51448();
         var12.method_22903();
         var12.method_46416(width / 2.0F, var7 + 6.0F, 0.0F);
         var12.method_22905(var11, var11, 1.0F);
         ctx.method_27535(client.field_1772, var9, -var10 / 2, 0, -594689);
         var12.method_22909();
         int var13 = var5 + 8;
         int var14 = var6 - 8;
         int var15 = var8 - 6;
         ctx.method_25294(var13, var15, var14, var15 + 3, -14408136);
         float var16 = class_3532.method_15363((float)now / Math.max(1, notes.songMs), 0.0F, 1.0F);
         int var17 = var13 + Math.round((var14 - var13) * var16);
         int var18 = (var13 + var14) / 2;
         ctx.method_25294(var13, var15, Math.min(var17, var18), var15 + 3, -2080646);
         if (var17 > var18) {
            ctx.method_25294(var18, var15, var17, var15 + 3, -12328988);
         }

         ctx.method_25294(var17 - 1, var15 - 1, var17 + 1, var15 + 4, -1);
      }
   }

   private static int countdownAt() {
      return Math.max(0, notes.startMs - 2350);
   }

   private static int alphaColor(int color, float opacity) {
      int var2 = color >>> 24;
      int var3 = Math.round(var2 * class_3532.method_15363(opacity, 0.0F, 1.0F));
      return var3 << 24 | color & 16777215;
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.GUITAR_BEGIN, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int var5 = buf.method_10816();
         int var6 = buf.method_10816();
         int var7 = buf.isReadable() ? buf.method_10816() : 0;
         client.execute(() -> begin(client, var4, var5, var6, var7));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.GUITAR_HEALTH, (client, handler, buf, sender) -> {
         float var4 = buf.readFloat();
         client.execute(() -> setHealth(var4));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.GUITAR_END, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         float var5 = buf.readFloat();
         int var6 = buf.method_10816();
         int var7 = buf.method_10816();
         int var8 = buf.method_10816();
         int var9 = buf.method_10816();
         client.execute(() -> finish(client, var4, var5, var6, var7, var8, var9));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.GUITAR_JUDGE, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int var5 = buf.method_10816();
         client.execute(() -> onJudge(var4, var5));
      });
      ClientTickEvents.END_CLIENT_TICK.register(ni::tick);
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)client -> {
         if (active) {
            cX.swallow(client, cX.laneKeys());
         }
      });
      WorldRenderEvents.END.register((End)context -> drawOverlay());
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> stop(client, false));
   }

   private static void drawCountdown(class_332 ctx, class_310 client, int width, int height) {
      if (countdownShown >= 0 && countdownLeftMs > 0 && countdownText != null) {
         float var4 = (float)countdownLeftMs / Math.max(1, countdownDurationMs);
         float var5 = 1.0F - var4;
         float var6 = Math.min(class_3532.method_15363(var5 * 5.0F, 0.0F, 1.0F), class_3532.method_15363(var4 * 3.0F, 0.0F, 1.0F));
         float var7 = (countdownShown == 3 ? 2.45F : 3.55F) - class_3532.method_15363(var5 * 0.22F, 0.0F, 0.22F);
         Object var8 = countdownShown == 2 ? class_2561.method_43470("< 1 >") : countdownText;
         dQ.drawStyled(ctx, client.field_1772, var8.method_27661().method_27692(class_124.field_1067), width / 2.0F, height * 0.29F, var7, -35393, var6, true);
      }
   }

   private static void drawArrow(class_332 ctx, int cx, int cy, int lane, int color, boolean filled) {
      float var6 = switch (lane) {
         case 0 -> -90.0F;
         case 1 -> 180.0F;
         default -> 0.0F;
         case 3 -> 90.0F;
      };
      class_4587 var7 = ctx.method_51448();
      var7.method_22903();
      var7.method_46416(cx, cy, 0.0F);
      var7.method_22907(class_7833.field_40718.rotationDegrees(var6));
      if (filled) {
         drawUpArrow(ctx, 15, 7, 15, alphaColor(color, 0.15F));
         drawUpArrow(ctx, 13, 5, 13, -435548904);
         drawUpArrow(ctx, 11, 3, 10, color);
         int var8 = mixColor(color, -1, 0.72F);

         for (int var9 = 2; var9 < 9; var9++) {
            ctx.method_25294(-var9 + 2, -11 + var9, var9, -10 + var9, alphaColor(var8, 0.7F));
         }

         ctx.method_25294(-1, 0, 1, 9, alphaColor(var8, 0.76F));
      } else {
         drawUpArrow(ctx, 12, 5, 12, alphaColor(color, 0.86F));
         drawUpArrow(ctx, 9, 3, 9, -435154400);
         ctx.method_25294(-1, -7, 1, 7, alphaColor(color, 0.52F));
      }

      var7.method_22909();
   }

   private static void drawCombo(class_332 ctx, class_310 client, int width, int height) {
      if (combo >= 2 && outcome < 0) {
         String var4 = combo + "";
         float var5 = combo >= 50 ? 2.4F : (combo >= 25 ? 2.0F : 1.6F);
         dQ.drawStyled(
            ctx, client.field_1772, class_2561.method_43470(var4).method_27692(class_124.field_1067), width * 0.72F, height * 0.42F, var5, -3604481, 1.0F, true
         );
      }
   }

   private static void drawHealth(class_332 ctx, class_310 client, int width, int height) {
      if (songMs() >= countdownAt() || outcome >= 0) {
         int var4 = Math.round(width * 0.18F);
         int var5 = height - 38;
         int var6 = height - 22;
         int var8 = width - var4;
         ctx.method_25294(var4 - 4, var5 - 4, var8 + 4, var6 + 4, -502788068);
         ctx.method_25294(var4 - 2, var5 - 2, var8 + 2, var6 + 2, -33611);
         ctx.method_25294(var4, var5, var8, var6, -15395809);
         int var9 = var8 - Math.round((var8 - var4) * class_3532.method_15363(shownHealth, 0.0F, 1.0F));
         ctx.method_25294(var4, var5, var9, var6, -2080646);
         ctx.method_25294(var9, var5, var8, var6, -12328988);
         ctx.method_25294(var4, var5, var9, var5 + 3, -20015);
         ctx.method_25294(var9, var5, var8, var5 + 3, -3866625);

         for (int var10 = var4 + 8; var10 < var8; var10 += 12) {
            ctx.method_25294(var10, var6 - 3, Math.min(var10 + 6, var8), var6, 1157627903);
         }

         int var13 = (var4 + var8) / 2;
         ctx.method_25294(var13 - 1, var5 - 4, var13 + 1, var6 + 4, -201225);
         ctx.method_25294(var9 - 1, var5 - 4, var9 + 1, var6 + 4, -1);
         class_2561 var11 = performerName(client);
         ctx.method_27535(client.field_1772, var11, var4, var6 + 5, -14116);
         class_5250 var12 = class_2561.method_43471("bonfie.guitar.you");
         ctx.method_27535(client.field_1772, var12, var8 - client.field_1772.method_27525(var12), var6 + 5, -3604481);
      }
   }

   private static boolean extendedDuet(int now) {
      int var1 = notes.beatMs * 16;

      for (int var5 : duetStarts()) {
         if (now >= var5 && now < var5 + var1 + 7000) {
            return true;
         }
      }

      return false;
   }

   public static void stop(class_310 client, boolean tellServer) {
      if (active) {
         active = false;
         if (tellServer) {
            ClientPlayNetworking.send(Ev.GUITAR_QUIT, PacketByteBufs.create());
         }

         if (music != null) {
            client.method_1483().method_4870(music);
            music = null;
         }

         if (countdownSound != null) {
            client.method_1483().method_4870(countdownSound);
            countdownSound = null;
         }

         if (camera != null) {
            camera.despawn(client);
            camera = null;
         }

         if (savedPerspective != null) {
            client.field_1690.method_31043(savedPerspective);
            savedPerspective = null;
         }

         client.field_1690.field_1842 = savedHudHidden;
         if (savedInput != null) {
            if (client.field_1724 != null) {
               client.field_1724.field_3913 = savedInput;
            }

            savedInput = null;
         }

         Arrays.fill(KEY_DOWN, false);
         Arrays.fill(FLASH, 0);
         Arrays.fill(HOLDING, -1);
         Arrays.fill(KEY_UP_TICKS, 0);
         Arrays.fill(KEY_UP_AT_MS, -1);
         sceneWaitTicks = 0;
         SPARKS.clear();
      }
   }

   private static int noteY(int time, int now, int fall, int line) {
      float var4 = 1.0F - (float)(time - now) / fall;
      return Math.round(-26.0F + (line + 26) * var4);
   }

   private static void recordPlayerRelease(int index, int now) {
      if (playerStrike != null && playerStrike.index() == index) {
         playerStrike = new Bi(index, playerStrike.lane(), playerStrike.laneMask(), playerStrike.startMs(), now);
      }
   }

   private static int[] duetStarts() {
      int var0 = notes.startMs;
      int var1 = Math.max(1, notes.songMs - notes.startMs);
      return new int[]{var0 + var1 * 2 / 3, var0 + var1 * 5 / 6};
   }

   private static void drawNotes(class_332 ctx, int width, int height) {
      int var3 = songMs();
      int var4 = Bm.fallMs(difficulty);
      int var5 = receptorY(height);
      drawLaneGuides(ctx, width, height, var5);

      for (int var6 = 0; var6 < 4; var6++) {
         drawReceptor(ctx, laneX(width, false, var6), var5, var6, false);
         drawReceptor(ctx, laneX(width, true, var6), var5, var6, FLASH[var6] > 0);
      }

      drawChordLinks(ctx, width, var3, var4, var5);

      for (int var20 = 0; var20 < notes.size(); var20++) {
         if (notes.isHead(var20)) {
            int var7 = notes.timeMs[var20];
            int var8 = Math.max(0, notes.holdMs[var20]);
            int var9 = var7 + var8;
            if (var9 >= var3 - 220) {
               if (var7 > var3 + var4) {
                  break;
               }

               int var10 = fallFor(var7);
               byte var11 = notes.lane[var20];
               boolean var12 = notes.girlNote(var20);
               boolean var13 = notes.playersNote(var20);
               boolean var14 = var12 && var7 <= var3;
               boolean var15 = var13 && used[var20];
               if (var8 > 0) {
                  int var16 = noteY(var7, var3, var10, var5);
                  int var17 = noteY(var9, var3, var10, var5);
                  if (var14) {
                     var16 = var5;
                  }

                  if (var15) {
                     var16 = var5;
                  }

                  if (var12 && (!var14 || var3 <= var9)) {
                     drawHold(ctx, laneX(width, false, var11), var16, var17, LANE_COLOR[var11]);
                  }

                  if (var13 && (!var15 || var3 <= var9) && (!var15 || var3 <= var9)) {
                     drawHold(ctx, laneX(width, true, var11), var16, var17, LANE_COLOR[var11]);
                  }
               }

               int var21 = noteY(var7, var3, var10, var5);
               if (var12 && !var14) {
                  drawArrow(ctx, laneX(width, false, var11), var21, var11, LANE_COLOR[var11], true);
               }

               if (var13 && !var15) {
                  int var22 = laneX(width, true, var11);
                  boolean var18 = song.echoNote(var20);
                  if (var18) {
                     drawEchoMark(ctx, var22, var21);
                  }

                  int var19 = var18 ? mixColor(LANE_COLOR[var11], -45144, 0.55F) : LANE_COLOR[var11];
                  drawArrow(ctx, var22, var21, var11, var19, true);
               }
            }
         }
      }
   }

   private static void drawEchoMark(class_332 ctx, int cx, int cy) {
      int var3 = -45144;
      ctx.method_25294(cx - 16, cy - 3, cx - 12, cy + 4, var3);
      ctx.method_25294(cx + 13, cy - 3, cx + 17, cy + 4, var3);
      ctx.method_25294(cx - 12, cy - 16, cx + 13, cy - 13, var3);
      ctx.method_25294(cx - 12, cy + 14, cx + 13, cy + 17, var3);
   }

   public static boolean ownsScene(Bk scene) {
      class_310 var1 = class_310.method_1551();
      return active && song == scene.song() && var1.field_1724 != null && (sceneId == scene.method_5628() || scene.ownerId() == var1.field_1724.method_5628());
   }

   private static void recordPlayerStrike(int index, int lane, int now) {
      if (song.expansionSong()) {
         int var3 = 1 << lane;
         if (playerStrike != null && playerStrike.index() >= 0 && notes.timeMs[playerStrike.index()] == notes.timeMs[index]) {
            var3 |= playerStrike.laneMask();
         }

         playerStrike = new Bi(index, lane, var3, now, notes.isHold(index) ? Math.max(now, notes.holdEndMs(index)) : now);
      }
   }

   private static float pitchTo(class_243 from, class_243 to) {
      return anglesTo(from, to).field_1342;
   }

   private static void releaseHold(int index, int now) {
      recordPlayerRelease(index, now);
      sendHitPacket(index, true, now);
   }

   private static void drawLyrics(class_332 ctx, class_310 client, int width, int height, int now) {
      if (outcome < 0) {
         String var5;
         float var6;
         if (song == GuitarSong.NEVER_LEAVE) {
            Bq var7 = Br.lyricAt(now);
            var5 = var7 == null ? null : var7.key();
            var6 = Br.lyricAlpha(var7, now);
         } else if (song == GuitarSong.BUNNY_BLAST) {
            Bo var14 = Bp.lyricAt(now);
            var5 = var14 == null ? null : var14.key();
            var6 = Bp.lyricAlpha(var14, now);
         } else {
            if (song != GuitarSong.RABBIT_HOLE_HARD) {
               return;
            }

            Bs var15 = Bt.lyricAt(now);
            var5 = var15 == null ? null : var15.key();
            var6 = Bt.lyricAlpha(var15, now);
         }

         if (var5 != null && !(var6 <= 0.01F)) {
            class_5250 var16 = class_2561.method_43471(var5).method_27661().method_27692(class_124.field_1056);
            int var8 = client.field_1772.method_27525(var16);
            float var9 = Math.min(1.18F, width * 0.34F / Math.max(1, var8));
            int var10 = Math.round(var8 * var9) + 28;
            int var11 = Math.min(Math.round(height * 0.69F), receptorY(height) - 55) + Math.round((1.0F - var6) * 5.0F);
            int var12 = width / 2 - var10 / 2;
            int var13 = width / 2 + var10 / 2;
            ctx.method_25294(var12 - 3, var11 - 9, var13 + 3, var11 + 18, alphaColor(-16777216, var6 * 0.2F));
            ctx.method_25294(var12, var11 - 7, var13, var11 + 16, alphaColor(-16052967, var6 * 0.78F));
            ctx.method_25294(var12 + 8, var11 - 7, width / 2, var11 - 5, alphaColor(-2080646, var6 * 0.82F));
            ctx.method_25294(width / 2, var11 - 7, var13 - 8, var11 - 5, alphaColor(-12328988, var6 * 0.82F));
            dQ.drawStyled(ctx, client.field_1772, var16, width / 2.0F, var11, var9, -2820, var6, true);
         }
      }
   }

   private static void countdown(int now) {
      int var1 = countdownAt();
      if (countdownSound == null && now >= var1) {
         countdownSound = class_1109.method_4757(Hn.GAME_GUITAR_COUNTDOWN, 1.0F, 1.0F);
         class_310.method_1551().method_1483().method_4873(countdownSound);
      }

      int var2 = -1;

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = var1 + COUNTDOWN_CUE_MS[var3];
         int var5 = var3 + 1 < 4 ? var1 + COUNTDOWN_CUE_MS[var3 + 1] : notes.startMs;
         if (now >= var4 && now < var5) {
            var2 = var3;
            countdownShown = var3;
            countdownText = class_2561.method_43471(var3 + "");
            countdownDurationMs = var5 - var4;
            countdownLeftMs = var5 - now;
            break;
         }
      }

      if (var2 < 0) {
         countdownLeftMs = 0;
      }
   }

   private static void drawReceptor(class_332 ctx, int cx, int cy, int lane, boolean pressed) {
      int var5 = pressed ? 3 : 0;
      int var6 = LANE_COLOR[lane];
      int var7 = alphaColor(pressed ? -1 : var6, pressed ? 0.28F : 0.1F);
      ctx.method_25294(cx - 16 - var5, cy - 19 - var5, cx + 17 + var5, cy + 20 + var5, var7);
      ctx.method_25294(cx - 19 - var5, cy - 16 - var5, cx + 20 + var5, cy + 17 + var5, var7);
      ctx.method_25294(cx - 14, cy - 17, cx + 15, cy + 18, -1307964136);
      ctx.method_25294(cx - 17, cy - 14, cx + 18, cy + 15, -1307964136);
      int var8 = alphaColor(pressed ? -1 : var6, pressed ? 1.0F : 0.62F);
      ctx.method_25294(cx - 12, cy - 18, cx + 13, cy - 16, var8);
      ctx.method_25294(cx - 12, cy + 16, cx + 13, cy + 18, var8);
      ctx.method_25294(cx - 18, cy - 12, cx - 16, cy + 13, var8);
      ctx.method_25294(cx + 16, cy - 12, cx + 18, cy + 13, var8);
      drawArrow(ctx, cx, cy, lane, pressed ? -1 : var6, false);
   }

   private static void begin(class_310 client, int scene, int girl, int level, int track) {
      if (!dV.canStart(client)) {
         ClientPlayNetworking.send(Ev.GUITAR_QUIT, PacketByteBufs.create());
      } else {
         stop(client, false);
         active = true;
         sceneId = scene;
         sceneWaitTicks = 0;
         girlId = girl;
         GameDifficulty[] var5 = GameDifficulty.values();
         difficulty = var5[Math.floorMod(level, var5.length)];
         song = GuitarSong.byOrdinal(track);
         notes = song.notes();
         startNanos = System.nanoTime();
         used = new boolean[notes.size()];
         cursor = 0;
         health = 0.5F;
         shownHealth = health;
         lastAdvantageDirection = 0;
         countdownShown = -1;
         countdownText = null;
         countdownLeftMs = 0;
         countdownDurationMs = 0;
         countdownSound = null;
         finaleUntilNanos = 0L;
         outcome = -1;
         combo = 0;
         playerStrike = null;
         maxCombo = 0;
         lastGrade = -1;
         gradeAge = 0;
         shakeTicks = 0;
         shakeMag = 0.0F;
         flashAlpha = 0.0F;
         statsHits = 0;
         statsMisses = 0;
         statsPerfects = 0;
         Arrays.fill(HOLDING, -1);
         Arrays.fill(KEY_UP_TICKS, 0);
         Arrays.fill(KEY_UP_AT_MS, -1);
         Arrays.fill(KEY_DOWN, false);
         Arrays.fill(FLASH, 0);
         SPARKS.clear();
         savedPerspective = client.field_1690.method_31044();
         client.field_1690.method_31043(class_5498.field_26664);
         savedHudHidden = client.field_1690.field_1842;
         client.field_1690.field_1842 = true;
         savedInput = client.field_1724.field_3913;
         client.field_1724.field_3913 = new class_744();
         class_243 var6 = shotPosition(client, 0.0F);
         class_243 var7 = shotTarget(client, 0.0F);
         camera = dR.spawn(client, var6, yawTo(var6, var7), pitchTo(var6, var7));
         music = class_1109.method_4757(song.sound(), 1.0F, 1.0F);
         client.method_1483().method_4873(music);
      }
   }

   public static double visualSongTimeMs(Bk scene, float partialTick) {
      return ownsScene(scene) ? songMs() : scene.songTimeMs() + partialTick * 50.0F;
   }

   private static class_243[] figures(class_310 client) {
      class_1297 var1 = client.field_1687 == null ? null : client.field_1687.method_8469(sceneId);
      if (var1 == null) {
         class_243 var7 = client.field_1724 == null ? class_243.field_1353 : client.field_1724.method_19538();
         return new class_243[]{var7, var7};
      } else {
         float var2 = var1.method_36454();
         class_243 var3 = class_243.method_1030(0.0F, var2);
         class_243 var4 = class_243.method_1030(0.0F, var2 + 90.0F);
         class_243 var5 = var1.method_19538();
         class_243 var6 = var5.method_1019(var3.method_1021(1.94)).method_1019(var4.method_1021(0.94));
         return new class_243[]{var5, var6};
      }
   }

   private static void drawHint(class_332 ctx, class_310 client, int width, int height) {
      if (outcome < 0 && songMs() >= countdownAt()) {
         class_5250 var4 = class_2561.method_43469(
            "bonfie.guitar.hint", new Object[]{cI.guitarKeyName(0), cI.guitarKeyName(1), cI.guitarKeyName(2), cI.guitarKeyName(3)}
         );
         ctx.method_27535(client.field_1772, var4, 6, 6, -1522612);
      }
   }

   private static int receptorY(int height) {
      return height - 78;
   }

   private static void setHealth(float value) {
      if (value > health + 5.0E-4F) {
         lastAdvantageDirection = 1;
      } else if (value < health - 5.0E-4F) {
         lastAdvantageDirection = -1;
      }

      health = class_3532.method_15363(value, 0.0F, 1.0F);
   }

   private static class_243 wideShot(class_243 middle, class_243 side, class_243 forward, float now) {
      double var4;
      if (now < notes.startMs) {
         double var6 = notes.startMs >= 16000 ? Math.max(1.0, (double)countdownAt()) : 2600.0;
         double var8 = smooth(now / var6);
         var4 = -0.25 - (notes.startMs >= 16000 ? 2.4 : 1.75) * var8;
      } else if (extendedDuet((int)now)) {
         var4 = -2.0 + (now - notes.startMs) * 3.6E-4;
      } else {
         var4 = 0.75 + Math.sin((now - notes.startMs) * 1.2E-4) * 0.1;
      }

      return middle.method_1019(side.method_1021(Math.cos(var4) * 4.65)).method_1019(forward.method_1021(Math.sin(var4) * 4.15)).method_1031(0.0, 2.05, 0.0);
   }

   private static int fallFor(int time) {
      int var1 = Bm.fallMs(difficulty);
      return song == GuitarSong.BUNNY_BLAST && AK.blastIndex(time) >= 0 ? Math.max(700, (int)(var1 * 0.62F)) : var1;
   }

   private static void drawSoftVignette(class_332 ctx, int width, int height, float intensity) {
      for (int var4 = 0; var4 < 7; var4++) {
         int var5 = var4 * 7;
         int var6 = Math.round((4 + var4 * 2) * intensity);
         int var7 = var6 << 24 | 1181467;
         ctx.method_25294(var5, var5, width - var5, var5 + 8, var7);
         ctx.method_25294(var5, height - var5 - 8, width - var5, height - var5, var7);
         ctx.method_25294(var5, var5, var5 + 8, height - var5, var7);
         ctx.method_25294(width - var5 - 8, var5, width - var5, height - var5, var7);
      }
   }

   private static void playPlayerStrum(int lane) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1724 != null) {
         class_238 var2 = var1.field_1724.method_5829().method_1014(48.0);

         for (Bk var4 : var1.field_1687
            .method_8390(Bk.class, var2, part -> part.ownerId() == var1.field_1724.method_5628() && (part.isPlayerPart() || part.isGuitarPart()))) {
            var4.playNote(lane, false, song);
         }
      }
   }

   private static void expireHolds(int now) {
   }

   private static class_241 anglesTo(class_243 from, class_243 to) {
      class_243 var2 = to.method_1020(from);
      double var3 = Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350);
      float var5 = (float)Math.toDegrees(Math.atan2(-var2.field_1352, var2.field_1350));
      float var6 = (float)(-Math.toDegrees(Math.atan2(var2.field_1351, var3)));
      return new class_241(var5, var6);
   }

   private static void drawOverlay() {
      if (active) {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1724 != null) {
            class_1041 var1 = var0.method_22683();
            int var2 = var1.method_4486();
            int var3 = var1.method_4502();
            Matrix4f var4 = RenderSystem.getProjectionMatrix();
            RenderSystem.setProjectionMatrix(
               new Matrix4f()
                  .setOrtho(0.0F, (float)(var1.method_4489() / var1.method_4495()), (float)(var1.method_4506() / var1.method_4495()), 0.0F, 1000.0F, 21000.0F),
               class_8251.field_43361
            );
            class_4587 var5 = RenderSystem.getModelViewStack();
            var5.method_22903();
            var5.method_34426();
            var5.method_46416(0.0F, 0.0F, -11000.0F);
            RenderSystem.applyModelViewMatrix();
            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            class_332 var6 = new class_332(var0, var0.method_22940().method_23000());
            int var7 = songMs();
            drawMusicAtmosphere(var6, var2, var3, var7);
            drawSongPlate(var6, var0, var2, var7);
            drawNotes(var6, var2, var3);
            drawSparks(var6);
            drawHealth(var6, var0, var2, var3);
            drawCombo(var6, var0, var2, var3);
            drawJudge(var6, var0, var2, var3);
            drawLyrics(var6, var0, var2, var3, var7);
            drawPassionBanner(var6, var0, var2, var7);
            drawFlash(var6, var2, var3);
            drawCountdown(var6, var0, var2, var3);
            dQ.draw(var6, var0, var2, var3);
            drawHint(var6, var0, var2, var3);
            var6.method_51452();
            RenderSystem.disableBlend();
            RenderSystem.enableDepthTest();
            var5.method_22909();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(var4, class_8251.field_43361);
         }
      }
   }

   private static float yawTo(class_243 from, class_243 to) {
      return anglesTo(from, to).field_1343;
   }

   private static void maybeReleaseHold(int index, int now) {
      releaseHold(index, now);
   }

   public static boolean isActive() {
      return active;
   }

   private static void drawSparkle(class_332 ctx, int x, int y, int radius, int alpha) {
      int var5 = class_3532.method_15340(alpha, 0, 255) << 24 | 16771583;
      ctx.method_25294(x - radius, y, x + radius + 1, y + 1, var5);
      ctx.method_25294(x, y - radius, x + 1, y + radius + 1, var5);
      if (radius > 1) {
         int var6 = Math.max(0, alpha / 2) << 24 | 16751336;
         ctx.method_25294(x - 1, y - 1, x + 2, y + 2, var6);
      }
   }

   private static void drawPassionBanner(class_332 ctx, class_310 client, int width, int now) {
      if (song == GuitarSong.BUNNY_BLAST && outcome < 0) {
         if (AK.blastIndex(now) >= 0) {
            class_5250 var4 = class_2561.method_43471("bonfie.guitar.passion.blast").method_27661().method_27692(class_124.field_1067);
            int var5 = client.field_1772.method_27525(var4);
            int var6 = width / 2 - var5 / 2 - 12;
            int var7 = width / 2 + var5 / 2 + 12;
            byte var8 = 36;
            ctx.method_25294(var6, var8, var7, var8 + 16, -869658592);
            ctx.method_25294(var6, var8, var7, var8 + 2, -45144);
            ctx.method_27535(client.field_1772, var4, width / 2 - var5 / 2, var8 + 4, -12056);
         }
      }
   }

   private static void readKeys(class_310 client, int now) {
      long var2 = client.method_22683().method_4490();
      boolean var4 = client.field_1755 != null;

      for (int var5 = 0; var5 < 4; var5++) {
         boolean var6 = !var4 && class_3675.method_15987(var2, cI.getGuitarKey(var5));
         if (var6) {
            KEY_UP_TICKS[var5] = 0;
            KEY_UP_AT_MS[var5] = -1;
            if (!KEY_DOWN[var5]) {
               FLASH[var5] = 4;
               press(var5, now);
               playPlayerStrum(var5);
            }

            KEY_DOWN[var5] = true;
         } else if (HOLDING[var5] >= 0) {
            if (KEY_UP_TICKS[var5] == 0) {
               KEY_UP_AT_MS[var5] = now;
            }

            if (++KEY_UP_TICKS[var5] >= 4) {
               maybeReleaseHold(HOLDING[var5], KEY_UP_AT_MS[var5]);
               HOLDING[var5] = -1;
               KEY_DOWN[var5] = false;
               KEY_UP_TICKS[var5] = 0;
               KEY_UP_AT_MS[var5] = -1;
            }
         } else {
            KEY_DOWN[var5] = false;
            KEY_UP_TICKS[var5] = 0;
            KEY_UP_AT_MS[var5] = -1;
         }

         if (var6 && HOLDING[var5] >= 0) {
            FLASH[var5] = 2;
         }
      }
   }

   private static int songMs() {
      return (int)((System.nanoTime() - startNanos) / 1000000L);
   }

   private static void finish(class_310 client, int result, float finalHealth, int hits, int misses, int bestCombo, int perfects) {
      if (active) {
         setHealth(finalHealth);
         outcome = result;
         statsHits = hits;
         statsMisses = misses;
         maxCombo = bestCombo;
         statsPerfects = perfects;
         Arrays.fill(HOLDING, -1);
         finaleUntilNanos = System.nanoTime() + 4200000000L;
         String var7 = result == 1 ? "bonfie.guitar.win" : (result == 0 ? "bonfie.guitar.lose" : "bonfie.guitar.draw");
         int var8 = Math.max(1, hits + misses);
         int var9 = Math.round(hits * 100.0F / var8);
         class_1297 var10 = client.field_1687 == null ? null : client.field_1687.method_8469(girlId);
         class_5250 var11 = result == 0
            ? class_2561.method_43469("bonfie.guitar.lose_artist", new Object[]{performerName(client)})
            : class_2561.method_43471(var7);
         dQ.show(var10, var11, class_2561.method_43469("bonfie.guitar.stats", new Object[]{var9, bestCombo, perfects}));
      }
   }

   private static void drawMusicAtmosphere(class_332 ctx, int width, int height, int now) {
      if (now >= notes.startMs && outcome < 0) {
         boolean var4 = extendedDuet(now);
         float var5 = var4 ? 1.0F : 0.62F;
         drawSoftVignette(ctx, width, height, var5);
         float var6 = (now - notes.startMs) / 1000.0F;

         for (int var7 = 0; var7 < 6; var7++) {
            boolean var8 = (var7 & 1) == 0;
            int var9 = var7 / 2;
            float var10 = var8 ? 0.09F + var9 * 0.085F : 0.91F - var9 * 0.085F;
            float var11 = var6 * (0.22F + var9 * 0.03F) + var7 * 0.37F;
            int var12 = Math.round(width * var10 + (float)Math.sin(var11) * 12.0F);
            int var13 = Math.round(height * (0.23F + var7 * 17 % 43 / 100.0F) - var11 % 1.0F * 34.0F);
            int var14 = Math.round((24 + var7 % 3 * 8) * (1.0F + 0.1F * (float)Math.sin(var11 * 2.2F)));
            float var15 = var5 * (0.28F + 0.14F * (float)Math.sin(var11 * 1.7F + 1.1F));
            drawHeart(ctx, var12, var13, var14, var15, (var7 - 2) * 5.0F + (float)Math.sin(var11) * 4.0F);
         }

         for (int var16 = 0; var16 < 15; var16++) {
            boolean var17 = (var16 & 1) == 0;
            int var18 = var16 / 2;
            float var19 = var6 * (0.7F + var16 % 4 * 0.1F) + var16 * 0.63F;
            int var20 = Math.round(width * (var17 ? 0.06F + var18 * 0.045F : 0.94F - var18 * 0.045F));
            int var21 = Math.round(height * (0.16F + var16 * 29 % 61 / 100.0F) + (float)Math.sin(var19) * 9.0F);
            int var22 = 1 + var16 % 3;
            int var23 = Math.round((70.0F + 110.0F * Math.max(0.0F, (float)Math.sin(var19 * 2.4F))) * var5);
            drawSparkle(ctx, var20, var21, var22, var23);
         }
      }
   }

   public static Bi playerPerformance(Bk scene, double songMs) {
      if (!ownsScene(scene)) {
         return null;
      } else {
         return playerStrike != null && songMs >= playerStrike.startMs() && songMs < playerStrike.endMs() + 550 ? playerStrike : null;
      }
   }

   private static boolean vocalSpotlight(int now) {
      return switch (song) {
         case NEVER_LEAVE -> Br.spotlight(now);
         case BUNNY_BLAST -> Bp.spotlight(now);
         default -> false;
      };
   }

   private static int closestPlayerNote(int now, int lane) {
      int var2 = -1;
      int var3 = Integer.MAX_VALUE;
      byte var4 = 90;
      int var5 = hitWindowMs();

      for (int var6 = cursor; var6 < notes.size(); var6++) {
         int var7 = notes.timeMs[var6] - now;
         if (var7 > var4) {
            break;
         }

         if (!used[var6] && notes.isHead(var6) && notes.playersNote(var6) && (lane < 0 || notes.lane[var6] == lane) && var7 <= var4 && var7 >= -var5) {
            int var8 = Math.abs(var7);
            if (var8 < var3) {
               var2 = var6;
               var3 = var8;
            }
         }
      }

      return var2;
   }

   private static void drawHeart(class_332 ctx, int x, int y, int size, float alpha, float rotation) {
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(x, y, 0.0F);
      ctx.method_51448().method_22907(class_7833.field_40718.rotationDegrees(rotation));
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, class_3532.method_15363(alpha, 0.0F, 0.55F));
      ctx.method_25290(DUET_HEART, -size / 2, -size / 2, 0.0F, 0.0F, size, size, 256, 256);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      ctx.method_51448().method_22909();
   }

   private static int shotFor(int now) {
      if (now >= notes.startMs) {
         return song.singingArrangement() && vocalSpotlight(now) && !stageComboActive(now) ? 1 : 0;
      } else if (notes.startMs >= 16000) {
         int var1 = Math.max(1, countdownAt());
         if (now < var1 * 2 / 5) {
            return 0;
         } else if (now < var1 * 3 / 5) {
            return 1;
         } else {
            return now < var1 * 4 / 5 ? 2 : 0;
         }
      } else if (now < 2600) {
         return 0;
      } else {
         return now < 5200 ? 1 : 2;
      }
   }

   private static void drawHold(class_332 ctx, int cx, int yHead, int yTail, int color) {
      int var5 = Math.min(yHead, yTail);
      int var6 = Math.max(yHead, yTail);
      if (var6 - var5 >= 4) {
         int var7 = mixColor(color, -1, 0.55F);
         ctx.method_25294(cx - 7, var5, cx + 8, var6, alphaColor(color, 0.1F));
         ctx.method_25294(cx - 5, var5, cx + 6, var6, -1307964136);
         ctx.method_25294(cx - 4, var5, cx + 5, var6, alphaColor(color, 0.76F));
         ctx.method_25294(cx - 1, var5, cx + 2, var6, alphaColor(var7, 0.84F));
         ctx.method_25294(cx - 5, var5, cx + 6, var5 + 2, alphaColor(var7, 0.92F));
         ctx.method_25294(cx - 5, var6 - 2, cx + 6, var6, alphaColor(color, 0.92F));
      }
   }

   private static void dropMissed(int now) {
      int var1 = hitWindowMs();

      while (cursor < notes.size() && notes.timeMs[cursor] < now - var1) {
         cursor++;
      }
   }

   private static void drawLaneGuides(class_332 ctx, int width, int height, int line) {
      int var4 = Math.max(42, height / 8);

      for (int var5 = 0; var5 < 2; var5++) {
         boolean var6 = var5 == 1;
         int var7 = laneX(width, var6, 0) - 22;
         int var8 = laneX(width, var6, 3) + 22;
         ctx.method_25294(var7, line - 23, var8, line + 24, 856099347);
         ctx.method_25294(var7, line - 23, var8, line - 21, 1143417404);
         ctx.method_25294(var7, line + 21, var8, line + 24, 1712329248);

         for (int var9 = 0; var9 < 4; var9++) {
            int var10 = laneX(width, var6, var9);
            int var11 = LANE_COLOR[var9];
            ctx.method_25294(var10 - 1, var4, var10 + 2, line - 20, alphaColor(var11, 0.1F));
            ctx.method_25294(var10, var4, var10 + 1, line - 20, alphaColor(var11, 0.25F));

            for (int var12 = var4 + 12; var12 < line - 26; var12 += 38) {
               ctx.method_25294(var10 - 5, var12, var10 + 6, var12 + 1, alphaColor(var11, 0.14F));
            }
         }
      }
   }

   private static void tickSparks() {
      for (int var0 = SPARKS.size() - 1; var0 >= 0; var0--) {
         nh var1 = SPARKS.get(var0);
         var1.x = var1.x + var1.vx;
         var1.y = var1.y + var1.vy;
         var1.vy += 0.18F;
         var1.life--;
         if (var1.life <= 0) {
            SPARKS.remove(var0);
         }
      }
   }

   private static class_243 shotTarget(class_310 client, float now) {
      class_243[] var2 = figures(client);
      int var3 = shotFor((int)now);

      return switch (var3) {
         case 0 -> now >= notes.startMs && !extendedDuet((int)now)
            ? var2[0].method_1021(0.64).method_1019(var2[1].method_1021(0.36)).method_1031(0.0, 1.78, 0.0)
            : var2[0].method_1021(0.54).method_1019(var2[1].method_1021(0.46)).method_1031(0.0, 1.78, 0.0);
         case 1 -> var2[0].method_1031(0.0, 1.88, 0.0);
         default -> var2[1].method_1031(0.0, 1.4, 0.0);
      };
   }

   private static class_2561 performerName(class_310 client) {
      return (class_2561)(client.field_1687 != null && client.field_1687.method_8469(girlId) instanceof GirlEntity var1
         ? lr.name(var1, var1.girlDisplayName())
         : class_2561.method_43471(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","entity.bonfie.">(song.performerId())));
   }

   private static double smooth(double value) {
      double var2 = class_3532.method_15350(value, 0.0, 1.0);
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   private static void flash(int rgb, float alpha) {
      flashRgb = rgb;
      flashAlpha = Math.max(flashAlpha, alpha);
   }

   private static void sendHitPacket(int note, boolean release, int now) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10804(note);
      var3.writeBoolean(release);
      var3.method_10804(now);
      ClientPlayNetworking.send(Ev.GUITAR_HIT, var3);
   }

   private static class_243 shotPosition(class_310 client, float now) {
      class_243[] var2 = figures(client);
      class_243 var3 = var2[0].method_1019(var2[1]).method_1021(0.5);
      class_1297 var4 = client.field_1687 == null ? null : client.field_1687.method_8469(sceneId);
      float var5 = var4 == null ? 0.0F : var4.method_36454();
      class_243 var6 = class_243.method_1030(0.0F, var5 + 90.0F);
      class_243 var7 = class_243.method_1030(0.0F, var5);
      int var8 = shotFor((int)now);

      return switch (var8) {
         case 0 -> wideShot(var3, var6, var7, now);
         case 1 -> var2[0].method_1019(var6.method_1021(-0.28)).method_1019(var7.method_1021(1.72)).method_1031(0.0, 2.18, 0.0);
         default -> var2[1].method_1019(var6.method_1021(3.1)).method_1019(var7.method_1021(-0.2)).method_1031(0.0, 1.78, 0.0);
      };
   }
}
