package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class oe extends class_4003 {
   private final float spin;
   private final float initialScale;
   private final float opacity;

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_17867 = this.initialScale * (1.0F + var1 * 0.9F);
         this.field_3841 = this.opacity * Math.min(1.0F, this.field_3866 / 2.0F) * (1.0F - var1) * (1.0F - var1);
         this.field_3857 = this.field_3839;
         this.field_3839 = this.field_3839 + this.spin * (1.0F - var1);
      }
   }

   private oe(class_638 world, double x, double y, double z, double vx, double vy, double vz, class_4002 sprites) {
      super(world, x, y, z);
      this.field_3852 = vx;
      this.field_3869 = vy;
      this.field_3850 = vz;
      this.field_3862 = true;
      this.method_3080(0.06F, 0.06F);
      this.field_3844 = 0.035F;
      this.field_28786 = 0.9F;
      this.field_3847 = 22 + this.field_3840.method_43048(12);
      this.initialScale = 0.065F + this.field_3840.method_43057() * 0.035F;
      this.field_17867 = this.initialScale;
      this.opacity = 0.38F + this.field_3840.method_43057() * 0.16F;
      float var15 = 0.76F + this.field_3840.method_43057() * 0.12F;
      this.method_3084(var15, var15 * 0.95F, var15 * 0.85F);
      this.field_3841 = 0.0F;
      this.field_3839 = this.field_3840.method_43057() * (float) (Math.PI * 2);
      this.field_3857 = this.field_3839;
      this.spin = (this.field_3840.method_43057() - 0.5F) * 0.06F;
      this.method_18140(sprites);
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.SWEEP_DUST, od::new);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }
}
