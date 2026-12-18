package ru.bonfiemod.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.GirlEntity;

public final class ForceShieldRenderer {
   private static final int SEGMENTS = 18;
   private static final int RINGS = 9;

   private ForceShieldRenderer() {
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(ForceShieldRenderer::render);
   }

   private static void render(WorldRenderContext context) {
      class_4597 var1 = context.consumers();
      if (var1 != null && context.world() != null) {
         class_4588 var2 = var1.getBuffer(class_1921.method_23593());
         class_243 var3 = context.camera().method_19326();
         float var4 = context.tickDelta();

         for (class_1297 var6 : context.world().method_18112()) {
            if (var6 instanceof GirlEntity var7 && var7.method_5805() && var7.isForceShieldFlashing()) {
               renderDome(context.matrixStack(), var2, var7, var4, var3);
            }
         }
      }
   }

   private static void renderDome(class_4587 matrices, class_4588 vertices, GirlEntity girl, float tickDelta, class_243 camera) {
      double var5 = Math.max(1.8, (double)girl.method_17682());
      double var7 = girl.method_23318() + var5 * 0.54;
      double var9 = 0.76;
      double var11 = var5 * 0.62;
      boolean var13 = girl.getForceShieldCharges() < 8;
      int var14 = var13 ? 255 : 32;
      int var15 = var13 ? 42 : 196;
      int var16 = var13 ? 54 : 255;
      int var17 = 76 + (int)(20.0 * Math.sin((girl.field_6012 + tickDelta) * 0.45));
      matrices.method_22903();
      matrices.method_22904(girl.method_23317() - camera.field_1352, var7 - camera.field_1351, girl.method_23321() - camera.field_1350);
      Matrix4f var18 = matrices.method_23760().method_23761();

      for (int var19 = 0; var19 < 9; var19++) {
         double var20 = (-Math.PI / 2) + Math.PI * var19 / 9.0;
         double var22 = (-Math.PI / 2) + Math.PI * (var19 + 1) / 9.0;

         for (int var24 = 0; var24 < 18; var24++) {
            double var25 = (Math.PI * 2) * var24 / 18.0;
            double var27 = (Math.PI * 2) * (var24 + 1) / 18.0;
            class_243 var29 = point(var20, var25, var9, var11);
            class_243 var30 = point(var20, var27, var9, var11);
            class_243 var31 = point(var22, var27, var9, var11);
            class_243 var32 = point(var22, var25, var9, var11);
            int var33 = var17 + ((var19 + var24) % 3 == 0 ? 18 : 0);
            quad(vertices, var18, var29, var30, var31, var32, var14, var15, var16, var33);
         }
      }

      matrices.method_22909();
   }

   private static class_243 point(double polar, double azimuth, double radiusXz, double radiusY) {
      double var8 = Math.cos(polar) * radiusXz;
      return new class_243(Math.cos(azimuth) * var8, Math.sin(polar) * radiusY, Math.sin(azimuth) * var8);
   }

   private static void quad(
      class_4588 vertices, Matrix4f matrix, class_243 first, class_243 second, class_243 third, class_243 fourth, int red, int green, int blue, int alpha
   ) {
      vertex(vertices, matrix, first, red, green, blue, alpha);
      vertex(vertices, matrix, second, red, green, blue, alpha);
      vertex(vertices, matrix, third, red, green, blue, alpha);
      vertex(vertices, matrix, fourth, red, green, blue, alpha);
   }

   private static void vertex(class_4588 vertices, Matrix4f matrix, class_243 point, int red, int green, int blue, int alpha) {
      vertices.method_22918(matrix, (float)point.field_1352, (float)point.field_1351, (float)point.field_1350)
         .method_1336(red, green, blue, alpha)
         .method_1344();
   }
}
