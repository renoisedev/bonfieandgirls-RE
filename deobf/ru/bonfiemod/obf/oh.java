package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.class_310;
import net.minecraft.class_3999;
import net.minecraft.class_4002;
import net.minecraft.class_4003;
import net.minecraft.class_638;

public final class oh extends class_4003 {
   public static final int PETAL = 5;
   private static class_4002 sprites;
   public static final int BUBBLE = 3;
   private static final int KINDS = 6;
   public static final int SPARK = 2;
   private final boolean falling;
   public static final int HEART = 0;
   private final int kind;
   private final float baseAlpha;
   public static final int FIREFLY = 4;
   private final float baseScale;
   private final float phase;
   public static final int STAR = 1;

   public static void spawn(class_638 world, double x, double y, double z, double vx, double vy, double vz, int kind, boolean falling) {
      if (sprites != null) {
         class_310.method_1551().field_1713.method_3058(new oh(world, x, y, z, vx, vy, vz, Math.floorMod(kindx, 6), fallingx));
      }
   }

   public void method_3070() {
      super.method_3070();
      if (!this.field_3843) {
         if (this.falling && this.field_3845) {
            this.method_3085();
         } else {
            float var1 = (float)this.field_3866 / this.field_3847;
            float var2 = Math.min(1.0F, Math.min(var1 * 6.0F, (1.0F - var1) * 4.0F));
            float var3 = this.field_3866 * 0.12F + this.phase;
            switch (this.kind) {
               case 1:
               case 2:
                  this.field_3841 = this.baseAlpha * var2 * (0.6F + 0.4F * (float)Math.sin(var3 * 2.2F));
                  this.field_17867 = this.baseScale * (0.85F + 0.15F * (float)Math.sin(var3 * 1.7F));
                  break;
               case 3:
               default:
                  this.field_3841 = this.baseAlpha * var2;
                  if (!this.falling) {
                     this.field_3852 = this.field_3852 + Math.sin(var3) * 0.0012;
                  }

                  this.field_17867 = this.baseScale * (1.0F + 0.06F * (float)Math.sin(var3 * 1.3F));
                  break;
               case 4:
                  this.field_3841 = this.baseAlpha * var2 * (0.45F + 0.55F * Math.abs((float)Math.sin(var3 * 0.7F)));
                  this.field_3852 = this.field_3852 + (this.field_3840.method_43057() - 0.5F) * 0.004F;
                  this.field_3869 = this.field_3869 + (this.field_3840.method_43057() - 0.5F) * 0.003F;
                  this.field_3850 = this.field_3850 + (this.field_3840.method_43057() - 0.5F) * 0.004F;
                  this.field_3852 *= 0.96;
                  this.field_3869 *= 0.96;
                  this.field_3850 *= 0.96;
                  break;
               case 5:
                  this.field_3841 = this.baseAlpha * var2;
                  this.field_3852 = this.field_3852 + Math.sin(var3) * 0.0025;
                  this.field_3850 = this.field_3850 + Math.cos(var3 * 0.8) * 0.0025;
                  this.field_3852 *= 0.97;
                  this.field_3850 *= 0.97;
                  this.field_3839 = this.field_3857 + 0.06F;
            }

            this.field_3857 = this.field_3839;
         }
      }
   }

   private oh(class_638 world, double x, double y, double z, double vx, double vy, double vz, int kind, boolean falling) {
      super(world, x, y, z, 0.0, 0.0, 0.0);
      this.kind = kindx;
      this.falling = fallingx;
      this.field_3852 = vx;
      this.field_3869 = vy;
      this.field_3850 = vz;
      this.phase = this.field_3840.method_43057() * 6.28F;
      this.method_18141(sprites.method_18138(kindx, 5));
      switch (kindx) {
         case 0:
            this.method_3084(1.0F, 0.55F + this.field_3840.method_43057() * 0.25F, 0.72F + this.field_3840.method_43057() * 0.2F);
            this.baseScale = fallingx ? 0.16F + this.field_3840.method_43057() * 0.1F : 0.1F + this.field_3840.method_43057() * 0.08F;
            this.baseAlpha = 0.85F;
            this.field_3847 = fallingx ? 90 : 70 + this.field_3840.method_43048(50);
            break;
         case 1:
            this.method_3084(1.0F, 0.93F + this.field_3840.method_43057() * 0.07F, 0.6F + this.field_3840.method_43057() * 0.35F);
            this.baseScale = fallingx ? 0.14F + this.field_3840.method_43057() * 0.08F : 0.08F + this.field_3840.method_43057() * 0.06F;
            this.baseAlpha = 0.95F;
            this.field_3847 = fallingx ? 80 : 50 + this.field_3840.method_43048(40);
            break;
         case 2:
            float var16 = this.field_3840.method_43057();
            this.method_3084(0.85F + var16 * 0.15F, 0.9F + this.field_3840.method_43057() * 0.1F, 1.0F);
            this.baseScale = 0.05F + this.field_3840.method_43057() * 0.05F;
            this.baseAlpha = 0.9F;
            this.field_3847 = 40 + this.field_3840.method_43048(40);
            break;
         case 3:
            this.method_3084(0.75F + this.field_3840.method_43057() * 0.25F, 0.85F, 1.0F);
            this.baseScale = 0.08F + this.field_3840.method_43057() * 0.1F;
            this.baseAlpha = 0.6F;
            this.field_3847 = 60 + this.field_3840.method_43048(60);
            break;
         case 4:
            this.method_3084(0.85F + this.field_3840.method_43057() * 0.15F, 1.0F, 0.35F + this.field_3840.method_43057() * 0.2F);
            this.baseScale = 0.05F + this.field_3840.method_43057() * 0.03F;
            this.baseAlpha = 1.0F;
            this.field_3847 = 100 + this.field_3840.method_43048(80);
            break;
         default:
            this.method_3084(1.0F, 0.78F + this.field_3840.method_43057() * 0.12F, 0.86F + this.field_3840.method_43057() * 0.1F);
            this.baseScale = 0.11F + this.field_3840.method_43057() * 0.06F;
            this.baseAlpha = 0.95F;
            this.field_3847 = 120 + this.field_3840.method_43048(60);
      }

      this.field_17867 = this.baseScale;
      this.field_3841 = 0.0F;
      this.field_3844 = 0.0F;
      this.field_28786 = 1.0F;
      this.field_3862 = true;
   }

   public static void register() {
      ParticleFactoryRegistry.getInstance().register(EW.VIRTUAL_MOTE, provider -> {
         sprites = provider;
         return (type, world, x, y, z, vx, vy, vz) -> new oh(world, x, y, z, vx, vy, vz, 2, false);
      });
   }

   protected int method_3068(float tint) {
      return this.kind != 0 && this.kind != 5 && this.kind != 3 ? 15728880 : super.method_3068(tint);
   }

   public class_3999 method_18122() {
      return class_3999.field_17829;
   }
}
