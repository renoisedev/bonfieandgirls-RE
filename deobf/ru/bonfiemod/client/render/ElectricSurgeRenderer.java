package ru.bonfiemod.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1921;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;

public final class ElectricSurgeRenderer {
   private static final int SEGMENTS = 18;
   private static final int RINGS = 8;
   private static final int ARCS = 5;

   private ElectricSurgeRenderer() {
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(ElectricSurgeRenderer::render);
   }

   private static void render(WorldRenderContext context) {
      if (dl.enabled(dk.ELECTRIC_OVERLAY)) {
         class_4597 var1 = context.consumers();
         class_638 var2 = context.world();
         if (var1 != null && var2 != null) {
            class_4588 var3 = var1.getBuffer(class_1921.method_23593());
            class_243 var4 = context.camera().method_19326();
            float var5 = context.tickDelta();
            long var6 = var2.method_8510();

            for (class_1297 var9 : var2.method_18112()) {
               if (var9 instanceof GirlEntity var10 && var10.method_5805() && dl.detail(var10, dk.ELECTRIC_OVERLAY)) {
                  renderGirl(context.matrixStack(), var3, var10, var2, var6, var5, var4);
               }
            }
         }
      }
   }

   private static void renderGirl(class_4587 matrices, class_4588 buffer, GirlEntity girl, class_638 world, long time, float tickDelta, class_243 camera) {
      double var8 = (float)time + tickDelta;
      long var10 = girl.getElectricPulseStart();
      long var12 = girl.getElectricPulseEnd();
      boolean var14 = var12 > var10 && var8 < var12;
      boolean var15 = girl.isElectricAegisVisible();
      boolean var16 = girl.getElectricBoltEnd() > var8 && girl.getElectricBoltTarget() >= 0;
      if (var14 || var15 || var16) {
         matrices.method_22903();
         matrices.method_22904(girl.method_23317() - camera.field_1352, girl.method_23318() - camera.field_1351, girl.method_23321() - camera.field_1350);
         Matrix4f var17 = matrices.method_23760().method_23761();
         float var18 = girl.field_6012 + tickDelta;
         if (var14) {
            float var19 = (float)((var8 - var10) / (var12 - var10));
            double var20 = 20.0 * var19;
            groundCurrent(buffer, var17, var20, var18, 0);
            if (var20 > 1.6) {
               groundCurrent(buffer, var17, var20 - 1.4, var18 + 1.7F, 3);
            }
         }

         if (var16 && world.method_8469(girl.getElectricBoltTarget()) instanceof class_1309 var23 && var23.method_5805()) {
            directedBolt(buffer, var17, girl, var23, var8, var18);
         }

         if (var15) {
            groundCurrent(buffer, var17, 2.15 + 0.18 * Math.sin(var18 * 0.6), var18, 1);
            groundCurrent(buffer, var17, 3.4, var18 * 1.3F, 5);
            dome(buffer, var17, girl, var18);
            arcs(buffer, var17, var18);
            stormBolts(buffer, var17, girl, world, var18);
         }

         matrices.method_22909();
      }
   }

   private static void groundCurrent(class_4588 vertices, Matrix4f matrix, double radius, float time, int seed) {
      if (!(radius < 0.35)) {
         int var6 = Math.max(20, Math.min(72, (int)(radius * 2.6)));
         double var7 = time * 0.62 + seed;

         for (int var9 = 0; var9 < var6; var9++) {
            double var10 = Math.sin(time * 1.6 + var9 * 1.15 + seed);
            if (!(var10 < -0.2)) {
               double var12 = var7 + (Math.PI * 2) * var9 / var6;
               double var14 = var7 + (Math.PI * 2) * (var9 + 0.72) / var6;
               double var16 = 0.06 + 0.28 * Math.sin(time * 2.8 + var9 * 0.9);
               double var18 = 0.06 + 0.28 * Math.sin(time * 2.8 + (var9 + 1) * 0.9);
               class_243 var20 = new class_243(Math.cos(var12) * radius, var16, Math.sin(var12) * radius);
               class_243 var21 = new class_243(Math.cos(var14) * radius, var18, Math.sin(var14) * radius);
               int var22 = (int)(70.0 + 160.0 * (0.5 + 0.5 * Math.sin(time * 3.4 + var9 * 0.8)));
               ribbon(vertices, matrix, var20, var21, 0.16, 90, 210, 255, var22);
               ribbon(vertices, matrix, var20, var21, 0.05, 255, 255, 255, Math.min(255, var22 + 40));
            }
         }
      }
   }

