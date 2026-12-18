package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@Environment(EnvType.CLIENT)
public final class fX {
   private static class_243 camera = class_243.field_1353;
   private static final Matrix4f VIEW_PROJ = new Matrix4f();
   private static final Matrix4f INVERSE = new Matrix4f();
   private static boolean valid;

   public static class_243 onPlane(double sx, double sy, class_243 point, class_243 normal) {
      class_243[] var6 = ray(sx, sy);
      if (var6 == null) {
         return null;
      } else {
         double var7 = var6[1].method_1026(normal);
         if (Math.abs(var7) < 1.0E-4) {
            return null;
         } else {
            double var9 = point.method_1020(var6[0]).method_1026(normal) / var7;
            return var9 < 0.0 ? null : var6[0].method_1019(var6[1].method_1021(var9));
         }
      }
   }

   public static boolean valid() {
      return valid;
   }

   public static class_243 cameraPos() {
      return camera;
   }

   public static void capture(WorldRenderContext ctx) {
      if (eY.current() == null) {
         valid = false;
      } else {
         VIEW_PROJ.set(ctx.projectionMatrix()).mul(ctx.matrixStack().method_23760().method_23761());
         INVERSE.set(VIEW_PROJ).invert();
         camera = ctx.camera().method_19326();
         valid = true;
      }
   }

   private fX() {
   }

   public static float[] project(double x, double y, double z) {
      if (!valid) {
         return null;
      } else {
         Vector4f var6 = new Vector4f((float)(x - camera.field_1352), (float)(y - camera.field_1351), (float)(z - camera.field_1350), 1.0F);
         VIEW_PROJ.transform(var6);
         if (var6.w <= 1.0E-4F) {
            return null;
         } else {
            float var7 = var6.x / var6.w;
            float var8 = var6.y / var6.w;
            class_310 var9 = class_310.method_1551();
            float var10 = var9.method_22683().method_4486();
            float var11 = var9.method_22683().method_4502();
            return new float[]{(var7 * 0.5F + 0.5F) * var10, (1.0F - (var8 * 0.5F + 0.5F)) * var11, var6.w};
         }
      }
   }

   public static class_243[] ray(double sx, double sy) {
      if (!valid) {
         return null;
      } else {
         class_310 var4 = class_310.method_1551();
         float var5 = var4.method_22683().method_4486();
         float var6 = var4.method_22683().method_4502();
         float var7 = (float)(sx / var5 * 2.0 - 1.0);
         float var8 = (float)(1.0 - sy / var6 * 2.0);
         Vector4f var9 = INVERSE.transform(new Vector4f(var7, var8, -1.0F, 1.0F));
         Vector4f var10 = INVERSE.transform(new Vector4f(var7, var8, 1.0F, 1.0F));
         if (!(Math.abs(var9.w) < 1.0E-9F) && !(Math.abs(var10.w) < 1.0E-9F)) {
            Vector3f var11 = new Vector3f(var9.x / var9.w, var9.y / var9.w, var9.z / var9.w);
            Vector3f var12 = new Vector3f(var10.x / var10.w, var10.y / var10.w, var10.z / var10.w);
            Vector3f var13 = var12.sub(var11, new Vector3f());
            if (var13.lengthSquared() < 1.0E-12F) {
               return null;
            } else {
               var13.normalize();
               return new class_243[]{camera.method_1031(var11.x, var11.y, var11.z), new class_243(var13.x, var13.y, var13.z)};
            }
         } else {
            return null;
         }
      }
   }
}
