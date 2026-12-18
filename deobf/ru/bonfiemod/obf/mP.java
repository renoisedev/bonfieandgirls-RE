package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mP extends na {
   private int flash;
   private static final int PERIOD = 40;
   private static final float TOLERANCE = 0.13F;
   private static final int NEED = 6;
   private int streak;
   private static final float TARGET = 0.62F;

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.HEART.hintKey());
   }

   @Override
   protected void reset() {
      this.streak = 0;
      this.flash = 0;
      this.limitTicks = 1400;
   }

   private static void ring(class_332 ctx, int cx, int cy, int r, int color) {
      ctx.method_25294(cx - r, cy - r, cx + r, cy - r + 1, color);
      ctx.method_25294(cx - r, cy + r - 1, cx + r, cy + r, color);
      ctx.method_25294(cx - r, cy - r, cx - r + 1, cy + r, color);
      ctx.method_25294(cx + r - 1, cy - r, cx + r, cy + r, color);
   }

   private int tolerance() {
      return Math.max(3, Math.round(this.maxRadius() * 0.13F));
   }

   private int targetRadius() {
      return Math.round(this.maxRadius() * 0.62F);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         this.strike();
         return true;
      }
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int var7 = this.x + this.w / 2;
      int var8 = this.y + this.h / 2 - 6;
      int var9 = this.targetRadius();
      int var10 = this.tolerance();
      ring(ctx, var7, var8, var9 - var10, kN.alpha(-9056349, 150));
      ring(ctx, var7, var8, var9 + var10, kN.alpha(-9056349, 150));
      ring(ctx, var7, var8, var9, -9056349);
      int var11 = this.radius();
      boolean var12 = Math.abs(var11 - var9) <= var10;
      int var13 = this.flash > 0 ? -6559550 : (this.flash < 0 ? -886653 : (var12 ? -6559550 : p.title()));
      ring(ctx, var7, var8, var11, var13);
      kN.glyph(ctx, kL.HEART, var7 - 5, var8 - 5, 10, kN.alpha(-948069, 180));

      for (int var14 = 0; var14 < 6; var14++) {
         int var15 = var7 - 30 + var14 * 10;
         ctx.method_25294(var15, this.y + this.h - 10, var15 + 6, this.y + this.h - 4, var14 < this.streak ? -9056349 : -14012611);
      }
   }

   @Override
   public float progress() {
      return this.streak / 6.0F;
   }

   private int radius() {
      return Math.max(2, Math.round(this.maxRadius() * this.phase()));
   }

   @Override
   public void tick() {
      super.tick();
      if (this.flash != 0) {
         this.flash = this.flash - Integer.signum(this.flash);
      }
   }

   @Override
   public boolean solved() {
      return this.streak >= 6;
   }

   private void strike() {
      if (Math.abs(this.radius() - this.targetRadius()) <= this.tolerance()) {
         this.streak++;
         this.flash = 6;
      } else {
         this.streak = 0;
         this.flash = -6;
      }
   }

   @Override
   public boolean keyPressed(int keyCode) {
      if (keyCode != 32) {
         return false;
      } else {
         this.strike();
         return true;
      }
   }

   private float phase() {
      return this.age % 40 / 40.0F;
   }

   private int maxRadius() {
      return Math.min(this.w, this.h) / 2 - 14;
   }
}
