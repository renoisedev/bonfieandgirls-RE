package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;

public final class EloraHairPose {
   static final List<String> STRANDS = List.of("bone15", "bone16", "bone35", "bone50");
   static final Map<BakedGeoModel, List<EloraHairPose.Strand>> STRANDS_BY_MODEL = new WeakHashMap<>();

   EloraHairPose() {
   }

   public static void apply(String id, BakedGeoModel model, Consumer<GeoBone> save) {
      if ("elora".equals(id)) {
         Matrix4f var3 = new Matrix4f();

         for (EloraHairPose.Strand var5 : STRANDS_BY_MODEL.computeIfAbsent(model, EloraHairPose::bind)) {
            GeoBone var6 = var5.bone();
            relativePose(var3, var6, 0.0F);
            float var7 = Float.POSITIVE_INFINITY;

            for (EloraHairPose.Vertex var9 : var5.vertices()) {
               var7 = Math.min(var7, var9.restDepth() - var9.depth(var3));
            }

            float var10 = var7 * 16.0F;
            if (var6.getPosZ() > var10 + 1.0E-5F) {
               save.accept(var6);
               var6.setPosZ(var10);
            }
         }
      }
   }

   static List<EloraHairPose.Strand> bind(BakedGeoModel model) {
      ArrayList<EloraHairPose.Strand> var1 = new ArrayList();
      float[] var2 = StaticPose.save(model);

      try {
         StaticPose.toRest(model);

         for (String var4 : STRANDS) {
            GeoBone var5 = (GeoBone)model.getBone(var4).orElse(null);
            if (var5 != null && var5.getParent() != null && "Head".equals(var5.getParent().getName())) {
               Matrix4f var6 = relativePose(new Matrix4f(), var5, var5.getPosZ());
               ArrayList<EloraHairPose.Vertex> var7 = new ArrayList();

               for (GeoCube var9 : var5.getCubes()) {
                  float var10 = (float)var9.pivot().field_1352 / 16.0F;
                  float var11 = (float)var9.pivot().field_1351 / 16.0F;
                  float var12 = (float)var9.pivot().field_1350 / 16.0F;
                  Matrix4f var13 = new Matrix4f()
                     .translate(var10, var11, var12)
                     .rotateZYX((float)var9.rotation().field_1350, (float)var9.rotation().field_1351, (float)var9.rotation().field_1352)
                     .translate(-var10, -var11, -var12);

                  for (GeoQuad var17 : var9.quads()) {
                     if (var17 != null) {
                        for (GeoVertex var21 : var17.vertices()) {
                           Vector3f var22 = var13.transformPosition(new Vector3f(var21.position()));
                           var7.add(new EloraHairPose.Vertex(var22.x, var22.y, var22.z, var6.transformPosition(var22).z));
                        }
                     }
                  }
               }

               if (!var7.isEmpty()) {
                  var1.add(new EloraHairPose.Strand(var5, var7));
               }
            }
         }
      } finally {
         StaticPose.restore(model, var2);
      }

      return var1;
   }

   static Matrix4f relativePose(Matrix4f matrix, GeoBone bone, float zOffset) {
      float var3 = bone.getPivotX() / 16.0F;
      float var4 = bone.getPivotY() / 16.0F;
      float var5 = bone.getPivotZ() / 16.0F;
      return matrix.identity()
         .translate(var3 - bone.getPosX() / 16.0F, var4 + bone.getPosY() / 16.0F, var5 + zOffset / 16.0F)
         .rotateZYX(bone.getRotZ(), bone.getRotY(), bone.getRotX())
         .scale(bone.getScaleX(), bone.getScaleY(), bone.getScaleZ())
         .translate(-var3, -var4, -var5);
   }

   static class Strand {
      public final GeoBone bone;
      public final List<EloraHairPose.Vertex> vertices;
      public Strand(GeoBone bone, List<EloraHairPose.Vertex> vertices) { this.bone = bone; this.vertices = vertices; }
      public GeoBone bone() { return this.bone; }
      public List<EloraHairPose.Vertex> vertices() { return this.vertices; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Strand)) return false; Strand o = (Strand) other; return java.util.Objects.equals(bone, o.bone) && java.util.Objects.equals(vertices, o.vertices); }
      @Override public int hashCode() { return java.util.Objects.hash(bone, vertices); }
      @Override public String toString() { return "Strand[" + "bone=" + bone + ", " + "vertices=" + vertices + "]"; }

   }

   static class Vertex {
      public final float x;
      public final float y;
      public final float z;
      public final float restDepth;
      public Vertex(float x, float y, float z, float restDepth) { this.x = x; this.y = y; this.z = z; this.restDepth = restDepth; }
      public float x() { return this.x; }
      public float y() { return this.y; }
      public float z() { return this.z; }
      public float restDepth() { return this.restDepth; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Vertex)) return false; Vertex o = (Vertex) other; return x == o.x && y == o.y && z == o.z && restDepth == o.restDepth; }
      @Override public int hashCode() { return java.util.Objects.hash(x, y, z, restDepth); }
      @Override public String toString() { return "Vertex[" + "x=" + x + ", " + "y=" + y + ", " + "z=" + z + ", " + "restDepth=" + restDepth + "]"; }

      float depth(Matrix4f pose) {
         return pose.m02() * this.x + pose.m12() * this.y + pose.m22() * this.z + pose.m32();
      }
   }
}
