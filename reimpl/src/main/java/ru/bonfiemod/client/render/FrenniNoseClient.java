package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.yx;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.util.RenderUtils;

public final class FrenniNoseClient {
   static final Map<xY, FrenniNoseClient.Surface> SURFACES = new WeakHashMap<>();

   FrenniNoseClient() {
   }

   public static void register() {
      yx.clientHitTest(FrenniNoseClient::hit);
   }

   public static void capture(xY girl, GeoBone bone, class_4587 parent, Matrix4f entityTransform, float partialTick) {
      if (!GirlPortrait.active() && "frenni".equals(girl.girlAssetId()) && "Head".equals(bone.getName())) {
         GeoCube var5 = bone.getCubes().stream().filter(FrenniNoseClient::isNose).findFirst().orElse(null);
         if (var5 != null && !bone.isHidden()) {
            parent.method_22903();

            try {
               RenderUtils.prepMatrixForBone(parent, bone);
               RenderUtils.translateToPivotPoint(parent, var5);
               RenderUtils.rotateMatrixAroundCube(parent, var5);
               RenderUtils.translateAwayFromPivotPoint(parent, var5);
               Matrix4f var6 = RenderUtils.invertAndMultiplyMatrices(new Matrix4f(parent.method_23760().method_23761()), entityTransform);
               class_243 var7 = girl.method_30950(partialTick);
               var6 = new Matrix4f().translation((float)var7.field_1352, (float)var7.field_1351, (float)var7.field_1350).mul(var6);
               ArrayList<org.joml.Vector3f[]> var8 = new ArrayList();

               for (GeoQuad var12 : var5.quads()) {
                  if (var12 != null) {
                     GeoVertex[] var13 = var12.vertices();

                     for (int var14 = 1; var14 + 1 < var13.length; var14++) {
                        var8.add(
                           new Vector3f[]{
                              var6.transformPosition(new Vector3f(var13[0].position())),
                              var6.transformPosition(new Vector3f(var13[var14].position())),
                              var6.transformPosition(new Vector3f(var13[var14 + 1].position()))
                           }
                        );
                     }
                  }
               }

               SURFACES.put(girl, new FrenniNoseClient.Surface(var8.toArray(Vector3f[][]::new), System.nanoTime()));
            } finally {
               parent.method_22909();
            }
         } else {
            SURFACES.remove(girl);
         }
      }
   }

   public static boolean isNose(GeoCube cube) {
      return Math.abs(cube.size().field_1352 - 1.4) < 0.001
         && Math.abs(cube.size().field_1351 - 1.0) < 0.001
         && Math.abs(cube.size().field_1350 - 1.0) < 0.001
         && Math.abs(cube.pivot().field_1352) < 0.001
         && Math.abs(cube.pivot().field_1351 - 35.3) < 0.001
         && Math.abs(cube.pivot().field_1350 + 1.8) < 0.001
         && Math.abs(cube.rotation().field_1352 + Math.toRadians(37.5)) < 0.001
         && Math.abs(cube.inflate() + 0.0125) < 0.001;
   }

   static boolean hit(class_1657 player, xY girl) {
      FrenniNoseClient.Surface var2 = SURFACES.get(girl);
      if (var2 != null && System.nanoTime() - var2.time() <= 500000000L) {
         Vector3f var3 = player.method_33571().method_46409();
         Vector3f var4 = player.method_5828(1.0F).method_46409();

         for (Vector3f[] var8 : var2.triangles()) {
            if (intersects(var3, var4, var8[0], var8[1], var8[2])) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static class_243 renderedCenter(xY girl) {
      FrenniNoseClient.Surface var1 = SURFACES.get(girl);
      if (var1 != null && System.nanoTime() - var1.time() <= 500000000L) {
         Vector3f var2 = new Vector3f();
         int var3 = 0;

         for (Vector3f[] var7 : var1.triangles()) {
            for (Vector3f var11 : var7) {
               var2.add(var11);
               var3++;
            }
         }

         return var3 == 0 ? null : new class_243(var2.div(var3));
      } else {
         return null;
      }
   }

   static boolean intersects(Vector3f origin, Vector3f ray, Vector3f a, Vector3f b, Vector3f c) {
      Vector3f var5 = new Vector3f(b).sub(a);
      Vector3f var6 = new Vector3f(c).sub(a);
      Vector3f var7 = new Vector3f(ray).cross(var6);
      double var8 = var5.dot(var7);
      if (Math.abs(var8) < 1.0E-9) {
         return false;
      } else {
         Vector3f var10 = new Vector3f(origin).sub(a);
         double var11 = var10.dot(var7) / var8;
         if (!(var11 < -1.0E-6) && !(var11 > 1.000001)) {
            Vector3f var13 = var10.cross(var5);
            double var14 = ray.dot(var13) / var8;
            double var16 = var6.dot(var13) / var8;
            return var14 >= -1.0E-6 && var11 + var14 <= 1.000001 && var16 >= 0.0 && var16 <= 4.5;
         } else {
            return false;
         }
      }
   }

   static class Surface {
      public final Vector3f[][] triangles;
      public final long time;
      public Surface(Vector3f[][] triangles, long time) { this.triangles = triangles; this.time = time; }
      public Vector3f[][] triangles() { return this.triangles; }
      public long time() { return this.time; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Surface)) return false; Surface o = (Surface) other; return java.util.Arrays.equals(triangles, o.triangles) && time == o.time; }
      @Override public int hashCode() { return java.util.Objects.hash(java.util.Arrays.hashCode(triangles), time); }
      @Override public String toString() { return "Surface[" + "triangles=" + java.util.Arrays.toString(triangles) + ", " + "time=" + time + "]"; }

   }
}
