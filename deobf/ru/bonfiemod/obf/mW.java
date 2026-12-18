package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mW extends na {
   private static final int NEED = 100;
   private int tap;
   private float angle;
   private static final float CLAMP = 1.4F;
   private static final int SLIP = 2;
   private float push;
   private int steer;
   private int held;
   private static final float PUSH = 0.03F;
   private static final float LIMIT = 0.8F;
   private static final float STEER = 0.085F;
   private static final float FALL = 0.042F;

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         this.steer = this.tap = mouseX < this.x + this.w / 2.0 ? -1 : 1;
         return true;
      }
   }

   @Override
   public boolean solved() {
      return this.held >= 100;
   }

   @Override
   public float progress() {
      return this.held / 100.0F;
   }

   @Override
   public void tick() {
      super.tick();
      int var1 = 0;
      if (keyDown(263) || keyDown(65)) {
         var1--;
      }

      if (keyDown(262) || keyDown(68)) {
         var1++;
      }

      if (!mouseDown(0)) {
         this.steer = 0;
      }

      if (var1 == 0) {
         var1 = this.tap != 0 ? this.tap : this.steer;
      }

      this.tap = 0;
      if (this.age % 25 == 0) {
         this.push = (this.random.nextFloat() - 0.5F) * 0.03F;
      }

      this.angle = this.angle + (this.push + this.angle * 0.042F + var1 * 0.085F);
      this.angle = Math.max(-1.4F, Math.min(1.4F, this.angle));
      this.held = Math.abs(this.angle) <= 0.8F ? this.held + 1 : Math.max(0, this.held - 2);
   }

   @Override
   protected void reset() {
      this.angle = (this.random.nextBoolean() ? 1 : -1) * (0.3F + this.random.nextFloat() * 0.2F);
      this.push = 0.0F;
      this.held = 0;
      this.steer = 0;
      this.tap = 0;
      this.limitTicks = 1200;
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int var7 = this.x + this.w / 2;
      int var8 = this.y + this.h / 2;
      int var9 = this.w / 2 - 18;
      int var10 = Math.round(var9 * this.angle * 0.5F);
      boolean var11 = Math.abs(this.angle) <= 0.8F;
      int var12 = var11 ? -9056349 : -886653;

      for (int var13 = 0; var13 < 4; var13++) {
         int var14 = var7 - var9 + var13 * var9 / 2;
         int var15 = var8 - var10 + Math.round(var10 * 2.0F * var13 / 4.0F);
         ctx.method_25294(var14, var15 - 2, var14 + var9 / 2, var15 + 2, var12);
      }

      ctx.method_25294(var7 - 3, var8 - 3, var7 + 3, var8 + 12, kN.alpha(p.accent(), 180));
      kN.glyph(ctx, kL.BACK, this.x + 6, var8 - 5, 9, p.subtitle());
      kN.glyph(ctx, kL.NEXT, this.x + this.w - 15, var8 - 5, 9, p.subtitle());
      int var16 = Math.round((this.w - 28) * this.progress());
      ctx.method_25294(this.x + 14, this.y + this.h - 7, this.x + 14 + var16, this.y + this.h - 4, -9056349);
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.BALANCE.hintKey());
   }
}
