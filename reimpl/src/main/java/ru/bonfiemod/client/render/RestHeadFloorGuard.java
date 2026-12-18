package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;

final class RestHeadFloorGuard {
   static final int CACHE_SIZE = 64;
   static final Map<RestHeadFloorGuard.ModelKey, RestHeadFloorGuard.Geometry> GEOMETRY = new LinkedHashMap<RestHeadFloorGuard.ModelKey, RestHeadFloorGuard.Geometry>(
      16, 0.75F, true
   ) {
      @Override
      protected boolean removeEldestEntry(Entry<RestHeadFloorGuard.ModelKey, RestHeadFloorGuard.Geometry> eldest) {
         return this.size() > 64;
      }
   };

   RestHeadFloorGuard() {
   }

   static float factor(GeoBone head, float targetX, float targetY, double rootY, float modelScale, double floorY) {
      float var8 = targetX - head.getRotX();
      float var9 = targetY - head.getRotY();
      if (!(Math.abs(var8) + Math.abs(var9) < 1.0E-6F) && !(modelScale <= 0.0F)) {
         for (GeoBone var10 = head.getParent(); var10 != null; var10 = var10.getParent()) {
            if (var10.isHidingChildren()) {
               return 1.0F;
            }
         }

         RestHeadFloorGuard.Geometry var22 = GEOMETRY.computeIfAbsent(new RestHeadFloorGuard.ModelKey(head), key -> new RestHeadFloorGuard.Geometry(key.head));
         var22.capture();
         if (var22.points == 0) {
            return 1.0F;
         } else {
            Matrix4f var11 = new Matrix4f();
            parents(var11, head.getParent());
            positionAndPivot(var11, head);
            float[] var12 = row(var11, head.getRotX(), head.getRotY(), head.getRotZ());
            float var13 = var22.minimum(var12);
            float var14 = (float)((floorY - rootY) / modelScale);
            float var15 = Math.min(var14, var13) - 1.0E-6F;
            float[] var16 = row(var11, targetX, targetY, head.getRotZ());
            if (var22.minimum(var16) >= var15) {
               return 1.0F;
            } else {
               float var17 = 0.0F;
               float var18 = 1.0F;

               for (int var19 = 0; var19 < 12; var19++) {
                  float var20 = (var17 + var18) * 0.5F;
                  float[] var21 = row(var11, head.getRotX() + var8 * var20, head.getRotY() + var9 * var20, head.getRotZ());
                  if (var22.minimum(var21) >= var15) {
                     var17 = var20;
                  } else {
                     var18 = var20;
                  }
               }

               return var17;
            }
         }
      } else {
         return 1.0F;
      }
   }

   static void parents(Matrix4f matrix, GeoBone bone) {
      if (bone != null) {
         parents(matrix, bone.getParent());
         local(matrix, bone);
      }
   }

   static void positionAndPivot(Matrix4f matrix, GeoBone bone) {
      matrix.translate(-bone.getPosX() / 16.0F, bone.getPosY() / 16.0F, bone.getPosZ() / 16.0F);
      matrix.translate(bone.getPivotX() / 16.0F, bone.getPivotY() / 16.0F, bone.getPivotZ() / 16.0F);
   }

   static void scaleAndAway(Matrix4f matrix, GeoBone bone) {
      matrix.scale(bone.getScaleX(), bone.getScaleY(), bone.getScaleZ());
      matrix.translate(-bone.getPivotX() / 16.0F, -bone.getPivotY() / 16.0F, -bone.getPivotZ() / 16.0F);
   }

   static void local(Matrix4f matrix, GeoBone bone) {
      positionAndPivot(matrix, bone);
      matrix.rotateZ(bone.getRotZ()).rotateY(bone.getRotY()).rotateX(bone.getRotX());
      scaleAndAway(matrix, bone);
   }

   static float[] row(Matrix4f prefix, float rx, float ry, float rz) {
      Matrix4f var4 = new Matrix4f(prefix).rotateZ(rz).rotateY(ry).rotateX(rx);
      return new float[]{var4.m01(), var4.m11(), var4.m21(), var4.m31()};
   }

