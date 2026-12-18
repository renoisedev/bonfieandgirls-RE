package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1109;
import net.minecraft.class_1309;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import org.lwjgl.glfw.GLFW;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class gf extends class_437 {
   private boolean visualReady;
   private int panelTop;
   private static final int CELL = 12;
   private final float[] enemyX;
   private int outcome;
   private int introTicks;
   private int[] board;
   private float playerY;
   private static final int PANEL_W = 316;
   private int lastDirection;
   private static final int PANEL_H = 217;
   private int firePacketCooldown;
   private boolean firing;
   private class_1109 themeSound;
   private final long sessionId = de.sessionId();
   private long lastFrameNanos;
   private boolean introStartSent;
   private static final int PAD = 8;
   private int movementSoundCooldown;
   private final int entityId;
   private boolean themeStarted;
   private static final int CHAT_LINES = 8;
   private int animationTicks;
   private final List<class_2561> chat = new ArrayList<>();
   private static final int TITLE_H = 18;
   private static final int CHAT_W = 136;
   private float playerX;
   private static final int FIELD = 156;
   private int panelLeft;
   private final float[] enemyY;

   private static float targetColumn(int cell) {
      return inside(cell) ? column(cell) : -2.0F;
   }

   private static int oldValue(int[] state, int index) {
      return index >= 0 && index < state.length ? state[index] : -1;
   }

   private void sendInput(int command) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(command);
      ClientPlayNetworking.send(Ev.MINIGAME_MOVE, var2);
   }

   private void drawSide(class_332 ctx, int x, int y, iV palette) {
      ctx.method_25294(x, y, x + 136, y + 46, -2012213226);
      ctx.method_27535(this.field_22793, class_2561.method_43471(iX.speakerName(this.entityId)), x + 5, y + 4, palette.title());
      if (this.field_22787 != null && this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.entityId) instanceof class_1309 var5) {
         ctx.method_44379(x + 1, y + 12, x + 136 - 1, y + 46);
         class_490.method_2486(ctx, x + 68, y + 138, 44, 0.0F, 0.0F, var5);
         ctx.method_44380();
      }

      int var11 = y + 53;

      for (class_2561 var7 : this.chat) {
         for (class_5481 var10 : this.field_22793.method_1728(var7, 128)) {
            if (var11 > y + 156 - 10) {
               return;
            }

            ctx.method_35720(this.field_22793, var10, x + 4, var11, palette.label());
            var11 += 10;
         }

         var11 += 2;
      }
   }

   private void drawBullet(class_332 ctx, int fieldX, int fieldY, int cell, int color) {
      if (inside(cell)) {
         int var6 = fieldX + column(cell) * 12 + 6 - 1;
         int var7 = fieldY + row(cell) * 12 + 6 - 1;
         ctx.method_25294(var6, var7, var6 + 3, var7 + 3, color);
      }
   }

   private void playStateSounds(int[] oldState, int[] newState) {
      if (oldState != null && newState != null) {
         if (this.pinkTankDestroyed(oldState)) {
            this.play(Hn.GAME_TANK_PINK_DESTROY, 0.9F);
         } else if (oldValue(oldState, 173) > this.value(173) || oldValue(oldState, 181) > this.value(181)) {
            this.play(Hn.GAME_TANK_HIT, 0.9F);
         } else if (oldValue(oldState, 205) < 0 && this.value(205) >= 0) {
            this.play(Hn.GAME_TANK_BONUS, 0.7F);
         } else if (oldValue(oldState, 205) >= 0 && this.value(205) < 0) {
            this.play(Hn.GAME_TANK_BONUS, 0.55F);
         } else if (this.newBullet(oldState, newState)) {
            this.play(Hn.GAME_TANK_SHOT, 0.75F);
         } else if (this.brickBroken(oldState, newState)) {
            this.play(Hn.GAME_TANK_BRICK, 0.7F);
         } else if (oldValue(oldState, 181) < this.value(181)) {
            this.play(Hn.GAME_TANK_SPAWN, 0.7F);
         } else if (oldValue(oldState, 169) != this.value(169) && this.movementSoundCooldown == 0) {
            this.play(Hn.GAME_TANK_MOVE, 0.25F);
            this.movementSoundCooldown = 3;
         }
      }
   }

   private static boolean inside(int cell) {
      return cell >= 0 && cell < 169;
   }

   protected void method_25426() {
      this.panelLeft = (this.field_22789 - 316) / 2;
      this.panelTop = Math.max(4, (this.field_22790 - 217) / 2);
      this.lastFrameNanos = System.nanoTime();
      this.playIntroTheme();
   }

   private void drawFooter(class_332 ctx, int x, int y, iV palette) {
      ctx.method_25303(
         this.field_22793, class_2561.method_43469("bonfie.game.battle_city.lives", new Object[]{this.value(173)}).getString(), x, y, palette.title()
      );
      String var5 = class_2561.method_43469(
            "bonfie.game.battle_city.wave", new Object[]{this.value(176), this.value(180), this.value(177), this.value(178), this.value(181)}
         )
         .getString();
      ctx.method_25303(this.field_22793, var5, x + 60, y, palette.subtitle());
      int var6 = this.value(207);
      int var7 = this.value(208);
      class_5250 var8 = this.isIntroActive()
         ? class_2561.method_43469("bonfie.game.battle_city.intro", new Object[]{Math.max(1, (this.introTicks + 19) / 20)})
         : (
            this.outcome == 1
               ? class_2561.method_43471("bonfie.game.you_win")
               : (
                  this.outcome == 2
                     ? class_2561.method_43471("bonfie.game.she_wins")
                     : (
                        var7 > 0
                           ? class_2561.method_43469("bonfie.game.battle_city.player_shield", new Object[]{(var7 + 19) / 20})
                           : (
                              var6 > 0
                                 ? class_2561.method_43469("bonfie.game.battle_city.base_shield", new Object[]{(var6 + 19) / 20})
                                 : class_2561.method_43471("bonfie.game.battle_city.controls")
                           )
                     )
               )
         );
      ctx.method_27535(this.field_22793, var8, x, y + 11, palette.label());
      ctx.method_27535(
         this.field_22793, class_2561.method_43469("bonfie.game.battle_city.score", new Object[]{this.value(182), this.value(183)}), x, y + 22, palette.title()
      );
   }

   public void addLine(class_2561 line) {
      this.chat.add(line);

      while (this.chat.size() > 8) {
         this.chat.remove(0);
      }
   }

   public void method_25393() {
      super.method_25393();
      this.animationTicks++;
      if (this.outcome == 0 && this.field_22787 != null) {
         if (this.isIntroActive()) {
            if (!this.introStartSent && --this.introTicks <= 0) {
               this.sendInput(6);
               this.introStartSent = true;
            }
         } else {
            long var1 = this.field_22787.method_22683().method_4490();
            int var3 = this.heldDirection(var1);
            if (var3 != this.lastDirection) {
               this.sendInput(var3);
               this.lastDirection = var3;
            }

            boolean var4 = GLFW.glfwGetKey(var1, 32) == 1;
            if (this.firePacketCooldown > 0) {
               this.firePacketCooldown--;
            }

            if (var4 && (!this.firing || this.firePacketCooldown == 0)) {
               this.sendInput(4);
               this.firePacketCooldown = 6;
            }

            this.firing = var4;
            if (this.movementSoundCooldown > 0) {
               this.movementSoundCooldown--;
            }
         }
      }
   }

   private void playIntroTheme() {
      if (this.isIntroActive() && !this.themeStarted && this.field_22787 != null) {
         this.themeSound = class_1109.method_4758(Hn.GAME_TANK_THEME, 0.75F);
         this.field_22787.method_1483().method_4873(this.themeSound);
         this.themeStarted = true;
      }
   }

   private static float approach(float current, float target, float alpha) {
      if (target < 0.0F) {
         return -2.0F;
      } else {
         return !(current < 0.0F) && !(Math.abs(current - target) > 2.5F) ? current + (target - current) * alpha : target;
      }
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.updateVisuals();
      this.method_25420(ctx);
      iV var5 = iX.paletteFor(iX.companionVariant(this.entityId));
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, 316, 217, var5);
      ctx.method_27534(this.field_22793, this.field_22785, this.panelLeft + 158, this.panelTop + 5, var5.title());
      int var6 = this.panelLeft + 8;
      int var7 = this.panelTop + 18;
      ctx.method_25294(var6, var7, var6 + 156, var7 + 156, -16579577);
      this.drawArena(ctx, var6, var7, var5);
      this.drawSide(ctx, var6 + 156 + 8, var7, var5);
      this.drawFooter(ctx, var6, var7 + 156 + 6, var5);
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   private void drawBush(class_332 ctx, int fieldX, int fieldY, int cell) {
      int var5 = fieldX + column(cell) * 12;
      int var6 = fieldY + row(cell) * 12;
      ctx.method_25294(var5 + 1, var6 + 2, var5 + 12 - 1, var6 + 12 - 2, -1305510337);
      ctx.method_25294(var5 + 3, var6, var5 + 12 - 3, var6 + 12, -1303799217);
      ctx.method_25294(var5 + 2, var6 + 4, var5 + 12 - 4, var6 + 6, -1301629353);
   }

   public boolean method_25421() {
      return false;
   }

   private void drawIntro(class_332 ctx, int fieldX, int fieldY) {
      ctx.method_25294(fieldX + 8, fieldY + 78 - 16, fieldX + 156 - 8, fieldY + 78 + 16, -653129192);
      ctx.method_27534(
         this.field_22793,
         class_2561.method_43469("bonfie.game.battle_city.intro", new Object[]{Math.max(1, (this.introTicks + 19) / 20)}),
         fieldX + 78,
         fieldY + 78 - 5,
         -18980
      );
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.outcome == 0 || keyCode != 257 && keyCode != 32) {
         return super.method_25404(keyCode, scanCode, modifiers);
      } else {
         de.end(this.sessionId);
         iu.send(this.entityId, MiniGame.BATTLE_CITY, iu.difficulty());
         this.outcome = 0;
         this.chat.clear();
         this.visualReady = false;
         return true;
      }
   }

   private void snapVisuals() {
      this.playerX = targetColumn(this.value(169));
      this.playerY = targetRow(this.value(169));

      for (int var1 = 0; var1 < 4; var1++) {
         int var2 = this.value(DH.enemyIndex(var1));
         this.enemyX[var1] = targetColumn(var2);
         this.enemyY[var1] = targetRow(var2);
      }

      this.visualReady = this.board != null;
      this.lastFrameNanos = System.nanoTime();
   }

   private void drawArena(class_332 ctx, int x, int y, iV palette) {
      if (this.board != null && this.board.length >= 209) {
         for (int var5 = 0; var5 < 169; var5++) {
            int var6 = this.value(var5);
            if (var6 != 4) {
               this.drawTile(ctx, x, y, var5, var6);
            }
         }

         this.drawBase(ctx, x, y, this.value(174), -10172171);
         this.drawBase(ctx, x, y, this.value(175), -38280);
         this.drawBonus(ctx, x, y, this.value(205), this.value(206));
         this.drawTank(ctx, x, y, this.playerX, this.playerY, this.value(170), -10299137);

         for (int var9 = 0; var9 < 4; var9++) {
            int var12 = DH.enemyIndex(var9);
            boolean var7 = this.value(var12 + 4) != 0;
            int var8 = var7 ? ((this.animationTicks / 5 & 1) == 0 ? -41297 : -18980) : palette.accent();
            this.drawTank(ctx, x, y, this.enemyX[var9], this.enemyY[var9], this.value(var12 + 1), var8);
         }

         this.drawBullet(ctx, x, y, this.value(171), -1704961);

         for (int var10 = 0; var10 < 4; var10++) {
            this.drawBullet(ctx, x, y, this.value(DH.enemyIndex(var10) + 2), palette.title());
         }

         for (int var11 = 0; var11 < 169; var11++) {
            if (this.value(var11) == 4) {
               this.drawBush(ctx, x, y, var11);
            }
         }

         if (this.isIntroActive()) {
            this.drawIntro(ctx, x, y);
         }
      }
   }

   private int value(int index) {
      return this.board != null && index >= 0 && index < this.board.length ? this.board[index] : -1;
   }

   private static int column(int cell) {
      return cell % 13;
   }

   private void drawTile(class_332 ctx, int fieldX, int fieldY, int cell, int tile) {
      int var6 = fieldX + column(cell) * 12;
      int var7 = fieldY + row(cell) * 12;
      if (tile == 1) {
         ctx.method_25294(var6, var7, var6 + 12, var7 + 12, -3907268);
         ctx.method_25294(var6 + 1, var7 + 2, var6 + 12 - 1, var7 + 3, -7259348);
         ctx.method_25294(var6 + 6 - 1, var7, var6 + 6 + 1, var7 + 2, -7259348);
         ctx.method_25294(var6 + 2, var7 + 7, var6 + 12 - 1, var7 + 8, -7259348);
      } else if (tile == 2) {
         ctx.method_25294(var6, var7, var6 + 12, var7 + 12, -8814196);
         ctx.method_25294(var6 + 1, var7 + 1, var6 + 12 - 1, var7 + 12 - 1, -5327428);
         ctx.method_25294(var6 + 3, var7 + 3, var6 + 12 - 3, var7 + 12 - 3, -9866884);
      } else if (tile == 3) {
         ctx.method_25294(var6, var7, var6 + 12, var7 + 12, -14127196);
         ctx.method_25294(var6 + 1, var7 + 3, var6 + 12 - 2, var7 + 4, -10241574);
         ctx.method_25294(var6 + 3, var7 + 8, var6 + 12, var7 + 9, -11821368);
      }
   }

   public gf(int entityId, int[] board, int outcome, StakeItem stake, int stakeAmount) {
      super(class_2561.method_43471("bonfie.game.battle_city.name"));
      this.enemyX = new float[4];
      this.enemyY = new float[4];
      this.playerX = -2.0F;
      this.playerY = -2.0F;
      this.lastDirection = -1;
      this.entityId = entityIdx;
      this.board = boardx;
      this.outcome = outcomex;
      if (this.isIntroActive()) {
         this.beginIntro();
      }

      this.snapVisuals();
   }

   private void drawTank(class_332 ctx, int fieldX, int fieldY, float column, float row, int direction, int color) {
      if (!(column < 0.0F) && !(row < 0.0F)) {
         int var8 = Math.round(fieldX + column * 12.0F);
         int var9 = Math.round(fieldY + row * 12.0F);
         ctx.method_25294(var8 + 1, var9 + 2, var8 + 12 - 1, var9 + 12 - 2, -14342355);
         ctx.method_25294(var8 + 3, var9 + 1, var8 + 12 - 3, var9 + 12 - 1, -14342355);
         ctx.method_25294(var8 + 3, var9 + 3, var8 + 12 - 3, var9 + 12 - 3, color);
         ctx.method_25294(var8 + 5, var9 + 5, var8 + 7, var9 + 7, -855329);
         int var10 = (color & 16711422) >>> 1 | 0xFF000000;
         switch (direction) {
            case 0:
               ctx.method_25294(var8 + 5, var9, var8 + 7, var9 + 6, var10);
               break;
            case 1:
               ctx.method_25294(var8 + 6, var9 + 5, var8 + 12, var9 + 7, var10);
               break;
            case 2:
               ctx.method_25294(var8 + 5, var9 + 6, var8 + 7, var9 + 12, var10);
               break;
            case 3:
               ctx.method_25294(var8, var9 + 5, var8 + 6, var9 + 7, var10);
         }
      }
   }

   private void play(class_3414 sound, float volume) {
      if (this.field_22787 != null) {
         this.field_22787.method_1483().method_4873(class_1109.method_4758(sound, volume));
      }
   }

   private static int row(int cell) {
      return cell / 13;
   }

   private boolean newBullet(int[] oldState, int[] newState) {
      if (oldValue(oldState, 171) < 0 && this.value(171) >= 0) {
         return true;
      } else {
         for (int var3 = 0; var3 < 4; var3++) {
            int var4 = DH.enemyIndex(var3) + 2;
            if (oldValue(oldState, var4) < 0 && this.value(var4) >= 0) {
               return true;
            }
         }

         return false;
      }
   }

   private void drawBase(class_332 ctx, int fieldX, int fieldY, int cell, int color) {
      if (inside(cell)) {
         int var6 = fieldX + column(cell) * 12;
         int var7 = fieldY + row(cell) * 12;
         ctx.method_25294(var6 + 1, var7 + 1, var6 + 12 - 1, var7 + 12 - 1, -14408149);
         ctx.method_25294(var6 + 3, var7 + 2, var6 + 5, var7 + 10, -2369593);
         ctx.method_25294(var6 + 5, var7 + 2, var6 + 10, var7 + 6, color);
         ctx.method_25294(var6 + 5, var7 + 3, var6 + 9, var7 + 4, -14540250);
      }
   }

   public void method_25432() {
      if (this.field_22787 != null && this.themeSound != null) {
         this.field_22787.method_1483().method_4870(this.themeSound);
      }

      de.end(this.sessionId);
      super.method_25432();
   }

   private void beginIntro() {
      this.introTicks = 88;
      this.introStartSent = false;
      this.themeStarted = false;
      if (this.field_22787 != null && this.themeSound != null) {
         this.field_22787.method_1483().method_4870(this.themeSound);
      }

      this.themeSound = null;
      this.playIntroTheme();
   }

   private void updateVisuals() {
      if (this.visualReady && this.board != null) {
         long var1 = System.nanoTime();
         float var3 = Math.min(1.0F, (float)(var1 - this.lastFrameNanos) / 3.0E8F);
         float var4 = Math.min(1.0F, (float)(var1 - this.lastFrameNanos) / 5.0E8F);
         this.lastFrameNanos = var1;
         this.playerX = approach(this.playerX, targetColumn(this.value(169)), var3);
         this.playerY = approach(this.playerY, targetRow(this.value(169)), var3);

         for (int var5 = 0; var5 < 4; var5++) {
            int var6 = this.value(DH.enemyIndex(var5));
            float var7 = targetColumn(var6);
            float var8 = targetRow(var6);
            if (var7 < 0.0F) {
               this.enemyX[var5] = -2.0F;
               this.enemyY[var5] = -2.0F;
            } else {
               this.enemyX[var5] = approach(this.enemyX[var5], var7, var4);
               this.enemyY[var5] = approach(this.enemyY[var5], var8, var4);
            }
         }
      }
   }

   private boolean pinkTankDestroyed(int[] oldState) {
      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = DH.enemyIndex(var2);
         if (oldValue(oldState, var3) >= 0 && oldValue(oldState, var3 + 4) != 0 && this.value(var3) < 0) {
            return true;
         }
      }

      return false;
   }

   private int heldDirection(long window) {
      if (GLFW.glfwGetKey(window, 87) == 1 || GLFW.glfwGetKey(window, 265) == 1) {
         return 0;
      } else if (GLFW.glfwGetKey(window, 68) == 1 || GLFW.glfwGetKey(window, 262) == 1) {
         return 1;
      } else if (GLFW.glfwGetKey(window, 83) == 1 || GLFW.glfwGetKey(window, 264) == 1) {
         return 2;
      } else {
         return GLFW.glfwGetKey(window, 65) != 1 && GLFW.glfwGetKey(window, 263) != 1 ? 5 : 3;
      }
   }

   private boolean brickBroken(int[] oldState, int[] newState) {
      int var3 = Math.min(169, Math.min(oldState.length, newState.length));

      for (int var4 = 0; var4 < var3; var4++) {
         if (oldState[var4] == 1 && newState[var4] == 0) {
            return true;
         }
      }

      return false;
   }

   public void applyTurn(int[] afterPlayer, int[] afterGirl, int outcome, List<class_2561> lines, StakeItem stake, int stakeAmount) {
      int[] var7 = this.board;
      this.board = afterGirl == null ? afterPlayer : afterGirl;
      if (oldValue(var7, 184) == 0 && this.isIntroActive()) {
         this.beginIntro();
      }

      boolean var8 = this.outcome != 0 && outcomex == 0;
      this.outcome = outcomex;
      if (!var8 && this.visualReady) {
         this.playStateSounds(var7, this.board);
      } else {
         this.snapVisuals();
      }

      lines.forEach(this::addLine);
   }

   private static float targetRow(int cell) {
      return inside(cell) ? row(cell) : -2.0F;
   }

   private boolean isIntroActive() {
      return this.value(184) != 0;
   }

   private void drawBonus(class_332 ctx, int fieldX, int fieldY, int cell, int type) {
      if (inside(cell)) {
         int var6 = fieldX + column(cell) * 12;
         int var7 = fieldY + row(cell) * 12;
         if (type == 0) {
            ctx.method_25294(var6 + 2, var7 + 2, var6 + 10, var7 + 10, -13814462);
            ctx.method_25294(var6 + 3, var7 + 3, var6 + 9, var7 + 9, -4142638);
            ctx.method_25294(var6 + 4, var7 + 5, var6 + 8, var7 + 7, -10062973);
         } else if (type == 1) {
            ctx.method_25294(var6 + 2, var7 + 2, var6 + 10, var7 + 10, -13935543);
            ctx.method_25294(var6 + 4, var7 + 3, var6 + 8, var7 + 9, -1441808);
            ctx.method_25294(var6 + 3, var7 + 4, var6 + 9, var7 + 8, -1441808);
         }
      }
   }
}
