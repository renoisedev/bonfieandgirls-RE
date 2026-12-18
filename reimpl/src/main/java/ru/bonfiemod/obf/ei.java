package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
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
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_4587;
import net.minecraft.class_5498;
import net.minecraft.class_744;
import net.minecraft.class_8251;
import org.joml.Matrix4f;
import ru.bonfiemod.minigame.GameDifficulty;
import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.cX;
import ru.bonfiemod.obf.dQ;
import ru.bonfiemod.obf.dR;
import ru.bonfiemod.obf.dV;
import ru.bonfiemod.obf.en;
import ru.bonfiemod.obf.ep;
import ru.bonfiemod.obf.eq;
import ru.bonfiemod.obf.er;
import ru.bonfiemod.obf.rS;
import ru.bonfiemod.obf.rU;
import ru.bonfiemod.obf.rW;

@Environment(EnvType.CLIENT)
public final class ei {
   static class_243 girlAnchor;
   static double poseStopMs;
   static final int[] COUNTDOWN_CUE_MS = new int[]{0, 500, 1000, 1470};
   static final int[] PRESS_COUNT = new int[4];
   static class_744 savedInput;
   static dR camera;
   static final double ORBIT_BEATS = 16.0;
   static class_5498 savedPerspective;
   static int poseGirlId = -1;
   static long finaleUntilNanos;
   static int cursor;
   static final float POSE_FADE_OUT = 0.6F;
   public static final int PLAYER_COMBO_KINDS = 3;
   static class_1109 music;
   static rS notes;
   static class_243 playerAnchor;
   static float gauge = 0.5F;
   static boolean[] armed = new boolean[0];
   static final int COUNTDOWN_LENGTH_MS = 2350;
   static long gradeNanos;
   static final double[] ORBIT_AT = new double[]{0.35, 0.7};
   static int lastGrade = -1;
   static final float[] FLASH = new float[4];
   static long startNanos;
   static float shownGauge = 0.5F;
   static final int[] HOLDING = new int[]{-1, -1, -1, -1};
   static boolean savedHudHidden;
   static int girlId = -1;
   static boolean active;
   static final int[] PRESSED_AT = new int[]{-100000, -100000, -100000, -100000};
   static int score;
   static boolean auto;
   static float facing;
   static int playerComboKind;
   static int playerComboEndMs = Integer.MIN_VALUE;
   static int lastCombo = -1;
   static int playerComboStartMs = Integer.MIN_VALUE;
   static final int FINALE_MS = 5000;
   static GameDifficulty difficulty = GameDifficulty.NORMAL;
   static rW song = rW.BLUE;
   static int combo;
   static final double SHAKE = 0.085;
   static long lastFrameNanos;
   static final int[] ARROW_KEYS = new int[]{263, 264, 265, 262};
   static long comboTitleNanos;
   static final boolean[] KEY_DOWN = new boolean[4];
   static boolean[] used = new boolean[0];
   static long poseStopNanos;

   public static double songMsPrecise() {
      return (System.nanoTime() - startNanos) / 1000000.0;
   }

