package ru.bonfiemod.obf;

import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.state.BoneSnapshot;

final class oC implements AutoCloseable {
   private final float[][] original;
   private final GeoBone[] bones = new GeoBone[4];
   private final float[] errors;

   private static float solve(GeoBone upper, GeoBone lower, Vector3f palm, Vector3f target) {
      float[] var4 = new float[]{upper.getRotX(), upper.getRotY(), upper.getRotZ(), lower.getRotX(), lower.getRotY(), lower.getRotZ()};
      float[] var5 = (float[])var4.clone();
      float var6 = Float.POSITIVE_INFINITY;
      Matrix4f var7 = upper.getParent() == null ? new Matrix4f() : matrix(upper.getParent());

      for (int var8 = 0; var8 < 10; var8++) {
         Matrix4f var9 = pivot(var7, upper);
         Matrix4f var10 = local(
            new Matrix4f(var7),
            upper,
            upper.getRotX(),
            upper.getRotY(),
            upper.getRotZ(),
            upper.getPosX(),
            upper.getPosY(),
            upper.getPosZ(),
            upper.getScaleX(),
            upper.getScaleY(),
            upper.getScaleZ()
         );
         Matrix4f var11 = pivot(var10, lower);
         Vector3f var12 = matrix(lower).transformPosition(new Vector3f(palm));
         Vector3f var13 = new Vector3f(target).sub(var12);
         float var14 = var13.lengthSquared();
         if (Float.isFinite(var14) && var14 < var6) {
            var6 = var14;
            var5 = new float[]{upper.getRotX(), upper.getRotY(), upper.getRotZ(), lower.getRotX(), lower.getRotY(), lower.getRotZ()};
         }

         if (var14 < 4.0E-8F || !Float.isFinite(var14)) {
            break;
         }

         Vector3f[] var15 = jacobian(var9, upper, var12);
         Vector3f[] var16 = jacobian(var11, lower, var12);
         Vector3f[] var17 = new Vector3f[]{var15[0], var15[1], var15[2], var16[0], var16[1], var16[2]};
         float var18 = 2.0E-5F;
         float var19 = var18;
         float var20 = var18;
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 0.0F;

         for (Vector3f var27 : var17) {
            var18 += var27.x * var27.x;
            var19 += var27.y * var27.y;
            var20 += var27.z * var27.z;
            var21 += var27.x * var27.y;
            var22 += var27.x * var27.z;
            var23 += var27.y * var27.z;
         }

         Vector3f var28 = new Matrix3f(var18, var21, var22, var21, var19, var23, var22, var23, var20).invert().transform(var13);
         float[] var29 = new float[]{upper.getRotX(), upper.getRotY(), upper.getRotZ(), lower.getRotX(), lower.getRotY(), lower.getRotZ()};

         for (int var30 = 0; var30 < var29.length; var30++) {
            float var31 = Math.max(-0.15F, Math.min(0.15F, var17[var30].dot(var28)));
            var29[var30] = Math.max(var4[var30] - 0.8F, Math.min(var4[var30] + 0.8F, var29[var30] + var31));
         }

         var29[3] = Math.max(0.0F, Math.min(2.3562F, var29[3]));
         set(upper, new float[]{var29[0], var29[1], var29[2]});
         set(lower, new float[]{var29[3], var29[4], var29[5]});
      }

      set(upper, new float[]{var5[0], var5[1], var5[2]});
      set(lower, new float[]{var5[3], var5[4], var5[5]});
      return (float)Math.sqrt(var6);
   }

   private static Matrix4f local(Matrix4f parent, GeoBone bone, float x, float y, float z, float px, float py, float pz, float sx, float sy, float sz) {
      return parent.translate(-px / 16.0F, py / 16.0F, pz / 16.0F)
         .translate(bone.getPivotX() / 16.0F, bone.getPivotY() / 16.0F, bone.getPivotZ() / 16.0F)
         .rotateZ(z)
         .rotateY(y)
         .rotateX(x)
         .scale(sx, sy, sz)
         .translate(-bone.getPivotX() / 16.0F, -bone.getPivotY() / 16.0F, -bone.getPivotZ() / 16.0F);
   }

   private static Matrix4f girlMatrix(GeoBone bone, GeoBone body, GeoBone torso, GeoBone head, GeoBone anchor) {
      Matrix4f var5 = bone.getParent() == null ? new Matrix4f() : girlMatrix(bone.getParent(), body, torso, head, anchor);
      BoneSnapshot var6 = bone.getInitialSnapshot();
      float var7 = var6.getRotX();
      float var8 = var6.getRotY();
      float var9 = var6.getRotZ();
      float var10 = var6.getOffsetX();
      float var11 = var6.getOffsetY();
      float var12 = var6.getOffsetZ();
      String var13 = bone.getName();
      switch (var13) {
         case "ALL":
            if (anchor == null) {
               var11 += (float)Math.toDegrees(body.getRotZ()) * 0.24615385F;
            } else {
               var7 += anchor.getRotX();
               var8 += anchor.getRotY();
               var9 += anchor.getRotZ();
               var10 += anchor.getPosX();
               var11 += anchor.getPosY();
               var12 += anchor.getPosZ();
            }
            break;
         case "Body":
            var7 += body.getRotX() - (anchor == null ? 0.0F : anchor.getRotX());
            var8 += body.getRotY() - (anchor == null ? 0.0F : anchor.getRotY());
            var9 += body.getRotZ() - (anchor == null ? 0.0F : anchor.getRotZ());
            break;
         case "Head":
            var7 += head.getRotX() + torso.getRotX();
            var8 += head.getRotY() + torso.getRotY();
            var9 += head.getRotZ() + torso.getRotZ();
      }

      return local(var5, bone, var7, var8, var9, var10, var11, var12, var6.getScaleX(), var6.getScaleY(), var6.getScaleZ());
   }

