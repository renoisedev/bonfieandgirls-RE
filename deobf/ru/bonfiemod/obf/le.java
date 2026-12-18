package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import ru.bonfiemod.minigame.MiniGame;
import ru.bonfiemod.minigame.StakeItem;

public final class le extends class_437 {
   private int lastHealth;
   private int outcome;
   private int lastSoundSerial;
   private int viewW;
   private final List<class_2561> chat;
   private final int entityId;
   private int fireFlash;
   private static final int FOV = 68;
   private int panelTop;
   private int hurtFlash;
   private static final int HUD_H = 31;
   private static final int CHAT_W = 118;
   private int viewY;
   private int[] board;
   private final long sessionId = de.sessionId();
   private int viewX;
   private int panelLeft;
   private int viewH;

   private void drawFace(class_332 ctx, int x, int y) {
      long var4 = System.currentTimeMillis() / 50L;
      int var6 = (int)Math.round(Math.sin(var4 / 4.0) * 1.5);
      int var7 = this.hurtFlash > 0 ? (this.hurtFlash & 1) * 2 - 1 : 0;
      int var8 = this.hurtFlash > 0 ? -3052703 : -2711445;
      boolean var9 = var4 % 96L < 3L;
      ctx.method_25294(x + var7, y + var6, x + 30 + var7, y + 25 + var6, -11454675);
      ctx.method_25294(x + 4 + var7, y + 3 + var6, x + 26 + var7, y + 23 + var6, var8);
      ctx.method_25294(x + 4 + var7, y + 2 + var6, x + 26 + var7, y + 6 + var6, -9420246);
      if (var9) {
         ctx.method_25294(x + 7 + var7, y + 11 + var6, x + 12 + var7, y + 12 + var6, -12966884);
         ctx.method_25294(x + 18 + var7, y + 11 + var6, x + 23 + var7, y + 12 + var6, -12966884);
      } else {
         ctx.method_25294(x + 8 + var7, y + 10 + var6, x + 12 + var7, y + 14 + var6, -10304033);
         ctx.method_25294(x + 18 + var7, y + 10 + var6, x + 22 + var7, y + 14 + var6, -10304033);
      }

      int var10 = this.fireFlash > 0 ? 5 : (this.hurtFlash > 0 ? 2 : 3);
      ctx.method_25294(x + 15 + var7, y + 16 + var6, x + 15 + var10 + var7, y + 18 + var6, -10868187);
   }

   private int value(int index) {
      return this.board != null && index >= 0 && index < this.board.length ? this.board[index] : 0;
   }

   private void drawStatus(class_332 ctx) {
      int var2 = this.viewY + this.viewH - 31;
      ctx.method_25294(this.viewX, var2 - 11, this.viewX + this.viewW, var2, -1609493736);
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.game.doomcraft.controls"), this.viewX + this.viewW / 2, var2 - 9, -1649744);
      ctx.method_25294(this.viewX, var2, this.viewX + this.viewW, this.viewY + this.viewH, -300607716);
      ctx.method_25294(this.viewX, var2, this.viewX + this.viewW, var2 + 2, -7705795);
      ctx.method_27535(
         this.field_22793, class_2561.method_43469("bonfie.game.doomcraft.health", new Object[]{this.value(172)}), this.viewX + 5, var2 + 5, -888720
      );
      ctx.method_27535(
         this.field_22793, class_2561.method_43469("bonfie.game.doomcraft.armor", new Object[]{this.value(173)}), this.viewX + 5, var2 + 16, -8996888
      );
      ctx.method_27535(
         this.field_22793,
         class_2561.method_43469("bonfie.game.doomcraft.ammo", new Object[]{this.value(174)}),
         this.viewX + this.viewW - 65,
         var2 + 5,
         -862603
      );
      ctx.method_27535(
         this.field_22793,
         class_2561.method_43469("bonfie.game.doomcraft.kills", new Object[]{this.value(179), this.value(180)}),
         this.viewX + this.viewW - 65,
         var2 + 16,
         -4725126
      );
      this.drawFace(ctx, this.viewX + this.viewW / 2 - 15, var2 + 3);
   }

