package ru.bonfiemod.client.render;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import ru.bonfiemod.obf.tP;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

public final class BonfieEarDynamics {
   static final String[] NAMES = new String[]{
      "bone14", "bone15", "bone16", "bone17", "bone28", "bone34", "HD_Ear1", "HD_bone15", "HD_bone16", "HD_Ear2", "HD_bone28", "HD_bone34"
   };
   static final Map<GirlEntity, BonfieEarDynamics.Motion> STATES = new WeakHashMap<>();

   BonfieEarDynamics() {
   }

   public static boolean ownsPose(GirlEntity girl) {
      return "bonfie".equals(girl.girlAssetId())
         && !girl.inContactSequence()
         && !girl.isLyingInBed()
         && !tP.rigShown(girl)
         && !GW.rigShown(girl)
         && !Gn.rigShown(girl)
         && !cK.isKissScene(girl)
         && !girl.sceneHushed();
   }

   public static void apply(BakedGeoModel model, GirlEntity girl, Consumer<GeoBone> capture) {
      if (ownsPose(girl) && !GirlPortrait.active() && dl.detail(girl, dk.HAIR_DYNAMICS)) {
         BonfieEarDynamics.Motion var3 = STATES.computeIfAbsent(girl, ignored -> new BonfieEarDynamics.Motion());
         float var4 = girl.field_6012 + PartialTick.now();
         float var5 = Float.isNaN(var3.time) ? 0.0F : var4 - var3.time;
         if (var5 < 0.0F || var5 > 8.0F) {
            var3 = new BonfieEarDynamics.Motion();
            STATES.put(girl, var3);
            var5 = 0.0F;
         }

         if (var3.velocityAge != girl.field_6012) {
            int var6 = var3.velocityAge == Integer.MIN_VALUE ? 1 : Math.max(1, girl.field_6012 - var3.velocityAge);
            class_243 var7 = var3.velocityAge == Integer.MIN_VALUE
               ? class_243.field_1353
               : girl.method_18798().method_1020(var3.velocity).method_1021(1.0 / var6);
            class_243 var8 = class_243.method_1030(0.0F, girl.field_6283);
            var3.forward = (float)var7.method_1026(var8);
            var3.sideways = (float)var7.method_1026(new class_243(var8.field_1350, 0.0, -var8.field_1352));
            var3.velocity = girl.method_18798();
            var3.velocityAge = girl.field_6012;
         }

         float var20 = class_3532.method_15363(class_3532.method_15393(girl.field_6241 - girl.field_6259), -40.0F, 40.0F);
         float var21 = class_3532.method_15363(class_3532.method_15393(girl.field_6283 - girl.field_6220), -40.0F, 40.0F);
         float var22 = var20 * 0.55F + var21 * 0.45F;
         float var9 = girl.field_42108.method_48572(PartialTick.now()) * 0.6662F;
         float var10 = class_3532.method_15363(girl.field_42108.method_48570(PartialTick.now()), 0.0F, 1.0F);

         for (int var11 = 0; var11 < var3.joints.length; var11++) {
            int var12 = var11 % 3;
            float var13 = var11 < 3 ? 1.0F : -1.0F;
            float var14 = var12 == 0 ? 1.0F : (var12 == 1 ? 0.65F : 0.45F);
            if (girl.isEarLowered() && var11 >= 3) {
               var14 *= 0.55F;
            }

            float var15 = class_3532.method_15363(-var3.forward * 0.9F + class_3532.method_15374(var9 + var13 * 0.25F) * var10 * 0.045F, -0.13F, 0.13F);
            float var16 = class_3532.method_15363(-var22 * 0.0026F, -0.11F, 0.11F);
            float var17 = class_3532.method_15363(
               var3.sideways * 0.6F - var22 * 0.0012F + class_3532.method_15362(var9 * 0.5F + var13) * var10 * 0.026F, -0.1F, 0.1F
            );
            float var18 = var12 == 0 ? 0.65F : (var12 == 1 ? 0.5F : 0.4F);
            float var19 = var12 == 0 ? 0.7F : 0.6F;
            var3.joints[var11][0].step(var15 * var14, var5, var18, var19);
            var3.joints[var11][1].step(var16 * var14, var5, var18, var19);
            var3.joints[var11][2].step(var17 * var14, var5, var18, var19);
         }

         var3.time = var4;

         for (int var23 = 0; var23 < NAMES.length; var23++) {
            GeoBone var24 = (GeoBone)model.getBone(NAMES[var23]).orElse(null);
            if (var24 != null) {
               capture.accept(var24);
               BonfieEarDynamics.Angles var25 = BonfieEarDynamics.Angles.of(var24);
               BonfieEarDynamics.Spring[] var26 = var3.joints[var23 % 6];
               var24.setRotX(var25.x + var26[0].value());
               var24.setRotY(var25.y + var26[1].value());
               var24.setRotZ(var25.z + var26[2].value());
            }
         }
      }
   }

   static class Angles {
      public final float x;
      public final float y;
      public final float z;
      public Angles(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }
      public float x() { return this.x; }
      public float y() { return this.y; }
      public float z() { return this.z; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Angles)) return false; Angles o = (Angles) other; return x == o.x && y == o.y && z == o.z; }
      @Override public int hashCode() { return java.util.Objects.hash(x, y, z); }
      @Override public String toString() { return "Angles[" + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + "]"; }

      static BonfieEarDynamics.Angles of(GeoBone bone) {
         return new BonfieEarDynamics.Angles(bone.getRotX(), bone.getRotY(), bone.getRotZ());
      }
   }

   static final class Motion {
      final BonfieEarDynamics.Spring[][] joints = new BonfieEarDynamics.Spring[6][3];
      float time = Float.NaN;
      int velocityAge = Integer.MIN_VALUE;
      class_243 velocity = class_243.field_1353;
      float forward;
      float sideways;

      Motion() {
         for (BonfieEarDynamics.Spring[] var4 : this.joints) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var4[var5] = new BonfieEarDynamics.Spring();
            }
         }
      }
   }

   public static final class Spring {
      float value;
      float speed;

      public float value() {
         return this.value;
      }

      public float speed() {
         return this.speed;
      }

      public void reset() {
         this.value = this.speed = 0.0F;
      }

      public void step(float target, float dt, float omega, float damping) {
         if (!Float.isFinite(target) || !Float.isFinite(dt) || dt < 0.0F || dt > 8.0F) {
            this.reset();
         } else if (dt != 0.0F) {
            double var5 = this.value - target;
            double var7 = damping * omega;
            double var9 = omega * Math.sqrt(1.0F - damping * damping);
            double var11 = Math.exp(-var7 * dt);
            double var13 = Math.cos(var9 * dt);
            double var15 = Math.sin(var9 * dt);
            float var17 = (float)(target + var11 * (var5 * var13 + (this.speed + var7 * var5) / var9 * var15));
            this.speed = (float)(var11 * (this.speed * var13 - (var7 * this.speed + omega * omega * var5) / var9 * var15));
            this.value = class_3532.method_15363(var17, -0.2F, 0.2F);
         }
      }
   }
}
