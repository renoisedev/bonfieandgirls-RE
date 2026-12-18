package ru.bonfiemod.obf;

import java.util.Random;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import org.lwjgl.glfw.GLFW;

public abstract class na implements nb {
   protected int x;
   protected int age;
   protected int w;
   private boolean laidOut;
   protected int h;
   protected int limitTicks;
   protected int y;
   protected Random random = new Random();

   protected boolean inside(double mouseX, double mouseY, int bx, int by, int bw, int bh) {
      return mouseX >= bx && mouseX < bx + bw && mouseY >= by && mouseY < by + bh;
   }

   protected int left() {
      return this.x;
   }

   protected void grid(class_332 ctx, iV palette) {
      int var3 = kN.mix(palette.accent(), -10230017, 0.7F);
      ctx.method_25296(this.x, this.y, this.x + this.w, this.y + this.h, -502853349, -368374506);
      int var4 = kN.alpha(var3, 18);

      for (int var5 = this.x + 8; var5 < this.x + this.w; var5 += 12) {
         ctx.method_25294(var5, this.y + 1, var5 + 1, this.y + this.h - 1, var4);
      }

      for (int var6 = this.y + 8; var6 < this.y + this.h; var6 += 12) {
         ctx.method_25294(this.x + 1, var6, this.x + this.w - 1, var6 + 1, var4);
      }

      int var7 = this.y + 2 + Math.floorMod(this.age * 2, Math.max(1, this.h - 4));
      ctx.method_25294(this.x + 2, var7, this.x + this.w - 2, var7 + 1, kN.alpha(var3, 46));
      ctx.method_25294(this.x + 2, var7 + 1, this.x + this.w - 2, Math.min(this.y + this.h - 1, var7 + 3), kN.alpha(var3, 10));
      kN.outline(ctx, this.x, this.y, this.w, this.h, kN.alpha(var3, 120));
      kN.outline(ctx, this.x + 2, this.y + 2, this.w - 4, this.h - 4, kN.alpha(-1, 15));
      ctx.method_25294(this.x, this.y, this.x + 14, this.y + 2, var3);
      ctx.method_25294(this.x + this.w - 14, this.y + this.h - 2, this.x + this.w, this.y + this.h, kN.alpha(var3, 175));
   }

   @Override
   public void tick() {
      this.age++;
   }

   protected static boolean keyDown(int keyCode) {
      class_310 var1 = class_310.method_1551();
      return var1.method_22683() != null && class_3675.method_15987(var1.method_22683().method_4490(), keyCode);
   }

   protected void cell(class_332 ctx, int bx, int by, int bw, int bh, int color, boolean hovered, boolean filled) {
      ctx.method_25294(bx + 2, by + 3, bx + bw + 2, by + bh + 3, 939524096);
      ctx.method_25296(
         bx,
         by,
         bx + bw,
         by + bh,
         filled ? kN.alpha(color, hovered ? 185 : 145) : (hovered ? kN.alpha(color, 40) : -804449248),
         filled ? kN.alpha(color, 92) : -536343274
      );
      kN.outline(ctx, bx, by, bw, bh, hovered ? kN.mix(color, -1, 0.45F) : kN.alpha(color, filled ? 205 : 105));
      ctx.method_25294(bx + 3, by + 3, bx + Math.max(4, bw / 3), by + 4, kN.alpha(filled ? -1 : color, hovered ? 140 : 60));
      ctx.method_25294(bx, by, bx + 4, by + 2, kN.alpha(color, 210));
      ctx.method_25294(bx + bw - 4, by + bh - 2, bx + bw, by + bh, kN.alpha(color, 155));
      if (hovered && bh > 6) {
         int var9 = by + 3 + Math.floorMod(this.age, bh - 5);
         ctx.method_25294(bx + 2, var9, bx + bw - 2, var9 + 1, kN.alpha(-1, 72));
      }
   }

   protected static boolean mouseDown(int button) {
      class_310 var1 = class_310.method_1551();
      return var1.method_22683() != null && GLFW.glfwGetMouseButton(var1.method_22683().method_4490(), button) == 1;
   }

   protected int top() {
      return this.y;
   }

   @Override
   public void layout(int x, int y, int w, int h, Random random) {
      boolean var6 = !this.laidOut || this.x != xx || this.y != yx || this.w != wx || this.h != hx;
      this.x = xx;
      this.y = yx;
      this.w = wx;
      this.h = hx;
      this.random = randomx;
      this.laidOut = true;
      if (var6) {
         this.age = 0;
         this.reset();

         for (int var7 = 0; var7 < 5 && this.solved(); var7++) {
            this.reset();
         }
      }
   }

   protected abstract void reset();

   @Override
   public boolean failed() {
      return this.limitTicks > 0 && this.age > this.limitTicks && !this.solved();
   }
}