   static final class Geometry {
      final List<RestHeadFloorGuard.Part> parts = new ArrayList<>();
      final float[] cloud;
      final Vector3f point = new Vector3f();
      int points;

      Geometry(GeoBone head) {
         this.collect(head, -1);
         int var2 = 0;

         for (RestHeadFloorGuard.Part var4 : this.parts) {
            var2 += var4.vertices.length;
         }

         this.cloud = new float[var2];
      }

      void collect(GeoBone bone, int parent) {
         int var3 = this.parts.size();
         this.parts.add(new RestHeadFloorGuard.Part(bone, parent));

         for (GeoBone var5 : bone.getChildBones()) {
            this.collect(var5, var3);
         }
      }

      void capture() {
         this.points = 0;

         for (RestHeadFloorGuard.Part var2 : this.parts) {
            if (var2.parent < 0) {
               var2.transform.identity();
               RestHeadFloorGuard.scaleAndAway(var2.transform, var2.bone);
            } else {
               RestHeadFloorGuard.Part var3 = this.parts.get(var2.parent);
               if (!var3.children) {
                  var2.children = false;
                  continue;
               }

               var2.transform.set(var3.transform);
               RestHeadFloorGuard.local(var2.transform, var2.bone);
            }

            var2.children = !var2.bone.isHidingChildren();
            if (!var2.bone.isHidden()) {
               for (int var4 = 0; var4 < var2.vertices.length; var4 += 3) {
                  this.point.set(var2.vertices[var4], var2.vertices[var4 + 1], var2.vertices[var4 + 2]);
                  var2.transform.transformPosition(this.point);
                  this.cloud[this.points++] = this.point.x;
                  this.cloud[this.points++] = this.point.y;
                  this.cloud[this.points++] = this.point.z;
               }
            }
         }
      }

      float minimum(float[] row) {
         float var2 = Float.POSITIVE_INFINITY;

         for (int var3 = 0; var3 < this.points; var3 += 3) {
            var2 = Math.min(var2, row[0] * this.cloud[var3] + row[1] * this.cloud[var3 + 1] + row[2] * this.cloud[var3 + 2] + row[3]);
         }

         return var2;
      }
   }

   static class ModelKey {
      public final GeoBone head;
      public ModelKey(GeoBone head) { this.head = head; }
      public GeoBone head() { return this.head; }
      @Override public String toString() { return "ModelKey[" + "head=" + head + "]"; }

      @Override
      public boolean equals(Object other) {
         return other instanceof RestHeadFloorGuard.ModelKey var2 && this.head == var2.head;
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this.head);
      }
   }

   static final class Part {
      final GeoBone bone;
      final int parent;
      final float[] vertices;
      final Matrix4f transform = new Matrix4f();
      boolean children;

      Part(GeoBone bone, int parent) {
         this.bone = bone;
         this.parent = parent;
         ArrayList var3 = new ArrayList();

         for (GeoCube var5 : bone.getCubes()) {
            Matrix4f var6 = new Matrix4f()
               .translate((float)var5.pivot().field_1352 / 16.0F, (float)var5.pivot().field_1351 / 16.0F, (float)var5.pivot().field_1350 / 16.0F)
               .rotateZ((float)var5.rotation().field_1350)
               .rotateY((float)var5.rotation().field_1351)
               .rotateX((float)var5.rotation().field_1352)
               .translate((float)(-var5.pivot().field_1352) / 16.0F, (float)(-var5.pivot().field_1351) / 16.0F, (float)(-var5.pivot().field_1350) / 16.0F);
            ArrayList var7 = new ArrayList(8);

            for (GeoQuad var11 : var5.quads()) {
               if (var11 != null) {
                  for (GeoVertex var15 : var11.vertices()) {
                     Vector3f var16 = var6.transformPosition(new Vector3f(var15.position()));
                     if (!var7.contains(var16)) {
                        var7.add(var16);
                     }
                  }
               }
            }

            var3.addAll(var7);
         }

         this.vertices = new float[var3.size() * 3];
         int var17 = 0;

         for (Vector3f var21 : (Iterable<Vector3f>)(var3)) {
            this.vertices[var17++] = var21.x;
            this.vertices[var17++] = var21.y;
            this.vertices[var17++] = var21.z;
         }
      }
   }
}
