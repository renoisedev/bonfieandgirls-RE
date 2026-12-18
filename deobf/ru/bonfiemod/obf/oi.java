package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_4066;
import net.minecraft.class_5819;
import net.minecraft.class_638;

public final class oi extends class_4003 {
   private final float endScale;
   private final float startScale;
   private final float spin;
   private static final int GLOW = 36;
   private static class_4002 sprites;
   private static final int FRAMES = 4;

   public static void tick(class_310 client, class_638 world, float[] crater) {
      if (sprites != null) {
         class_4066 var3 = (class_4066)client.field_1690.method_42475().method_41753();
         if (var3 != class_4066.field_18199) {
            int var4 = var3 == class_4066.field_18198 ? 6 : 3;
            if (world.method_8510() % var4 == 0L) {
               class_5819 var5 = world.method_8409();
               double var6 = var5.method_43058() * Math.PI * 2.0;
               double var8 = Math.sqrt(var5.method_43058()) * crater[3] * 0.45;
               double var10 = crater[0] + Math.cos(var6) * var8;
               double var12 = crater[2] + Math.sin(var6) * var8;
               double var14 = 0.09 + var5.method_43058() * 0.05;
               client.field_1713
                  .method_3058(new oi(world, var10, crater[1] + 1.5, var12, (var5.method_43058() - 0.5) * 0.02, var14, (var5.method_43058() - 0.5) * 0.02));
            }
         }
      }
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }

   protected int method_3068(float tint) {
      return this.field_3866 < 36 ? 15728880 : 15728640;
   }

   private oi(class_638 world, double x, double y, double z, double vx, double vy, double vz) {
      super(world, x, y, z, 0.0, 0.0, 0.0);
      this.field_3852 = vx;
      this.field_3869 = vy;
      this.field_3850 = vz;
      this.method_18141(sprites.method_18138(this.field_3840.method_43048(4), 3));
      this.field_3847 = 520 + this.field_3840.method_43048(260);
      this.startScale = 1.6F + this.field_3840.method_43057() * 1.2F;
      this.endScale = 7.0F + this.field_3840.method_43057() * 4.0F;
      this.spin = (this.field_3840.method_43057() - 0.5F) * 0.012F;
      this.field_3839 = this.field_3840.method_43057() * 6.28F;
      this.field_3857 = this.field_3839;
      this.field_17867 = this.startScale;
      this.field_3841 = 0.0F;
      this.field_3844 = 0.0F;
      this.field_28786 = 0.996F;
      this.field_3862 = false;
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.VIRTUAL_SMOKE, provider -> {
         sprites = provider;
         return (type, world, x, y, z, vx, vy, vz) -> new oi(world, x, y, z, vx, vy, vz);
      });
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         float var1 = (float)this.field_3866 / this.field_3847;
         this.field_3852 += 4.5E-4 * var1;
         this.field_3850 += 1.8E-4 * var1;
         this.field_3857 = this.field_3839;
         this.field_3839 = this.field_3839 + this.spin;
         this.field_17867 = class_3532.method_16439((float)Math.sqrt(var1), this.startScale, this.endScale);
         float var2 = 0.2F + 0.42F * var1;
         if (this.field_3866 < 36) {
            float var3 = this.field_3866 / 36.0F;
            this.method_3084(class_3532.method_16439(var3, 1.0F, var2), class_3532.method_16439(var3, 0.45F, var2), class_3532.method_16439(var3, 0.15F, var2));
         } else {
            this.method_3084(var2, var2, var2 * 1.03F);
         }

         float var4 = Math.min(1.0F, Math.min(this.field_3866 / 20.0F, (1.0F - var1) / 0.45F));
         this.field_3841 = 0.82F * var4;
      }
   }
}
