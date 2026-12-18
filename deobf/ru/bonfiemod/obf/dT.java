package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_8251;
import org.joml.Matrix4f;

@Environment(EnvType.CLIENT)
public final class dT {
   public static final double BAR_FRACTION = 0.08;

   public static void bars(class_332 ctx, int width, int height, int bar) {
      if (bar > 0) {
         ctx.method_25294(0, 0, width, bar, -16777216);
         ctx.method_25294(0, height - bar, width, height, -16777216);
      }
   }

   public static int barHeight(int screenHeight, double progress) {
      return (int)(screenHeight * 0.08 * Math.max(0.0, Math.min(1.0, progress)));
   }

   public static void draw(class_310 client, dS body) {
      class_1041 var2 = client.method_22683();
      Matrix4f var3 = RenderSystem.getProjectionMatrix();
      RenderSystem.setProjectionMatrix(
         new Matrix4f()
            .setOrtho(0.0F, (float)(var2.method_4489() / var2.method_4495()), (float)(var2.method_4506() / var2.method_4495()), 0.0F, 1000.0F, 21000.0F),
         class_8251.field_43361
      );
      class_4587 var4 = RenderSystem.getModelViewStack();
      var4.method_22903();
      var4.method_34426();
      var4.method_46416(0.0F, 0.0F, -11000.0F);
      RenderSystem.applyModelViewMatrix();
      RenderSystem.clear(256, class_310.field_1703);
      RenderSystem.disableDepthTest();
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      class_332 var5 = new class_332(client, client.method_22940().method_23000());
      body.draw(var5, var2.method_4486(), var2.method_4502());
      var5.method_51452();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
      var4.method_22909();
      RenderSystem.applyModelViewMatrix();
      RenderSystem.setProjectionMatrix(var3, class_8251.field_43361);
   }

   private dT() {
   }
}
