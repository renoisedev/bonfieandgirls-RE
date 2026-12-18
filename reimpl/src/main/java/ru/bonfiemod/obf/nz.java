package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.Last;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_757;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import net.minecraft.class_293;
import ru.bonfiemod.obf.BX;
import ru.bonfiemod.obf.iV;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.kL;
import ru.bonfiemod.obf.kN;

public final class nz {
   static final double MAX_DISTANCE = 320.0;
   static final float GLOW_R = 0.96F;
   static final float CORE_B = 0.1F;
   static final float GLOW_B = 0.58F;
   static final float CORE_R = 1.0F;
   static final float GLOW_G = 0.31F;
   static final float CORE_G = 0.55F;

   static void line(
      class_287 buffer, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, float red, float green, float blue, float alpha
   ) {
      buffer.method_22918(m, x1, y1, z1).method_22915(red, green, blue, alpha).method_1344();
      buffer.method_22918(m, x2, y2, z2).method_22915(red, green, blue, alpha).method_1344();
   }

   public static void register() {
      WorldRenderEvents.LAST.register((Last)context -> render(context.matrixStack(), context.camera().method_19326()));
      HudRenderCallback.EVENT.register(nz::renderHud);
   }

   static class_1799 selectorInHand(class_310 client) {
      if (client.field_1724 == null) {
         return class_1799.field_8037;
      } else {
         for (class_1268 var4 : class_1268.values()) {
            class_1799 var5 = client.field_1724.method_5998(var4);
            if (var5.method_7909() instanceof BX) {
               return var5;
            }
         }

         return class_1799.field_8037;
      }
   }

   static void drawSelection(Matrix4f matrix, class_243 camera, class_2338 a, class_2338 b, float red, float green, float blue, float alpha) {
      class_289 var8 = class_289.method_1348();
      class_287 var9 = var8.method_1349();
      var9.method_1328(class_5596.field_29344, class_290.field_1576);
      if (a != null) {
         cube(var9, matrix, camera, a, red, green, blue, Math.min(1.0F, alpha * 1.3F));
      }

      if (b != null) {
         cube(var9, matrix, camera, b, red, green, blue, Math.min(1.0F, alpha * 1.3F));
      }

      if (a != null && b != null) {
         class_2338 var10 = new class_2338(
            Math.min(a.method_10263(), b.method_10263()), Math.min(a.method_10264(), b.method_10264()), Math.min(a.method_10260(), b.method_10260())
         );
         class_2338 var11 = new class_2338(
            Math.max(a.method_10263(), b.method_10263()), Math.max(a.method_10264(), b.method_10264()), Math.max(a.method_10260(), b.method_10260())
         );
         box(
            var9,
            matrix,
            camera,
            var10.method_10263(),
            var10.method_10264(),
            var10.method_10260(),
            var11.method_10263() + 1,
            var11.method_10264() + 1,
            var11.method_10260() + 1,
            red,
            green,
            blue,
            alpha
         );
      }

      var8.method_1350();
   }

