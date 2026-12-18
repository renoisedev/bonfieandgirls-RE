package ru.bonfiemod.client.render;

import java.util.List;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;

final class ContactCameraGeometry {
   ContactCameraGeometry() {
   }

   static double clearance(int fov, double aspect) {
      double var3 = Math.tan(Math.toRadians(fov * 0.5));
      return 0.05 * Math.sqrt(1.0 + var3 * var3 * (1.0 + aspect * aspect)) + 0.005;
   }

   static ContactCameraGeometry.Obstacle bounds(Matrix4f transform, GeoCube cube, class_243 origin) {
      double var3 = Double.POSITIVE_INFINITY;
      double var5 = var3;
      double var7 = var3;
      double var9 = Double.NEGATIVE_INFINITY;
      double var11 = var9;
      double var13 = var9;

      for (GeoQuad var18 : cube.quads()) {
         if (var18 != null) {
            for (GeoVertex var22 : var18.vertices()) {
               Vector3f var23 = var22.position();
               var3 = Math.min(var3, (double)var23.x);
               var5 = Math.min(var5, (double)var23.y);
               var7 = Math.min(var7, (double)var23.z);
               var9 = Math.max(var9, (double)var23.x);
               var11 = Math.max(var11, (double)var23.y);
               var13 = Math.max(var13, (double)var23.z);
            }
         }
      }

      return Double.isFinite(var3)
         ? new ContactCameraGeometry.Obstacle(new class_238(var3, var5, var7, var9, var11, var13), new Matrix4f(transform).invert(), origin)
         : null;
   }

   static double retreat(class_243 eye, class_243 back, List<ContactCameraGeometry.Obstacle> obstacles, double start, double clearance) {
      double var7 = start;

      for (int var9 = 0; var9 <= obstacles.size(); var9++) {
         double var10 = var7;

         for (ContactCameraGeometry.Obstacle var13 : obstacles) {
            var10 = Math.max(var10, var13.exit(eye, back, var7, clearance));
         }

         if (var10 == var7) {
            return var7;
         }

         var7 = var10;
      }

      return var7;
   }

   static class Obstacle {
      public final class_238 bounds;
      public final Matrix4f inverse;
      public final class_243 origin;
      public Obstacle(class_238 bounds, Matrix4f inverse, class_243 origin) { this.bounds = bounds; this.inverse = inverse; this.origin = origin; }
      public class_238 bounds() { return this.bounds; }
      public Matrix4f inverse() { return this.inverse; }
      public class_243 origin() { return this.origin; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Obstacle)) return false; Obstacle o = (Obstacle) other; return java.util.Objects.equals(bounds, o.bounds) && java.util.Objects.equals(inverse, o.inverse) && java.util.Objects.equals(origin, o.origin); }
      @Override public int hashCode() { return java.util.Objects.hash(bounds, inverse, origin); }
      @Override public String toString() { return "Obstacle[" + "bounds=" + bounds + ", " + "inverse=" + inverse + ", " + "origin=" + origin + "]"; }

      double exit(class_243 eye, class_243 back, double offset, double clearance) {
         class_243 var7 = eye.method_1020(this.origin);
         Vector3f var8 = this.inverse.transformPosition(new Vector3f((float)var7.field_1352, (float)var7.field_1351, (float)var7.field_1350));
         Vector3f var9 = this.inverse.transformDirection(new Vector3f((float)back.field_1352, (float)back.field_1351, (float)back.field_1350));
         class_238 var10 = this.bounds
            .method_1009(
               clearance * rowLength(this.inverse.m00(), this.inverse.m10(), this.inverse.m20()),
               clearance * rowLength(this.inverse.m01(), this.inverse.m11(), this.inverse.m21()),
               clearance * rowLength(this.inverse.m02(), this.inverse.m12(), this.inverse.m22())
            );
         class_243 var11 = new class_243(var8.x + var9.x * offset, var8.y + var9.y * offset, var8.z + var9.z * offset);
         if (!var10.method_1006(var11)) {
            return offset;
         } else {
            double var12 = Double.POSITIVE_INFINITY;
            if (var9.x > 1.0E-6) {
               var12 = Math.min(var12, (var10.field_1320 - var8.x) / var9.x);
            } else if (var9.x < -1.0E-6) {
               var12 = Math.min(var12, (var10.field_1323 - var8.x) / var9.x);
            }

            if (var9.y > 1.0E-6) {
               var12 = Math.min(var12, (var10.field_1325 - var8.y) / var9.y);
            } else if (var9.y < -1.0E-6) {
               var12 = Math.min(var12, (var10.field_1322 - var8.y) / var9.y);
            }

            if (var9.z > 1.0E-6) {
               var12 = Math.min(var12, (var10.field_1324 - var8.z) / var9.z);
            } else if (var9.z < -1.0E-6) {
               var12 = Math.min(var12, (var10.field_1321 - var8.z) / var9.z);
            }

            return Double.isFinite(var12) ? Math.max(offset, var12 + 1.0E-4) : offset;
         }
      }

      static double rowLength(float x, float y, float z) {
         return Math.sqrt(x * x + y * y + z * z);
      }
   }
}
