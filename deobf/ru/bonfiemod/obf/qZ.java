package ru.bonfiemod.obf;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToDoubleFunction;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

public final class qZ {
   private static final int PINK = 16757718;
   private static final int MIST = 14870768;
   private static final class_5819 RANDOM = class_5819.method_43047();
   private static final List<qY> METEORS = new ArrayList<>();
   private static final class_2960 CLOUDS_WISPY = new class_2960("bonfie", "textures/environment/virtual_clouds_wispy.png");
   private static final class_2960 CLOUDS_TOWERING = new class_2960("bonfie", "textures/environment/virtual_clouds_towering.png");
   private static final int[] RAINBOW = new int[]{16726843, 16751150, 16771130, 5038170, 4172031, 5987327, 11688959};

   static float day(class_638 world, float tickDelta) {
      float var2 = world.method_30274(tickDelta);
      return class_3532.method_15363(class_3532.method_15362(var2 * (float) (Math.PI * 2)) * 2.0F + 0.5F, 0.0F, 1.0F);
   }

   private static class_243 arc(class_243 c, class_243 u, class_243 v, double radius, double theta) {
      class_243 var7 = c.method_1021(Math.cos(radius))
         .method_1019(u.method_1021(Math.cos(theta) * Math.sin(radius)))
         .method_1019(v.method_1021(Math.sin(theta) * Math.sin(radius)));
      return var7.method_1029().method_1021(100.0);
   }

   public static class_2960 cloudTexture(HX s, class_2960 vanilla) {
      return switch (cloudKind(s)) {
         case 3 -> CLOUDS_WISPY;
         case 4 -> CLOUDS_TOWERING;
         default -> vanilla;
      };
   }

   public static int cloudColor(HX s) {
      return Ic.CLOUD[s.settings.get(Ib.CLOUD_COLOR)];
   }

   static float night(class_638 world, float tickDelta) {
      float var2 = world.method_30274(tickDelta);
      float var3 = 1.0F - (class_3532.method_15362(var2 * (float) (Math.PI * 2)) * 2.0F + 0.25F);
      return class_3532.method_15363(var3, 0.0F, 1.0F);
   }

   private static void drawMeteors(class_287 buf, Matrix4f m, float delta, float strength) {
      if (!(strength <= 0.01F)) {
         buf.method_1328(class_5596.field_27382, class_290.field_1576);

         for (qY var5 : METEORS) {
            float var6 = var5.age + delta;
            float var7 = var6 / var5.life;
            float var8 = strength * Math.min(1.0F, Math.min(var7 * 5.0F, (1.0F - var7) * 3.0F));
            if (!(var8 <= 0.0F)) {
               class_243 var9 = var5.start.method_1019(var5.step.method_1021(var6)).method_1029().method_1021(100.0);
               class_243 var10 = var5.start.method_1019(var5.step.method_1021(Math.max(0.0F, var6 - 7.0F))).method_1029().method_1021(100.0);
               class_243 var11 = var9.method_1020(var10).method_1036(var9).method_1029().method_1021(0.35);
               vertex(buf, m, var9.method_1019(var11), 1.0F, 1.0F, 0.9F, var8);
               vertex(buf, m, var9.method_1020(var11), 1.0F, 1.0F, 0.9F, var8);
               vertex(buf, m, var10.method_1020(var11.method_1021(0.2)), 0.7F, 0.8F, 1.0F, 0.0F);
               vertex(buf, m, var10.method_1019(var11.method_1021(0.2)), 0.7F, 0.8F, 1.0F, 0.0F);
            }
         }

         class_286.method_43433(buf.method_1326());
      }
   }

   private static void vertex(class_287 buf, Matrix4f m, class_243 p, float r, float g, float b, float alpha) {
      float var7 = class_3532.method_15363((float)(p.field_1351 / 100.0 + 0.02) * 8.0F, 0.0F, 1.0F);
      buf.method_22918(m, (float)p.field_1352, (float)p.field_1351, (float)p.field_1350).method_22915(r, g, b, alpha * var7).method_1344();
   }