   static class_243[] shot(class_310 client, double now) {
      class_1297 var3 = client.field_1687.method_8469(girlId);
      class_243 var4 = playerAnchor != null ? playerAnchor : client.field_1724.method_19538();
      class_243 var5 = girlAnchor != null ? girlAnchor : (var3 != null ? var3.method_19538() : var4);
      class_243 var6 = var5.method_1019(var4).method_1021(0.5);
      class_243 var7 = class_243.method_1030(0.0F, facing);
      class_243 var8 = new class_243(var7.field_1350, 0.0, -var7.field_1352);
      double var9 = song.beatAt(now);
      int var11 = song.comboAt(now);
      double var12 = 0.0;
      double var14 = 0.0;
      class_243 var16 = var6;
      if (var11 >= 0) {
         double var17 = song.beatAt(now) - song.beatAt(song.comboStartMs(var11));
         double var19 = Math.min(1.0, Math.min(var17, 8.0 - var17) / 1.5);
         var19 = var19 * var19 * (3.0 - 2.0 * var19);
         var14 = var19;
         var12 = 1.1 * var19;
         var16 = var6.method_1019(var5.method_1020(var6).method_1021(0.7 * var19));
      }

      double var37 = orbitAt(song, var9);
      double var39 = var37 < 0.0 ? 0.0 : Math.sin(Math.PI * var37);
      double var21 = Math.sin(var9 / 8.0 * Math.PI) * 0.55 * (1.0 - var39);
      class_243 var23 = var7.method_1021(4.4 - var12 + 0.9 * var39).method_1019(var8.method_1021(var21));
      if (var37 >= 0.0) {
         double var26 = (Math.PI * 2) * var37 * var37 * var37 * (var37 * (var37 * 6.0 - 15.0) + 10.0);
         double var28 = Math.cos(var26);
         double var30 = Math.sin(var26);
         var23 = new class_243(var23.field_1352 * var28 - var23.field_1350 * var30, 0.0, var23.field_1352 * var30 + var23.field_1350 * var28);
      }

      class_243 var24 = var16.method_1019(var23).method_1031(0.0, 1.55 + 0.35 * var39, 0.0);
      class_243 var25 = var16.method_1031(0.0, 1.15, 0.0);
      double var40 = 0.085 * Math.max(var14, (double)playerComboWeight(now));
      if (var40 > 0.0) {
         double var41 = Math.exp(-6.0 * (var9 - Math.floor(var9)));
         double var42 = now / 1000.0;
         double var32 = Math.sin(var42 * 2.0 * Math.PI * 4.7) * 0.6 + Math.sin(var42 * 2.0 * Math.PI * 2.3 + 1.3) * 0.4;
         double var34 = Math.sin(var42 * 2.0 * Math.PI * 5.3 + 0.7) * 0.5 + Math.sin(var42 * 2.0 * Math.PI * 3.1 + 2.1) * 0.5;
         class_243 var36 = new class_243(var23.field_1350, 0.0, -var23.field_1352).method_1029();
         var24 = var24.method_1019(var36.method_1021(var40 * (0.5 * var32 + 0.6 * var41 * var32))).method_1031(0.0, var40 * (0.4 * var34 - 0.9 * var41), 0.0);
         var25 = var25.method_1019(var36.method_1021(var40 * 0.5 * var34)).method_1031(0.0, -var40 * 0.6 * var41, 0.0);
      }

      return new class_243[]{var24, var25};
   }

   static void readKeys(class_310 client, int now) {
      if (finaleUntilNanos <= 0L && client.field_1755 == null) {
         if (auto) {
            autoPress(now);
         } else {
            long var2 = client.method_22683().method_4490();

            for (int var4 = 0; var4 < 4; var4++) {
               boolean var5 = class_3675.method_15987(var2, ARROW_KEYS[var4]) || class_3675.method_15987(var2, cI.getGuitarKey(var4));
               if (var5 && !KEY_DOWN[var4]) {
                  FLASH[var4] = 1.0F;
                  PRESSED_AT[var4] = now;
                  PRESS_COUNT[var4]++;
                  press(var4, now);
               } else if (!var5 && KEY_DOWN[var4] && HOLDING[var4] >= 0) {
                  send(HOLDING[var4], true, now);
                  HOLDING[var4] = -1;
               }

               KEY_DOWN[var4] = var5;
            }

            for (int var6 = 0; var6 < 4; var6++) {
               int var7 = HOLDING[var6];
               if (var7 >= 0 && now > notes.holdEndMs(var7) + 60) {
                  send(var7, true, now);
                  HOLDING[var6] = -1;
               }
            }
         }
      }
   }

