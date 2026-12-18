package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1309;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class mb extends class_437 {
   private static final int PAD = 8;
   private static final int CHAT_LINES = 8;
   private static final int CELL = 9;
   private static final int FIELD_H = 180;
   private static final int[] COLORS = new int[]{0, -10888976, -730537, -4295961, -11171341, -23715, -9055113, -38014};
   private static final int TITLE_H = 18;
   private int outcome;
   private static final int PANEL_H = 238;
   private final long sessionId = de.sessionId();
   private static final int FIELD_W = 90;
   private int[] board;
   private int panelLeft;
   private int panelTop;
   private boolean endSent;
   private final List<class_2561> chat = new ArrayList<>();
   private static final int PANEL_W = 250;
   private static final int SIDE_W = 136;
   private final int entityId;

   private void drawCell(class_332 ctx, int fieldX, int fieldY, int column, int row, int type) {
      if (type > 0 && type < COLORS.length) {
         int var7 = fieldX + column * 9;
         int var8 = fieldY + row * 9;
         int var9 = COLORS[type];
         ctx.method_25294(var7 + 1, var8 + 1, var7 + 9 - 1, var8 + 9 - 1, var9);
         ctx.method_25294(var7 + 2, var8 + 2, var7 + 9 - 2, var8 + 3, -1711276033);
         ctx.method_25294(var7 + 9 - 3, var8 + 3, var7 + 9 - 2, var8 + 9 - 2, 1996488704);
      }
   }

   public void method_25432() {
      this.endSession();
      super.method_25432();
   }

   private void drawPreviewCell(class_332 ctx, int x, int y, int column, int row, int type) {
      if (type > 0 && type < COLORS.length) {
         int var7 = x + column * 6;
         int var8 = y + row * 6;
         ctx.method_25294(var7, var8, var7 + 5, var8 + 5, COLORS[type]);
      }
   }

   protected void method_25426() {
      this.panelLeft = (this.field_22789 - 250) / 2;
      this.panelTop = Math.max(0, (this.field_22790 - 238) / 2);
      this.method_37063(
         lC.of(class_2561.method_43471("bonfie.game.tetris.exit"), button -> this.exitToGames())
            .dimensions(this.panelLeft + 250 - 100, this.panelTop + 2, 96, 15)
            .build()
      );
   }

   private void drawSide(class_332 ctx, int x, int y, iV palette) {
      ctx.method_25294(x, y, x + 136, y + 46, -2012213226);
      ctx.method_27535(this.field_22793, class_2561.method_43471(iX.speakerName(this.entityId)), x + 5, y + 4, palette.title());
      if (this.field_22787 != null && this.field_22787.field_1687 != null && this.field_22787.field_1687.method_8469(this.entityId) instanceof class_1309 var5) {
         ctx.method_44379(x + 1, y + 12, x + 136 - 1, y + 46);
         class_490.method_2486(ctx, x + 68, y + 138, 44, 0.0F, 0.0F, var5);
         ctx.method_44380();
      }

      int var13 = y + 52;
      ctx.method_27535(this.field_22793, class_2561.method_43471("bonfie.game.tetris.next"), x + 4, var13, palette.subtitle());
      int var14 = this.value(204);

      for (int[] var10 : Ea.cellsFor(var14, 0)) {
         this.drawPreviewCell(ctx, x + 50, var13 + 12, var10[0], var10[1], var14 + 1);
      }

      int var15 = y + 92;

      for (class_2561 var17 : this.chat) {
         for (class_5481 var12 : this.field_22793.method_1728(var17, 128)) {
            if (var15 > y + 180 - 10) {
               return;
            }

            ctx.method_35720(this.field_22793, var12, x + 4, var15, palette.label());
            var15 += 10;
         }

         var15 += 2;
      }
   }

   private static int column(int cell) {
      return cell % 10;
   }

   private int value(int index) {
      return this.board != null && index >= 0 && index < this.board.length ? this.board[index] : 0;
   }

   private void exitToGames() {
      this.endSession();
      if (this.field_22787 != null) {
         this.field_22787.method_1507(new iu(this.entityId));
      }
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.paletteFor(iX.companionVariant(this.entityId));
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, 250, 238, var5);
      ctx.method_27534(this.field_22793, this.field_22785, this.panelLeft + 125, this.panelTop + 5, var5.title());
      int var6 = this.panelLeft + 8;
      int var7 = this.panelTop + 18;
      this.drawField(ctx, var6, var7);
      this.drawSide(ctx, var6 + 90 + 8, var7, var5);
      this.drawFooter(ctx, var6, var7 + 180 + 4, var5);
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   private void sendInput(int command) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(command);
      ClientPlayNetworking.send(Ev.MINIGAME_MOVE, var2);
   }

   public void addLine(class_2561 line) {
      if (line != null) {
         this.chat.add(line);

         while (this.chat.size() > 8) {
            this.chat.remove(0);
         }
      }
   }

   public boolean method_25421() {
      return false;
   }

   private static int row(int cell) {
      return cell / 10;
   }

   private void endSession() {
      if (!this.endSent) {
         this.endSent = true;
         de.end(this.sessionId);
      }
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.outcome == 0 || keyCode != 257 && keyCode != 32) {
         byte var4 = switch (keyCode) {
            case 32 -> 4;
            case 65, 263 -> 0;
            case 68, 262 -> 1;
            case 83, 264 -> 2;
            case 87, 265 -> 3;
            default -> -1;
         };
         if (var4 >= 0 && this.outcome == 0) {
            this.sendInput(var4);
            return true;
         } else {
            return super.method_25404(keyCode, scanCode, modifiers);
         }
      } else {
         this.endSession();
         iu.send(this.entityId, MiniGame.TETRIS, iu.difficulty());
         this.outcome = 0;
         this.chat.clear();
         return true;
      }
   }

   public mb(int entityId, int[] board, int outcome, StakeItem stake, int stakeAmount) {
      super(class_2561.method_43471("bonfie.game.tetris.name"));
      this.entityId = entityIdx;
      this.board = boardx;
      this.outcome = outcomex;
   }

   private void drawField(class_332 ctx, int x, int y) {
      ctx.method_25294(x - 1, y - 1, x + 90 + 1, y + 180 + 1, -15394784);
      ctx.method_25294(x, y, x + 90, y + 180, -16250352);

      for (int var4 = 0; var4 < 200; var4++) {
         int var5 = this.value(var4);
         if (var5 > 0) {
            this.drawCell(ctx, x, y, column(var4), row(var4), var5);
         }
      }

      int var14 = this.value(202);
      int var15 = this.value(203);
      int var6 = this.value(200);
      int var7 = this.value(201);

      for (int[] var11 : Ea.cellsFor(var14, var15)) {
         int var12 = var6 + var11[0];
         int var13 = var7 + var11[1];
         if (var12 >= 0 && var12 < 10 && var13 >= 0 && var13 < 20) {
            this.drawCell(ctx, x, y, var12, var13, var14 + 1);
         }
      }

      if (this.outcome != 0) {
         ctx.method_25294(x + 4, y + 90 - 12, x + 90 - 4, y + 90 + 12, -652667616);
         ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.game.tetris.over"), x + 45, y + 90 - 4, -10788);
      }
   }

   private void drawFooter(class_332 ctx, int x, int y, iV palette) {
      ctx.method_27535(
         this.field_22793, class_2561.method_43469("bonfie.game.tetris.score", new Object[]{this.value(205), this.value(206)}), x, y, palette.title()
      );
      ctx.method_27535(
         this.field_22793, class_2561.method_43469("bonfie.game.tetris.lines", new Object[]{this.value(207), this.value(208)}), x, y + 10, palette.subtitle()
      );
      class_5250 var5 = this.outcome != 0 ? class_2561.method_43471("bonfie.game.tetris.restart") : class_2561.method_43471("bonfie.game.tetris.controls");
      ctx.method_27535(this.field_22793, var5, x, y + 20, palette.label());
   }

   public void applyTurn(int[] afterPlayer, int[] afterGirl, int outcome, List<class_2561> lines, StakeItem stake, int stakeAmount) {
      this.board = afterGirl == null ? afterPlayer : afterGirl;
      this.outcome = outcomex;
      lines.forEach(this::addLine);
   }
}