   private static void drawAurora(class_287 buf, Matrix4f m, float strength, float time) {
      buf.method_1328(class_5596.field_27382, class_290.field_1576);
      byte var4 = 48;

      for (int var5 = 0; var5 < 3; var5++) {
         double var6 = Math.toRadians(-75 + var5 * 10);
         double var8 = Math.toRadians(150 - var5 * 20);

         for (int var10 = 0; var10 < var4; var10++) {
            double var11 = (double)var10 / var4;
            double var13 = (double)(var10 + 1) / var4;
            double var15 = var6 + var8 * var11;
            double var17 = var6 + var8 * var13;
            float var19 = (float)Math.sin(var11 * 9.0 + time * 0.013 + var5 * 2.1);
            float var20 = (float)Math.sin(var13 * 9.0 + time * 0.013 + var5 * 2.1);
            double var21 = Math.toRadians(12 + var5 * 4);
            double var23 = Math.toRadians(16.0 + 10.0 * (0.5 + 0.5 * var19) + var5 * 3);
            double var25 = Math.toRadians(16.0 + 10.0 * (0.5 + 0.5 * var20) + var5 * 3);
            double var27 = 0.08 * Math.sin(var11 * 5.0 + time * 0.02 + var5);
            class_243 var29 = sky(var15 + var27, var21);
            class_243 var30 = sky(var17 + var27, var21);
            class_243 var31 = sky(var17 + var27, var21 + var25);
            class_243 var32 = sky(var15 + var27, var21 + var23);
            float var33 = (float)Math.sin(Math.PI * var11);
            float var34 = strength * 0.42F * var33 * (0.6F + 0.4F * (0.5F + 0.5F * var19));
            float var35 = var5 == 1 ? 0.55F : 1.0F;
            vertex(buf, m, var29, 0.25F, var35, 0.6F, var34);
            vertex(buf, m, var30, 0.25F, var35, 0.6F, var34);
            vertex(buf, m, var31, 0.65F, 0.3F, 1.0F, 0.0F);
            vertex(buf, m, var32, 0.65F, 0.3F, 1.0F, 0.0F);
         }
      }

      class_286.method_43433(buf.method_1326());
   }

   private qZ() {
   }

   static float weatherValue(HX s, long now, ToDoubleFunction<Iz> f) {
      float var4 = s.blend(now);
      return (float)(f.applyAsDouble(s.previous) * (1.0F - var4) + f.applyAsDouble(s.weather) * var4);
   }

   public static float pink(HX s) {
      return weatherValue(s, now(), w -> w.pinkFog ? w.fog : 0.0);
   }

   private static void quad(class_287 buf, Matrix4f m, class_243 a, class_243 b, class_243 c, class_243 d, float r, float g, float bl, float alpha) {
      vertex(buf, m, a, r, g, bl, alpha);
      vertex(buf, m, b, r, g, bl, alpha);
      vertex(buf, m, c, r, g, bl, alpha);
      vertex(buf, m, d, r, g, bl, alpha);
   }

   public static float fog(HX s) {
      return weatherValue(s, now(), w -> w.fog);
   }

   public static float stars(HX s, float vanilla) {
      float var2 = switch (s.settings.get(Ib.STARS)) {
         case 0 -> 0.0F;
         case 2 -> Math.min(1.0F, vanilla * 2.2F + (vanilla > 0.01F ? 0.12F : 0.0F));
         default -> vanilla;
      };
      float var3 = weatherValue(s, now(), w -> w.starfall) * 0.35F;
      return Math.min(1.0F, var2 + (var2 > 0.0F ? var3 * vanilla * 2.0F : 0.0F));
   }

   private static long now() {
      class_638 var0 = class_310.method_1551().field_1687;
      return var0 == null ? 0L : var0.method_8510();
   }

   private static class_243 sky(double yaw, double pitch) {
      return new class_243(Math.sin(yaw) * Math.cos(pitch), Math.sin(pitch), -Math.cos(yaw) * Math.cos(pitch)).method_1021(100.0);
   }

   public static float cloudSpeed(HX s) {
      return new float[]{0.0F, 0.45F, 1.0F, 2.6F}[s.settings.get(Ib.CLOUD_SPEED)];
   }

   static void register() {
      WorldRenderEvents.AFTER_SETUP.register(qZ::renderSkyExtras);
      WorldRenderEvents.AFTER_TRANSLUCENT.register(qZ::renderWall);
   }

   public static int fogTint(HX s) {
      return Ic.mix(14870768, 16757718, pink(s) / Math.max(0.01F, fog(s)));
   }

   public static int moonColor(HX s) {
      return Ic.MOON[s.settings.get(Ib.MOON_COLOR)];
   }

