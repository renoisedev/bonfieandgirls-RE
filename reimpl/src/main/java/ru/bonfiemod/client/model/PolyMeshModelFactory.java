package ru.bonfiemod.client.model;

import java.util.ArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.loading.json.raw.Bone;
import software.bernie.geckolib.loading.json.raw.Cube;
import software.bernie.geckolib.loading.json.raw.ModelProperties;
import software.bernie.geckolib.loading.json.raw.PolyMesh;
import software.bernie.geckolib.loading.object.BakedModelFactory;
import software.bernie.geckolib.loading.object.BoneStructure;
import software.bernie.geckolib.loading.object.GeometryTree;
import software.bernie.geckolib.util.RenderUtils;

@Environment(EnvType.CLIENT)
public final class PolyMeshModelFactory implements BakedModelFactory {
   public BakedGeoModel constructGeoModel(GeometryTree geometryTree) {
      ArrayList<software.bernie.geckolib.cache.object.GeoBone> var2 = new ArrayList();

      for (BoneStructure var4 : geometryTree.topLevelBones().values()) {
         var2.add(this.constructBone(var4, geometryTree.properties(), null));
      }

      return new BakedGeoModel(var2, geometryTree.properties());
   }

   public GeoBone constructBone(BoneStructure boneStructure, ModelProperties properties, GeoBone parent) {
      Bone var4 = boneStructure.self();
      GeoBone var5 = new GeoBone(parent, var4.name(), var4.mirror(), var4.inflate(), var4.neverRender(), var4.reset());
      class_243 var6 = RenderUtils.arrayToVec(var4.rotation());
      class_243 var7 = RenderUtils.arrayToVec(var4.pivot());
      var5.updateRotation((float)Math.toRadians(-var6.field_1352), (float)Math.toRadians(-var6.field_1351), (float)Math.toRadians(var6.field_1350));
      var5.updatePivot((float)(-var7.field_1352), (float)var7.field_1351, (float)var7.field_1350);

      for (Cube var11 : var4.cubes()) {
         var5.getCubes().add(this.constructCube(var11, properties, var5));
      }

      GeoCube var12 = constructMesh(var4.polyMesh(), properties);
      if (var12 != null) {
         var5.getCubes().add(var12);
      }

      for (BoneStructure var14 : boneStructure.children().values()) {
         var5.getChildBones().add(this.constructBone(var14, properties, var5));
      }

      return var5;
   }

   public GeoCube constructCube(Cube cube, ModelProperties properties, GeoBone bone) {
      return BakedModelFactory.DEFAULT_FACTORY.constructCube(cube, properties, bone);
   }

   static GeoCube constructMesh(PolyMesh mesh, ModelProperties properties) {
      if (mesh != null && mesh.polysUnion() != null && mesh.positions() != null) {
         double[][][] var2 = mesh.polysUnion().union();
         if (var2 != null && var2.length != 0) {
            boolean var3 = mesh.normalizedUVs() == Boolean.TRUE;
            float var4 = (float)properties.textureWidth();
            float var5 = (float)properties.textureHeight();
            double[] var6 = mesh.positions();
            double[] var7 = mesh.uvs();
            ArrayList<software.bernie.geckolib.cache.object.GeoQuad> var8 = new ArrayList(var2.length);

            for (double[][] var12 : var2) {
               if (var12 != null && var12.length >= 3) {
                  GeoVertex[] var13 = new GeoVertex[4];

                  for (int var14 = 0; var14 < 4; var14++) {
                     double[] var15 = var12[Math.min(var14, var12.length - 1)];
                     int var16 = (int)var15[0] * 3;
                     int var17 = (int)var15[2] * 2;
                     if (var16 + 2 >= var6.length || var7 == null || var17 + 1 >= var7.length) {
                        return null;
                     }

                     float var18 = (float)var7[var17];
                     float var19 = (float)var7[var17 + 1];
                     if (var3) {
                        var19 = 1.0F - var19;
                     } else {
                        var18 /= var4;
                        var19 /= var5;
                     }

                     var13[var14] = new GeoVertex(
                        new Vector3f((float)(-var6[var16] / 16.0), (float)(var6[var16 + 1] / 16.0), (float)(var6[var16 + 2] / 16.0)), var18, var19
                     );
                  }

                  Vector3f var20 = faceNormal(var13);
                  var8.add(new GeoQuad(var13, var20, class_2350.method_10147(var20.x(), var20.y(), var20.z())));
               }
            }

            return var8.isEmpty()
               ? null
               : new GeoCube(var8.toArray(new GeoQuad[0]), class_243.field_1353, class_243.field_1353, new class_243(1.0, 1.0, 1.0), 0.0, false);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   static Vector3f faceNormal(GeoVertex[] v) {
      Vector3f var1 = new Vector3f(v[2].position()).sub(v[0].position());
      Vector3f var2 = new Vector3f(v[3].position()).sub(v[1].position());
      if (var2.lengthSquared() < 1.0E-12F) {
         var2 = new Vector3f(v[1].position()).sub(v[0].position());
      }

      Vector3f var3 = var1.cross(var2, new Vector3f());
      return var3.lengthSquared() < 1.0E-12F ? new Vector3f(0.0F, 1.0F, 0.0F) : var3.normalize();
   }
}
