package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mQ extends na {
   private static final int NEED = 100;
   private boolean venting;
   private float value = 0.5F;
   private float bandLow;
   private float bandHigh;
   private float drift = 0.012F;
   private int held;

   @Override
   public void tick() {
      super.tick();
      this.venting = mouseDown(0);
      this.drift = this.drift + (this.random.nextFloat() - 0.5F) * 0.0016F;
      this.drift = Math.max(0.006F, Math.min(0.02F, this.drift));
      this.value = this.value + (this.venting ? -this.drift * 2.1F : this.drift);
      this.value = Math.max(0.0F, Math.min(1.0F, this.value));
      if (this.value >= this.bandLow && this.value <= this.bandHigh) {
         this.held++;
      } else {
         this.held = Math.max(0, this.held - 2);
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
   public class_2561 title() {
      return class_2561.method_43471(TechFault.REACTOR.hintKey());
   }

   @Override
   protected void reset() {
      this.value = 0.88F;
      this.held = 0;
      this.venting = false;
      this.bandLow = 0.42F;
      this.bandHigh = 0.62F;
      this.limitTicks = 1200;
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int var7 = this.x + this.w / 2 - 16;
      int var8 = this.y + 8;
      int var9 = this.h - 16;
      ctx.method_25294(var7, var8, var7 + 32, var8 + var9, -1072424924);
      int var10 = var8 + Math.round(var9 * (1.0F - this.bandHigh));
      int var11 = var8 + Math.round(var9 * (1.0F - this.bandLow));
      ctx.method_25294(var7, var10, var7 + 32, var11, 1433784227);
      kN.outline(ctx, var7, var10, 32, var11 - var10, -9056349);
      int var12 = var8 + Math.round(var9 * (1.0F - this.value));
      boolean var13 = this.value >= this.bandLow && this.value <= this.bandHigh;
      ctx.method_25294(var7 - 6, var12 - 2, var7 + 38, var12 + 2, var13 ? -6559550 : -886653);
      kN.outline(ctx, var7, var8, 32, var9, kN.alpha(p.accent(), 150));
      kN.glyph(ctx, kL.BOLT, var7 + 44, this.y + this.h / 2 - 6, 12, this.venting ? -6559550 : kN.alpha(p.accent(), 140));
   }
}
