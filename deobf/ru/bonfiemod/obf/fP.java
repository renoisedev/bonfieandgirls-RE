package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.BakedGeoModel;

public final class fP {
   Matrix4f base;
   public final BakedGeoModel model;
   final Map<String, Matrix4f> matrices = new HashMap<>();
   final Map<String, float[]> values = new HashMap<>();
   public float fkError = Float.MAX_VALUE;

   fP(BakedGeoModel model) {
      this.model = modelx;
   }

   public Vector3f pivot(String bone) {
      Matrix4f var2 = this.matrices.get(bone);
      return var2 == null ? null : var2.getTranslation(new Vector3f());
   }

   public boolean fkTrusted() {
      return this.base != null && this.fkError <= 0.01F;
   }

   public Matrix4f matrix(String bone) {
      return this.matrices.get(bone);
   }
}
