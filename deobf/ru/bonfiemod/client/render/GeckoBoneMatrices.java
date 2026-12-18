package ru.bonfiemod.client.render;

import org.joml.Matrix4f;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.GeoBone;

public final class GeckoBoneMatrices {
   private GeckoBoneMatrices() {
   }

   public static Matrix4f world(GeoBone bone) {
      return affine(bone.getWorldSpaceMatrix());
   }

   public static Matrix4f world(GeoBone bone, GirlEntity girl) {
      float var2 = girl.modelScale();
      return new Matrix4f()
         .translation((float)girl.method_23317(), (float)girl.method_23318(), (float)girl.method_23321())
         .scale(var2)
         .translate((float)(-girl.method_23317()), (float)(-girl.method_23318()) + girl.bellyLiftBlocks(PartialTick.now()), (float)(-girl.method_23321()))
         .mul(world(bone));
   }

   public static Matrix4f affine(Matrix4f source) {
      Matrix4f var1 = new Matrix4f(source);
      float var2 = var1.m33() - 1.0F;
      return var1.m00(var1.m00() - var2).m11(var1.m11() - var2).m22(var1.m22() - var2).m33(1.0F);
   }
}
