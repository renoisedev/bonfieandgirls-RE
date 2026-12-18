package ru.bonfiemod.client.render;

import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.dk;
import ru.bonfiemod.obf.dl;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class LegendaryLayer<T extends GirlEntity> extends GeoRenderLayer<T> {
   public LegendaryLayer(GeoRenderer<T> renderer) {
      super(renderer);
   }

   public void render(
      class_4587 matrices, T girl, BakedGeoModel model, class_1921 type, class_4597 buffers, class_4588 buffer, float partial, int light, int overlay
   ) {
      if (girl.isLegendary() && dl.detail(girl, dk.LEGENDARY_EFFECTS)) {
         if (girl.hasLegendaryEffect(1)) {
            class_1921 var10 = LegendaryGlint.layer(this.getRenderer().getTextureLocation(girl));
            this.getRenderer().reRender(model, matrices, buffers, girl, var10, buffers.getBuffer(var10), partial, 15728880, overlay, 1.0F, 0.82F, 0.32F, 1.0F);
         }

         if (!GirlPortrait.active()) {
            Matrix4f var23 = matrices.method_23760().method_23761();
            class_4588 var11 = buffers.getBuffer(class_1921.method_23593());
            double var12 = (girl.field_6012 + PartialTick.now()) / 20.0;
            if (girl.hasLegendaryEffect(2)) {
               double var14 = 0.52 + Math.sin(var12 * 2.0) * 0.025;

               for (int var16 = 0; var16 < 48; var16++) {
                  double var17 = var16 * Math.PI / 24.0 + var12 * 0.25;
                  double var19 = var17 + 0.1308996938995747;
                  quad(
                     var11, var23, var14 * Math.cos(var17), 0.018, var14 * Math.sin(var17), var14 * Math.cos(var19), 0.018, var14 * Math.sin(var19), 0.028, 50
                  );
               }
            }

            if (girl.hasLegendaryEffect(4)) {
               for (int var24 = 0; var24 < 8; var24++) {
                  double var15 = var12 * 0.8 + var24 * Math.PI / 4.0;
                  double var25 = 0.25 + (var12 * 0.24 + var24 / 8.0) % 1.0 * girl.method_17682();
                  double var26 = Math.cos(var15) * 0.55;
                  double var21 = Math.sin(var15) * 0.55;
                  quad(var11, var23, var26 - 0.025, var25, var21, var26 + 0.025, var25, var21, 0.035, 75);
               }
            }
         }
      }
   }

   private static void quad(class_4588 buffer, Matrix4f matrix, double ax, double ay, double az, double bx, double by, double bz, double width, int alpha) {
      vertex(buffer, matrix, ax, ay - width, az, alpha);
      vertex(buffer, matrix, bx, by - width, bz, alpha);
      vertex(buffer, matrix, bx, by + width, bz, alpha);
      vertex(buffer, matrix, ax, ay + width, az, alpha);
   }

   private static void vertex(class_4588 buffer, Matrix4f matrix, double x, double y, double z, int alpha) {
      buffer.method_22918(matrix, (float)x, (float)y, (float)z).method_1336(255, 212, 85, alpha).method_1344();
   }
}
