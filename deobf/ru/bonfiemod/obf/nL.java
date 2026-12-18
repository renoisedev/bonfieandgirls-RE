package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nL extends class_4003 {
   private final class_4002 sprites;

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.BREATH_MIST, nK::new);
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         this.field_3869 += 1.5E-5;
         this.field_17867 += 4.2E-4F;
         this.field_3841 = 0.42F * (1.0F - (float)this.field_3866 / this.field_3847);
         this.method_18142(this.sprites);
      }
   }

   private nL(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.field_28786 = 0.993F;
      this.field_3844 = 0.0F;
      this.field_3847 = 120 + this.field_3840.method_43048(17);
      this.field_17867 = 0.15F + this.field_3840.method_43057() * 0.02F;
      this.method_3084(0.84F, 0.93F, 1.0F);
      this.field_3841 = 0.42F;
      this.method_18142(spritesx);
   }
}