   static Matrix4f matrix(GeoBone bone) {
      Matrix4f var1 = bone.getParent() == null ? new Matrix4f() : matrix(bone.getParent());
      return local(
         var1,
         bone,
         bone.getRotX(),
         bone.getRotY(),
         bone.getRotZ(),
         bone.getPosX(),
         bone.getPosY(),
         bone.getPosZ(),
         bone.getScaleX(),
         bone.getScaleY(),
         bone.getScaleZ()
      );
   }

   oC(BakedGeoModel rider, BakedGeoModel girl, float girlScale, double seatY, double seatBack) {
      this.original = new float[4][3];
      this.errors = new float[2];
      GeoBone var8 = (GeoBone)rider.getBone("body").orElseThrow();
      GeoBone var9 = (GeoBone)rider.getBone("torso").orElseThrow();
      GeoBone var10 = (GeoBone)rider.getBone("head").orElseThrow();
      GeoBone var11 = (GeoBone)rider.getBone("nyx_root_anchor").orElse(null);

      for (int var12 = 0; var12 < 2; var12++) {
         this.bones[var12 * 2] = (GeoBone)rider.getBone(var12 == 0 ? "right_arm" : "left_arm").orElseThrow();
         this.bones[var12 * 2 + 1] = (GeoBone)rider.getBone(var12 == 0 ? "group3" : "group4").orElseThrow();
      }

      for (int var15 = 0; var15 < this.bones.length; var15++) {
         this.original[var15] = new float[]{this.bones[var15].getRotX(), this.bones[var15].getRotY(), this.bones[var15].getRotZ()};
      }

      for (int var16 = 0; var16 < 2; var16++) {
         String var13 = var16 == 0 ? "nyx_HornRight" : "nyx_HornLeft";
         Vector3f var14 = var16 == 0 ? new Vector3f(0.30881995F, 2.505873F, 0.14900964F) : new Vector3f(-0.16143183F, 2.6060398F, 0.058818392F);
         girlMatrix((GeoBone)girl.getBone(var13).orElseThrow(), var8, var9, var10, var11).transformPosition(var14);
         var14.mul(girlScale).sub(0.0F, (float)seatY, (float)seatBack);
         this.errors[var16] = solve(this.bones[var16 * 2], this.bones[var16 * 2 + 1], new Vector3f(var16 == 0 ? 0.375F : -0.375F, 0.81875F, -0.009375F), var14);
      }
   }

   float maximumError() {
      return Math.max(this.errors[0], this.errors[1]);
   }

   private static Vector3f[] jacobian(Matrix4f pivot, GeoBone bone, Vector3f end) {
      Vector3f var3 = new Vector3f(end).sub(pivot.transformPosition(new Vector3f()));
      Vector3f var4 = pivot.transformDirection(new Vector3f(0.0F, 0.0F, 1.0F)).normalize();
      Matrix4f var5 = new Matrix4f(pivot).rotateZ(bone.getRotZ());
      Vector3f var6 = var5.transformDirection(new Vector3f(0.0F, 1.0F, 0.0F)).normalize();
      var5.rotateY(bone.getRotY());
      Vector3f var7 = var5.transformDirection(new Vector3f(1.0F, 0.0F, 0.0F)).normalize();
      return new Vector3f[]{var7.cross(var3, new Vector3f()), var6.cross(var3, new Vector3f()), var4.cross(var3, new Vector3f())};
   }

   private static void set(GeoBone bone, float[] rotation) {
      bone.setRotX(rotation[0]);
      bone.setRotY(rotation[1]);
      bone.setRotZ(rotation[2]);
   }

   @Override
   public void close() {
      for (int var1 = 0; var1 < this.bones.length; var1++) {
         set(this.bones[var1], this.original[var1]);
      }
   }

   private static Matrix4f pivot(Matrix4f parent, GeoBone bone) {
      return new Matrix4f(parent)
         .translate(-bone.getPosX() / 16.0F, bone.getPosY() / 16.0F, bone.getPosZ() / 16.0F)
         .translate(bone.getPivotX() / 16.0F, bone.getPivotY() / 16.0F, bone.getPivotZ() / 16.0F);
   }
}
