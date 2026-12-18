package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nR extends class_4003 {
   private final class_4002 sprites;

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = 0.95F * (1.0F - var1);
         this.field_17867 *= 0.96F;
         this.method_18142(this.sprites);
      }
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.ELECTRIC_SPARK, nQ::new);
      ParticleFactoryRegistry.getInstance().register(EW.FAULT_SPARK, nQ::new);
   }

   public int method_3068(float tint) {
      return 15728880;
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   private nR(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.field_28786 = 0.89F;
      this.field_3844 = 0.08F;
      this.field_3847 = 8 + world.field_9229.method_43048(8);
      this.field_17867 = 0.18F + world.field_9229.method_43057() * 0.22F;
      this.field_3841 = 0.95F;
      if (world.field_9229.method_43056()) {
         this.method_3084(0.72F, 0.92F, 1.0F);
      } else {
         this.method_3084(0.94F, 0.98F, 1.0F);
      }

      this.method_18142(spritesx);
   }
}
