package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1109;
import net.minecraft.class_1309;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.client.render.GirlPortrait;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public class iw extends class_437 {
   private int stakeAmount;
   private final List<class_2561> chat;
   private static final int CHESS_BOARD = 128;
   private static final int PIECE = 16;
   private static final int LINE = 10;
   private int panelTop;
   private static final int SEA_CELL = 10;
   private static final int CHAT_LINES = 8;
   private static final int SEA_FIELD = 100;
   private int selected;
   private final int entityId;
   private static final int TRIVIA_W = 176;
   private static final int MEM_SCORE_H = 12;
   private static final int SHELL_SHOW_TICKS = 30;
   private static final int MEM_CELL = 20;
   private boolean playerTurn;
   private static final int SHELL_CUP = 34;
   private static final int SEA_LABEL = 10;
   private static final int RPS_BTN = 34;
   private static final int TRIVIA_H = 144;
   private int outcome;
   private static final String[] CHESS_SPRITES = new String[]{"", "pawn", "knight", "bishop", "rook", "queen", "king"};
   private static final int SEA_W = 208;
   private int idleTicks;
   private final long sessionId = de.sessionId();
   private static final Map<String, class_2960> PIECE_TEXTURES = new HashMap<>();
   private List<class_2561> pendingLines;
   private int[] board;
   private static final int FOOTER_H = 36;
   private int panelLeft;
   private static final int SHELL_H = 74;
   private int[] pendingBoard;
   private int shellTicks;
   private static final int SHELL_GAP = 16;
   private static final int RPS_H = 82;
   private static final int TRIVIA_ANSWERS = 4;
   private static final class_1799 SHELL_PRIZE = new class_1799(class_1802.field_8477);
   private static final int RPS_GAP = 10;
   private final int panelW;
   private static final int BOARD = 108;
   private static final int TRIVIA_BTN_H = 22;
   private static final int SEA_GAP = 8;
   private static final int BORED_TICKS = 300;
   private int thinkTicks;
   private static final int BOARD_TOP = 68;
   private static final int PANEL_W = 300;
   private static final int PAD = 10;
   private static final int CHAT_W = 162;
   private final int panelH;
   private static final int CELL = 36;
   private static final int CARDS_SCORE_H = 12;
   private static final int FACE_H = 40;
   private static final class_1799[] RPS_ICONS = new class_1799[]{
      new class_1799(class_1802.field_20412), new class_1799(class_1802.field_8407), new class_1799(class_1802.field_8868)
   };
   private int pendingOutcome;
   private static final float SMILEY_CHANCE = 0.45F;
   private StakeItem stake;
   private static final class_1799[] MEMORY_FACES = new class_1799[]{
      new class_1799(class_1802.field_8477),
      new class_1799(class_1802.field_8687),
      new class_1799(class_1802.field_8695),
      new class_1799(class_1802.field_8725),
      new class_1799(class_1802.field_8279),
      new class_1799(class_1802.field_8810),
      new class_1799(class_1802.field_17535),
      new class_1799(class_1802.field_8423)
   };
   private static final int SHELL_SWAP_TICKS = 11;
   private static final int MEM_SIDE = 4;
   private final MiniGame game;

   private void playMoveSound() {
      this.playSound(switch (this.game) {
         case SEABATTLE -> Hn.GAME_SPLASH;
         default -> Hn.GAME_PENCIL;
         case SHELLS, CHESS, CHECKERS -> Hn.GAME_WOOD;
         case CARDS, MEMORY -> Hn.GAME_CARD;
      });
   }

   private int seaBattleClick(double mouseX, double mouseY, int x, int y) {
      int var7 = y + 10;
      if (mouseX < x || mouseX >= x + 100) {
         return -1;
      } else if (!(mouseY < var7) && !(mouseY >= var7 + 100)) {
         int var8 = (int)(mouseY - var7) / 10 * 10 + (int)(mouseX - x) / 10;
         return this.board.length > var8 && this.board[var8] == 0 ? var8 : -1;
      } else {
         return -1;
      }
   }

   private void drawPiece(class_332 ctx, int cx, int cy, String name, boolean hers, lz style) {
      int var7 = hers ? lA.alpha(style.secondary(), 120) : lA.alpha(style.light(), 114);
      ctx.method_25294(cx + 3, cy + 16 - 3, cx + 16 - 3, cy + 16 - 1, var7);
      ctx.method_25294(cx + 5, cy + 16 - 4, cx + 16 - 5, cy + 16 - 3, lA.alpha(style.primary(), 88));
      ctx.method_25290(
         PIECE_TEXTURES.computeIfAbsent(
            name,
            n -> new class_2960(
               "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/gui/minigame/",".png">(n)
            )
         ),
         cx,
         cy,
         0.0F,
         0.0F,
         16,
         16,
         16,
         16
      );
   }

   private int boardW() {
      return switch (this.game) {
         case SEABATTLE -> 208;
         case TRIVIA -> 176;
         case SHELLS -> 134;
         case RPS -> 122;
         case CHESS, CHECKERS -> 128;
         default -> 108;
      };
   }

   private void drawCheckers(class_332 ctx, int x, int y, iV p) {
      lz var5 = lA.forEntity(this.entityId);

      for (int var6 = 0; var6 < 64; var6++) {
         int var7 = x + var6 % 8 * 16;
         int var8 = y + var6 / 8 * 16;
         this.drawSquare(ctx, var7, var8, var6, p);
         int var9 = this.board.length > var6 ? this.board[var6] : 0;
         if (var9 != 0) {
            boolean var10 = var9 == 1 || var9 == 3;
            boolean var11 = var9 == 3 || var9 == 4;
            this.drawPiece(ctx, var7, var8, (var10 ? "white_" : "black_") + (var11 ? "king" : "man"), !var10, var5);
         }
      }
   }

   private void drawRps(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      lz var7 = lA.forEntity(this.entityId);
      int var8 = this.cell(0);
      int var9 = this.cell(1);
      ctx.method_27535(this.field_22793, class_2561.method_43471(this.outcome == 0 ? "bonfie.game.rps_choose" : "bonfie.game.rps_done"), x, y, p.subtitle());

      for (int var10 = 0; var10 < 3; var10++) {
         int var11 = x + var10 * 44;
         int var12 = y + 14;
         boolean var13 = this.outcome == 0
            && this.thinkTicks == 0
            && this.playerTurn
            && mouseX >= var11
            && mouseX < var11 + 34
            && mouseY >= var12
            && mouseY < var12 + 34;
         lA.drawCard(ctx, var11, var12, 34, 34, var7, var13, var10 == var8);
         lA.drawMotif(ctx, var11 + 3, var12 + 3, 6, lA.alpha(var7.primary(), var10 == var8 ? 232 : 112), var7.motif());
         ctx.method_51427(RPS_ICONS[var10], var11 + 17 - 8, var12 + 17 - 8);
      }

      if (var9 >= 0) {
         int var14 = y + 20 + 34;
         ctx.method_27535(this.field_22793, class_2561.method_43469("bonfie.game.rps_hers", new Object[]{DW.signName(var9)}), x, var14, p.accent());
         ctx.method_25294(x + 86, var14 - 7, x + 119, var14 + 13, lA.alpha(var7.secondary(), 104));
         ctx.method_51427(RPS_ICONS[var9], x + 100, var14 - 5);
      }
   }

   public void addLine(class_2561 line) {
      this.chat.add(line);

      while (this.chat.size() > 8) {
         this.chat.remove(0);
      }
   }

   private void drawCards(class_332 ctx, int x, int y, iV p) {
      byte var5 = 7;
      byte var6 = 7;
      this.drawScore(ctx, x, y, p);
      int var7 = y + 12;
      this.drawHand(ctx, x, var7, this.board, var5 + var6, this.cell(4), this.cell(2), p, class_2561.method_43471("bonfie.game.hand_hers"));
      this.drawHand(ctx, x, var7 + 46, this.board, var5, this.cell(3), this.cell(1), p, class_2561.method_43471("bonfie.game.hand_yours"));
   }

   private void drawMemory(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      lz var7 = lA.forEntity(this.entityId);
      int var8 = this.cell(0);
      int var9 = this.cell(1);
      ctx.method_27535(
         this.field_22793,
         class_2561.method_43469("bonfie.game.pairs", new Object[]{var8, var9}),
         x,
         y,
         var8 > var9 ? -8396673 : (var9 > var8 ? -2064513 : p.subtitle())
      );
      boolean var10 = this.playerTurn && this.outcome == 0 && this.thinkTicks == 0;
      int var11 = y + 12;
      byte var12 = 2;

      for (int var13 = 0; var13 < 16; var13++) {
         int var14 = x + var13 % 4 * 20;
         int var15 = var11 + var13 / 4 * 20;
         int var16 = this.cell(var12 + var13);
         boolean var17 = var16 > 8;
         int var18 = var17 ? var16 - 8 : var16;
         boolean var19 = var10 && var16 == 0 && mouseX >= var14 && mouseX < var14 + 20 - 2 && mouseY >= var15 && mouseY < var15 + 20 - 2;
         lA.drawCard(ctx, var14, var15, 18, 18, var7, var19, var18 > 0 && !var17);
         if (var18 <= 0) {
            lA.drawMotif(ctx, var14 + 6, var15 + 6, 6, lA.alpha(var7.primary(), 184), var7.motif());
         } else {
            if (var17) {
               ctx.method_25294(var14 + 2, var15 + 2, var14 + 20 - 4, var15 + 20 - 4, lA.alpha(var7.primary(), 34));
            }

            ctx.method_51427(MEMORY_FACES[(var18 - 1) % MEMORY_FACES.length], var14 + 1, var15 + 1);
         }
      }
   }

   private String boredKey() {
      CompanionVariant var1 = iX.companionVariant(this.entityId);
      String var2 = var1 == null ? "bonfie" : var1.name().toLowerCase(Locale.ROOT);
      int var3 = 1 + (int)(Math.random() * 2.0);
      return var2 + var3;
   }

   private void drawHand(class_332 ctx, int x, int y, int[] state, int from, int count, int total, iV p, class_2561 title) {
      lz var10 = lA.forEntity(this.entityId);
      ctx.method_27535(this.field_22793, class_2561.method_43469("bonfie.game.hand", new Object[]{title, total}), x, y, p.subtitle());

      for (int var11 = 0; var11 < count && var11 < 7; var11++) {
         int var12 = from + var11 < state.length ? state[from + var11] : 0;
         int var13 = x + var11 * 18;
         int var14 = y + 12;
         ctx.method_25294(var13 - 1, var14 - 1, var13 + 17, var14 + 23, lA.alpha(var12 == 0 ? var10.primary() : var10.light(), 184));
         ctx.method_25296(
            var13, var14, var13 + 16, var14 + 22, var12 == 0 ? lA.mix(var10.deep(), var10.secondary(), 0.45F) : -779, var12 == 0 ? var10.deep() : -1515822
         );
         if (var12 == 0) {
            lA.drawMotif(ctx, var13 + 5, var14 + 7, 6, var10.primary(), var10.motif());
         } else {
            class_5250 var15 = class_2561.method_43470(var12 == 11 ? "A" : String.valueOf(var12));
            int var16 = Math.floorMod(from + var11 + var12, 4);
            int var17 = var16 < 2 ? -4905929 : -14671318;
            ctx.method_51439(this.field_22793, var15, var13 + 2, var14 + 2, var17, false);
            this.drawSuit(ctx, var13 + 6, var14 + 13, var16, var17);
         }
      }
   }

   private void drawShells(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      lz var7 = lA.forEntity(this.entityId);
      int var8 = this.cell(0);
      int var9 = this.cell(2);
      int var10 = this.cell(3);
      int var11 = this.cell(1);
      boolean var12 = this.shellTicks < 30;
      int var13 = this.shuffleDone(var8);
      boolean var14 = var13 >= var8;
      int[] var15 = new int[3];
      int var16 = 0;

      while (var16 < var15.length) {
         var15[var16] = var16++;
      }

      for (int var27 = 0; var27 < var13; var27++) {
         int var17 = this.swapAt(var27, 0);
         int var18 = this.swapAt(var27, 1);
         int var19 = var15[var17];
         var15[var17] = var15[var18];
         var15[var18] = var19;
      }

      float var28 = 0.0F;
      int var29 = -1;
      int var30 = -1;
      if (!var14) {
         int var31 = this.shellTicks - 30 - var13 * 11;
         var28 = Math.max(0.0F, Math.min(1.0F, var31 / 11.0F));
         var29 = this.swapAt(var13, 0);
         var30 = this.swapAt(var13, 1);
      }

      int var32 = y + 22;
      ctx.method_25296(x - 2, var32 + 34 - 3, x + this.boardW() + 2, var32 + 34 + 5, lA.alpha(var7.secondary(), 128), lA.alpha(var7.deep(), 208));

      for (int var20 = 0; var20 < var15.length; var20++) {
         float var21 = var20;
         if (var20 == var29) {
            var21 = var20 + (var30 - var29) * var28;
         } else if (var20 == var30) {
            var21 = var20 + (var29 - var30) * var28;
         }

         int var22 = x + Math.round(var21 * 50.0F);
         int var23 = var20 != var29 && var20 != var30 ? 0 : Math.round((float)(Math.sin(var28 * Math.PI) * 8.0));
         boolean var24 = var14 && this.outcome == 0 && mouseX >= var22 && mouseX < var22 + 34 && mouseY >= var32 - var23 && mouseY < var32 - var23 + 34;
         int var25 = var15[var20];
         boolean var26 = this.outcome != 0 && (var25 == var9 || var25 == var10);
         this.drawShellCup(ctx, var22, var32 - var23, var24, var26, var25 == var9, p);
      }

      class_5250 var33 = this.outcome != 0
         ? class_2561.method_43471(var10 == var9 ? "bonfie.game.shell_found" : "bonfie.game.shell_lost")
         : (
            var12
               ? class_2561.method_43471("bonfie.game.shell_watch")
               : (var14 ? class_2561.method_43471("bonfie.game.shell_pick") : class_2561.method_43471("bonfie.game.shell_shuffle"))
         );
      ctx.method_27535(this.field_22793, var33, x, y, p.subtitle());
      if (var12) {
         int var34 = x + var11 * 50 + 17 - 8;
         ctx.method_51427(SHELL_PRIZE, var34, var32 + 34 - 6);
      }
   }

   public void method_25432() {
      de.end(this.sessionId);
      super.method_25432();
   }

   public boolean method_25421() {
      return false;
   }

   private int cell(int index) {
      return this.board.length > index ? this.board[index] : 0;
   }

   private void drawScore(class_332 ctx, int x, int y, iV p) {
      lz var5 = lA.forEntity(this.entityId);
      int var6 = this.cell(5);
      int var7 = this.cell(6);
      String var8 = var6 > var7 ? "bonfie.game.score_you" : (var7 > var6 ? "bonfie.game.score_her" : "bonfie.game.score_even");
      int var9 = var6 > var7 ? -8396673 : (var7 > var6 ? -2064513 : p.subtitle());
      ctx.method_25294(x, y - 2, x + 108, y + 10, lA.alpha(var5.secondary(), 60));
      ctx.method_27535(this.field_22793, class_2561.method_43469("bonfie.game.score", new Object[]{var6, var7, 3, class_2561.method_43471(var8)}), x, y, var9);
   }

   private void drawBoard(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      switch (this.game) {
         case SEABATTLE:
            this.drawSeaBattle(ctx, x, y, mouseX, mouseY, p);
            break;
         case TRIVIA:
            this.drawTrivia(ctx, x, y, mouseX, mouseY, p);
            break;
         case SHELLS:
            this.drawShells(ctx, x, y, mouseX, mouseY, p);
            break;
         case RPS:
            this.drawRps(ctx, x, y, mouseX, mouseY, p);
            break;
         case CHESS:
            this.drawChess(ctx, x, y, p);
            break;
         case CHECKERS:
            this.drawCheckers(ctx, x, y, p);
            break;
         case CARDS:
            this.drawCards(ctx, x, y, p);
            break;
         case MEMORY:
            this.drawMemory(ctx, x, y, mouseX, mouseY, p);
            break;
         default:
            this.drawTicTacToe(ctx, x, y, mouseX, mouseY, p);
      }
   }

   private void drawRing(class_332 ctx, int x, int y, int size, int color) {
      int var6 = Math.max(2, size / 5);
      int var7 = Math.max(2, size / 8);
      ctx.method_25294(x + var6, y, x + size - var6, y + var7, color);
      ctx.method_25294(x + var6, y + size - var7, x + size - var6, y + size, color);
      ctx.method_25294(x, y + var6, x + var7, y + size - var6, color);
      ctx.method_25294(x + size - var7, y + var6, x + size, y + size - var6, color);
      ctx.method_25294(x + var7, y + var7, x + var6 + var7, y + var6 + var7, color);
      ctx.method_25294(x + size - var6 - var7, y + var7, x + size - var7, y + var6 + var7, color);
      ctx.method_25294(x + var7, y + size - var6 - var7, x + var6 + var7, y + size - var7, color);
      ctx.method_25294(x + size - var6 - var7, y + size - var6 - var7, x + size - var7, y + size - var7, color);
   }

   private boolean roundOver() {
      return this.cell(0) != 0;
   }

   private class_2561 decorate(class_2561 line) {
      return (class_2561)(Math.random() > 0.45F ? line : line.method_27661().method_27693(" )"));
   }

   private void drawFace(class_332 ctx, int x, int y, int w) {
      lz var5 = lA.forEntity(this.entityId);
      lA.drawPortraitFrame(ctx, x, y, w, 40, var5);
      if (this.field_22787 != null && this.field_22787.field_1687 != null) {
         if (this.field_22787.field_1687.method_8469(this.entityId) instanceof class_1309 var6) {
            ctx.method_44379(x + 1, y + 1, x + w - 1, y + 40 - 1);
            CompanionVariant var15 = iX.companionVariant(this.entityId);
            int var8 = ir.portraitScale(var15, 44, 40);
            int var9 = ir.portraitRaise(var15, var8, 40);
            if (var6 instanceof GirlEntity var10) {
               FaceAnimator var11 = FaceAnimator.of(var10);
               var11.beginPreviewGaze(var10, 0.0F, 0.0F);

               try {
                  GirlPortrait.draw(ctx, x + w / 2, y + 40 + Math.round(var8 * 2.09F) - var9, var8, var6);
               } finally {
                  var11.endPreviewGaze();
                  ctx.method_44380();
               }
            } else {
               ctx.method_44380();
            }
         }
      }
   }

   private int statusColor(iV p) {
      if (this.thinkTicks > 0) {
         return p.accent();
      } else {
         return switch (this.outcome) {
            case 1 -> -8396673;
            case 2 -> -2064513;
            case 3 -> -2572176;
            default -> p.subtitle();
         };
      }
   }

   private void drawCross(class_332 ctx, int x, int y, int size, int color) {
      int var6 = Math.max(2, size / 7);

      for (int var7 = 0; var7 < 7; var7++) {
         int var8 = var7 * var6;
         ctx.method_25294(x + var8 + 1, y + var8 + 1, x + var8 + var6 + 2, y + var8 + var6 + 2, 1711276032);
         ctx.method_25294(x + size - var8 - var6 + 1, y + var8 + 1, x + size - var8 + 2, y + var8 + var6 + 2, 1711276032);
         ctx.method_25294(x + var8, y + var8, x + var8 + var6 + 1, y + var8 + var6 + 1, color);
         ctx.method_25294(x + size - var8 - var6, y + var8, x + size - var8 + 1, y + var8 + var6 + 1, color);
      }
   }

   private int checkersClick(double mouseX, double mouseY, int x, int y) {
      int var7 = this.boardCell(mouseX, mouseY, x, y, 8);
      if (var7 < 0) {
         return -1;
      } else {
         int var8 = this.board.length > var7 ? this.board[var7] : 0;
         if (var8 == 1 || var8 == 3) {
            this.selected = var7;
            return -1;
         } else if (this.selected < 0) {
            return -1;
         } else {
            int var9 = this.selected;
            this.selected = -1;
            return var9 * 64 + var7;
         }
      }
   }

   private void drawShellCup(class_332 ctx, int x, int y, boolean hover, boolean opened, boolean winner, iV p) {
      lz var8 = lA.forEntity(this.entityId);
      lA.drawCard(ctx, x, y, 34, 34, var8, hover, opened);
      if (opened) {
         ctx.method_25294(x + 3, y + 3, x + 34 - 3, y + 6, winner ? -865933954 : -856860060);
      }

      ctx.method_51427(new class_1799(class_1802.field_8106), x + 17 - 8, y + 17 - 8);
      lA.drawMotif(ctx, x + 3, y + 34 - 9, 6, lA.alpha(var8.primary(), 208), var8.motif());
      if (opened && winner) {
         ctx.method_51427(SHELL_PRIZE, x + 17 - 8, y + 34 - 6);
      }
   }

   private int boardH() {
      return switch (this.game) {
         case SEABATTLE -> 110;
         case TRIVIA -> 144;
         case SHELLS -> 74;
         case RPS -> 82;
         case CHESS, CHECKERS -> 128;
         case CARDS -> 120;
         case MEMORY -> 92;
         default -> 108;
      };
   }

   private void again() {
      de.end(this.sessionId);
      this.resetForNewGame();
      iu.send(this.entityId, this.game, iu.difficulty());
   }

   private int shuffleDone(int swaps) {
      return this.shellTicks < 30 ? 0 : Math.min(swaps, (this.shellTicks - 30) / 11);
   }

   public void applyTurn(int[] afterPlayer, int[] afterGirl, int outcome, List<class_2561> lines, StakeItem stake, int stakeAmount) {
      this.board = afterPlayer;
      this.idleTicks = 0;
      this.selected = -1;
      this.stake = stakex;
      this.stakeAmount = stakeAmountx;
      if (afterGirl == null) {
         this.outcome = outcomex;
         this.playerTurn = true;
         lines.forEach(this::addLine);
      } else {
         this.playerTurn = false;
         this.pendingBoard = afterGirl;
         this.pendingOutcome = outcomex;
         this.pendingLines = lines;
         this.thinkTicks = this.game.thinkTicks();
      }
   }

   private void drawCardButtons(class_332 ctx, int x, int y, iV p) {
      if (this.outcome == 0) {
         lz var5 = lA.forEntity(this.entityId);
         int var6 = this.cardsButtonsTop(y);
         if (this.roundOver()) {
            lA.drawCard(ctx, x, var6, 110, 16, var5, true, true);
            ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.game.next_round"), x + 55, var6 + 4, p.accent());
         } else {
            lA.drawCard(ctx, x, var6, 52, 16, var5, false, false);
            lA.drawCard(ctx, x + 58, var6, 52, 16, var5, false, false);
            ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.game.hit"), x + 26, var6 + 4, p.label());
            ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.game.stand"), x + 84, var6 + 4, p.label());
         }
      }
   }

   private void drawSquare(class_332 ctx, int cx, int cy, int index, iV p) {
      lz var6 = lA.forEntity(this.entityId);
      boolean var7 = (index % 8 + index / 8) % 2 == 1;
      int var8 = index == this.selected ? lA.mix(var6.primary(), var6.light(), 0.28F) : (var7 ? var6.boardDark() : var6.boardLight());
      int var9 = index == this.selected ? var6.primary() : lA.mix(var8, var6.deep(), var7 ? 0.18F : 0.08F);
      ctx.method_25296(cx, cy, cx + 16, cy + 16, var8, var9);
      ctx.method_25294(cx, cy, cx + 16, cy + 1, lA.alpha(var7 ? var6.light() : var6.deep(), var7 ? 36 : 26));
      if (index == this.selected) {
         lA.border(ctx, cx, cy, 16, 16, var6.light());
      }
   }

   public void method_25393() {
      if (this.game == MiniGame.SHELLS && this.outcome == 0) {
         this.shellTicks++;
      }

      if (this.thinkTicks > 0 && --this.thinkTicks == 0) {
         this.board = this.pendingBoard;
         this.outcome = this.pendingOutcome;
         this.playerTurn = true;
         this.pendingBoard = null;
         this.pendingLines.forEach(this::addLine);
         this.pendingLines = new ArrayList<>();
         this.playMoveSound();
         this.react(this.outcome == 2 ? 2 : 1);
         this.idleTicks = 0;
      } else if (this.outcome == 0 && this.playerTurn) {
         if (++this.idleTicks >= 300) {
            this.idleTicks = 0;
            this.addLine(this.decorate(class_2561.method_43471(this.boredKey())));
         }
      }
   }

   private void drawSuit(class_332 ctx, int x, int y, int suit, int color) {
      switch (suit) {
         case 0:
            ctx.method_25294(x, y, x + 2, y + 2, color);
            ctx.method_25294(x + 3, y, x + 5, y + 2, color);
            ctx.method_25294(x, y + 1, x + 5, y + 3, color);
            ctx.method_25294(x + 1, y + 3, x + 4, y + 4, color);
            ctx.method_25294(x + 2, y + 4, x + 3, y + 5, color);
            break;
         case 1:
            ctx.method_25294(x + 2, y, x + 3, y + 1, color);
            ctx.method_25294(x + 1, y + 1, x + 4, y + 4, color);
            ctx.method_25294(x + 2, y + 4, x + 3, y + 5, color);
            break;
         case 2:
            ctx.method_25294(x + 1, y, x + 4, y + 3, color);
            ctx.method_25294(x, y + 2, x + 5, y + 4, color);
            ctx.method_25294(x + 2, y + 3, x + 3, y + 6, color);
            break;
         default:
            ctx.method_25294(x + 2, y, x + 3, y + 1, color);
            ctx.method_25294(x + 1, y + 1, x + 4, y + 3, color);
            ctx.method_25294(x, y + 2, x + 5, y + 4, color);
            ctx.method_25294(x + 2, y + 3, x + 3, y + 6, color);
      }
   }

   public iw(int entityId, MiniGame game, int[] board, int outcome, StakeItem stake, int stakeAmount) {
      super(class_2561.method_43471(gamex.getNameKey()));
      this.selected = -1;
      this.playerTurn = true;
      this.pendingLines = new ArrayList<>();
      this.chat = new ArrayList<>();
      this.entityId = entityIdx;
      this.game = gamex;
      this.board = boardx;
      this.outcome = outcomex;
      this.stake = stakex;
      this.stakeAmount = stakeAmountx;
      this.panelW = 30 + this.boardW() + 162;
      this.panelH = 68 + this.boardH() + 36;
   }

   private int rpsClick(double mouseX, double mouseY, int x, int y) {
      int var7 = y + 14;
      if (!(mouseY < var7) && !(mouseY >= var7 + 34)) {
         for (int var8 = 0; var8 < 3; var8++) {
            int var9 = x + var8 * 44;
            if (mouseX >= var9 && mouseX < var9 + 34) {
               return var8;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private int ticTacToeClick(double mouseX, double mouseY, int x, int y) {
      if (!(mouseX < x) && !(mouseX >= x + 108) && !(mouseY < y) && !(mouseY >= y + 108)) {
         int var7 = (int)(mouseY - y) / 36 * 3 + (int)(mouseX - x) / 36;
         return var7 >= 0 && var7 < 9 && this.board[var7] == 0 ? var7 : -1;
      } else {
         return -1;
      }
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.paletteFor(iX.companionVariant(this.entityId));
      lz var6 = lA.forEntity(this.entityId);
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, this.panelW, this.panelH, var5);
      lA.drawBackdrop(ctx, this.panelLeft, this.panelTop, this.panelW, this.panelH, var6, class_156.method_658());
      int var7 = this.panelLeft + this.panelW / 2;
      ctx.method_27534(this.field_22793, this.field_22785, var7, this.panelTop + 6, var6.light());
      int var8 = this.panelTop + 20;
      this.drawFace(ctx, this.panelLeft + 10, var8, this.panelW - 20);
      var8 = this.panelTop + 68;
      int var9 = this.panelLeft + 10;
      lA.drawBoardFrame(ctx, var9, var8, this.boardW(), this.boardH(), var6);
      this.drawBoard(ctx, var9, var8, mouseX, mouseY, var5);
      if (this.game == MiniGame.CARDS) {
         this.drawCardButtons(ctx, this.panelLeft + 10, var8, var5);
      }

      this.drawChat(ctx, this.panelLeft + 10 + this.boardW() + 10, var8, var5);
      int var10 = this.panelTop + this.panelH - 10 - 20 - 2;
      int var11 = Math.min(this.panelW - 40, 132);
      lA.drawCard(ctx, var7 - var11 / 2, var10 - 2, var11, 13, var6, false, this.outcome != 0);
      ctx.method_27534(this.field_22793, this.status(), var7, var10, this.statusColor(var5));
      class_5250 var12 = this.outcome != 0
         ? class_2561.method_43471("bonfie.game.again_hint")
         : (
            this.stake != null
               ? class_2561.method_43469("bonfie.game.stake_footer", new Object[]{this.stakeAmount, this.stake.displayName()})
               : class_2561.method_43471("bonfie.game.quit_hint")
         );
      ctx.method_27534(
         this.field_22793,
         var12,
         var7,
         this.panelTop + this.panelH - 10 - 10 + 2,
         this.outcome != 0 ? var5.accent() : (this.stake != null ? -2047904 : var5.subtitle())
      );
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   private void drawTrivia(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      lz var7 = lA.forEntity(this.entityId);
      int var8 = this.cell(0);
      int var9 = this.cell(1);
      int var10 = this.cell(2);
      int var11 = this.cell(3);
      int var12 = this.cell(4);
      ctx.method_27535(
         this.field_22793, class_2561.method_43469("bonfie.game.trivia_progress", new Object[]{Math.min(var8 + 1, 21), 21, var9, 16}), x, y, p.subtitle()
      );
      int var13 = y + 9;
      int var14 = Math.max(1, 7);

      for (int var15 = 0; var15 < 21; var15++) {
         int var16 = var15 < var9 ? -866592645 : (var15 < var8 ? -858039965 : lA.alpha(var7.secondary(), 82));
         ctx.method_25294(x + var15 * var14, var13, x + var15 * var14 + Math.max(1, var14 - 1), var13 + 2, var16);
      }

      int var26 = y + 12;
      class_5250 var27 = class_2561.method_43471(var10 + "");

      for (class_5481 var18 : this.field_22793.method_1728(var27, 176)) {
         ctx.method_35720(this.field_22793, var18, x, var26, p.label());
         var26 += 10;
      }

      int var28 = y + 144 - 88;

      for (int var29 = 0; var29 < 4; var29++) {
         int var19 = var28 + var29 * 22;
         boolean var20 = this.outcome == 0
            && this.thinkTicks == 0
            && this.playerTurn
            && var11 < 0
            && mouseX >= x
            && mouseX < x + 176
            && mouseY >= var19
            && mouseY < var19 + 22 - 2;
         int var21 = p.rowBg();
         if (var12 >= 0) {
            if (var29 == var12) {
               var21 = -2009030592;
            } else if (var29 == var11) {
               var21 = -2002763712;
            }
         } else if (var20) {
            var21 = p.rowBgHover();
         }

         lA.drawCard(ctx, x, var19, 176, 20, var7, var20, var29 == var12);
         if (var12 >= 0) {
            int var22 = var29 == var12 ? -866592645 : (var29 == var11 ? -858039965 : var21);
            ctx.method_25294(x, var19, x + 3, var19 + 22 - 2, var22);
         }

         ctx.method_27534(this.field_22793, class_2561.method_43470(String.valueOf(var29 + 1)), x + 7, var19 + 6, var29 == var12 ? -8327019 : var7.primary());
         int var30 = this.cell(5 + var29);
         int var23 = var19 + 2;

         for (class_5481 var25 : this.field_22793.method_1728(class_2561.method_43471("" + var10 + var30), 156)) {
            if (var23 > var19 + 22 - 10) {
               break;
            }

            ctx.method_35720(this.field_22793, var25, x + 15, var23, p.label());
            var23 += 10;
         }
      }
   }

   private class_2561 status() {
      if (this.thinkTicks > 0) {
         return class_2561.method_43469("bonfie.game.thinking", new Object[]{class_2561.method_43471(iX.speakerName(this.entityId))});
      } else {
         return switch (this.outcome) {
            case 1 -> class_2561.method_43471("bonfie.game.you_win");
            case 2 -> class_2561.method_43471("bonfie.game.she_wins");
            case 3 -> class_2561.method_43471("bonfie.game.draw");
            default -> class_2561.method_43471("bonfie.game.your_turn");
         };
      }
   }

   private int cardsButtonsTop(int y) {
      return y + 12 + 92;
   }

   private int boardCell(double mouseX, double mouseY, int x, int y, int side) {
      int var8 = this.boardW() / side;
      if (mouseX < x || mouseX >= x + var8 * side) {
         return -1;
      } else {
         return !(mouseY < y) && !(mouseY >= y + var8 * side) ? (int)(mouseY - y) / var8 * side + (int)(mouseX - x) / var8 : -1;
      }
   }

   private int swapAt(int index, int side) {
      return this.cell(4 + index * 2 + side);
   }

   private void drawTicTacToe(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      lz var7 = lA.forEntity(this.entityId);
      boolean var8 = this.playerTurn && this.outcome == 0 && this.thinkTicks == 0;

      for (int var9 = 0; var9 < 9; var9++) {
         int var10 = x + var9 % 3 * 36;
         int var11 = y + var9 / 3 * 36;
         boolean var12 = var8 && this.board[var9] == 0 && mouseX >= var10 && mouseX < var10 + 36 && mouseY >= var11 && mouseY < var11 + 36;
         lA.drawCard(ctx, var10 + 2, var11 + 2, 32, 32, var7, var12, this.board[var9] != 0);
         if (this.board[var9] != 0) {
            if (this.board[var9] == 1) {
               this.drawCross(ctx, var10 + 10, var11 + 10, 16, var7.light());
            } else {
               this.drawRing(ctx, var10 + 9, var11 + 9, 18, var7.primary());
            }
         }
      }
   }

   private void resetForNewGame() {
      this.chat.clear();
      this.shellTicks = 0;
      this.thinkTicks = 0;
      this.idleTicks = 0;
      this.selected = -1;
      this.outcome = 0;
      this.playerTurn = false;
      this.pendingBoard = null;
      this.pendingLines = new ArrayList<>();
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.outcome == 0 || keyCode != 32 && keyCode != 257) {
         return super.method_25404(keyCode, scanCode, modifiers);
      } else {
         this.again();
         return true;
      }
   }

   private void drawChat(class_332 ctx, int x, int y, iV p) {
      lz var5 = lA.forEntity(this.entityId);
      int var6 = this.panelTop + this.panelH - 10 - 30 - 2;
      lA.drawChatPanel(ctx, x, y, 162, Math.max(18, var6 - y), var5);
      int var7 = y + 7;

      for (class_2561 var9 : this.chat) {
         for (class_5481 var11 : this.field_22793.method_1728(var9, 162)) {
            if (var7 > var6 - 10) {
               return;
            }

            ctx.method_35720(this.field_22793, var11, x + 5, var7, p.label());
            var7 += 10;
         }
      }
   }

   private void drawChess(class_332 ctx, int x, int y, iV p) {
      lz var5 = lA.forEntity(this.entityId);

      for (int var6 = 0; var6 < 64; var6++) {
         int var7 = x + var6 % 8 * 16;
         int var8 = y + var6 / 8 * 16;
         this.drawSquare(ctx, var7, var8, var6, p);
         int var9 = this.board.length > var6 ? this.board[var6] : 0;
         if (var9 != 0) {
            boolean var10 = var9 > 6;
            int var11 = var10 ? var9 - 6 : var9;
            if (var11 >= 1 && var11 < CHESS_SPRITES.length) {
               this.drawPiece(ctx, var7, var8, (var10 ? "black_" : "white_") + CHESS_SPRITES[var11], var10, var5);
            }
         }
      }
   }

   private void playSound(class_3414 sound) {
      if (this.field_22787 != null) {
         this.field_22787.method_1483().method_4873(class_1109.method_4758(sound, 1.0F));
      }
   }

   private void react(int code) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeByte(code);
      ClientPlayNetworking.send(Ev.MINIGAME_REACT, var2);
   }

   private void drawSeaBattle(class_332 ctx, int x, int y, int mouseX, int mouseY, iV p) {
      lz var7 = lA.forEntity(this.entityId);
      byte var8 = 10;
      boolean var9 = this.playerTurn && this.outcome == 0 && this.thinkTicks == 0;

      for (int var10 = 0; var10 < 2; var10++) {
         int var11 = x + var10 * 108;
         int var12 = y + 10;
         ctx.method_25294(var11 - 2, var12 - 2, var11 + 100 + 2, var12 + 100 + 2, lA.alpha(var7.deep(), 232));
         lA.border(ctx, var11 - 1, var12 - 1, 102, 102, lA.alpha(var10 == 0 ? var7.primary() : var7.secondary(), 184));
         ctx.method_27535(
            this.field_22793,
            class_2561.method_43471(var10 == 0 ? "bonfie.game.sea_hers" : "bonfie.game.sea_yours"),
            var11,
            y,
            var10 == 0 ? p.accent() : p.subtitle()
         );

         for (int var13 = 0; var13 < 100; var13++) {
            int var14 = var10 * 100 + var13;
            int var15 = this.board.length > var14 ? this.board[var14] : 0;
            int var16 = var11 + var13 % 10 * var8;
            int var17 = var12 + var13 / 10 * var8;
            boolean var18 = var10 == 0 && var9 && var15 == 0 && mouseX >= var16 && mouseX < var16 + var8 && mouseY >= var17 && mouseY < var17 + var8;
            int var19 = lA.mix(var7.sea(), var7.deep(), (var13 % 10 + var13 / 10) % 2 == 0 ? 0.1F : 0.22F);

            int var20 = switch (var15) {
               case 1 -> lA.mix(var19, var7.light(), 0.18F);
               case 2 -> -4633794;
               case 3 -> -10084310;
               case 4 -> lA.mix(var7.secondary(), var7.light(), 0.35F);
               default -> var18 ? lA.mix(var19, var7.primary(), 0.45F) : var19;
            };
            ctx.method_25294(var16 + 1, var17 + 1, var16 + var8 - 1, var17 + var8 - 1, var20);
            if (var15 == 1) {
               ctx.method_25294(var16 + 4, var17 + 4, var16 + 6, var17 + 6, var7.light());
            } else if (var15 == 2 || var15 == 3) {
               int var21 = var15 == 3 ? -20358 : -1;
               ctx.method_25294(var16 + 2, var17 + 2, var16 + 4, var17 + 4, var21);
               ctx.method_25294(var16 + 6, var17 + 2, var16 + 8, var17 + 4, var21);
               ctx.method_25294(var16 + 4, var17 + 4, var16 + 6, var17 + 6, var21);
               ctx.method_25294(var16 + 2, var17 + 6, var16 + 4, var17 + 8, var21);
               ctx.method_25294(var16 + 6, var17 + 6, var16 + 8, var17 + 8, var21);
            } else if (var15 == 4) {
               ctx.method_25294(var16 + 2, var17 + 4, var16 + 8, var17 + 6, lA.alpha(var7.light(), 184));
               ctx.method_25294(var16 + 4, var17 + 2, var16 + 6, var17 + 8, lA.alpha(var7.light(), 120));
            }
         }
      }
   }

   protected void method_25426() {
      this.panelLeft = Math.max(0, (this.field_22789 - this.panelW) / 2);
      this.panelTop = Math.max(0, (this.field_22790 - this.panelH) / 2);
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (this.outcome != 0) {
         this.again();
         return true;
      } else {
         if (this.playerTurn && this.thinkTicks == 0) {
            int var6 = this.panelLeft + 10;
            int var7 = this.panelTop + 68;

            int var8 = switch (this.game) {
               case SEABATTLE -> this.seaBattleClick(mouseX, mouseY, var6, var7);
               case TRIVIA -> this.triviaClick(mouseX, mouseY, var6, var7);
               case SHELLS -> this.shellsClick(mouseX, mouseY, var6, var7);
               case RPS -> this.rpsClick(mouseX, mouseY, var6, var7);
               case CHESS -> this.chessClick(mouseX, mouseY, var6, var7);
               case CHECKERS -> this.checkersClick(mouseX, mouseY, var6, var7);
               case CARDS -> this.cardsClick(mouseX, mouseY, var6, var7);
               case MEMORY -> this.memoryClick(mouseX, mouseY, var6, var7);
               default -> this.ticTacToeClick(mouseX, mouseY, var6, var7);
            };
            if (var8 >= 0) {
               class_2540 var9 = PacketByteBufs.create();
               var9.writeInt(var8);
               ClientPlayNetworking.send(Ev.MINIGAME_MOVE, var9);
               this.playMoveSound();
               this.react(0);
               return true;
            }
         }

         return super.method_25402(mouseX, mouseY, button);
      }
   }

   private int chessClick(double mouseX, double mouseY, int x, int y) {
      int var7 = this.boardCell(mouseX, mouseY, x, y, 8);
      if (var7 < 0) {
         return -1;
      } else {
         int var8 = this.board.length > var7 ? this.board[var7] : 0;
         if (var8 > 0 && var8 <= 6) {
            this.selected = var7;
            return -1;
         } else if (this.selected < 0) {
            return -1;
         } else {
            int var9 = this.selected;
            this.selected = -1;
            return var9 * 64 + var7;
         }
      }
   }

   private int shellsClick(double mouseX, double mouseY, int x, int y) {
      int var7 = this.cell(0);
      if (this.shuffleDone(var7) < var7) {
         return -1;
      } else {
         int var8 = y + 22;
         if (!(mouseY < var8) && !(mouseY >= var8 + 34)) {
            for (int var9 = 0; var9 < 3; var9++) {
               int var10 = x + var9 * 50;
               if (!(mouseX < var10) && !(mouseX >= var10 + 34)) {
                  int[] var11 = new int[3];
                  int var12 = 0;

                  while (var12 < var11.length) {
                     var11[var12] = var12++;
                  }

                  for (int var16 = 0; var16 < var7; var16++) {
                     int var13 = this.swapAt(var16, 0);
                     int var14 = this.swapAt(var16, 1);
                     int var15 = var11[var13];
                     var11[var13] = var11[var14];
                     var11[var14] = var15;
                  }

                  return var11[var9];
               }
            }

            return -1;
         } else {
            return -1;
         }
      }
   }

   private int memoryClick(double mouseX, double mouseY, int x, int y) {
      int var7 = y + 12;
      if (mouseX < x || mouseX >= x + 80) {
         return -1;
      } else if (!(mouseY < var7) && !(mouseY >= var7 + 80)) {
         int var8 = (int)(mouseY - var7) / 20 * 4 + (int)(mouseX - x) / 20;
         int var9 = this.cell(2 + var8);
         return var9 == 0 ? var8 : -1;
      } else {
         return -1;
      }
   }

   private int triviaClick(double mouseX, double mouseY, int x, int y) {
      if (this.cell(3) >= 0) {
         return -1;
      } else {
         int var7 = y + 144 - 88;
         if (mouseX < x || mouseX >= x + 176) {
            return -1;
         } else if (mouseY < var7) {
            return -1;
         } else {
            int var8 = (int)(mouseY - var7) / 22;
            return var8 < 4 ? var8 : -1;
         }
      }
   }

   private int cardsClick(double mouseX, double mouseY, int x, int y) {
      int var7 = this.cardsButtonsTop(y);
      if (mouseY < var7 || mouseY > var7 + 16) {
         return -1;
      } else if (this.roundOver()) {
         return mouseX >= x && mouseX < x + 110 ? 2 : -1;
      } else if (mouseX >= x && mouseX < x + 52) {
         return 0;
      } else {
         return mouseX >= x + 58 && mouseX < x + 110 ? 1 : -1;
      }
   }
}