   private static void wallVertex(
      class_287 buf, Matrix4f m, boolean alongX, double along, double y, double plane, class_243 cam, float r, float g, float b, float alpha
   ) {
      double var14 = alongX ? along : plane;
      double var16 = alongX ? plane : along;
      buf.method_22918(m, (float)(var14 - cam.field_1352), (float)(y - cam.field_1351), (float)(var16 - cam.field_1350))
         .method_22915(r, g, b, alpha)
         .method_1344();
   }

   private static void renderSkyExtras(WorldRenderContext ctx) {
      class_638 var1 = ctx.world();
      HX var2 = var1 == null ? null : HY.of(var1);
      if (var2 != null) {
         float var3 = ctx.tickDelta();
         float var4 = 1.0F - var1.method_8430(var3) * 0.85F;
         float var5 = weatherValue(var2, var1.method_8510(), w -> w.rainbow) * day(var1, var3) * var4;
         float var6 = weatherValue(var2, var1.method_8510(), w -> w.aurora) * night(var1, var3);
         if (!(var5 <= 0.01F) || !(var6 <= 0.01F) || !METEORS.isEmpty()) {
            Matrix4f var7 = ctx.matrixStack().method_23760().method_23761();
            float var8 = RenderSystem.getShaderFogStart();
            RenderSystem.setShaderFogStart(Float.MAX_VALUE);
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE, class_4535.ONE, class_4534.ZERO);
            RenderSystem.setShader(class_757::method_34540);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            class_287 var9 = class_289.method_1348().method_1349();
            if (var5 > 0.01F) {
               drawRainbow(var9, var7, var5);
            }

            if (var6 > 0.01F) {
               drawAurora(var9, var7, var6, (float)var1.method_8510() + var3);
            }

            if (!METEORS.isEmpty()) {
               drawMeteors(var9, var7, var3, night(var1, var3) * var4);
            }

            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.enableCull();
            RenderSystem.depthMask(true);
            RenderSystem.setShaderFogStart(var8);
         }
      }
   }

   public static int zenith(HX s) {
      int var1 = Ic.SKY[s.settings.get(Ib.SKY)][0];
      return Ic.mix(var1, 16757718, pink(s) * 0.55F);
   }

   public static float moonSize(HX s) {
      return Ic.MOON_SIZE[s.settings.get(Ib.MOON_SIZE)];
   }

   public static float sunSize(HX s) {
      return Ic.SUN_SIZE[s.settings.get(Ib.SUN_SIZE)];
   }

   static void tick(class_638 world, HX s) {
      Iterator var2 = METEORS.iterator();

      while (var2.hasNext()) {
         qY var3 = (qY)var2.next();
         if (++var3.age > var3.life) {
            var2.remove();
         }
      }

      float var12 = night(world, 1.0F);
      if (!(var12 <= 0.05F)) {
         float var13 = weatherValue(s, world.method_8510(), w -> w.starfall) * 0.45F;
         if (s.settings.get(Ib.STARS) == 2) {
            var13 += 0.025F;
         }

         if (s.settings.get(Ib.STARS) == 0) {
            var13 = 0.0F;
         }

         if (!(RANDOM.method_43057() >= var13 * var12) && METEORS.size() <= 24) {
            double var4 = RANDOM.method_43058() * Math.PI * 2.0;
            double var6 = Math.toRadians(25.0 + RANDOM.method_43058() * 50.0);
            class_243 var8 = new class_243(Math.cos(var4) * Math.cos(var6), Math.sin(var6), Math.sin(var4) * Math.cos(var6));
            class_243 var9 = new class_243(-Math.sin(var4), 0.0, Math.cos(var4)).method_1021(RANDOM.method_43056() ? 1.0 : -1.0);
            class_243 var10 = var8.method_1036(var9).method_1029();
            if (var10.field_1351 > 0.0) {
               var10 = var10.method_1021(-1.0);
            }

            class_243 var11 = var9.method_1021(0.6).method_1019(var10.method_1021(0.8)).method_1029();
            METEORS.add(new qY(var8, var11.method_1021(0.012 + RANDOM.method_43058() * 0.01), 14 + RANDOM.method_43048(12)));
         }
      }
   }

   public static int cloudKind(HX s) {
      return s.settings.get(Ib.CLOUDS);
   }

   public static int sunColor(HX s) {
      return Ic.SUN[s.settings.get(Ib.SUN_COLOR)];
   }

   private static void renderWall(WorldRenderContext ctx) {
      class_638 var1 = ctx.world();
      if (var1 != null && In.isVirtual(var1)) {
         class_243 var2 = ctx.camera().method_19326();
         double var3 = 36.0;
         double var5 = 225.0;
         boolean var7 = var5 - Math.abs(var2.field_1352) < var3 || var5 - Math.abs(var2.field_1350) < var3;
         if (var7) {
            Matrix4f var8 = ctx.matrixStack().method_23760().method_23761();
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE, class_4535.ONE, class_4534.ZERO);
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(class_757::method_34540);
            class_287 var9 = class_289.method_1348().method_1349();
            var9.method_1328(class_5596.field_27382, class_290.field_1576);
            float var10 = ((float)var1.method_8510() + ctx.tickDelta()) * 0.05F;

            for (int var11 = 0; var11 < 4; var11++) {
               boolean var12 = var11 < 2;
               double var13 = var11 % 2 == 0 ? var5 : -var5;
               double var15 = Math.abs((var12 ? var2.field_1350 : var2.field_1352) - var13);
               if (!(var15 > var3)) {
                  float var17 = (float)(1.0 - var15 / var3) * 0.35F;
                  double var18 = var12 ? var2.field_1352 : var2.field_1350;
                  double var20 = Math.max(-var5, var18 - 48.0);
                  double var22 = Math.min(var5 + 1.0, var18 + 48.0);
                  double var24 = var2.field_1351 - 24.0;
                  double var26 = var2.field_1351 + 40.0;
                  byte var28 = 24;

                  for (int var29 = 0; var29 < var28; var29++) {
                     double var30 = var20 + (var22 - var20) * var29 / var28;
                     double var32 = var20 + (var22 - var20) * (var29 + 1) / var28;
                     float var34 = 0.65F + 0.35F * class_3532.method_15374(var10 + (float)var30 * 0.3F);
                     float var35 = (float)Math.min(1.0, Math.min(var29, var28 - 1 - var29) / 4.0 + 0.1);
                     float var36 = var17 * var34 * var35;
                     wallVertex(var9, var8, var12, var30, var24, var13, var2, 0.85F, 0.75F, 1.0F, var36);
                     wallVertex(var9, var8, var12, var32, var24, var13, var2, 0.85F, 0.75F, 1.0F, var36);
                     wallVertex(var9, var8, var12, var32, var26, var13, var2, 1.0F, 0.7F, 0.9F, 0.0F);
                     wallVertex(var9, var8, var12, var30, var26, var13, var2, 1.0F, 0.7F, 0.9F, 0.0F);
                  }
               }
            }

            class_286.method_43433(var9.method_1326());
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
         }
      }
   }

   private static void drawRainbow(class_287 buf, Matrix4f m, float strength) {
      class_243 var3 = new class_243(0.0, -Math.sin(Math.toRadians(8.0)), Math.cos(Math.toRadians(8.0)));
      class_243 var4 = new class_243(1.0, 0.0, 0.0);
      class_243 var5 = new class_243(0.0, 1.0, 0.0).method_1020(var3.method_1021(var3.field_1351)).method_1029();
      double var6 = Math.toRadians(47.0);
      double var8 = Math.toRadians(38.0);
      int var10 = RAINBOW.length;
      byte var11 = 64;
      buf.method_1328(class_5596.field_27382, class_290.field_1576);

      for (int var12 = 0; var12 < var10; var12++) {
         double var13 = var6 - (var6 - var8) * var12 / var10;
         double var15 = var6 - (var6 - var8) * (var12 + 1) / var10;
         int var17 = RAINBOW[var12];
         float var18 = (var17 >> 16 & 0xFF) / 255.0F;
         float var19 = (var17 >> 8 & 0xFF) / 255.0F;
         float var20 = (var17 & 0xFF) / 255.0F;

         for (int var21 = 0; var21 < var11; var21++) {
            double var22 = Math.PI * var21 / var11;
            double var24 = Math.PI * (var21 + 1) / var11;
            class_243 var26 = arc(var3, var4, var5, var13, var22);
            class_243 var27 = arc(var3, var4, var5, var13, var24);
            class_243 var28 = arc(var3, var4, var5, var15, var24);
            class_243 var29 = arc(var3, var4, var5, var15, var22);
            quad(buf, m, var26, var27, var28, var29, var18, var19, var20, strength * 0.32F);
         }
      }

      class_286.method_43433(buf.method_1326());
   }

   public static int horizon(HX s) {
      int var1 = Ic.SKY[s.settings.get(Ib.SKY)][1];
      return Ic.mix(var1, 16757718, pink(s) * 0.7F);
   }
}