   private void sendInput(int command) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(command);
      ClientPlayNetworking.send(Ev.MINIGAME_MOVE, var2);
   }

   private void drawMob(class_332 ctx, int x, int y, int size, int type, boolean attacking) {
      int var7 = switch (type) {
         case 0 -> -10966982;
         case 1 -> -11694236;
         case 2 -> -2039592;
         case 3 -> -9949393;
         case 4 -> -14081486;
         case 5 -> -3834511;
         default -> -8947849;
      };
      int var8 = darken(var7, 0.62F);
      int var9 = type == 4 ? -2724609 : (type == 0 ? -15195112 : -14869990);
      int var10 = Math.max(5, size * 5 / 12);
      int var11 = Math.max(4, size * 4 / 12);
      ctx.method_25294(x + size / 4, y, x + size * 3 / 4, y + var10, var7);
      ctx.method_25294(x + size / 4, y + var10, x + size * 3 / 4, y + var10 + var11, var8);
      ctx.method_25294(x + size / 3, y + var10 / 3, x + size / 3 + Math.max(1, size / 10), y + var10 / 2, var9);
      ctx.method_25294(x + size * 2 / 3 - Math.max(1, size / 10), y + var10 / 3, x + size * 2 / 3, y + var10 / 2, var9);
      if (type == 0) {
         ctx.method_25294(x + size / 2 - 1, y + var10 * 2 / 3, x + size / 2 + 2, y + var10 - 1, var9);
      }

      if (type == 3) {
         ctx.method_25294(x, y + var10, x + size, y + var10 + Math.max(2, size / 8), var7);
         ctx.method_25294(x + 1, y + var10 + var11, x + size / 4, y + size, var8);
         ctx.method_25294(x + size * 3 / 4, y + var10 + var11, x + size - 1, y + size, var8);
      } else {
         ctx.method_25294(x + size / 4, y + var10 + var11, x + size / 2 - 1, y + size, var8);
         ctx.method_25294(x + size / 2 + 1, y + var10 + var11, x + size * 3 / 4, y + size, var8);
      }

      if (attacking) {
         ctx.method_25294(x + size / 2 - 2, y - 3, x + size / 2 + 3, y, -10668);
      }
   }

   private void drawView(class_332 ctx) {
      int var2 = this.viewY + (this.viewH - 31) / 2;
      ctx.method_25294(this.viewX, this.viewY, this.viewX + this.viewW, var2, -14274238);
      ctx.method_25294(this.viewX, var2, this.viewX + this.viewW, this.viewY + this.viewH - 31, -12963800);

      for (byte var3 = 0; var3 < this.viewW; var3 += 3) {
         this.drawWallStrip(ctx, var3, var2);
      }

      this.drawPickups(ctx, var2);
      this.drawEnemies(ctx, var2);
      if (this.hurtFlash > 0) {
         ctx.method_25294(this.viewX, this.viewY, this.viewX + this.viewW, this.viewY + this.viewH - 31, 570490658 | ((this.hurtFlash & 1) == 0 ? 16711680 : 0));
      }

      this.drawWeapon(ctx, var2);
      this.drawStatus(ctx);
      if (this.outcome != 0) {
         this.drawOutcome(ctx);
      }
   }

   public void method_25432() {
      de.end(this.sessionId);
      super.method_25432();
   }

   public void applyTurn(int[] afterPlayer, int[] afterGirl, int outcome, List<class_2561> lines, StakeItem stake, int stakeAmount) {
      this.board = afterGirl == null ? afterPlayer : afterGirl;
      this.outcome = outcomex;
      lines.forEach(this::addLine);
      int var7 = this.value(172);
      if (this.lastHealth >= 0 && var7 < this.lastHealth) {
         this.hurtFlash = 12;
      }

      this.lastHealth = var7;
      if (this.value(181) > 0) {
         this.fireFlash = 5;
      }

      this.playStateSound();
   }

   private int playerY() {
      return this.value(170);
   }

   private void drawOutcome(class_332 ctx) {
      int var2 = this.viewY + (this.viewH - 31) / 2;
      ctx.method_25294(this.viewX + 34, var2 - 14, this.viewX + this.viewW - 34, var2 + 14, -652536548);
      class_5250 var3 = this.outcome == 1 ? class_2561.method_43471("bonfie.game.doomcraft.win") : class_2561.method_43471("bonfie.game.doomcraft.lose");
      ctx.method_27534(this.field_22793, var3, this.viewX + this.viewW / 2, var2 - 8, -10830);
      ctx.method_27534(this.field_22793, class_2561.method_43471("bonfie.game.doomcraft.restart"), this.viewX + this.viewW / 2, var2 + 3, -862603);
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      iV var5 = iX.paletteFor(iX.companionVariant(this.entityId));
      iX.drawPanel(ctx, this.panelLeft, this.panelTop, this.viewW + 12, this.viewH + 26, var5);
      ctx.method_27534(this.field_22793, this.field_22785, this.panelLeft + (this.viewW + 12) / 2, this.panelTop + 5, var5.title());
      this.drawView(ctx);
      this.drawChat(ctx, var5);
      if (this.hurtFlash > 0) {
         this.hurtFlash--;
      }

      if (this.fireFlash > 0) {
         this.fireFlash--;
      }

      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   public void addLine(class_2561 line) {
      if (line != null) {
         this.chat.add(line);

         while (this.chat.size() > 4) {
            this.chat.remove(0);
         }
      }
   }

   private static int darken(int color, float multiplier) {
      int var2 = (int)((color >> 16 & 0xFF) * multiplier);
      int var3 = (int)((color >> 8 & 0xFF) * multiplier);
      int var4 = (int)((color & 0xFF) * multiplier);
      return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private ld cast(double degrees) {
      double var3 = Math.toRadians(degrees);
      double var5 = this.playerX() / 100.0;
      double var7 = this.playerY() / 100.0;
      double var9 = Math.cos(var3) * 0.035;
      double var11 = Math.sin(var3) * 0.035;
      int var13 = (int)var5;
      int var14 = (int)var7;

      for (int var15 = 1; var15 < 380; var15++) {
         var5 += var9;
         var7 += var11;
         int var16 = (int)var5;
         int var17 = (int)var7;
         int var18 = var16 >= 0 && var16 < 13 && var17 >= 0 && var17 < 13 ? var17 * 13 + var16 : -1;
         int var19 = var18 < 0 ? 1 : this.value(var18);
         if (var19 == 1 || var19 == 2) {
            return new ld(var15 * 0.035, var19, var16 != var13);
         }

         var13 = var16;
      }

      return new ld(13.0, 1, false);
   }

   private void playStateSound() {
      int var1 = this.value(184);
      if (var1 != this.lastSoundSerial && var1 != 0 && this.field_22787 != null && this.field_22787.field_1724 != null) {
         this.lastSoundSerial = var1;

         class_3414 var2 = switch (this.value(183)) {
            case 1 -> class_3417.field_14600;
            case 2 -> class_3417.field_15115;
            case 3 -> class_3417.field_14930;
            case 4 -> class_3417.field_14627;
            case 5 -> class_3417.field_14567;
            case 6 -> class_3417.field_14716;
            case 7 -> class_3417.field_15195;
            case 8 -> class_3417.field_14904;
            case 9 -> class_3417.field_14701;
            case 10 -> class_3417.field_14840;
            case 11 -> class_3417.field_15187;
            case 12 -> class_3417.field_14711;
            case 13 -> class_3417.field_14970;
            case 14 -> class_3417.field_14934;
            default -> null;
            case 20 -> class_3417.field_14907;
            case 21 -> class_3417.field_14930;
            case 22 -> class_3417.field_14877;
            case 23 -> class_3417.field_14579;
            case 24 -> class_3417.field_14608;
            case 25 -> class_3417.field_22267;
         };
         if (var2 != null) {
            this.field_22787.field_1724.method_5783(var2, 0.75F, 0.9F + var1 % 3 * 0.06F);
         }
      }
   }

   private void drawChat(class_332 ctx, iV palette) {
      int var3 = this.viewY + 5;

      for (class_2561 var5 : this.chat) {
         for (class_5481 var7 : this.field_22793.method_1728(var5, 118)) {
            ctx.method_25294(this.viewX + 4, var3 - 1, this.viewX + 118 + 8, var3 + 9, -1978658792);
            ctx.method_35720(this.field_22793, var7, this.viewX + 6, var3, palette.label());
            var3 += 10;
         }

         var3 += 2;
      }
   }

   private void drawWeapon(class_332 ctx, int horizon) {
      int var3 = this.fireFlash > 0 ? 4 : 0;
      int var4 = this.viewX + this.viewW / 2;
      int var5 = this.viewY + this.viewH - 31 - 37 + var3;
      int var6 = -10602199;
      int var7 = -4816804;
      switch (this.value(175)) {
         case 0:
            ctx.method_25294(var4 - 16, var5 + 24, var4 + 16, var5 + 36, var6);
            ctx.method_25294(var4 - 9, var5 + 9, var4 + 9, var5 + 28, var7);
            ctx.method_25294(var4 - 11, var5 + 13, var4 + 11, var5 + 22, var7);
            ctx.method_25294(var4 - 8, var5 + 7, var4 - 3, var5 + 14, -2579846);
            ctx.method_25294(var4 - 1, var5 + 7, var4 + 4, var5 + 14, -2579846);
            ctx.method_25294(var4 + 6, var5 + 7, var4 + 11, var5 + 14, -2579846);
            break;
         case 1:
            ctx.method_25294(var4 - 13, var5 + 22, var4 + 12, var5 + 36, var6);
            ctx.method_25294(var4 - 4, var5 + 16, var4 + 8, var5 + 28, var7);
            ctx.method_25294(var4 - 18, var5 + 3, var4 - 14, var5 + 29, -4949185);
            ctx.method_25294(var4 + 14, var5 + 3, var4 + 18, var5 + 29, -4949185);
            ctx.method_25294(var4 - 15, var5 + 2, var4 - 5, var5 + 6, -2842267);
            ctx.method_25294(var4 + 5, var5 + 2, var4 + 15, var5 + 6, -2842267);
            ctx.method_25294(var4, var5 + 1, var4 + 1, var5 + 31, -1514805);
            ctx.method_25294(var4 - 2, var5 + 13, var4 + 3, var5 + 15, -4671310);
            break;
         case 2:
            ctx.method_25294(var4 - 14, var5 + 24, var4 + 15, var5 + 36, var6);
            ctx.method_25294(var4 - 8, var5 + 17, var4 + 9, var5 + 29, var7);
            ctx.method_25294(var4 - 8, var5 + 6, var4 + 8, var5 + 27, -9614792);
            ctx.method_25294(var4 - 25, var5 + 5, var4 + 25, var5 + 10, -7179944);
            ctx.method_25294(var4 - 21, var5 + 1, var4 - 17, var5 + 15, -7179944);
            ctx.method_25294(var4 + 17, var5 + 1, var4 + 21, var5 + 15, -7179944);
            ctx.method_25294(var4 - 2, var5, var4 + 2, var5 + 15, -2170925);
            break;
         case 3:
            ctx.method_25294(var4 - 16, var5 + 24, var4 + 16, var5 + 36, var6);
            ctx.method_25294(var4 - 12, var5 + 9, var4 + 12, var5 + 27, -8574932);
            ctx.method_25294(var4 - 8, var5 + 2, var4 - 3, var5 + 17, -4703945);
            ctx.method_25294(var4 - 2, var5, var4 + 3, var5 + 17, -4703945);
            ctx.method_25294(var4 + 4, var5 + 2, var4 + 9, var5 + 17, -4703945);
            ctx.method_25294(var4 - 14, var5 + 15, var4 + 14, var5 + 21, -7959152);
            ctx.method_25294(var4 - 5, var5 + 19, var4 + 5, var5 + 31, -11718352);
            break;
         case 4:
            ctx.method_25294(var4 - 12, var5 + 23, var4 + 12, var5 + 36, var6);
            ctx.method_25294(var4 - 5, var5 + 13, var4 + 8, var5 + 27, var7);
            ctx.method_25294(var4 - 4, var5 + 1, var4 + 5, var5 + 24, -1991632);
            ctx.method_25294(var4 - 10, var5 + 5, var4 - 4, var5 + 10, -11174);
            ctx.method_25294(var4 + 5, var5 + 9, var4 + 11, var5 + 14, -11174);
            ctx.method_25294(var4 - 9, var5 + 17, var4 - 3, var5 + 22, -11174);
            ctx.method_25294(var4 + 4, var5 + 22, var4 + 10, var5 + 27, -11174);
            break;
         case 5:
            ctx.method_25294(var4 - 16, var5 + 24, var4 + 16, var5 + 36, var6);
            ctx.method_25294(var4 - 12, var5 + 7, var4 + 12, var5 + 27, -13294773);
            ctx.method_25294(var4 - 7, var5, var4 + 7, var5 + 14, -7712830);
            ctx.method_25294(var4 - 4, var5 + 3, var4 + 4, var5 + 11, -2724609);
            ctx.method_25294(var4 - 18, var5 + 13, var4 - 12, var5 + 22, -10863241);
            ctx.method_25294(var4 + 12, var5 + 13, var4 + 18, var5 + 22, -10863241);
            ctx.method_25294(var4 - 4, var5 + 24, var4 + 5, var5 + 33, -14607314);
      }
   }

   private void drawEnemies(class_332 ctx, int horizon) {
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < 8; var4++) {
         if (this.value(DS.enemyIndex(var4) + 3) > 0) {
            var3.add(var4);
         }
      }

      var3.sort(Comparator.comparingDouble(this::enemyDistance).reversed());

      for (int var5 : var3) {
         int var6 = DS.enemyIndex(var5);
         double var7 = this.enemyDistance(var5);
         double var9 = Math.toDegrees(Math.atan2(this.value(var6 + 1) - this.playerY(), this.value(var6) - this.playerX()));
         double var11 = angleDifference(var9, this.angle());
         if (!(Math.abs(var11) > 39.0) && !(this.cast(var9).distance + 0.12 < var7)) {
            int var13 = Math.max(8, Math.min(72, (int)((this.viewH - 31) * 0.58 / Math.max(0.45, var7))));
            int var14 = this.viewX + this.viewW / 2 + (int)(var11 / 34.0 * this.viewW / 2.0);
            int var15 = horizon + var13 / 2;
            this.drawMob(ctx, var14 - var13 / 2, var15 - var13, var13, this.value(var6 + 2), this.value(var6 + 4) > 0);
         }
      }
   }

   private int angle() {
      return this.value(171);
   }

   public boolean method_25404(int keyCode, int scanCode, int modifiers) {
      if (this.outcome == 0 || keyCode != 257 && keyCode != 32) {
         byte var4 = switch (keyCode) {
            case 32, 82 -> 6;
            case 49 -> 10;
            case 50 -> 11;
            case 51 -> 12;
            case 52 -> 13;
            case 53 -> 14;
            case 54 -> 15;
            case 65 -> 4;
            case 68 -> 5;
            case 69 -> 7;
            case 81 -> 8;
            case 83, 264 -> 1;
            case 87, 265 -> 0;
            case 262 -> 3;
            case 263 -> 2;
            default -> -1;
         };
         if (var4 >= 0 && this.outcome == 0) {
            this.sendInput(var4);
            return true;
         } else {
            return super.method_25404(keyCode, scanCode, modifiers);
         }
      } else {
         de.end(this.sessionId);
         iu.send(this.entityId, MiniGame.DOOMCRAFT, iu.difficulty());
         this.outcome = 0;
         this.chat.clear();
         return true;
      }
   }

   public boolean method_25421() {
      return false;
   }

   private double enemyDistance(int slot) {
      int var2 = DS.enemyIndex(slot);
      return Math.hypot(this.value(var2) - this.playerX(), this.value(var2 + 1) - this.playerY()) / 100.0;
   }

   private void drawPickups(class_332 ctx, int horizon) {
      for (int var3 = 0; var3 < 169; var3++) {
         int var4 = this.value(var3);
         if (var4 >= 4 && var4 <= 8) {
            int var5 = var3 % 13;
            int var6 = var3 / 13;
            int var7 = var5 * 100 + 50;
            int var8 = var6 * 100 + 50;
            double var9 = Math.hypot(var7 - this.playerX(), var8 - this.playerY()) / 100.0;
            if (!(var9 < 0.28)) {
               double var11 = Math.toDegrees(Math.atan2(var8 - this.playerY(), var7 - this.playerX()));
               double var13 = angleDifference(var11, this.angle());
               if (!(Math.abs(var13) > 38.0) && !(this.cast(var11).distance + 0.12 < var9)) {
                  int var15 = Math.max(7, Math.min(34, (int)((this.viewH - 31) * 0.3 / Math.max(0.45, var9))));
                  int var16 = this.viewX + this.viewW / 2 + (int)(var13 / 34.0 * this.viewW / 2.0);
                  this.drawPickup(ctx, var16 - var15 / 2, horizon + var15 / 2, var15, var4);
               }
            }
         }
      }
   }

   private int playerX() {
      return this.value(169);
   }

   private void drawPickup(class_332 ctx, int x, int bottom, int size, int pickup) {
      int var6 = bottom - size;
      int var7 = Math.max(1, size / 7);
      ctx.method_25294(x + var7, bottom - var7, x + size - var7, bottom, 1711276032);
      switch (pickup) {
         case 4:
            ctx.method_25294(x + var7, var6 + var7 * 2, x + size - var7, bottom - var7, -10195594);
            ctx.method_25294(x + var7 * 2, var6 + var7 * 3, x + size - var7 * 2, bottom - var7 * 2, -13354430);
            ctx.method_25294(x + var7 * 2, var6 + var7, x + size - var7 * 2, var6 + var7 * 2, -2507704);
            ctx.method_25294(x + size / 2 - var7 / 2, var6 + var7 * 3, x + size / 2 + var7, bottom - var7 * 2, -8090);
            break;
         case 5:
            ctx.method_25294(x + var7, var6 + var7 * 2, x + size - var7, bottom - var7, -1513245);
            ctx.method_25294(x + var7 * 2, var6 + var7, x + size - var7 * 2, var6 + var7 * 2, -7434614);
            ctx.method_25294(x + size / 2 - var7, var6 + var7 * 2, x + size / 2 + var7 + 1, bottom - var7 * 2, -2537400);
            ctx.method_25294(x + var7 * 2, var6 + size / 2 - var7 / 2, x + size - var7 * 2, var6 + size / 2 + var7 + 1, -2537400);
            break;
         case 6:
            ctx.method_25294(x + var7 * 2, var6 + var7, x + size - var7 * 2, bottom - var7, -9778968);
            ctx.method_25294(x + var7, var6 + var7 * 3, x + var7 * 3, bottom - var7 * 2, -12288837);
            ctx.method_25294(x + size - var7 * 3, var6 + var7 * 3, x + size - var7, bottom - var7 * 2, -12288837);
            ctx.method_25294(x + size / 2 - var7 / 2, var6 + var7 * 2, x + size / 2 + var7, bottom - var7, -4721921);
            break;
         case 7:
            ctx.method_25294(x + var7, var6 + var7 * 3, x + size - var7, bottom - var7, -9549767);
            ctx.method_25294(x + var7 * 2, var6 + var7 * 2, x + size - var7 * 2, var6 + var7 * 4, -4681640);
            ctx.method_25294(x + size / 2 - var7, var6 + var7, x + size / 2 + var7 + 1, bottom - var7, -6464562);
            ctx.method_25294(x + var7 * 2, var6 + var7 * 4, x + size - var7 * 2, var6 + var7 * 5, -1122144);
            break;
         case 8:
            ctx.method_25294(x + var7 * 2, var6 + var7, x + size - var7 * 2, var6 + var7 * 3, -9905);
            ctx.method_25294(x + var7, var6 + var7 * 2, x + var7 * 2, var6 + var7 * 4, -9905);
            ctx.method_25294(x + size - var7 * 2, var6 + var7 * 2, x + size - var7, var6 + var7 * 4, -9905);
            ctx.method_25294(x + size / 2 - var7, var6 + var7 * 3, x + size / 2 + var7 + 1, bottom - var7, -2054864);
            ctx.method_25294(x + size / 2 + var7, bottom - var7 * 3, x + size / 2 + var7 * 3, bottom - var7, -2054864);
      }
   }

   private static double angleDifference(double first, double second) {
      return (first - second + 540.0) % 360.0 - 180.0;
   }

   protected void method_25426() {
      this.viewW = Math.min(320, Math.max(220, this.field_22789 - 16));
      this.viewH = Math.min(180, Math.max(126, this.field_22790 - 48));
      int var1 = this.viewW + 12;
      int var2 = this.viewH + 26;
      this.panelLeft = (this.field_22789 - var1) / 2;
      this.panelTop = Math.max(2, (this.field_22790 - var2) / 2);
      this.viewX = this.panelLeft + 6;
      this.viewY = this.panelTop + 19;
   }

   public le(int entityId, int[] board, int outcome, StakeItem stake, int stakeAmount) {
      super(class_2561.method_43471("bonfie.game.doomcraft.name"));
      this.chat = new ArrayList<>();
      this.lastSoundSerial = -1;
      this.lastHealth = -1;
      this.entityId = entityIdx;
      this.board = boardx;
      this.outcome = outcomex;
   }

   private void drawWallStrip(class_332 ctx, int strip, int horizon) {
      double var4 = (strip + 1.5) / this.viewW - 0.5;
      ld var6 = this.cast(this.angle() + var4 * 68.0);
      int var7 = Math.min(this.viewH - 31, Math.max(2, (int)((this.viewH - 31) * 0.9 / (var6.distance + 0.12))));
      int var8 = horizon - var7 / 2;
      int var9 = var6.tile == 2 ? -9285046 : (var6.side ? -11311782 : -9532807);
      if (var6.distance > 6.0) {
         var9 = darken(var9, 0.55F);
      } else if (var6.distance > 3.5) {
         var9 = darken(var9, 0.72F);
      }

      ctx.method_25294(this.viewX + strip, var8, this.viewX + Math.min(this.viewW, strip + 3), var8 + var7, var9);
      if (((int)(var6.distance * 4.0) + strip / 3) % 3 == 0) {
         ctx.method_25294(this.viewX + strip, var8 + 2, this.viewX + Math.min(this.viewW, strip + 1), var8 + var7 - 1, darken(var9, 0.62F));
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      if (button == 0 && this.outcome == 0) {
         this.sendInput(6);
         return true;
      } else {
         return super.method_25402(mouseX, mouseY, button);
      }
   }
}
