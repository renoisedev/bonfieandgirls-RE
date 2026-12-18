package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class og extends class_4003 {
   private final int style;
   private final class_4002 sprites;

   private og(class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, EZ effect, class_4002 sprites) {
      super(world, x, y, z, velocityX, velocityY, velocityZ);
      this.sprites = spritesx;
      this.style = effect.style();
      this.method_3084(effect.red(), effect.green(), effect.blue());
      this.field_3852 = velocityX;
      this.field_3869 = velocityY;
      this.field_3850 = velocityZ;
      this.field_3841 = 0.92F;
      switch (this.style) {
         case 1:
            this.field_3844 = 0.0F;
            this.field_28786 = 0.9F;
            this.field_3847 = 16 + world.field_9229.method_43048(14);
            this.field_17867 = 0.08F + world.field_9229.method_43057() * 0.1F;
            break;
         case 2:
            this.field_3844 = -0.02F;
            this.field_28786 = 0.96F;
            this.field_3847 = 18 + world.field_9229.method_43048(16);
            this.field_17867 = 0.18F + world.field_9229.method_43057() * 0.22F;
            break;
         case 3:
            this.field_3844 = -0.03F;
            this.field_28786 = 0.98F;
            this.field_3847 = 14 + world.field_9229.method_43048(12);
            this.field_17867 = 0.08F + world.field_9229.method_43057() * 0.08F;
            break;
         case 4:
            this.field_3844 = -0.012F;
            this.field_28786 = 0.94F;
            this.field_3847 = 24 + world.field_9229.method_43048(18);
            this.field_17867 = 0.22F + world.field_9229.method_43057() * 0.28F;
            break;
         default:
            this.field_3844 = 0.0F;
            this.field_28786 = 0.72F;
            this.field_3847 = 4 + world.field_9229.method_43048(5);
            this.field_17867 = 0.12F + world.field_9229.method_43057() * 0.28F;
      }

      this.method_18142(spritesx);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   public int method_3068(float tint) {
      return 15728880;
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3841 = 0.92F * (1.0F - var1);
         switch (this.style) {
            case 0:
               this.field_17867 *= 0.88F;
               break;
            case 1:
            default:
               this.field_17867 *= 0.985F;
               break;
            case 2:
            case 4:
               this.field_17867 *= 1.03F;
               break;
            case 3:
               this.field_3852 = this.field_3852 + (this.field_3840.method_43057() - 0.5F) * 0.004F;
               this.field_3850 = this.field_3850 + (this.field_3840.method_43057() - 0.5F) * 0.004F;
         }

         this.method_18142(this.sprites);
      }
   }

   public static void register() {
      ParticleFactoryRegistry var0 = ParticleFactoryRegistry.getInstance();
      var0.register(EW.FACTORY_SPARK, spritesx -> new of(spritesx));
      var0.register(EW.FACTORY_WISP, spritesx -> new of(spritesx));
   }
}
