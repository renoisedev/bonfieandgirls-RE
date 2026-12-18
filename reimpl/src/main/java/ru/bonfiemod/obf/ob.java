package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class ob extends class_4003 {
   final boolean laser;
   final float startAlpha;
   final float growth;
   final class_4002 sprites;

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   ob(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites, boolean laser) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = sprites;
      this.laser = laser;
      this.field_28786 = laser ? 0.0F : 1.0F;
      this.field_3844 = 0.0F;
      this.field_3847 = laser ? 10 : 45;
      this.field_17867 = laser ? 0.14F : 0.13F;
      this.startAlpha = laser ? 1.0F : 1.0F;
      this.growth = laser ? 0.004F : 0.001F;
      if (laser) {
         this.method_3084(1.0F, 0.16F, 0.3F);
      } else {
         this.method_3084(0.52F, 0.92F, 1.0F);
      }

      this.field_3841 = this.startAlpha;
      this.method_18142(sprites);
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         this.field_17867 = this.field_17867 + this.growth;
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = this.startAlpha * (this.laser ? 1.0F - var1 : 1.0F - var1 * var1);
         this.method_18142(this.sprites);
      }
   }

   public static void register() {
      ParticleFactoryRegistry var0 = ParticleFactoryRegistry.getInstance();
      var0.register(EW.SNIPER_LASER, sprites -> new oa(sprites, true));
      var0.register(EW.SNIPER_BULLET, sprites -> new oa(sprites, false));
   }

   public int method_3068(float tint) {
      return 15728880;
   }
}
