package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class ob extends class_4003 {
   private final boolean laser;
   private final float startAlpha;
   private final float growth;
   private final class_4002 sprites;

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   private ob(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_4002 sprites, boolean laser) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.laser = laserx;
      this.field_28786 = laserx ? 0.0F : 1.0F;
      this.field_3844 = 0.0F;
      this.field_3847 = laserx ? 10 : 45;
      this.field_17867 = laserx ? 0.14F : 0.13F;
      this.startAlpha = laserx ? 1.0F : 1.0F;
      this.growth = laserx ? 0.004F : 0.001F;
      if (laserx) {
         this.method_3084(1.0F, 0.16F, 0.3F);
      } else {
         this.method_3084(0.52F, 0.92F, 1.0F);
      }

      this.field_3841 = this.startAlpha;
      this.method_18142(spritesx);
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
      var0.register(EW.SNIPER_LASER, spritesx -> new oa(spritesx, true));
      var0.register(EW.SNIPER_BULLET, spritesx -> new oa(spritesx, false));
   }

   public int method_3068(float tint) {
      return 15728880;
   }
}
