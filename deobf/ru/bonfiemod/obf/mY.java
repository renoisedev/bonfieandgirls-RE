package ru.bonfiemod.obf;

import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import ru.bonfiemod.entity.tech.TechFault;

public final class mY extends na {
   private static final float WINDOW = 0.08F;
   private final float[] value = new float[3];
   private static final int LINES = 3;
   private static final int NEED = 20;
   private final float[] target = new float[3];
   private int dragging = -1;
   private int held;

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button) {
      if (this.dragging < 0) {
         return false;
      } else {
         this.drag(mouseX);
         return true;
      }
   }

   @Override
   public float progress() {
      return Math.min(1.0F, this.held / 20.0F);
   }

   private int barLeft() {
      return this.x + 14;
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      this.dragging = -1;
      return false;
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         for (int var6 = 0; var6 < 3; var6++) {
            if (!(Math.abs(mouseY - this.lineY(var6)) > 8.0)) {
               this.dragging = var6;
               this.drag(mouseX);
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean solved() {
      return this.held >= 20;
   }

   @Override
   public void render(class_332 ctx, class_327 font, int mouseX, int mouseY, float delta, iV p) {
      this.grid(ctx, p);

      for (int var7 = 0; var7 < 3; var7++) {
         int var8 = this.lineY(var7);
         ctx.method_25294(this.barLeft(), var8 - 3, this.barLeft() + this.barW(), var8 + 3, -1072424924);
         int var9 = this.barLeft() + Math.round(this.barW() * this.target[var7]);
         int var10 = Math.max(3, Math.round(this.barW() * 0.08F));
         ctx.method_25294(var9 - var10, var8 - 5, var9 + var10, var8 + 5, 1433784227);
         kN.outline(ctx, var9 - var10, var8 - 5, var10 * 2, 10, -9056349);
         int var11 = this.barLeft() + Math.round(this.barW() * this.value[var7]);
         boolean var12 = Math.abs(this.value[var7] - this.target[var7]) <= 0.08F;
         ctx.method_25294(var11 - 3, var8 - 8, var11 + 3, var8 + 8, var12 ? -6559550 : p.title());
      }

      int var13 = Math.round((this.w - 28) * this.progress());
      ctx.method_25294(this.x + 14, this.y + this.h - 7, this.x + 14 + var13, this.y + this.h - 4, -9056349);
   }

   private void drag(double mouseX) {
      float var3 = this.value[this.dragging];
      float var4 = (float)Math.max(0.0, Math.min(1.0, (mouseX - this.barLeft()) / this.barW()));
      this.value[this.dragging] = var4;
      float var5 = (var4 - var3) * 0.5F;

      for (int var6 = 0; var6 < 3; var6++) {
         if (var6 != this.dragging) {
            this.value[var6] = Math.max(0.0F, Math.min(1.0F, this.value[var6] - var5));
         }
      }
   }

   @Override
   public class_2561 title() {
      return class_2561.method_43471(TechFault.PRESSURE.hintKey());
   }

   @Override
   public void tick() {
      super.tick();
      this.held = this.allInside() ? this.held + 1 : 0;
   }

   private int barW() {
      return this.w - 28;
   }

   @Override
   protected void reset() {
      this.held = 0;
      this.dragging = -1;

      for (int var1 = 0; var1 < 3; var1++) {
         this.value[var1] = 0.15F + this.random.nextFloat() * 0.7F;
         this.target[var1] = 0.2F + this.random.nextFloat() * 0.6F;
      }

      this.limitTicks = 1800;
   }

   private boolean allInside() {
      for (int var1 = 0; var1 < 3; var1++) {
         if (Math.abs(this.value[var1] - this.target[var1]) > 0.08F) {
            return false;
         }
      }

      return true;
   }

   private int lineY(int i) {
      return this.y + 14 + i * ((this.h - 28) / 2);
   }
}
