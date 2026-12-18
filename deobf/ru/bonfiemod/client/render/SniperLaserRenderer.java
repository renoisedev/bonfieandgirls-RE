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
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.obf.GirlEntity;

public final class SniperLaserRenderer {
   private static final int SIDES = 8;
   private static final double LENGTH = 2.0;

   private SniperLaserRenderer() {
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(SniperLaserRenderer::render);
   }

   private static void render(WorldRenderContext context) {
      class_4597 var1 = context.consumers();
      if (var1 != null && context.world() != null) {
         class_4588 var2 = var1.getBuffer(class_1921.method_23593());
         float var3 = context.tickDelta();
         class_243 var4 = context.camera().method_19326();

         for (class_1297 var6 : context.world().method_18112()) {
            if (var6 instanceof GirlEntity var7 && var7.method_5805() && var7.isSniperMode() && var7.getMode() == BonfieMode.FOLLOW) {
               renderLaser(context.matrixStack(), var2, var7, var3, var4);
            }
         }
      }
   }

   private static void renderLaser(class_4587 matrices, class_4588 vertices, GirlEntity girl, float tickDelta, class_243 camera) {
      class_243 var5 = class_243.method_1030(girl.method_36455(), girl.method_5791()).method_1029();
      if (!(var5.method_1027() < 1.0E-6)) {
         class_243 var6 = eyePos(girl, var5);
         class_243 var7 = new class_243(var5.field_1350, 0.0, -var5.field_1352).method_1029();
         if (var7.method_1027() < 1.0E-6) {
            var7 = new class_243(1.0, 0.0, 0.0);
         }

         class_243 var8 = var7.method_1036(var5).method_1029();
         class_243 var9 = var6.method_1019(var5.method_1021(2.0));
         matrices.method_22903();
         matrices.method_22904(var6.field_1352 - camera.field_1352, var6.field_1351 - camera.field_1351, var6.field_1350 - camera.field_1350);
         Matrix4f var10 = matrices.method_23760().method_23761();
         drawTube(vertices, var10, class_243.field_1353, var9.method_1020(var6), var7, var8, 0.046, 232, 8, 15, 164);
         drawTube(vertices, var10, class_243.field_1353, var9.method_1020(var6), var7, var8, 0.018, 255, 74, 74, 236);
         matrices.method_22909();
      }
   }

   private static class_243 eyePos(GirlEntity girl, class_243 direction) {
      double var2 = Math.sqrt(direction.field_1352 * direction.field_1352 + direction.field_1350 * direction.field_1350);
      double var4 = var2 < 1.0E-4 ? 0.0 : direction.field_1352 / var2;
      double var6 = var2 < 1.0E-4 ? 0.0 : direction.field_1350 / var2;
      double var8 = -var6;
      return new class_243(
         girl.method_23317() + var4 * 0.171875 + var8 * 0.121875, girl.method_23318() + 2.285, girl.method_23321() + var6 * 0.171875 + var4 * 0.121875
      );
   }

   private static void drawTube(
      class_4588 vertices,
      Matrix4f matrix,
      class_243 start,
      class_243 end,
      class_243 side,
      class_243 up,
      double radius,
      int red,
      int green,
      int blue,
      int alpha
   ) {
      class_243[] var12 = new class_243[8];
      class_243[] var13 = new class_243[8];

      for (int var14 = 0; var14 < 8; var14++) {
         double var15 = (Math.PI * 2) * var14 / 8.0;
         class_243 var17 = side.method_1021(Math.cos(var15)).method_1019(up.method_1021(Math.sin(var15)));
         var12[var14] = start.method_1019(var17.method_1021(radius));
         var13[var14] = end.method_1019(var17.method_1021(radius));
      }

      for (int var18 = 0; var18 < 8; var18++) {
         int var20 = (var18 + 1) % 8;
         class_243 var16 = var12[var18].method_1020(start).method_1019(var12[var20].method_1020(start)).method_1029();
         float var21 = (float)(0.56 + 0.44 * Math.max(0.0, var16.field_1351 * 0.45 + var16.field_1352 * 0.3 - var16.field_1350 * 0.25));
         quad(
            vertices,
            matrix,
            var12[var18],
            var12[var20],
            var13[var20],
            var13[var18],
            Math.round(red * var21),
            Math.round(green * var21),
            Math.round(blue * var21),
            alpha
         );
      }

      for (int var19 = 1; var19 < 7; var19++) {
         triangle(vertices, matrix, end, var13[var19], var13[var19 + 1], red, green, blue, alpha);
      }
   }

   private static void quad(
      class_4588 vertices, Matrix4f matrix, class_243 first, class_243 second, class_243 third, class_243 fourth, int red, int green, int blue, int alpha
   ) {
      vertex(vertices, matrix, first, red, green, blue, alpha);
      vertex(vertices, matrix, second, red, green, blue, alpha);
      vertex(vertices, matrix, third, red, green, blue, alpha);
      vertex(vertices, matrix, fourth, red, green, blue, alpha);
   }

   private static void triangle(
      class_4588 vertices, Matrix4f matrix, class_243 first, class_243 second, class_243 third, int red, int green, int blue, int alpha
   ) {
      vertex(vertices, matrix, first, red, green, blue, alpha);
      vertex(vertices, matrix, second, red, green, blue, alpha);
      vertex(vertices, matrix, third, red, green, blue, alpha);
      vertex(vertices, matrix, first, red, green, blue, alpha);
   }

   private static void vertex(class_4588 vertices, Matrix4f matrix, class_243 point, int red, int green, int blue, int alpha) {
      vertices.method_22918(matrix, (float)point.field_1352, (float)point.field_1351, (float)point.field_1350)
         .method_1336(red, green, blue, alpha)
         .method_1344();
   }
}
