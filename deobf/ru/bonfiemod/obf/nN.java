package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nN extends class_4003 {
   private final float baseScale;
   private final class_4002 sprites;

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.CONTACT_HEART, nM::new);
   }

   private nN(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.field_28786 = 0.9F;
      this.field_3844 = -0.005F;
      this.field_3847 = 24 + this.field_3840.method_43048(9);
      this.baseScale = 0.06F + this.field_3840.method_43057() * 0.025F;
      this.field_17867 = this.baseScale;
      this.field_3841 = 0.74F;
      this.method_3084(1.0F, 0.72F + this.field_3840.method_43057() * 0.1F, 0.84F + this.field_3840.method_43057() * 0.1F);
      this.method_18142(spritesx);
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = 1.0F - (float)this.field_3866 / this.field_3847;
         this.field_3869 += 0.0018;
         this.field_3841 = 0.74F * var1 * var1;
         this.field_17867 = this.baseScale * (1.0F + (float)Math.sin(this.field_3866 * 0.55F) * 0.08F);
         this.method_18142(this.sprites);
      }
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }
}
