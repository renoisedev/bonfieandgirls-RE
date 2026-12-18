package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mK extends na {
   private final int[] size = new int[4];
   private int round;
   private int correct;
   private static final int CHOICES = 4;
   private int flash;
   private static final int ROUNDS = 4;

   private int slotY() {
      return this.y + this.h - 34;
   }

   private int slotW() {
      return (this.w - 20) / 4 - 6;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.flash != 0) {
         this.flash = this.flash - Integer.signum(this.flash);
      }
   }

   private int slotX(int i) {
      return this.x + 10 + i * ((this.w - 20) / 4);
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.GEARS.hintKey());
   }

   @Override
   protected void reset() {
      this.round = 0;
      this.limitTicks = 1600;
      this.newRound();
   }

   private void newRound() {
      int var1 = 10 + this.random.nextInt(6);
      int var2 = Math.max(2, 7 - this.round);

      for (int var3 = 0; var3 < 4; var3++) {
         this.size[var3] = var1 + var3 * var2;
      }

      this.correct = this.random.nextInt(4);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         for (int var6 = 0; var6 < 4; var6++) {
            if (this.inside(mouseX, mouseY, this.slotX(var6), this.slotY(), this.slotW(), 28)) {
               if (var6 == this.correct) {
                  this.round++;
                  this.flash = 6;
                  if (this.round < 4) {
                     this.newRound();
                  }
               } else {
                  this.flash = -6;
               }

               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean solved() {
      return this.round >= 4;
   }

   @Override
   public float progress() {
      return this.round / 4.0F;
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      if (!this.solved()) {
         int var7 = this.size[this.correct];
         int var8 = this.x + this.w / 2;
         int var9 = this.y + 34;
         ctx.method_25294(var8 - var7, var9 - var7 / 2, var8 + var7, var9 + var7 / 2, 1089632387);
         kN.outline(ctx, var8 - var7, var9 - var7 / 2, var7 * 2, var7, -886653);

         for (int var10 = 0; var10 < 4; var10++) {
            int var11 = this.slotX(var10);
            int var12 = this.slotY();
            int var13 = this.slotW();
            boolean var14 = this.inside(mouseX, mouseY, var11, var12, var13, 28);
            int var15 = this.flash < 0 && var10 != this.correct ? -886653 : p.accent();
            this.cell(ctx, var11, var12, var13, 28, var15, var14, false);
            int var16 = Math.min(var13 - 6, this.size[var10] * 2);
            int var17 = Math.min(22, this.size[var10]);
            ctx.method_25294(var11 + (var13 - var16) / 2, var12 + (28 - var17) / 2, var11 + (var13 + var16) / 2, var12 + (28 + var17) / 2, kN.alpha(var15, 190));
         }
      }
   }
}
