package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mL extends na {
   private int step;
   private static final int PADS = 4;
   private int round;
   private int showIndex;
   private final List<Integer> sequence = new ArrayList<>();
   private int lit = -1;
   private boolean showing;
   private int showTimer;
   private static final int ROUNDS = 3;

   @Override
   protected void reset() {
      this.round = 0;
      this.limitTicks = 2000;
      this.newRound();
   }

   private int padW() {
      return (this.w - 24) / 2 - 6;
   }

   @Override
   public float progress() {
      if (this.solved()) {
         return 1.0F;
      } else {
         float var1 = this.sequence.isEmpty() ? 0.0F : (float)this.step / this.sequence.size();
         return (this.round + var1) / 3.0F;
      }
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.SERVO.hintKey());
   }

   private int padH() {
      return (this.h - 24) / 2 - 6;
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0 && !this.showing) {
         for (int var6 = 0; var6 < 4; var6++) {
            if (this.inside(mouseX, mouseY, this.padX(var6), this.padY(var6), this.padW(), this.padH())) {
               this.lit = var6;
               this.showTimer = 5;
               if (this.sequence.get(this.step) == var6) {
                  this.step++;
                  if (this.step >= this.sequence.size()) {
                     this.round++;
                     if (this.round < 3) {
                        this.newRound();
                     }
                  }
               } else {
                  this.showing = true;
                  this.showIndex = 0;
                  this.showTimer = 14;
                  this.step = 0;
                  this.lit = this.sequence.get(0);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void newRound() {
      this.sequence.clear();
      int var1 = 3 + this.round;

      for (int var2 = 0; var2 < var1; var2++) {
         this.sequence.add(this.random.nextInt(4));
      }

      this.showing = true;
      this.showIndex = 0;
      this.showTimer = 14;
      this.step = 0;
      this.lit = this.sequence.get(0);
   }

   @Override
   public boolean solved() {
      return this.round >= 3;
   }

   private int padY(int i) {
      return this.y + 12 + i / 2 * ((this.h - 24) / 2);
   }

   @Override
   public void tick() {
      super.tick();
      if (!this.showing) {
         if (this.lit >= 0 && --this.showTimer <= 0) {
            this.lit = -1;
         }
      } else if (--this.showTimer <= 0) {
         if (this.lit >= 0) {
            this.lit = -1;
            this.showTimer = 5;
         } else {
            this.showIndex++;
            if (this.showIndex >= this.sequence.size()) {
               this.showing = false;
            } else {
               this.lit = this.sequence.get(this.showIndex);
               this.showTimer = 14;
            }
         }
      }
   }

   private int padX(int i) {
      return this.x + 12 + i % 2 * ((this.w - 24) / 2);
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);
      int[] var7 = new int[]{-9056349, -999573, -7225633, -3495955};

      for (int var8 = 0; var8 < 4; var8++) {
         boolean var9 = !this.showing && this.inside(mouseX, mouseY, this.padX(var8), this.padY(var8), this.padW(), this.padH());
         this.cell(ctx, this.padX(var8), this.padY(var8), this.padW(), this.padH(), var7[var8], var9, this.lit == var8);
      }

      if (this.showing) {
         kN.glyph(ctx, kL.EYE, this.x + this.w / 2 - 5, this.y + this.h / 2 - 5, 10, kN.alpha(p.title(), 180));
      }
   }
}
