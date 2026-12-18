package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nP extends class_4003 {
   private final class_4002 sprites;

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.ELECTRIC_SMOKE, nO::new);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = 0.68F * (1.0F - var1);
         this.field_17867 += 0.02F;
         this.method_18142(this.sprites);
      }
   }

   private nP(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.field_28786 = 0.9F;
      this.field_3844 = -0.012F;
      this.field_3847 = 24 + world.field_9229.method_43048(16);
      this.field_17867 = 0.35F + world.field_9229.method_43057() * 0.25F;
      this.field_3841 = 0.68F;
      this.method_3084(
         0.11F + world.field_9229.method_43057() * 0.07F, 0.12F + world.field_9229.method_43057() * 0.06F, 0.15F + world.field_9229.method_43057() * 0.07F
      );
      this.method_18142(spritesx);
   }
}
