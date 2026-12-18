package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class nU extends class_4003 {
   private final float fullScale;
   private final class_4002 sprites;

   public void method_3070() {
      super.method_3070();
      if (this.field_3843) {
         this.field_3851
            .method_8486(
               this.field_3874,
               this.field_3854,
               this.field_3871,
               class_3417.field_15065,
               class_3419.field_15245,
               0.25F + this.field_3840.method_43057() * 0.15F,
               0.45F + this.field_3840.method_43057() * 0.2F,
               false
            );
      } else {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_17867 = this.fullScale * Math.min(1.0F, 0.2F + var1 * 1.6F);
         this.method_18142(this.sprites);
      }
   }

   private nU(class_638 world, double x, double y, double z, class_4002 sprites) {
      super(world, x, y, z, 0.0, 0.0, 0.0);
      this.sprites = spritesx;
      this.field_3862 = false;
      this.field_3844 = 0.0F;
      this.field_3852 = this.field_3869 = this.field_3850 = 0.0;
      this.field_3847 = 26 + this.field_3840.method_43048(18);
      this.fullScale = 0.07F + this.field_3840.method_43057() * 0.06F;
      this.field_17867 = this.fullScale * 0.2F;
      this.method_3084(1.0F, 1.0F, 1.0F);
      this.method_18142(spritesx);
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance()
         .register(EM.MUD_BUBBLE, spritesx -> (type, world, x, y, z, vx, vy, vz) -> dl.enabled(dk.SPECIAL_PARTICLES) ? new nU(world, x, y, z, spritesx) : null);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }
}
