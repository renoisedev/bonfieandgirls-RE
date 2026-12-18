package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.class_2960;
import net.minecraft.class_3264;
import net.minecraft.class_3300;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;

final class HeadPortraitFrame {
   static final Map<GeoBone, HeadPortraitFrame.Geometry> GEOMETRY = new IdentityHashMap<>();
   static boolean reloadListenerRegistered;
   final GirlEntity girl;
   final GirlPortrait.Camera camera;
   final boolean hideBody;
   final float left;
   final float top;
   final float right;
   final float bottom;
   final Map<GeoBone, HeadPortraitFrame.Visibility> visibility = new IdentityHashMap<>();
   boolean applied;
   Matrix4f correction;

   HeadPortraitFrame(class_332 context, int x, int y, int size, GirlEntity girl, GirlPortrait.Camera camera) {
      this(context.method_51448().method_23760().method_23761(), x, y, size, girl, camera, 0, true);
      registerReloadListener();
   }

   HeadPortraitFrame(class_332 context, int x, int y, int size, GirlEntity girl, GirlPortrait.Camera camera, int bodyRoom) {
      this(context.method_51448().method_23760().method_23761(), x, y, size, girl, camera, bodyRoom, false);
      registerReloadListener();
   }

   static void registerReloadListener() {
      if (!reloadListenerRegistered) {
         ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
            public class_2960 getFabricId() {
               return new class_2960("bonfie", "portrait_head_frame");
            }

            public void method_14491(class_3300 manager) {
               HeadPortraitFrame.GEOMETRY.clear();
            }
         });
         reloadListenerRegistered = true;
      }
   }

   HeadPortraitFrame(Matrix4f ui, int x, int y, int size, GirlEntity girl, GirlPortrait.Camera camera) {
      this(ui, x, y, size, girl, camera, 0, true);
   }

   HeadPortraitFrame(Matrix4f ui, int x, int y, int size, GirlEntity girl, GirlPortrait.Camera camera, int bodyRoom, boolean hideBody) {
      this.girl = girl;
      this.camera = camera;
      this.hideBody = hideBody;
      Vector3f var9 = ui.transformPosition(new Vector3f(x + 2, y + 2, 0.0F));
      Vector3f var10 = ui.transformPosition(new Vector3f(x + size - 2, y + size - 2 - bodyRoom, 0.0F));
      this.left = Math.min(var9.x, var10.x);
      this.top = Math.min(var9.y, var10.y);
      this.right = Math.max(var9.x, var10.x);
      this.bottom = Math.max(var9.y, var10.y);
   }

   Matrix4f apply(class_4587 poses, BakedGeoModel model, GirlEntity rendered) {
      if (this.girl != rendered) {
         return null;
      } else {
         GeoBone var4 = (GeoBone)model.getBone("Head").orElse(null);
         if (var4 == null) {
            return null;
         } else {
            if (!this.applied) {
               this.applied = true;
               HeadPortraitFrame.Geometry var5 = GEOMETRY.computeIfAbsent(var4, HeadPortraitFrame.Geometry::new);
               float[] var6 = var5.bounds(poses.method_23760().method_23761());
               float var7 = var6[2] - var6[0];
               float var8 = var6[3] - var6[1];
               if (!Float.isFinite(var7) || !Float.isFinite(var8) || var7 <= 0.0F || var8 <= 0.0F) {
                  return null;
               }

               float var9 = Math.min(1.0F, Math.min((this.right - this.left) / var7, (this.bottom - this.top) / var8) / 1.025F);
               float var10 = this.camera.fit(var9, var4);
               float var11 = (this.left + this.right) / 2.0F - var10 * (var6[0] + var6[2]) / 2.0F;
               float var12 = (this.top + this.bottom) / 2.0F - var10 * (var6[1] + var6[3]) / 2.0F;
               this.correction = new Matrix4f().translation(var11, var12, 0.0F).scale(var10, var10, 1.0F);
            }

            if (this.correction == null) {
               return null;
            } else {
               poses.method_23760().method_23761().set(new Matrix4f(this.correction).mul(poses.method_23760().method_23761()));
               if (this.hideBody) {
                  for (GeoBone var14 : model.topLevelBones()) {
                     this.hideBody(var14, var4);
                  }
               }

               return this.correction;
            }
         }
      }
   }

   boolean hideBody(GeoBone bone, GeoBone head) {
      if (bone == head) {
         return true;
      } else {
         boolean var3 = false;

         for (GeoBone var5 : bone.getChildBones()) {
            var3 |= this.hideBody(var5, head);
         }

         this.visibility.putIfAbsent(bone, new HeadPortraitFrame.Visibility(bone.isHidden(), bone.isHidingChildren()));
         bone.setHidden(true);
         bone.setChildrenHidden(!var3);
         return var3;
      }
   }

   void restore() {
      this.visibility.forEach((bone, state) -> {
         bone.setHidden(state.hidden());
         bone.setChildrenHidden(state.childrenHidden());
      });
      this.visibility.clear();
   }

   static void local(Matrix4f matrix, GeoBone bone) {
      matrix.translate(-bone.getPosX() / 16.0F, bone.getPosY() / 16.0F, bone.getPosZ() / 16.0F);
      matrix.translate(bone.getPivotX() / 16.0F, bone.getPivotY() / 16.0F, bone.getPivotZ() / 16.0F);
      matrix.rotateZ(bone.getRotZ()).rotateY(bone.getRotY()).rotateX(bone.getRotX());
      matrix.scale(bone.getScaleX(), bone.getScaleY(), bone.getScaleZ());
      matrix.translate(-bone.getPivotX() / 16.0F, -bone.getPivotY() / 16.0F, -bone.getPivotZ() / 16.0F);
   }

   static void parents(Matrix4f matrix, GeoBone bone) {
      if (bone != null) {
         parents(matrix, bone.getParent());
         local(matrix, bone);
      }
   }

   static boolean face(String name) {
      return name.startsWith("mouth_")
         || name.startsWith("pupil")
         || name.startsWith("eye_dark")
         || name.startsWith("cheek")
         || name.equals("bone37")
         || name.equals("bone30")
         || name.equals("bone31")
         || name.equals("bone32")
         || name.equals("bone33");
   }

   static boolean ear(String name) {
      return name.equals("bone14")
         || name.equals("bone17")
         || name.equals("HD_bone14")
         || name.equals("HD_bone17")
         || name.equals("nyx_HornLeft")
         || name.equals("nyx_HornRight")
         || name.equals("skelliga_BianZiA1")
         || name.equals("skelliga_BianZiA4")
         || name.equals("kaboom_TNT_LEFT")
         || name.equals("kaboom_TNT_RIGHT");
   }

   static final class Geometry {
      final GeoBone head;
      final List<HeadPortraitFrame.Part> parts = new ArrayList<>();
      final Vector3f point = new Vector3f();

      Geometry(GeoBone head) {
         this.head = head;
         this.collect(head, -1, false);
      }

      void collect(GeoBone bone, int parent, boolean inEar) {
         int var4 = this.parts.size();
         inEar |= HeadPortraitFrame.ear(bone.getName());
         this.parts
            .add(
               new HeadPortraitFrame.Part(
                  bone, parent, inEar || HeadPortraitFrame.face(bone.getName()) || bone.getName().equals("kaboom_BaseHair"), bone == this.head
               )
            );

         for (GeoBone var6 : bone.getChildBones()) {
            this.collect(var6, var4, inEar);
         }
      }

      float[] bounds(Matrix4f screen) {
         Matrix4f var2 = new Matrix4f(screen);
         HeadPortraitFrame.parents(var2, this.head.getParent());
         float[] var3 = new float[]{Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY};

         for (HeadPortraitFrame.Part var5 : this.parts) {
            if (var5.parent < 0) {
               var5.transform.set(var2);
            } else {
               HeadPortraitFrame.Part var6 = this.parts.get(var5.parent);
               if (!var6.children) {
                  var5.children = false;
                  continue;
               }

               var5.transform.set(var6.transform);
            }

            HeadPortraitFrame.local(var5.transform, var5.bone);
            var5.children = !var5.bone.isHidingChildren();
            if (!var5.bone.isHidden()) {
               for (Vector3f var7 : var5.vertices) {
                  var5.transform.transformPosition(this.point.set(var7));
                  var3[0] = Math.min(var3[0], this.point.x);
                  var3[1] = Math.min(var3[1], this.point.y);
                  var3[2] = Math.max(var3[2], this.point.x);
                  var3[3] = Math.max(var3[3], this.point.y);
               }
            }
         }

         return var3;
      }
   }

   static final class Part {
      final GeoBone bone;
      final int parent;
      final List<Vector3f> vertices = new ArrayList<>();
      final Matrix4f transform = new Matrix4f();
      boolean children;

      Part(GeoBone bone, int parent, boolean features, boolean head) {
         this.bone = bone;
         this.parent = parent;
         int var5 = !head && !features ? 0 : bone.getCubes().size();
         float var6 = Float.NEGATIVE_INFINITY;
         if (head && var5 > 0) {
            var6 = Float.POSITIVE_INFINITY;
            GeoCube var7 = (GeoCube)bone.getCubes().get(0);
            Matrix4f var8 = cubeRotation(var7);

            for (GeoQuad var12 : var7.quads()) {
               if (var12 != null) {
                  for (GeoVertex var16 : var12.vertices()) {
                     var6 = Math.min(var6, var8.transformPosition(new Vector3f(var16.position())).y);
                  }
               }
            }
         }

         for (int var18 = 0; var18 < var5; var18++) {
            GeoCube var19 = (GeoCube)bone.getCubes().get(var18);
            Matrix4f var20 = cubeRotation(var19);

            for (GeoQuad var24 : var19.quads()) {
               if (var24 != null) {
                  for (int var25 = 0; var25 < var24.vertices().length; var25++) {
                     Vector3f var26 = var20.transformPosition(new Vector3f(var24.vertices()[var25].position()));
                     Vector3f var27 = var20.transformPosition(new Vector3f(var24.vertices()[(var25 + 1) % var24.vertices().length].position()));
                     if (var26.y >= var6 && !this.vertices.contains(var26)) {
                        this.vertices.add(var26);
                     }

                     if (var26.y < var6 && var27.y > var6 || var26.y > var6 && var27.y < var6) {
                        Vector3f var17 = new Vector3f(var26).lerp(var27, (var6 - var26.y) / (var27.y - var26.y));
                        if (!this.vertices.contains(var17)) {
                           this.vertices.add(var17);
                        }
                     }
                  }
               }
            }
         }
      }

      static Matrix4f cubeRotation(GeoCube cube) {
         return new Matrix4f()
            .translate((float)cube.pivot().field_1352 / 16.0F, (float)cube.pivot().field_1351 / 16.0F, (float)cube.pivot().field_1350 / 16.0F)
            .rotateZ((float)cube.rotation().field_1350)
            .rotateY((float)cube.rotation().field_1351)
            .rotateX((float)cube.rotation().field_1352)
            .translate((float)(-cube.pivot().field_1352) / 16.0F, (float)(-cube.pivot().field_1351) / 16.0F, (float)(-cube.pivot().field_1350) / 16.0F);
      }
   }

   static class Visibility {
      public final boolean hidden;
      public final boolean childrenHidden;
      public Visibility(boolean hidden, boolean childrenHidden) { this.hidden = hidden; this.childrenHidden = childrenHidden; }
      public boolean hidden() { return this.hidden; }
      public boolean childrenHidden() { return this.childrenHidden; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Visibility)) return false; Visibility o = (Visibility) other; return hidden == o.hidden && childrenHidden == o.childrenHidden; }
      @Override public int hashCode() { return java.util.Objects.hash(hidden, childrenHidden); }
      @Override public String toString() { return "Visibility[" + "hidden=" + hidden + ", " + "childrenHidden=" + childrenHidden + "]"; }

   }
}