   private static void directedBolt(class_4588 vertices, Matrix4f matrix, GirlEntity girl, class_1309 target, double now, float time) {
      class_243 var7 = new class_243(0.0, girl.method_17682() * 0.72, 0.0);
      class_243 var8 = new class_243(
         target.method_23317() - girl.method_23317(), target.method_23323(0.55) - girl.method_23318(), target.method_23321() - girl.method_23321()
      );
      class_243 var9 = var8.method_1020(var7);
      double var10 = var9.method_1033();
      if (!(var10 < 0.2)) {
         class_243 var12 = var9.method_1021(1.0 / var10);
         long var13 = girl.getElectricBoltEnd();
         double var15 = 12.0;
         float var17 = (float)((now - (var13 - var15)) / var15);
         if (var17 < 0.0F) {
            var17 = 0.0F;
         }

         if (var17 > 1.0F) {
            var17 = 1.0F;
         }

         double var18 = Math.min(3.5, var10);
         double var20 = Math.max(var18, var17 * var10);
         if (var20 > var10) {
            var20 = var10;
         }

         double var22 = Math.max(0.0, var20 - var18);
         jagged(vertices, matrix, var7.method_1019(var12.method_1021(var22)), var7.method_1019(var12.method_1021(var20)), time, 0.34, 0.11, 1);
      }
   }

   private static void stormBolts(class_4588 vertices, Matrix4f matrix, GirlEntity girl, class_638 world, float time) {
      class_238 var5 = girl.method_5829().method_1009(15.0, 6.0, 15.0);
      int var6 = 0;

      for (class_1297 var8 : world.method_8333(girl, var5, other -> other instanceof class_1309 var2 && visibleFoe(girl, var2))) {
         class_1309 var9 = (class_1309)var8;
         if (!(girl.method_5739(var9) > 15.0)) {
            class_243 var10 = new class_243(0.0, girl.method_17682() * 0.7, 0.0);
            class_243 var11 = new class_243(
               var9.method_23317() - girl.method_23317(), var9.method_23323(0.5) - girl.method_23318(), var9.method_23321() - girl.method_23321()
            );
            jagged(vertices, matrix, var10, var11, time, 0.22, 0.07, 4 + var6);
            wrap(vertices, matrix, var9, girl, time, var6);
            var6++;
         }
      }
   }

   private static boolean visibleFoe(GirlEntity girl, class_1309 living) {
      if (!living.method_5805() || living == girl) {
         return false;
      } else if (!(living instanceof class_1657) && !(living instanceof GirlEntity)) {
         return living instanceof class_1321 var2 && var2.method_6181() ? false : living instanceof class_1569;
      } else {
         return false;
      }
   }

   private static void wrap(class_4588 vertices, Matrix4f matrix, class_1309 living, GirlEntity girl, float time, int index) {
      class_243 var6 = new class_243(
         living.method_23317() - girl.method_23317(), living.method_23323(0.5) - girl.method_23318(), living.method_23321() - girl.method_23321()
      );
      double var7 = Math.max(0.45, living.method_17681() * 0.95);
      double var9 = Math.max(0.55, living.method_17682() * 0.42);
      byte var11 = 10;

      for (int var12 = 0; var12 < 3; var12++) {
         double var13 = time * (0.7 + var12 * 0.15) + index + var12 * 2.1;
         class_243 var15 = null;

         for (int var16 = 0; var16 <= var11; var16++) {
            double var17 = (double)var16 / var11;
            double var19 = var13 + var17 * Math.PI * 2.0;
            double var21 = Math.sin(var17 * Math.PI) * var9 * (var12 == 1 ? 1.15 : 0.75);
            class_243 var23 = var6.method_1031(Math.cos(var19) * var7, var21 * Math.cos(var17 * 2.2 + var12), Math.sin(var19) * var7);
            if (var15 != null) {
               ribbon(vertices, matrix, var15, var23, 0.09, 170, 230, 255, 210);
            }

            var15 = var23;
         }
      }
   }