   static void renderHud(class_332 ctx, float tickDelta) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && !var2.field_1690.field_1842 && var2.field_1755 == null) {
         class_1799 var3 = selectorInHand(var2);
         if (!var3.method_7960()) {
            class_2338 var4 = BX.pos(var3, false);
            class_2338 var5 = BX.pos(var3, true);
            boolean var6 = var4 != null && var5 != null;
            boolean var7 = var6 && BX.problemWith(var4, var5) == null;
            int var8 = var2.method_22683().method_4486();
            int var9 = Math.min(222, var8 - 16);
            int var10 = var6 ? 70 : 58;
            byte var11 = 8;
            byte var12 = 8;
            iV var13 = iX.paletteFor(null);
            class_327 var14 = var2.field_1772;
            kN.panel(ctx, var11, var12, var9, var10, var13);
            kN.glyph(ctx, kL.MAP, var11 + 8, var12 + 7, 10, var13.accent());
            kN.text(
               ctx, var14, var3.method_7964().method_27661().method_27694(style -> style.method_10982(true)), var11 + 24, var12 + 5, var9 - 32, var13.title()
            );
            kN.text(ctx, var14, class_2561.method_43471("bonfie.home.selector.tip"), var11 + 24, var12 + 17, var9 - 32, var13.subtitle());
            ctx.method_25294(var11 + 8, var12 + 29, var11 + var9 - 8, var12 + 30, kN.alpha(var13.accent(), 42));
            drawPoint(ctx, var14, var13, var11 + 9, var12 + 35, 1, var4, var13.accent(), var9 - 18);
            drawPoint(ctx, var14, var13, var11 + 9, var12 + 46, 2, var5, -25782, var9 - 18);
            if (var6) {
               int var15 = Math.abs(var4.method_10263() - var5.method_10263()) + 1;
               int var16 = Math.abs(var4.method_10260() - var5.method_10260()) + 1;
               int var17 = var7 ? kN.mix(var13.accent(), -4590950, 0.52F) : -33403;
               kN.glyph(ctx, var7 ? kL.HOME : kL.CLOSE, var11 + 9, var12 + 58, 7, var17);
               kN.text(
                  ctx, var14, class_2561.method_43469("bonfie.home.selector.tip_size", new Object[]{var15, var16}), var11 + 21, var12 + 58, var9 - 30, var17
               );
            }
         }
      }
   }

   static void cube(class_287 buffer, Matrix4f m, class_243 camera, class_2338 pos, float red, float green, float blue, float alpha) {
      box(
         buffer,
         m,
         camera,
         pos.method_10263(),
         pos.method_10264(),
         pos.method_10260(),
         pos.method_10263() + 1,
         pos.method_10264() + 1,
         pos.method_10260() + 1,
         red,
         green,
         blue,
         alpha
      );
   }

   static void box(
      class_287 buffer,
      Matrix4f m,
      class_243 camera,
      double x0,
      double y0,
      double z0,
      double x1,
      double y1,
      double z1,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      double var19 = (x0 + x1) / 2.0 - camera.field_1352;
      double var21 = (y0 + y1) / 2.0 - camera.field_1351;
      double var23 = (z0 + z1) / 2.0 - camera.field_1350;
      if (!(Math.sqrt(var19 * var19 + var21 * var21 + var23 * var23) > 320.0)) {
         float var25 = (float)(x0 - camera.field_1352);
         float var26 = (float)(y0 - camera.field_1351);
         float var27 = (float)(z0 - camera.field_1350);
         float var28 = (float)(x1 - camera.field_1352);
         float var29 = (float)(y1 - camera.field_1351);
         float var30 = (float)(z1 - camera.field_1350);
         line(buffer, m, var25, var26, var27, var28, var26, var27, red, green, blue, alpha);
         line(buffer, m, var28, var26, var27, var28, var26, var30, red, green, blue, alpha);
         line(buffer, m, var28, var26, var30, var25, var26, var30, red, green, blue, alpha);
         line(buffer, m, var25, var26, var30, var25, var26, var27, red, green, blue, alpha);
         line(buffer, m, var25, var29, var27, var28, var29, var27, red, green, blue, alpha);
         line(buffer, m, var28, var29, var27, var28, var29, var30, red, green, blue, alpha);
         line(buffer, m, var28, var29, var30, var25, var29, var30, red, green, blue, alpha);
         line(buffer, m, var25, var29, var30, var25, var29, var27, red, green, blue, alpha);
         line(buffer, m, var25, var26, var27, var25, var29, var27, red, green, blue, alpha);
         line(buffer, m, var28, var26, var27, var28, var29, var27, red, green, blue, alpha);
         line(buffer, m, var28, var26, var30, var28, var29, var30, red, green, blue, alpha);
         line(buffer, m, var25, var26, var30, var25, var29, var30, red, green, blue, alpha);
      }
   }

   nz() {
   }

   static void render(class_4587 matrices, class_243 camera) {
      class_310 var2 = class_310.method_1551();
      class_1799 var3 = selectorInHand(var2);
      if (!var3.method_7960()) {
         class_2338 var4 = BX.pos(var3, false);
         class_2338 var5 = BX.pos(var3, true);
         if (var4 != null || var5 != null) {
            RenderSystem.setShader(class_757::method_34540);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            Matrix4f var6 = matrices.method_23760().method_23761();
            float var7 = 0.5F + 0.5F * (float)Math.sin(System.nanoTime() / 2.8E8);
            RenderSystem.lineWidth(5.0F);
            drawSelection(var6, camera, var4, var5, 0.96F, 0.31F, 0.58F, 0.12F + var7 * 0.08F);
            RenderSystem.lineWidth(1.8F);
            drawSelection(var6, camera, var4, var5, 1.0F, 0.55F, 0.1F, 0.72F + var7 * 0.2F);
            RenderSystem.lineWidth(1.0F);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
         }
      }
   }

   static void drawPoint(class_332 class_3322, class_327 class_3272, iV iV2, int n, int n2, int n3, class_2338 class_23382, int n4, int n5) {
        boolean bl = class_23382 != null;
        kN.glyph(class_3322, kL.DIAMOND, n, n2 + 1, 7, bl ? n4 : kN.alpha(iV2.subtitle(), 90));
        class_5250 class_52502 = bl ? class_2561.method_43470((String)((Object)(((int)class_23382.method_10263()) + ", " + ((int)class_23382.method_10264()) + ", " + (class_23382.method_10260())))) : class_2561.method_43471((String)"bonfie.home.selector.tip_none");
        kN.text(class_3322, class_3272, (class_2561)class_2561.method_43469((String)(n3 == 1 ? "bonfie.home.selector.tip_pos1" : "bonfie.home.selector.tip_pos2"), (Object[])new Object[]{class_52502}), n + 12, n2, n5 - 12, bl ? iV2.label() : iV2.subtitle());
    }
}
