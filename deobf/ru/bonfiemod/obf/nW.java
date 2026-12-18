package ru.bonfiemod.obf;

import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

final class nW extends class_4003 {
   private final class_4002 sprites;
   private final boolean breath;
   private final float spin;
   private final float initialSize;

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = (this.breath ? 0.84F : 0.9F) * Math.min(1.0F, var1 * 6.0F) * Math.min(1.0F, (1.0F - var1) * 3.0F);
         this.field_17867 = this.initialSize * (this.breath ? 1.0F + var1 * 0.65F : 1.0F - var1 * 0.32F);
         this.field_3857 = this.field_3839;
         this.field_3839 = this.field_3839 + this.spin;
         if (this.breath) {
            this.field_3869 += 7.0E-4;
         }

         this.method_18142(this.sprites);
      }
   }

   nW(class_638 world, double x, double y, double z, double vx, double vy, double vz, class_4002 sprites, boolean breath) {
      super(world, x, y, z, 0.0, 0.0, 0.0);
      this.sprites = spritesx;
      this.breath = breathx;
      boolean var16 = breathx && vx * vx + vy * vy + vz * vz < 1.0E-10;
      this.field_3852 = vx;
      this.field_3869 = vy + (var16 ? 0.014 : 0.0);
      this.field_3850 = vz;
      this.field_28786 = breathx ? 0.978F : 0.94F;
      this.field_3862 = false;
      this.field_3847 = breathx ? 18 + this.field_3840.method_43048(5) : 18 + this.field_3840.method_43048(3);
      this.initialSize = breathx ? (var16 ? 0.33F : 0.24F) + this.field_3840.method_43057() * 0.08F : 0.085F + this.field_3840.method_43057() * 0.035F;
      this.field_17867 = this.initialSize;
      this.field_3841 = 0.0F;
      this.field_3839 = this.field_3857 = this.field_3840.method_43057() * (float) (Math.PI * 2);
      this.spin = (this.field_3840.method_43057() - 0.5F) * (breathx ? 0.035F : 0.09F);
      this.method_18142(spritesx);
   }

   protected int method_3068(float tint) {
      return 15728880;
   }
}