   private static void jagged(class_4588 vertices, Matrix4f matrix, class_243 from, class_243 to, float time, double glow, double core, int seed) {
      byte var10 = 8;
      class_243 var11 = from;
      class_243 var12 = to.method_1020(from);
      class_243 var13 = new class_243(-var12.field_1350, 0.0, var12.field_1352);
      if (var13.method_1027() < 1.0E-4) {
         var13 = new class_243(1.0, 0.0, 0.0);
      } else {
         var13 = var13.method_1029();
      }

      class_243 var14 = var13.method_1036(var12.method_1029());
      if (var14.method_1027() < 1.0E-4) {
         var14 = new class_243(0.0, 1.0, 0.0);
      } else {
         var14 = var14.method_1029();
      }

      for (int var15 = 1; var15 <= var10; var15++) {
         double var16 = (double)var15 / var10;
         class_243 var18 = from.method_35590(to, var16);
         if (var15 < var10) {
            double var19 = Math.sin(time * 3.1 + var15 * 1.7 + seed) * 0.42;
            double var21 = Math.cos(time * 2.4 + var15 * 1.3 + seed) * 0.28;
            var18 = var18.method_1019(var13.method_1021(var19)).method_1019(var14.method_1021(var21));
         }

         ribbon(vertices, matrix, var11, var18, glow, 80, 190, 255, 150);
         ribbon(vertices, matrix, var11, var18, core, 255, 255, 255, 235);
         var11 = var18;
      }
   }

   private static void dome(class_4588 vertices, Matrix4f matrix, GirlEntity girl, float time) {
      double var4 = Math.max(1.8, (double)girl.method_17682());
      double var6 = 0.86 + 0.05 * Math.sin(time * 0.7);
      double var8 = var4 * 0.66;

      for (int var10 = 0; var10 < 2; var10++) {
         double var11 = var10 == 0 ? 1.0 : 0.72;
         int var13 = var10 == 0 ? 78 : 46;

         for (int var14 = 0; var14 < 8; var14++) {
            double var15 = (-Math.PI / 2) + Math.PI * var14 / 8.0;
            double var17 = (-Math.PI / 2) + Math.PI * (var14 + 1) / 8.0;

            for (int var19 = 0; var19 < 18; var19++) {
               double var20 = (Math.PI * 2) * var19 / 18.0 + time * 0.04;
               double var22 = (Math.PI * 2) * (var19 + 1) / 18.0 + time * 0.04;
               boolean var24 = (var19 + (int)(time * 0.4F)) % 3 == 0;
               int var25 = var24 ? 236 : 70;
               int var26 = var24 ? 250 : 176;
               short var27 = 255;
               int var28 = var13 + (int)(18.0 * Math.sin(time * 1.6 + var14 + var19));
               if (var24) {
                  var28 += 36;
               }

               quad(
                  vertices,
                  matrix,
                  point(var15, var20, var6 * var11, var8 * var11, time),
                  point(var15, var22, var6 * var11, var8 * var11, time),
                  point(var17, var22, var6 * var11, var8 * var11, time),
                  point(var17, var20, var6 * var11, var8 * var11, time),
                  var25,
                  var26,
                  var27,
                  Math.max(18, Math.min(220, var28))
               );
            }
         }
      }
   }

   private static class_243 point(double polar, double azimuth, double radiusXz, double radiusY, float time) {
      double var9 = Math.cos(polar) * radiusXz;
      double var11 = 1.0 + 0.07 * Math.sin(time * 1.8 + polar * 5.0 + azimuth * 3.0);
      return new class_243(Math.cos(azimuth) * var9 * var11, Math.sin(polar) * radiusY * var11 + 0.95, Math.sin(azimuth) * var9 * var11);
   }

   private static void arcs(class_4588 vertices, Matrix4f matrix, float time) {
      for (int var3 = 0; var3 < 5; var3++) {
         double var4 = time * 0.27 + var3 * (Math.PI * 2.0 / 5.0);
         class_243 var6 = null;
         byte var7 = 9;

         for (int var8 = 0; var8 <= var7; var8++) {
            double var9 = (double)var8 / var7;
            double var11 = -0.2 + var9 * 2.4;
            double var13 = 0.78 + 0.16 * Math.sin(time * 2.2 + var9 * 14.0 + var3);
            class_243 var15 = new class_243(Math.cos(var4) * Math.cos(var11) * var13, Math.sin(var11) * 0.95 + 0.95, Math.sin(var4) * Math.cos(var11) * var13);
            if (var6 != null) {
               ribbon(vertices, matrix, var6, var15, 0.045, 255, 255, 255, 200);
            }

            var6 = var15;
         }
      }
   }

   private static void ribbon(class_4588 vertices, Matrix4f matrix, class_243 from, class_243 to, double width, int red, int green, int blue, int alpha) {
      class_243 var10 = to.method_1020(from);
      class_243 var11 = new class_243(-var10.field_1350, 0.0, var10.field_1352);
      double var12 = var11.method_1033();
      if (var12 < 1.0E-4) {
         var11 = new class_243(width, 0.0, 0.0);
      } else {
         var11 = var11.method_1021(width / var12);
      }

      quad(vertices, matrix, from.method_1019(var11), from.method_1020(var11), to.method_1020(var11), to.method_1019(var11), red, green, blue, alpha);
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
