package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nT extends class_4003 {
   private final class_4002 sprites;

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.FORCE_SHIELD, nS::new);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = var1 < 0.12F ? var1 / 0.12F * 0.55F : (1.0F - var1) * 0.55F;
         this.method_18142(this.sprites);
      }
   }

   public int method_3068(float tint) {
      return 15728880;
   }

   private nT(class_638 world, double x, double y, double z, class_4002 sprites) {
      super(world, x, y, z, 0.0, 0.0, 0.0);
      this.sprites = spritesx;
      this.field_28786 = 0.0F;
      this.field_3844 = 0.0F;
      this.field_3847 = 60;
      this.field_17867 = 1.65F;
      this.field_3841 = 0.0F;
      this.method_3084(0.18F, 0.72F, 1.0F);
      this.method_18142(spritesx);
   }
}
