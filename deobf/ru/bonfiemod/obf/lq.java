package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class lq extends class_437 {
   private static final int PANEL_H = 160;
   private static final int ROW_H = 28;
   private int picked = -1;
   private static final int[] WIRE_COLORS = new int[]{-2602936, -1522604, -10437000, -10447134};
   private Lw kind;
   private static final int PANEL_W = 240;
   private int[] data;

   public void method_25432() {
      this.send(-1);
      super.method_25432();
   }

   private void drawPatchLinks(class_332 ctx, int x, int y) {
      for (int var4 = 0; var4 < 4; var4++) {
         if (this.data[4 + var4] == 1) {
            int var5 = -1;

            for (int var6 = 0; var6 < 4; var6++) {
               if (this.data[var6] == var4) {
                  var5 = var6;
               }
            }

            if (var5 >= 0) {
               int var10 = y + 24 + var4 * 28 + 13;
               int var7 = y + 24 + var5 * 28 + 13;
               int var8 = x + 120;
               int var9 = WIRE_COLORS[var4];
               ctx.method_25294(x + 60, var10 - 1, var8, var10 + 1, var9);
               ctx.method_25294(var8 - 1, Math.min(var10, var7), var8 + 1, Math.max(var10, var7) + 1, var9);
               ctx.method_25294(var8, var7 - 1, x + 240 - 60, var7 + 1, var9);
            }
         }
      }
   }

   private void drawFuseRow(class_332 ctx, int x, int y, int i) {
      boolean var5 = this.data[i] != 0;
      ctx.method_25294(x + 12, y + 6, x + 240 - 12, y + 22, -15657444);
      ctx.method_25294(x + 14, y + 8, x + 240 - 14, y + 20, var5 ? -1522604 : -13748156);
      if (var5) {
         ctx.method_25294(x + 20, y + 12, x + 240 - 20, y + 16, -3132);
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      int var6 = this.left();
      int var7 = this.top();

      for (int var8 = 0; var8 < 4; var8++) {
         int var9 = var7 + 24 + var8 * 28;
         if (!(mouseY < var9) && !(mouseY > var9 + 22)) {
            if (this.kind == Lw.TUNER) {
               if (mouseX >= var6 + 8 && mouseX <= var6 + 24) {
                  this.send(var8 * 2);
               } else if (mouseX >= var6 + 240 - 24 && mouseX <= var6 + 240 - 8) {
                  this.send(var8 * 2 + 1);
               }

               return true;
            }

            if (this.kind == Lw.FUSES) {
               this.send(var8);
               return true;
            }

            if (this.kind == Lw.LOAD) {
               if (mouseX >= var6 + 240 - 32 && mouseX <= var6 + 240 - 10) {
                  this.send(var8);
               }

               return true;
            }

            if (mouseX >= var6 + 12 && mouseX <= var6 + 60) {
               this.picked = var8;
            } else if (mouseX >= var6 + 240 - 60 && mouseX <= var6 + 240 - 12 && this.picked >= 0) {
               this.send(this.picked * 4 + var8);
               this.picked = -1;
            }

            return true;
         }
      }

      return super.method_25402(mouseX, mouseY, button);
   }

   private int top() {
      return (this.field_22790 - 160) / 2;
   }

   private static String titleKey(Lw kind) {
      return switch (kindx) {
         case TUNER -> "bonfie.inner.puzzle.tuner";
         case PATCH -> "bonfie.inner.puzzle.patch";
         case FUSES -> "bonfie.inner.puzzle.fuses";
         case LOAD -> "bonfie.inner.puzzle.load";
      };
   }

   public lq(Lw kind, int[] data) {
      super(class_2561.method_43471(titleKey(kindx)));
      this.kind = kindx;
      this.data = datax;
   }

   private void drawPatchRow(class_332 ctx, int x, int y, int i) {
      boolean var5 = this.data[4 + i] == 1;
      int var6 = WIRE_COLORS[i];
      ctx.method_25294(x + 12, y + 8, x + 60, y + 20, var5 ? dim(var6) : var6);
      if (this.picked == i) {
         ctx.method_25294(x + 12, y + 6, x + 60, y + 8, -1);
      }

      int var7 = WIRE_COLORS[this.data[i]];
      ctx.method_25294(x + 240 - 60, y + 8, x + 240 - 12, y + 20, var7);
      ctx.method_25294(x + 240 - 56, y + 11, x + 240 - 16, y + 17, -15657444);
   }

   private int left() {
      return (this.field_22789 - 240) / 2;
   }

   public void update(Lw kind, int[] data) {
      this.kind = kindx;
      this.data = datax;
      this.picked = -1;
   }

   public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
      this.method_25420(ctx);
      int var5 = this.left();
      int var6 = this.top();
      ctx.method_25294(var5 - 4, var6 - 4, var5 + 240 + 4, var6 + 160 + 4, -267381736);
      ctx.method_25294(var5, var6, var5 + 240, var6 + 160, -14999512);
      ctx.method_27534(this.field_22793, this.field_22785, var5 + 120, var6 + 6, 10479871);

      for (int var7 = 0; var7 < 4; var7++) {
         int var8 = var6 + 24 + var7 * 28;
         switch (this.kind) {
            case TUNER:
               this.drawTunerRow(ctx, var5, var8, var7);
               break;
            case PATCH:
               this.drawPatchRow(ctx, var5, var8, var7);
               break;
            case FUSES:
               this.drawFuseRow(ctx, var5, var8, var7);
               break;
            case LOAD:
               this.drawLoadRow(ctx, var5, var8, var7);
         }
      }

      if (this.kind == Lw.PATCH) {
         this.drawPatchLinks(ctx, var5, var6);
      }

      ctx.method_27534(this.field_22793, class_2561.method_43471(hintKey(this.kind)), var5 + 120, var6 + 160 - 14, 8030356);
      super.method_25394(ctx, mouseX, mouseY, delta);
   }

   private void drawLoadRow(class_332 ctx, int x, int y, int i) {
      int var5 = this.data[i];
      int var6 = x + 12;
      short var7 = 180;
      ctx.method_25294(var6, y + 8, var6 + var7, y + 20, -15657444);
      int var8 = var7 / 12;
      int var9 = Math.min(var7, Math.max(0, var5) * var8);
      ctx.method_25294(var6, y + 8, var6 + var9, y + 20, -10437000);
      ctx.method_27534(this.field_22793, class_2561.method_43470(String.valueOf(var5)), var6 + var7 + 12, y + 10, 13161696);
      ctx.method_25294(x + 240 - 30, y + 8, x + 240 - 12, y + 20, -13748156);
      ctx.method_27534(this.field_22793, class_2561.method_43470(">"), x + 240 - 21, y + 10, 13161696);
   }

   private static String hintKey(Lw kind) {
      return switch (kindx) {
         case TUNER -> "bonfie.inner.puzzle.tuner.hint";
         case PATCH -> "bonfie.inner.puzzle.patch.hint";
         case FUSES -> "bonfie.inner.puzzle.fuses.hint";
         case LOAD -> "bonfie.inner.puzzle.load.hint";
      };
   }

   private void drawTunerRow(class_332 ctx, int x, int y, int i) {
      int var5 = this.data[i];
      int var6 = this.data[4 + i];
      boolean var7 = var5 == var6;
      ctx.method_25294(x + 12, y + 8, x + 12 + 8, y + 20, -13748156);
      ctx.method_27534(this.field_22793, class_2561.method_43470("-"), x + 16, y + 10, 13161696);
      ctx.method_25294(x + 240 - 20, y + 8, x + 240 - 12, y + 20, -13748156);
      ctx.method_27534(this.field_22793, class_2561.method_43470("+"), x + 240 - 16, y + 10, 13161696);
      int var8 = x + 28;
      short var9 = 184;
      ctx.method_25294(var8, y + 12, var8 + var9, y + 16, -15657444);
      int var10 = var9 / 8;
      ctx.method_25294(var8 + var6 * var10 - 1, y + 6, var8 + var6 * var10 + 1, y + 22, -1522604);
      int var11 = var8 + var5 * var10;
      ctx.method_25294(var11 - 3, y + 8, var11 + 3, y + 20, var7 ? -10426224 : -10447134);
   }

   public boolean method_25421() {
      return false;
   }

   private void send(int move) {
      class_2540 var2 = PacketByteBufs.create();
      var2.writeInt(move);
      ClientPlayNetworking.send(Ev.INNER_PUZZLE_MOVE, var2);
   }

   private static int dim(int color) {
      return 0xFF000000 | color >> 1 & 8355711;
   }
}
