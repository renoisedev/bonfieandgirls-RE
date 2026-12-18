package ru.bonfiemod.obf;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class jr extends class_437 {
   private int[] board;
   private static final class_2960 GUITAR_BONUS = new class_2960("bonfie", "textures/gui/runner_guitar_bonus.png");
   private static final int GUITAR_PLAYER_W = 316;
   private static final int MENU_W = 1672;
   private static final int ART_W = 1664;
   private static final class_2960 EXTRAS = new class_2960("bonfie", "textures/gui/runner_extras.png");
   private static final int GUITAR_CELL_H = 128;
   private boolean endSent;
   private static final int GUITAR_PLAYER_CELL = 79;
   private static final int GUITAR_W = 256;
   private static final int GUITAR_H = 128;
   private int lastSoundSerial;
   private static final int OBSTACLE_SIZE = 128;
   private long lastFrameNanos;
   private static final class_2960 BONFIE_GUITAR = new class_2960("bonfie", "textures/gui/runner_bonfie_guitar.png");
   private int extraScene;
   private static final class_2960 GAME_OVER = new class_2960("bonfie", "textures/gui/minigame/bonfie_runner_game_over.png");
   private final float[] renderedObjectX;
   private static final class_2960 OBSTACLE_BLUE = new class_2960("bonfie", "textures/gui/runner_obstacle_blue.png");
   private static final class_2960 OBSTACLE_YELLOW = new class_2960("bonfie", "textures/gui/runner_obstacle_yellow.png");
   private static final int[] EXTRA_RECORDS = new int[]{500, 1000, 1500, 2000, 2500, 3000, 4000, 5000, 7000, 10000};
   private static final int BAT_W = 112;
   private static final class_2960 BAT = new class_2960("bonfie", "textures/gui/runner_bat.png");
   private boolean extrasOpen;
   private static final int EXTRA_H = 470;
   private static final int GUITAR_PLAYER_H = 237;
   private long lastObjectFrameNanos;
   private static final int MOVEMENT_CELL = 55;
   private static final int EXTRA_CELL_H = 94;
   private final boolean[] renderedObjectActive;
   private static final int BACKGROUND_H = 750;
   private final int entityId;
   private static final class_2960 BACKGROUND = new class_2960("bonfie", "textures/gui/runner_backgrounds.png");
   private float smoothBackgroundScroll;
   private static final class_2960 OBSTACLE_GREEN = new class_2960("bonfie", "textures/gui/runner_obstacle_green.png");
   private static final class_2960 OBSTACLE_PURPLE = new class_2960("bonfie", "textures/gui/runner_obstacle_purple.png");
   private static final int MOVEMENT_H = 165;
   private static final int BAT_CELL_W = 56;
   private static final int MOVEMENT_W = 220;
   private static final int GUITAR_CELL_W = 256;
   private static final int BAT_CELL_H = 31;
   private static final int BACKGROUND_W = 6250;
   private static final class_2960 BONFIE_MOVEMENT = new class_2960("bonfie", "textures/gui/runner_bonfie_movement.png");
   private static final class_2960 OBSTACLE_RED = new class_2960("bonfie", "textures/gui/runner_obstacle_red.png");
   private boolean adjustingVolume;
   private static final class_2960 OBSTACLE_TABLE = new class_2960("bonfie", "textures/gui/runner_obstacle_table.png");
   private static final int ART_H = 936;
   private static final int BAT_H = 62;
   private static final int MENU_H = 941;
   private static final class_2960 MENU = new class_2960("bonfie", "textures/gui/minigame/bonfie_runner_menu.png");
   private long boardStepNanos;
   private final long sessionId = de.sessionId();
   private static final int EXTRA_W = 640;
   private static final int EXTRA_CELL_W = 64;
   private int ticks;
   private long lastTickNanos;
   private int outcome;
   private int[] previousBoard;
   private long boardReceivedNanos;

   private void drawHud(class_332 ctx) {
      int var2 = Math.max(1, Math.min(2, Math.round(this.field_22790 / 430.0F)));
      int var3 = Math.max(31, 11 + 10 * var2);
      ctx.method_25294(0, 0, this.field_22789, var3, -1592653285);
      class_5250 var4 = class_2561.method_43469("bonfie.game.bonfie_runner.score", new Object[]{this.value(0)});
      this.drawNeonText(ctx, var4, 12, 7, var2, -6145);
      class_5250 var5 = class_2561.method_43469("bonfie.game.bonfie_runner.record", new Object[]{this.value(1)});
      this.drawNeonText(ctx, var5, this.field_22789 - 12 - this.field_22793.method_27525(var5) * var2, 7, var2, -6145);
   }

   public void addLine(class_2561 line) {
   }

   private void drawNeonText(class_332 ctx, class_2561 text, int x, int y, float scale, int color) {
      int var7 = Math.max(1, Math.round(scale));
      ctx.method_51448().method_22903();
      ctx.method_51448().method_46416(x, y, 0.0F);
      ctx.method_51448().method_22905(var7, var7, 1.0F);
      ctx.method_27535(this.field_22793, text, 0, 0, color);
      ctx.method_51448().method_22909();
   }

   private float overlayScale() {
      return Math.min(1.0F, Math.min(this.field_22789 / 640.0F, this.field_22790 / 360.0F));
   }

   private int overlayHeight() {
      return Math.round(this.field_22790 / this.overlayScale());
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.menuActive() && this.extrasOpen && keyCode == 256) {
         if (this.extraScene >= 0) {
            this.extraScene = -1;
         } else {
            this.extrasOpen = false;
         }

         return true;
      } else if (!this.menuActive() || this.extrasOpen || keyCode != 257 && keyCode != 32) {
         if (keyCode == 256 && !this.menuActive() && this.outcome == 0) {
            this.send(3);
            return true;
         } else if (this.outcome == 0 || keyCode != 257 && keyCode != 32) {
            byte var4 = switch (keyCode) {
               case 32, 87, 265 -> 0;
               case 83, 264 -> 1;
               default -> -1;
            };
            if (var4 >= 0 && this.outcome == 0 && !this.menuActive()) {
               this.send(var4);
               return true;
            } else {
               return super.method_25404(keyCode, scanCode, modifiers);
            }
         } else {
            this.restart();
            return true;
         }
      } else {
         this.send(4);
         return true;
      }
   }

   public void applyTurn(int[] afterPlayer, int[] afterGirl, int outcome, List<class_2561> lines, StakeItem stake, int stakeAmount) {
      boolean var7 = this.menuActive();
      boolean var8 = this.paused();
      int[] var9 = afterGirl == null ? afterPlayer : afterGirl;
      long var10 = System.nanoTime();
      this.previousBoard = this.board == null ? var9 : this.board;
      if (this.boardReceivedNanos != 0L) {
         this.boardStepNanos = Math.max(20000000L, Math.min(200000000L, var10 - this.boardReceivedNanos));
      }

      this.board = var9;
      this.boardReceivedNanos = var10;
      this.outcome = outcomex;
      this.lastTickNanos = var10;
      this.playStateSound();
      if (var7 != this.menuActive() || var8 != this.paused() || outcomex != 0) {
         pk.stop();
      }
   }

   private int stageGround() {
      return this.field_22790 * 92 / 100;
   }

   private void drawPlayer(class_332 ctx) {
      boolean var2 = this.value(3) != 0 && this.value(2) == 0;
      int var3 = this.value(2);
      byte var4;
      int var5;
      if (var2) {
         var4 = 1;
         var5 = (int)(this.visualTicks() / 4.0F) & 3;
      } else if (var3 > 0) {
         var4 = 2;
         var5 = Math.min(3, Math.max(0, (31 - var3) / 8));
      } else {
         var4 = 0;
         var5 = (int)(this.visualTicks() / 3.0F) & 3;
      }

      int var6 = Math.max(104, this.field_22790 * 252 / 1000);
      int var7 = var3 * Math.max(1, this.field_22790 / 700);
      int var8 = this.stageGround() - var7;
      int var9 = this.field_22789 * 13 / 100 + Math.min(this.field_22789 * 4 / 100, var3 * this.field_22789 / 3500);
      if (this.value(38) != 0) {
         int var10 = Math.round(var6 * 79 / 55.0F);
         int var11 = var9 - var10 * 48 / 100;
         int var12 = var8 - var10 + Math.round(var6 * 31 / 100.0F);
         ctx.method_25293(BONFIE_GUITAR, var11, var12, var10, var10, var5 * 79.0F, var4 * 79.0F, 79, 79, 316, 237);
      } else {
         int var13 = var9 - var6 * 48 / 100;
         int var14 = var8 - var6;
         ctx.method_25293(BONFIE_MOVEMENT, var13, var14, var6, var6, var5 * 55.0F, var4 * 55.0F, 55, 55, 220, 165);
      }
   }

   public boolean method_25421() {
      return false;
   }

   private void pushOverlay(class_332 ctx) {
      ctx.method_51448().method_22903();
      float var2 = this.overlayScale();
      ctx.method_51448().method_22905(var2, var2, 1.0F);
   }

   private void drawBat(class_332 ctx, int x, int y) {
      int var4 = Math.max(38, this.field_22790 * 12 / 100) * 70 / 100;
      int var5 = var4 * 56 / 31;
      int var6 = (int)(this.visualTicks() / 1.5F) & 3;
      ctx.method_25293(BAT, x - var5 / 2, y - var4 / 2, var5, var4, (var6 & 1) * 56.0F, (var6 >> 1) * 31.0F, 56, 31, 112, 62);
   }

   private void endSession() {
      if (!this.endSent) {
         this.endSent = true;
         de.end(this.sessionId);
      }
   }

   private float smoothObjectX(int slot, float targetX, float smoothing) {
      if (this.renderedObjectActive[slot] && !(targetX > this.renderedObjectX[slot] + 75.0F)) {
         this.renderedObjectX[slot] = this.renderedObjectX[slot] + (targetX - this.renderedObjectX[slot]) * smoothing;
         return this.renderedObjectX[slot];
      } else {
         this.renderedObjectActive[slot] = true;
         this.renderedObjectX[slot] = targetX;
         return targetX;
      }
   }

   private boolean paused() {
      return this.value(5) != 0;
   }

   private void restart() {
      this.endSession();
      iu.send(this.entityId, MiniGame.BONFIE_RUNNER, jI.runnerDifficulty());
   }

   private static boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) {
      return mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (this.menuActive() || this.paused() || this.outcome != 0) {
         mouseX /= this.overlayScale();
         mouseY /= this.overlayScale();
      }

      int var6 = this.overlayWidth();
      int var7 = this.overlayHeight();
      int var8 = var6 / 2;
      if (button == 0 && this.paused()) {
         if (inside(mouseX, mouseY, var6 / 2 - 74, var7 / 2 + 23, 148, 30)) {
            this.exitToGames();
         }

         return true;
      } else if (button == 0 && this.menuActive()) {
         int var9 = this.menuButtonX();
         int var10 = this.menuButtonWidth();
         int var11 = this.menuButtonY();
         if (this.extrasOpen) {
            if (inside(mouseX, mouseY, var6 / 2 - 74, var7 - 38, 148, 28)) {
               if (this.extraScene >= 0) {
                  this.extraScene = -1;
               } else {
                  this.extrasOpen = false;
               }

               return true;
            } else {
               if (this.extraScene < 0) {
                  this.selectExtra(mouseX, mouseY);
               }

               return true;
            }
         } else {
            if (inside(mouseX, mouseY, var9, var11 + 188, var10, 18)) {
               this.adjustingVolume = true;
               this.updateVolume(mouseX);
            } else if (inside(mouseX, mouseY, var9, var11, var10, 38)) {
               this.send(4);
            } else if (inside(mouseX, mouseY, var9, var11 + 51, var10, 38)) {
               this.extrasOpen = true;
               this.extraScene = -1;
            } else if (inside(mouseX, mouseY, var9, var11 + 102, var10, 38)) {
               this.exitToGames();
            }

            return true;
         }
      } else if (button == 0 && this.outcome != 0) {
         if (inside(mouseX, mouseY, var8 - 158, var7 / 2 - 16, 146, 40)) {
            this.restart();
         } else if (inside(mouseX, mouseY, var8 + 12, var7 / 2 - 16, 146, 40)) {
            this.exitToGames();
         }

         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }

   private void drawMenu(class_332 ctx) {
      int var2 = this.overlayWidth();
      int var3 = this.overlayHeight();
      ctx.method_25293(MENU, 0, 0, var2, var3, 0.0F, 0.0F, 1672, 941, 1672, 941);
      int var4 = this.menuButtonX();
      int var5 = this.menuButtonWidth();
      int var6 = this.menuButtonY();
      this.drawNeonCentered(ctx, class_2561.method_43471("bonfie.game.bonfie_runner.menu_title"), var4 + var5 / 2, var6 - 47, 1.85F, -18192);
      this.drawPixelButton(ctx, var4, var6, var5, 38, class_2561.method_43471("bonfie.game.bonfie_runner.start"), -7591841);
      this.drawPixelButton(ctx, var4, var6 + 51, var5, 38, class_2561.method_43471("bonfie.game.bonfie_runner.extras"), -11453561);
      this.drawPixelButton(ctx, var4, var6 + 102, var5, 38, class_2561.method_43471("bonfie.game.bonfie_runner.exit"), -10538642);
      this.drawNeonCentered(ctx, class_2561.method_43471("bonfie.game.bonfie_runner.controls"), var4 + var5 / 2, var6 + 154, 1.0F, -9734);
      this.drawVolumeSlider(ctx, var4, var6 + 176, var5);
   }

   private int value(int index) {
      return this.board != null && index >= 0 && index < this.board.length ? this.board[index] : 0;
   }

   private boolean menuActive() {
      return this.value(4) != 0;
   }

   private void updateVolume(double mouseX) {
      int var3 = this.menuButtonX();
      int var4 = this.menuButtonWidth();
      int var5 = Math.round((float)((mouseX - var3 - 3.0) * 100.0 / Math.max(1, var4 - 6)));
      cI.setRunnerMusicVolume(var5);
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      if (this.menuActive()) {
         this.pushOverlay(ctx);
         if (this.extrasOpen) {
            this.drawExtras(ctx);
         } else {
            this.drawMenu(ctx);
         }

         ctx.method_51448().method_22909();
         super.method_25394(ctx, mouseX, mouseY, delta);
      } else if (this.outcome != 0) {
         this.pushOverlay(ctx);
         this.drawGameOver(ctx);
         ctx.method_51448().method_22909();
         super.method_25394(ctx, mouseX, mouseY, delta);
      } else {
         this.drawStage(ctx);
         this.drawPlayer(ctx);
         this.drawObjects(ctx);
         this.drawCrt(ctx);
         this.drawHud(ctx);
         if (this.paused()) {
            this.pushOverlay(ctx);
            this.drawPause(ctx);
            ctx.method_51448().method_22909();
         }

         super.method_25394(ctx, mouseX, mouseY, delta);
      }
   }

   public boolean method_16803(int keyCode, int scanCode, int modifiers) {
      if (keyCode == 83 || keyCode == 264) {
         this.send(2);
      }

      return super.method_16803(keyCode, scanCode, modifiers);
   }

   private void drawNeonCentered(class_332 ctx, class_2561 text, int center, int y, float scale, int color) {
      int var7 = Math.max(1, Math.round(scale));
      this.drawNeonText(ctx, text, center - this.field_22793.method_27525(text) * var7 / 2, y, var7, color);
   }

   private void drawPause(class_332 ctx) {
      int var2 = this.overlayWidth();
      int var3 = this.overlayHeight();
      ctx.method_25294(0, 0, var2, var3, -1895167984);
      this.drawNeonCentered(ctx, class_2561.method_43471("bonfie.game.bonfie_runner.pause"), var2 / 2, var3 / 2 - 15, 2.0F, -9222);
      this.drawPixelButton(ctx, var2 / 2 - 74, var3 / 2 + 23, 148, 30, class_2561.method_43471("bonfie.game.bonfie_runner.exit"), -10538642);
   }

   private int menuButtonWidth() {
      return Math.min(280, Math.max(172, this.overlayWidth() / 5));
   }

   public jr(int entityId, int[] board, int outcome, StakeItem stake, int stakeAmount) {
      super(class_2561.method_43471("bonfie.game.bonfie_runner.name"));
      this.lastSoundSerial = -1;
      this.boardStepNanos = 50000000L;
      this.extraScene = -1;
      this.renderedObjectX = new float[7];
      this.renderedObjectActive = new boolean[7];
      this.entityId = entityIdx;
      this.board = boardx;
      this.previousBoard = boardx;
      this.boardReceivedNanos = System.nanoTime();
      this.outcome = outcomex;
   }

   private int menuButtonY() {
      return this.overlayHeight() / 2 - 82;
   }

   private void playStateSound() {
      int var1 = this.value(9);
      if (var1 != 0 && var1 != this.lastSoundSerial && this.field_22787 != null && this.field_22787.field_1724 != null) {
         this.lastSoundSerial = var1;

         class_3414 var2 = switch (this.value(8)) {
            case 1 -> Hn.GAME_RUNNER_UP;
            case 2 -> class_3417.field_14627;
            case 3 -> class_3417.field_15115;
            case 4 -> class_3417.field_15150;
            default -> null;
         };
         if (var2 != null) {
            this.field_22787.field_1724.method_5783(var2, 0.72F, 1.05F);
         }
      }
   }

   private float visualTicks() {
      if (this.menuActive()) {
         return (float)(System.nanoTime() % 60000000000L) / 5.0E7F;
      } else if (this.paused()) {
         return this.ticks;
      } else {
         float var1 = this.ticks + Math.min(1.0F, (float)(System.nanoTime() - this.lastTickNanos) / 5.0E7F);
         return var1 * Math.max(0.7F, this.value(6) / 13.0F);
      }
   }

   private int menuButtonX() {
      return this.overlayWidth() * 53 / 100;
   }

   private void drawPixelButton(class_332 ctx, int x, int y, int w, int h, class_2561 label, int color) {
      ctx.method_25294(x - 4, y - 4, x + w + 4, y + h + 4, -234420725);
      ctx.method_25294(x - 2, y - 2, x + w + 2, y + h + 2, -883259);
      ctx.method_25294(x, y, x + w, y + h, color);
      ctx.method_25294(x + 3, y + 3, x + w - 3, y + 6, 2013265919);
      ctx.method_25294(x + 3, y + h - 6, x + w - 3, y + h - 3, 1678509846);
      this.drawNeonCentered(ctx, label, x + w / 2, y + h / 2 - 6, 1.08F, -1);
   }

   private void send(int command) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(command);
      ClientPlayNetworking.send(Ev.MINIGAME_MOVE, var2);
   }

   private int overlayWidth() {
      return Math.round(this.field_22789 / this.overlayScale());
   }

   public void method_25432() {
      pk.stop();
      this.endSession();
      super.method_25432();
   }

   private void exitToGames() {
      this.endSession();
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new jF(this.entityId));
      }
   }

   private void drawExtras(class_332 ctx) {
      int var2 = this.overlayWidth();
      int var3 = this.overlayHeight();
      ctx.method_25293(MENU, 0, 0, var2, var3, 0.0F, 0.0F, 1672, 941, 1672, 941);
      ctx.method_25294(0, 0, var2, var3, -1710750191);
      int var4 = this.value(1);
      this.drawNeonCentered(ctx, class_2561.method_43471("bonfie.game.bonfie_runner.extras"), var2 / 2, 18, 2.0F, -6406);
      this.drawNeonCentered(ctx, class_2561.method_43469("bonfie.game.bonfie_runner.extras_record", new Object[]{var4}), var2 / 2, 45, 1.0F, -9734);
      if (this.extraScene >= 0) {
         int var5 = Math.max(1, Math.min((var2 - 32) / 64, (var3 - 120) / 94));
         int var6 = 64 * var5;
         int var7 = 94 * var5;
         int var8 = this.extraScene / 2;
         int var9 = this.extraScene % 2 * 5 + (int)(this.visualTicks() / 3.0F) % 5;
         int var10 = var2 / 2 - var6 / 2;
         int var11 = 68 + Math.max(0, (var3 - 120 - var7) / 2);
         ctx.method_25294(var10 - 8, var11 - 8, var10 + var6 + 8, var11 + var7 + 8, -1391260384);
         ctx.method_25293(EXTRAS, var10, var11, var6, var7, var9 * 64.0F, var8 * 94.0F, 64, 94, 640, 470);
         this.drawNeonCentered(
            ctx,
            class_2561.method_43469("bonfie.game.bonfie_runner.extra_scene", new Object[]{this.extraScene + 1, EXTRA_RECORDS[this.extraScene]}),
            var2 / 2,
            var11 + var7 + 10,
            1.0F,
            -9734
         );
      } else {
         this.drawNeonCentered(ctx, class_2561.method_43471("bonfie.game.bonfie_runner.extras_choose"), var2 / 2, Math.max(75, var3 / 4), 1.0F, -9734);
      }

      int var17 = Math.min(460, var2 - 80);
      int var18 = (var17 - 10) / 2;
      int var19 = var2 / 2 - var17 / 2;
      int var20 = Math.max(14, Math.min(18, var3 / 42));
      int var21 = Math.max(110, var3 - 5 * (var20 + 4) - 42);

      for (int var22 = 0; this.extraScene < 0 && var22 < EXTRA_RECORDS.length; var22++) {
         int var23 = var22 & 1;
         int var12 = var22 / 2;
         int var13 = var19 + var23 * (var18 + 10);
         int var14 = var21 + var12 * (var20 + 5);
         boolean var15 = var4 >= EXTRA_RECORDS[var22];
         class_5250 var16 = var15
            ? class_2561.method_43469("bonfie.game.bonfie_runner.extra_scene", new Object[]{var22 + 1, EXTRA_RECORDS[var22]})
            : class_2561.method_43469("bonfie.game.bonfie_runner.extra_locked", new Object[]{EXTRA_RECORDS[var22]});
         this.drawPixelButton(ctx, var13, var14, var18, var20, var16, var15 ? -11453561 : -13225926);
      }

      this.drawPixelButton(ctx, var2 / 2 - 74, var3 - 38, 148, 28, class_2561.method_43471("bonfie.game.bonfie_runner.back"), -10538642);
   }

   private void drawVolumeSlider(class_332 ctx, int x, int y, int sliderWidth) {
      int var5 = cI.getRunnerMusicVolume();
      this.drawNeonCentered(ctx, class_2561.method_43469("bonfie.game.bonfie_runner.volume", new Object[]{var5}), x + sliderWidth / 2, y, 1.0F, -6145);
      int var6 = y + 14;
      int var7 = (sliderWidth - 6) * var5 / 100;
      ctx.method_25294(x - 2, var6 - 2, x + sliderWidth + 2, var6 + 10, -16120048);
      ctx.method_25294(x, var6, x + sliderWidth, var6 + 8, -12770996);
      ctx.method_25294(x + 3, var6 + 3, x + 3 + var7, var6 + 5, -18968);
      int var8 = x + 3 + var7;
      ctx.method_25294(var8 - 3, var6 - 2, var8 + 4, var6 + 10, -1);
   }

   private void selectExtra(double mouseX, double mouseY) {
      int var5 = this.overlayWidth();
      int var6 = this.overlayHeight();
      int var7 = Math.min(460, var5 - 80);
      int var8 = (var7 - 10) / 2;
      int var9 = var5 / 2 - var7 / 2;
      int var10 = Math.max(14, Math.min(18, var6 / 42));
      int var11 = Math.max(110, var6 - 5 * (var10 + 4) - 42);
      int var12 = this.value(1);

      for (int var13 = 0; var13 < EXTRA_RECORDS.length; var13++) {
         int var14 = var9 + (var13 & 1) * (var8 + 10);
         int var15 = var11 + var13 / 2 * (var10 + 5);
         if (var12 >= EXTRA_RECORDS[var13] && inside(mouseX, mouseY, var14, var15, var8, var10)) {
            this.extraScene = var13;
            return;
         }
      }
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      if (this.adjustingVolume && button == 0) {
         this.adjustingVolume = false;
         cI.flush();
         return true;
      } else {
         return super.method_25406(mouseX, mouseY, button);
      }
   }

   private void drawBonus(class_332 ctx, int x, int y) {
      int var4 = Math.max(28, this.field_22790 * 6 / 100);
      int var5 = var4 * 256 / 128;
      int var6 = x - var5 / 2;
      int var7 = y - var4 / 2;
      ctx.method_25293(GUITAR_BONUS, var6, var7, var5, var4, 0.0F, 0.0F, 256, 128, 256, 128);
   }

   public boolean method_25403(double mouseX, double mouseY, int button, double dx, double dy) {
      if (this.adjustingVolume && button == 0) {
         this.updateVolume(mouseX / this.overlayScale());
         return true;
      } else {
         return super.method_25403(mouseX, mouseY, button, dx, dy);
      }
   }

   private void drawGameOver(class_332 ctx) {
      int var2 = this.overlayWidth();
      int var3 = this.overlayHeight();
      int var4 = var2 / 2;
      ctx.method_25293(GAME_OVER, 0, 0, var2, var3, 0.0F, 0.0F, 1664, 936, 1664, 936);
      this.drawNeonCentered(ctx, class_2561.method_43471("bonfie.game.bonfie_runner.over"), var4, var3 / 2 - 61, 2.15F, -23107);
      this.drawPixelButton(ctx, var4 - 158, var3 / 2 - 16, 146, 40, class_2561.method_43471("bonfie.game.bonfie_runner.again"), -7196590);
      this.drawPixelButton(ctx, var4 + 12, var3 / 2 - 16, 146, 40, class_2561.method_43471("bonfie.game.bonfie_runner.exit"), -10538642);
   }

   private void drawCrt(class_332 ctx) {
      ctx.method_25294(0, 0, this.field_22789, 2, -2145972195);
      ctx.method_25294(0, this.field_22790 - 2, this.field_22789, this.field_22790, -2145972195);
   }

   private void drawObjects(class_332 ctx) {
      int var2 = this.stageGround();
      long var3 = System.nanoTime();
      float var5 = Math.min(1.0F, Math.max(0.0F, (float)(var3 - this.lastObjectFrameNanos)) / 6.0E7F);
      this.lastObjectFrameNanos = var3;

      for (int var6 = 0; var6 < 7; var6++) {
         int var7 = DL.objectIndex(var6);
         int var8 = this.value(var7);
         if (var8 >= 146 && var8 <= 1200) {
            int var9 = Math.round(this.smoothObjectX(var6, this.interpolatedObjectX(var6, var8), var5) * this.field_22789 / 1120.0F);
            int var10 = this.value(var7 + 1);
            int var11 = var2 - this.value(var7 + 2) * Math.max(1, this.field_22790 / 350);
            switch (var10) {
               case 0:
               case 1:
                  int var12 = this.value(DL.objectVariantIndex(var6));
                  if (var12 >= 0 && var12 <= 5) {
                     this.drawObstacle(ctx, var9, var2, var12);
                  }
                  break;
               case 2:
                  this.drawBat(ctx, var9, var11);
                  break;
               case 3:
                  this.drawBonus(ctx, var9, var11);
            }
         } else {
            this.renderedObjectActive[var6] = false;
         }
      }
   }

   private float interpolatedObjectX(int slot, int currentX) {
      if (this.previousBoard != null && this.boardReceivedNanos != 0L) {
         int var3 = DL.objectIndex(slot);
         if (var3 >= this.previousBoard.length) {
            return currentX;
         } else {
            int var4 = this.previousBoard[var3];
            if (var4 >= 0 && currentX >= 0) {
               float var5 = Math.min(1.0F, (float)(System.nanoTime() - this.boardReceivedNanos) / (float)this.boardStepNanos);
               return var4 + (currentX - var4) * var5;
            } else {
               return currentX;
            }
         }
      } else {
         return currentX;
      }
   }

   protected void method_25426() {
      pk.stop();
      this.lastFrameNanos = System.nanoTime();
      this.lastTickNanos = this.lastFrameNanos;
      this.smoothBackgroundScroll = 0.0F;
      this.lastObjectFrameNanos = this.lastFrameNanos;

      for (int var1 = 0; var1 < this.renderedObjectActive.length; var1++) {
         this.renderedObjectActive[var1] = false;
      }
   }

   private void drawStage(class_332 ctx) {
      int var2 = Math.max(1, Math.round((float)(750 * this.field_22789) / this.field_22790));
      int var3 = Math.floorMod(Math.round(this.smoothBackgroundScroll() * 1.15F), 6250);
      int var4 = Math.min(var2, 6250 - var3);
      int var5 = Math.round((float)(this.field_22789 * var4) / var2);
      ctx.method_25293(BACKGROUND, 0, 0, var5, this.field_22790, var3, 0.0F, var4, 750, 6250, 750);
      if (var5 < this.field_22789) {
         ctx.method_25293(BACKGROUND, var5, 0, this.field_22789 - var5, this.field_22790, 0.0F, 0.0F, var2 - var4, 750, 6250, 750);
      }
   }

   private void drawObstacle(class_332 ctx, int x, int ground, int variant) {
      int var5 = Math.max(42, this.field_22790 * 10 / 100) * 265 / 100;

      class_2960 var6 = switch (variant) {
         case 0 -> OBSTACLE_PURPLE;
         case 1 -> OBSTACLE_YELLOW;
         case 2 -> OBSTACLE_TABLE;
         case 3 -> OBSTACLE_RED;
         case 4 -> OBSTACLE_BLUE;
         default -> OBSTACLE_GREEN;
      };
      int var7 = ground - var5 + Math.max(2, var5 / 28);
      ctx.method_25293(var6, x - var5 / 2, var7, var5, var5, 0.0F, 0.0F, 128, 128, 128, 128);
   }

   private float smoothBackgroundScroll() {
      long var1 = System.nanoTime();
      long var3 = Math.max(0L, Math.min(100000000L, var1 - this.lastFrameNanos));
      this.lastFrameNanos = var1;
      if (!this.menuActive() && this.outcome == 0 && !this.paused()) {
         this.smoothBackgroundScroll = this.smoothBackgroundScroll + (float)(var3 * Math.max(1, this.value(6))) / 5.0E7F;
      }

      return this.smoothBackgroundScroll;
   }

   public void method_25393() {
      if (!this.menuActive() && this.outcome == 0 && !this.paused()) {
         this.ticks++;
      }

      if (this.menuActive()) {
         pk.playMenu();
      } else if (this.outcome == 0 && !this.paused()) {
         pk.playRun();
      } else {
         pk.stop();
      }
   }
}
