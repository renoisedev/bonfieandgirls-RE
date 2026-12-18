package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mX extends na {
   private int flash;
   private float radius;
   private float speed;
   private int round;
   private static final int ROUNDS = 3;

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int var7 = this.x + this.w / 2;
      int var8 = this.y + this.h / 2 - 4;
      int var9 = this.targetRadius();
      int var10 = this.tolerance();
      ring(ctx, var7, var8, var9 - var10, kN.alpha(-9056349, 150));
      ring(ctx, var7, var8, var9 + var10, kN.alpha(-9056349, 150));
      ring(ctx, var7, var8, var9, -9056349);
      int var11 = this.flash > 0 ? -6559550 : (this.flash < 0 ? -886653 : p.title());
      ring(ctx, var7, var8, Math.max(2, Math.round(this.radius)), var11);

      for (int var12 = 0; var12 < 3; var12++) {
         int var13 = var7 - 15 + var12 * 10;
         ctx.method_25294(var13, this.y + this.h - 10, var13 + 6, this.y + this.h - 4, var12 < this.round ? -9056349 : -14012611);
      }
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.JOINT.hintKey());
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         if (Math.abs(this.radius - this.targetRadius()) <= this.tolerance()) {
            this.round++;
            this.flash = 6;
            if (this.round < 3) {
               this.newRound();
            }
         } else {
            this.round = Math.max(0, this.round - 1);
            this.flash = -6;
            this.newRound();
         }

         return true;
      }
   }

   private static void ring(class_332 ctx, int cx, int cy, int r, int color) {
      ctx.method_25294(cx - r, cy - r, cx + r, cy - r + 1, color);
      ctx.method_25294(cx - r, cy + r - 1, cx + r, cy + r, color);
      ctx.method_25294(cx - r, cy - r, cx - r + 1, cy + r, color);
      ctx.method_25294(cx + r - 1, cy - r, cx + r, cy + r, color);
   }

   @Override
   protected void reset() {
      this.round = 0;
      this.limitTicks = 1400;
      this.newRound();
   }

   private int targetRadius() {
      return Math.min(this.w, this.h) / 6;
   }

   @Override
   public float progress() {
      return this.round / 3.0F;
   }

   private void newRound() {
      this.radius = Math.min(this.w, this.h) / 2.0F - 10.0F;
      this.speed = 0.9F + this.round * 0.5F;
   }

   @Override
   public boolean solved() {
      return this.round >= 3;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.flash != 0) {
         this.flash = this.flash - Integer.signum(this.flash);
      }

      this.radius = this.radius - this.speed;
      if (this.radius < 4.0F) {
         this.flash = -6;
         this.newRound();
      }
   }

   private int tolerance() {
      return 8;
   }
}