   static void autoPress(int now) {
      for (int var1 = cursor; var1 < notes.size() && notes.timeMs[var1] <= now; var1++) {
         if (!used[var1]) {
            int var2 = notes.lane[var1];
            used[var1] = true;
            if (armed[var1]) {
               armed[var1] = false;
               FLASH[var2] = 1.0F;
            } else {
               FLASH[var2] = 1.0F;
               PRESSED_AT[var2] = notes.timeMs[var1];
               PRESS_COUNT[var2]++;
               if (notes.isHold(var1)) {
                  HOLDING[var2] = var1;
               }

               if (notes.isSpecial(var1)) {
                  armSpecial(var1, notes.timeMs[var1]);
               }
            }
         }
      }

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = HOLDING[var3];
         if (var4 >= 0 && now >= notes.holdEndMs(var4)) {
            HOLDING[var3] = -1;
         }

         KEY_DOWN[var3] = HOLDING[var3] >= 0 || now - PRESSED_AT[var3] < 90;
      }
   }

   static int songMs() {
      return (int)songMsPrecise();
   }

   static boolean overlapsCombo(rW song, double from) {
      for (int var3 = 0; var3 < song.comboCount(); var3++) {
         double var4 = song.beatAt(song.comboStartMs(var3));
         double var6 = song.beatAt(song.comboEndMs(var3));
         if (var4 < from + 16.0 + 1.0 && var6 > from - 1.0) {
            return true;
         }
      }

      return false;
   }

   static void onJudge(int grade, int chain, float value, int points) {
      lastGrade = grade;
      gradeNanos = System.nanoTime();
      combo = chain;
      gauge = value;
      score = points;
   }

   static void finish(class_310 client, int points, int rank, int best, int perfects, int greats, int goods, int misses) {
      if (active) {
         if (rank < 0) {
            stop(client, false);
         } else {
            score = points;
            Arrays.fill(HOLDING, -1);
            finaleUntilNanos = System.nanoTime() + 5000000000L;
            class_1297 var8 = client.field_1687 == null ? null : client.field_1687.method_8469(girlId);
            String var9 = rU.RANKS[Math.floorMod(rank, rU.RANKS.length)];
            dQ.show(
               var8,
               class_2561.method_43469("bonfie.ddr.result", new Object[]{var9}),
               class_2561.method_43469("bonfie.ddr.stats", new Object[]{points, best, perfects, greats, goods, misses})
            );
         }
      }
   }

   public static String playerComboTitleKey() {
        return ("bonfie.ddr.player_combo." + ((int)playerComboKind));
    }

   static void fireArmed(int now) {
      for (int var1 = cursor; var1 < notes.size() && notes.timeMs[var1] <= now; var1++) {
         if (armed[var1]) {
            armed[var1] = false;
            used[var1] = true;
            FLASH[notes.lane[var1]] = 1.0F;
         }
      }
   }

   public static void stop(class_310 client, boolean tellServer) {
      if (active) {
         active = false;
         poseStopNanos = System.nanoTime();
         poseStopMs = songMsPrecise();
         if (tellServer) {
            ClientPlayNetworking.send(Ev.DANCE_QUIT, PacketByteBufs.create());
         }

         if (music != null) {
            client.method_1483().method_4870(music);
            music = null;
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
         Arrays.fill(HOLDING, -1);
      }
   }

   static float pitchTo(class_243 from, class_243 to) {
      class_243 var2 = to.method_1020(from);
      return (float)(-(class_3532.method_15349(var2.field_1351, var2.method_37267()) * (180.0 / Math.PI)));
   }

   public static boolean isHolding(int lane) {
      return HOLDING[lane] >= 0;
   }

   static void tick(class_310 client) {
      if (active) {
         if (client.field_1724 != null && client.field_1687 != null) {
            if (finaleUntilNanos > 0L && System.nanoTime() >= finaleUntilNanos) {
               stop(client, false);
            } else {
               takeAnchors(client);
               int var1 = songMs();
               if (camera != null) {
                  class_243[] var2 = shot(client, var1);
                  float var3 = yawTo(var2[0], var2[1]);
                  var3 = camera.method_36454() + class_3532.method_15393(var3 - camera.method_36454());
                  camera.moveTo(var2[0], var3, pitchTo(var2[0], var2[1]));
               }

               shownGauge = shownGauge + (gauge - shownGauge) * 0.3F;
               int var4 = song.comboAt(var1);
               if (var4 != lastCombo) {
                  lastCombo = var4;
                  if (var4 >= 0) {
                     comboTitleNanos = System.nanoTime();
                  }
               }
            }
         } else {
            stop(client, false);
         }
      }
   }

   public static int pressVariant(int lane) {
      return Math.floorMod(PRESS_COUNT[lane] - 1, 2);
   }

   public static int pressedAt(int lane) {
      return PRESSED_AT[lane];
   }

   public static class_243 playerAnchor(class_243 live) {
      return playerAnchor != null ? playerAnchor : live;
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.DANCE_BEGIN, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int var5 = buf.method_10816();
         int var6 = buf.method_10816();
         float var7 = buf.readFloat();
         boolean var8 = buf.isReadable() && buf.readBoolean();
         client.execute(() -> begin(client, var4, var5, var6, var7, var8));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.DANCE_JUDGE, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int var5 = buf.method_10816();
         float var6 = buf.readFloat();
         int var7 = buf.method_10816();
         client.execute(() -> onJudge(var4, var5, var6, var7));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.DANCE_END, (client, handler, buf, sender) -> {
         int var4 = buf.method_10816();
         int var5 = buf.method_10816();
         int var6 = buf.method_10816();
         int var7 = buf.method_10816();
         int var8 = buf.method_10816();
         int var9 = buf.method_10816();
         int var10 = buf.method_10816();
         client.execute(() -> finish(client, var4, var5, var6, var7, var8, var9, var10));
      });
      ClientTickEvents.END_CLIENT_TICK.register(ei::tick);
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)client -> {
         if (active) {
            cX.swallow(client, cX.laneKeys());
            cX.swallow(client, ARROW_KEYS);
         }
      });
      WorldRenderEvents.END.register((End)context -> frame());
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> stop(client, false));
   }

   static void takeAnchors(class_310 client) {
      if (girlAnchor == null) {
         class_1297 var1 = client.field_1687.method_8469(girlId);
         if (var1 != null) {
            girlAnchor = var1.method_19538();
            playerAnchor = client.field_1724.method_19538();
         }
      }
   }

   static double orbitAt(rW song, double beat) {
      double var3 = Math.round(song.beatAt(song.startMs));
      double var5 = Math.max(var3, (double)Math.round(song.beatAt(song.endMs)));
      double var7 = var5 - var3;
      int var9 = var7 >= 96.0 ? 2 : (var7 >= 32.0 ? 1 : 0);

      for (int var10 = 0; var10 < var9; var10++) {
         double var11 = var9 == 1 ? 0.5 : ORBIT_AT[var10];
         double var13 = var3 + Math.round(var7 * var11 / 8.0) * 8.0;

         for (int var15 = 0; var15 < 6 && overlapsCombo(song, var13); var15++) {
            var13 += 8.0;
         }

         if (!(var13 + 16.0 > var5) && !overlapsCombo(song, var13) && beat >= var13 && beat < var13 + 16.0) {
            return (beat - var13) / 16.0;
         }
      }

      return -1.0;
   }

   public static float playerComboWeight(double now) {
      if (playerComboStartMs != Integer.MIN_VALUE && !(now < playerComboStartMs) && !(now > playerComboEndMs)) {
         double var2 = song.beatMs;
         float var4 = smoothStep((float)((now - playerComboStartMs) / (var2 * 0.33)));
         float var5 = 1.0F - smoothStep((float)((now - (playerComboEndMs - var2 * 0.6)) / (var2 * 0.6)));
         return var4 * var5;
      } else {
         return 0.0F;
      }
   }

   static void press(int lane, int now) {
      int var2 = rU.windowsMs(difficulty)[2];
      int var3 = -1;
      int var4 = Integer.MAX_VALUE;

      for (int var5 = cursor; var5 < notes.size(); var5++) {
         int var6 = notes.timeMs[var5] - now;
         if (var6 > var2) {
            break;
         }

         if (!used[var5] && !armed[var5] && notes.lane[var5] == lane && var6 >= -var2 && Math.abs(var6) < var4) {
            var3 = var5;
            var4 = Math.abs(var6);
         }
      }

      if (var3 >= 0) {
         used[var3] = true;
         if (notes.isHold(var3)) {
            HOLDING[lane] = var3;
         }

         send(var3, false, now);
         if (notes.isSpecial(var3)) {
            armSpecial(var3, now);
         }
      }
   }

   public static boolean isAutoArmed(int note) {
      return note >= 0 && note < armed.length && armed[note];
   }

   public static boolean isAuto() {
      return auto;
   }

   public static boolean dancingGirl(GirlEntity girl) {
      return girl != null && girl.method_5628() == poseGirlId ? active || (System.nanoTime() - poseStopNanos) / 1.0E9 < 0.6F : false;
   }

   public static float facing() {
      return facing;
   }

   public static rW song() {
      return song;
   }

   public static int playerComboKind() {
      return playerComboKind;
   }

   static void send(int note, boolean release, int now) {
      class_2540 var3 = PacketByteBufs.create();
      var3.method_10804(note);
      var3.writeBoolean(release);
      var3.method_10804(Math.max(0, now));
      ClientPlayNetworking.send(Ev.DANCE_HIT, var3);
   }

   static void frame() {
      if (active) {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1724 != null) {
            long var1 = System.nanoTime();
            float var3 = lastFrameNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastFrameNanos) / 1.0E9F);
            lastFrameNanos = var1;
            int var4 = songMs();
            readKeys(var0, var4);
            fireArmed(var4);

            while (cursor < notes.size() && notes.timeMs[cursor] + notes.holdMs[cursor] < var4 - rU.windowsMs(difficulty)[2] - 200) {
               cursor++;
            }

            for (int var5 = 0; var5 < 4; var5++) {
               FLASH[var5] = Math.max(0.0F, FLASH[var5] - var3 * 6.0F);
            }

            class_1041 var11 = var0.method_22683();
            int var6 = var11.method_4486();
            int var7 = var11.method_4502();
            Matrix4f var8 = RenderSystem.getProjectionMatrix();
            RenderSystem.setProjectionMatrix(
               new Matrix4f()
                  .setOrtho(
                     0.0F, (float)(var11.method_4489() / var11.method_4495()), (float)(var11.method_4506() / var11.method_4495()), 0.0F, 1000.0F, 21000.0F
                  ),
               class_8251.field_43361
            );
            class_4587 var9 = RenderSystem.getModelViewStack();
            var9.method_22903();
            var9.method_34426();
            var9.method_46416(0.0F, 0.0F, -11000.0F);
            RenderSystem.applyModelViewMatrix();
            RenderSystem.clear(256, class_310.field_1703);
            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            class_332 var10 = new class_332(var0, var0.method_22940().method_23000());
            er.render(
               var10,
               var0,
               var6,
               var7,
               new eq(
                  song,
                  difficulty,
                  notes,
                  var4,
                  cursor,
                  used,
                  HOLDING,
                  FLASH,
                  KEY_DOWN,
                  shownGauge,
                  score,
                  lastGrade,
                  gradeNanos,
                  combo,
                  lastCombo,
                  comboTitleNanos,
                  finaleUntilNanos > 0L,
                  COUNTDOWN_CUE_MS,
                  2350
               )
            );
            dQ.draw(var10, var0, var6, var7);
            var10.method_51452();
            RenderSystem.disableBlend();
            RenderSystem.enableDepthTest();
            var9.method_22909();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(var8, class_8251.field_43361);
         }
      }
   }

   public static class_243 girlRenderShift(GirlEntity girl, float delta) {
      if (girlAnchor != null && dancingGirl(girl)) {
         class_243 var2 = girlAnchor.method_1020(girl.method_30950(delta));
         if (var2.method_1027() > 4.0) {
            return class_243.field_1353;
         } else if (active) {
            return var2;
         } else {
            float var3 = (float)((System.nanoTime() - poseStopNanos) / 1.0E9);
            return var2.method_1021(1.0F - ep.fade(var3 * 0.6F / 0.6F));
         }
      } else {
         return class_243.field_1353;
      }
   }

   public static int playerComboStartMs() {
      return playerComboStartMs;
   }

   ei() {
   }

   static void armSpecial(int special, int now) {
      int var2 = special;

      for (int var3 = special + 1; var3 < notes.size() && notes.autoBy(var3) == special; var2 = var3++) {
         if (!used[var3]) {
            armed[var3] = true;
         }
      }

      playerComboKind = Math.floorMod(notes.specialOrdinal(special), 3);
      playerComboStartMs = now;
      playerComboEndMs = (int)Math.max(now + 4.0 * song.beatMs, notes.timeMs[var2] + song.beatMs);
   }

   static float smoothStep(float u) {
      u = Math.max(0.0F, Math.min(1.0F, u));
      return u * u * (3.0F - 2.0F * u);
   }

   static float yawTo(class_243 from, class_243 to) {
      class_243 var2 = to.method_1020(from);
      return (float)(class_3532.method_15349(var2.field_1350, var2.field_1352) * (180.0 / Math.PI)) - 90.0F;
   }

   public static en girlPose(GirlEntity girl, float delta) {
      if (!dancingGirl(girl)) {
         return null;
      } else if (active) {
         float var3 = (float)((System.nanoTime() - startNanos) / 1.0E9);
         return ep.compute(girl, song, notes, songMsPrecise(), ep.fade(var3));
      } else {
         float var2 = (float)((System.nanoTime() - poseStopNanos) / 1.0E9);
         return ep.compute(girl, song, notes, poseStopMs, 1.0F - ep.fade(var2 * 0.6F / 0.6F));
      }
   }

   public static boolean isActive() {
      return active;
   }

   static void begin(class_310 client, int girl, int level, int track, float yaw, boolean autoPlay) {
      if (!dV.canStart(client)) {
         ClientPlayNetworking.send(Ev.DANCE_QUIT, PacketByteBufs.create());
      } else {
         stop(client, false);
         active = true;
         playerAnchor = null;
         girlAnchor = null;
         auto = autoPlay;
         girlId = girl;
         poseGirlId = girl;
         GameDifficulty[] var6 = GameDifficulty.values();
         difficulty = var6[Math.floorMod(level, var6.length)];
         song = rW.byOrdinal(track);
         notes = song.notes(difficulty);
         facing = yaw;
         used = new boolean[notes.size()];
         armed = new boolean[notes.size()];
         Arrays.fill(PRESS_COUNT, 0);
         playerComboEndMs = Integer.MIN_VALUE;
         playerComboStartMs = Integer.MIN_VALUE;
         cursor = 0;
         Arrays.fill(KEY_DOWN, false);
         Arrays.fill(HOLDING, -1);
         Arrays.fill(FLASH, 0.0F);
         Arrays.fill(PRESSED_AT, -100000);
         lastGrade = -1;
         combo = 0;
         shownGauge = 0.5F;
         gauge = 0.5F;
         score = 0;
         lastCombo = -1;
         finaleUntilNanos = 0L;
         savedPerspective = client.field_1690.method_31044();
         client.field_1690.method_31043(class_5498.field_26664);
         savedHudHidden = client.field_1690.field_1842;
         client.field_1690.field_1842 = true;
         savedInput = client.field_1724.field_3913;
         client.field_1724.field_3913 = new class_744();
         class_243[] var7 = shot(client, 0.0);
         camera = dR.spawn(client, var7[0], yawTo(var7[0], var7[1]), pitchTo(var7[0], var7[1]));
         startNanos = System.nanoTime();
         music = class_1109.method_4757(song.sound(), 1.0F, 1.0F);
         client.method_1483().method_4873(music);
      }
   }
}
