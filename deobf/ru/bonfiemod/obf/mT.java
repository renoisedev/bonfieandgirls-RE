package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mT extends na {
   private static final int NEED = 5;
   private int hits;
   private int windowLeft;
   private int windowW;
   private int flash;
   private float marker;
   private float speed;

   @Override
   public boolean solved() {
      return this.hits >= 5;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.flash > 0) {
         this.flash--;
      }

      this.marker = this.marker + this.speed;
      if (this.marker >= this.w - 8 || this.marker <= 4.0F) {
         this.speed = -this.speed;
         this.marker = Math.max(4.0F, Math.min((float)(this.w - 8), this.marker));
      }
   }

   private void strike() {
      if (this.marker >= this.windowLeft && this.marker <= this.windowLeft + this.windowW) {
         this.hits++;
         this.speed = (this.speed > 0.0F ? 1 : -1) * (2.0F + this.hits * 0.3F);
         this.newWindow();
         this.flash = 6;
      } else {
         this.hits = 0;
         this.speed = (this.speed > 0.0F ? 1 : -1) * 2.0F;
         this.newWindow();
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

   private void newWindow() {
      this.windowW = Math.max(26, 48 - this.hits * 4);
      this.windowLeft = 12 + this.random.nextInt(Math.max(1, this.w - 24 - this.windowW));
   }

   @Override
   protected void reset() {
      this.hits = 0;
      this.marker = 0.0F;
      this.speed = 2.0F;
      this.newWindow();
      this.limitTicks = 1800;
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.SPEECH.hintKey());
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int var7 = this.y + this.h / 2 - 9;
      byte var8 = 18;
      ctx.method_25294(this.x + 4, var7, this.x + this.w - 4, var7 + var8, -1072424924);
      int var9 = this.flash > 0 ? -6559550 : -9056349;
      int var10 = this.flash < 0 ? -886653 : var9;
      ctx.method_25294(this.x + this.windowLeft, var7, this.x + this.windowLeft + this.windowW, var7 + var8, kN.alpha(var10, 120));
      kN.outline(ctx, this.x + this.windowLeft, var7, this.windowW, var8, var10);
      int var11 = this.x + Math.round(this.marker);
      ctx.method_25294(var11 - 1, var7 - 4, var11 + 2, var7 + var8 + 4, p.title());

      for (int var12 = 0; var12 < 5; var12++) {
         int var13 = this.x + this.w / 2 - 25 + var12 * 10;
         ctx.method_25294(var13, var7 + var8 + 10, var13 + 6, var7 + var8 + 16, var12 < this.hits ? var9 : -14012611);
      }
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
   public float progress() {
      return this.hits / 5.0F;
   }
}
