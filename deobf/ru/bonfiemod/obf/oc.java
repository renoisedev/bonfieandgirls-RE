package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_2338;
import net.minecraft.class_3610;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class oc extends class_4003 {
   private final class_4002 sprites;
   private final float initialScale;
   private final boolean bubble;
   private final double drift;

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         if (this.bubble) {
            class_2338 var2 = class_2338.method_49637(this.field_3874, this.field_3854, this.field_3871);
            class_3610 var3 = this.field_3851.method_8316(var2);
            EP var4 = EV.family(var3.method_15772());
            if (var4 == null || !var4.hot() || this.field_3854 >= var2.method_10264() + var3.method_15763(this.field_3851, var2)) {
               this.method_3085();
               return;
            }

            this.field_3852 = this.field_3852 + Math.sin(this.field_3866 * 0.23 + this.drift) * 3.5E-4;
            this.field_17867 = this.initialScale * (1.0F + var1 * 0.35F);
            this.field_3841 = 0.7F * Math.min(1.0F, (1.0F - var1) * 5.0F);
         } else {
            this.field_3869 += 1.2E-4;
            this.field_17867 = this.initialScale * (1.0F + var1 * 2.2F);
            this.field_3841 = 0.32F * Math.min(1.0F, this.field_3866 / 10.0F) * (1.0F - var1);
         }

         this.method_18142(this.sprites);
      }
   }

   private oc(class_638 world, double x, double y, double z, double vx, double vy, double vz, class_4002 sprites, boolean bubble) {
      super(world, x, y, z, vx, vy, vz);
      this.sprites = spritesx;
      this.bubble = bubblex;
      this.field_3862 = false;
      this.field_28786 = 0.995F;
      this.field_3847 = bubblex ? 160 : 65 + this.field_3840.method_43048(30);
      this.initialScale = bubblex ? 0.035F + this.field_3840.method_43057() * 0.025F : 0.16F + this.field_3840.method_43057() * 0.1F;
      this.field_17867 = this.initialScale;
      this.drift = this.field_3840.method_43058() * Math.PI * 2.0;
      this.field_3852 = vx;
      this.field_3869 = vy;
      this.field_3850 = vz;
      this.field_3841 = bubblex ? 0.7F : 0.05F;
      this.method_3084(bubblex ? 0.72F : 0.93F, 0.98F, 0.96F);
      this.method_18142(spritesx);
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance()
         .register(
            EV.SPRING_STEAM,
            spritesx -> (type, world, x, y, z, vx, vy, vz) -> dl.enabled(dk.SPECIAL_PARTICLES) ? new oc(world, x, y, z, vx, vy, vz, spritesx, false) : null
         );
      ParticleFactoryRegistry.getInstance()
         .register(
            EV.SPRING_BUBBLE,
            spritesx -> (type, world, x, y, z, vx, vy, vz) -> dl.enabled(dk.SPECIAL_PARTICLES) ? new oc(world, x, y, z, vx, vy, vz, spritesx, true) : null
         );
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }
}
