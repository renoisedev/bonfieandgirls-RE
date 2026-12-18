package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nZ extends class_4003 {
   private final class_4002 sprites;

   private nZ(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.field_28786 = 0.92F;
      this.field_3844 = -0.006F;
      this.field_3847 = 30 + world.field_9229.method_43048(14);
      this.field_17867 = 0.1F + world.field_9229.method_43057() * 0.05F;
      this.field_3841 = 0.55F;
      float var15 = 0.62F + world.field_9229.method_43057() * 0.1F;
      this.method_3084(var15 + 0.04F, var15, var15 - 0.03F);
      this.method_18142(spritesx);
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.REACTOR_SMOKE, nY::new);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = 0.55F * (1.0F - var1);
         this.field_17867 += 0.006F;
         this.method_18142(this.sprites);
      }
   }
}
