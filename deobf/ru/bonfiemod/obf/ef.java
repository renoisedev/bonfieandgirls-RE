package ru.bonfiemod.obf;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1109;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_757;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

@Environment(EnvType.CLIENT)
public final class ef {
   private static final double[] igniteAt = new double[]{-1.0, -1.0, -1.0, -1.0};
   private static long lastNanos;
   private static final class_243[] aim = new class_243[4];
   private static final int MAX_PARTICLES = 3000;
   private static double strobeLen;
   private static double strobeAt = -1.0E9;
   private static final class_2960 SMOKE = tex("smoke");
   private static final List<ec> EMITTERS = new ArrayList<>();
   static final int[] COLOR = new int[]{16736968, 6272255, 16764746, 16732736};
   private static final class_2960 FLARE = tex("flare");
   private static final List<ee> PARTICLES = new ArrayList<>();
   private static double blackoutLen;
   private static final class_2960 FLAME = tex("flame");
   private static final int[] PALETTE = new int[]{16732072, 9399295, 5232895, 16765002, 16738877, 16777215};
   private static double blackoutAt = -1.0E9;
   private static final class_2960 HEART = tex("heart");
   private static final class_2960 GLOW = tex("glow");
   private static final double TRUSS_FRONT = 2.0;
   private static final Random RANDOM = new Random();
   private static final double TRUSS_HEIGHT = 7.2;
   private static final class_2960 SOLID = tex("solid");

   static float spotLevel(int role, double now) {
      double var3 = igniteAt[role];
      if (!(var3 < 0.0) && !(now < var3)) {
         double var5 = now - var3;
         float var7 = (float)Math.min(1.0, var5 / 160.0);
         float var8 = var5 < 600.0 ? (float)(0.7 * (1.0 - var5 / 600.0)) : 0.0F;
         int var10 = dX.lineAt(now);
         int var11 = var10 >= 0 ? rz.LINE_SINGER[var10] : -1;
         boolean var12 = var11 >= 1 && var11 <= 3;
         float var9;
         if (var11 == role) {
            var9 = 1.15F;
         } else if (var12) {
            var9 = 0.32F;
         } else {
            var9 = role == 0 ? 1.0F : 0.72F;
         }

         var9 += 0.18F * dX.kickPulse(now);
         double var13 = now - blackoutAt;
         if (var13 >= 0.0 && var13 < blackoutLen) {
            float var15 = (float)Math.min(1.0, Math.min(var13, blackoutLen - var13) / 140.0);
            var9 = class_3532.method_16439(var15, var9, role == 0 ? 0.6F : 0.0F);
         }

         if (now > 156535.0) {
            var9 = 1.1F;
         }

         double var18 = dX.endingMs();
         if (var18 > 0.0) {
            var9 *= (float)Math.max(0.0, 1.0 - var18 / 800.0);
         }

         return var7 * var9 + var8;
      } else {
         return 0.0F;
      }
   }

   private static void sweepers(class_287 b, Matrix4f m, class_243 cam, double now) {
      int var5 = rz.SECTION[Math.max(0, rz.indexAt(rz.SECTION_AT, now))];
      float var6 = var5 != 2 && var5 != 7 ? (var5 != 3 && var5 != 6 ? (var5 == 9 ? 0.6F : (var5 == 5 ? 0.35F : 0.0F)) : 0.8F) : 1.0F;
      if (now < 0.0) {
         var6 = 0.0F;
      }

      double var7 = dX.endingMs();
      if (var7 > 0.0) {
         var6 *= (float)Math.max(0.0, 1.0 - var7 / 800.0);
      }

      double var9 = now - blackoutAt;
      if (var9 >= 0.0 && var9 < blackoutLen) {
         var6 = 0.0F;
      }

      float var11 = strobe(now);
      if (var11 < 0.0F) {
         var6 *= 0.1F;
      }

      if (!(var6 <= 0.01F)) {
         class_243 var12 = dX.audience();
         class_243 var13 = dX.side();
         class_243 var14 = dX.centre();
         double var15 = rz.beatAt(now);
         int var17 = (int)Math.floor(var15 / 8.0);
         float var18 = dX.kickPulse(now);
         double[] var19 = new double[]{-5.2, -2.0, 2.0, 5.2};

         for (int var20 = 0; var20 < var19.length; var20++) {
            class_243 var21 = var14.method_1020(var12.method_1021(3.6)).method_1019(var13.method_1021(var19[var20])).method_1031(0.0, 0.4, 0.0);
            double var22 = Math.sin(var15 * Math.PI / 4.0 + var20 * 1.3) * 38.0 * (var20 % 2 == 0 ? 1 : -1);
            double var24 = 58.0 + 14.0 * Math.sin(var15 * Math.PI / 8.0 + var20);
            class_243 var26 = rotAround(var12.method_1021(Math.cos(Math.toRadians(var24))).method_1031(0.0, Math.sin(Math.toRadians(var24)), 0.0), var22);
            class_243 var27 = var21.method_1019(var26.method_1021(26.0));
            int var28 = PALETTE[Math.floorMod(var17 + var20, PALETTE.length - 1)];
            float var29 = var6 * (0.55F + 0.45F * var18);
            beam(b, m, cam, var21, var27, 0.05F, 1.6F, var28, 0.24F * var29, 0.0F);
         }
      }
   }

   private static ee spawn(ed kind) {
      if (PARTICLES.size() >= 3000) {
         return null;
      } else {
         ee var1 = new ee();
         var1.kind = kind;
         PARTICLES.add(var1);
         return var1;
      }
   }

   private static void sound(class_310 client, class_3414 sound, float pitch, float volume) {
      client.method_1483().method_4873(class_1109.method_4757(sound, pitch, volume));
   }

   private static class_243 rotAround(class_243 v, double degrees) {
      double var3 = Math.toRadians(degrees);
      double var5 = Math.cos(var3);
      double var7 = Math.sin(var3);
      return new class_243(v.field_1352 * var5 - v.field_1350 * var7, v.field_1351, v.field_1352 * var7 + v.field_1350 * var5);
   }

   private static ec emit(ed kind, class_243 at, double until, float rate, float power) {
      ec var6 = new ec();
      var6.kind = kind;
      var6.at = at;
      var6.until = until;
      var6.rate = rate;
      var6.power = power;
      EMITTERS.add(var6);
      return var6;
   }

   static int mix(int c1, int c2, float t) {
      t = class_3532.method_15363(t, 0.0F, 1.0F);
      int var3 = Math.round((c1 >> 16 & 0xFF) * (1.0F - t) + (c2 >> 16 & 0xFF) * t);
      int var4 = Math.round((c1 >> 8 & 0xFF) * (1.0F - t) + (c2 >> 8 & 0xFF) * t);
      int var5 = Math.round((c1 & 0xFF) * (1.0F - t) + (c2 & 0xFF) * t);
      return var3 << 16 | var4 << 8 | var5;
   }

   private static float strobe(double now) {
      double var2 = now - strobeAt;
      if (!(var2 < 0.0) && !(var2 > strobeLen)) {
         return (int)(var2 / 55.0) % 2 == 0 ? 1.0F : -1.0F;
      } else {
         return 0.0F;
      }
   }

   static void onHit(class_310 client, int kind, int arg, double at) {
      class_243 var5 = dX.audience();
      class_243 var6 = dX.side();
      class_243 var7 = dX.centre();
      switch (kind) {
         case 0:
            if (arg >= 0 && arg < 4) {
               igniteAt[arg] = at;
            }

            sound(client, class_3417.field_15082, 0.6F, 0.9F);
            sound(client, class_3417.field_14703, 1.6F, 0.35F);
         case 1:
         case 2:
         case 9:
         case 10:
         case 11:
         default:
            break;
         case 3:
            double var15 = 4.6;
            emit(ed.SPARK, var7.method_1019(var5.method_1021(1.5)).method_1019(var6.method_1021(var15)), at + 750.0, 110 * arg, arg);
            emit(ed.SPARK, var7.method_1019(var5.method_1021(1.5)).method_1019(var6.method_1021(-var15)), at + 750.0, 110 * arg, arg);
            if (arg >= 3) {
               emit(ed.SPARK, var7.method_1020(var5.method_1021(2.8)), at + 900.0, 140.0F, arg);
            }

            sound(client, class_3417.field_14702, 0.8F, 0.7F);
            sound(client, class_3417.field_14800, 1.0F, 0.45F);
            break;
         case 4:
            double var14 = 650 + 260 * arg;
            double var18 = 3.0;
            emit(ed.FLAME, var7.method_1020(var5.method_1021(var18)).method_1019(var6.method_1021(4.4)), at + var14, 70.0F, arg);
            emit(ed.FLAME, var7.method_1020(var5.method_1021(var18)).method_1019(var6.method_1021(-4.4)), at + var14, 70.0F, arg);
            if (arg >= 2) {
               emit(ed.FLAME, var7.method_1020(var5.method_1021(var18 + 0.3)).method_1019(var6.method_1021(1.3)), at + var14, 70.0F, arg);
               emit(ed.FLAME, var7.method_1020(var5.method_1021(var18 + 0.3)).method_1019(var6.method_1021(-1.3)), at + var14, 70.0F, arg);
            }

            sound(client, class_3417.field_15013, 0.7F, 0.8F);
            sound(client, class_3417.field_14970, 0.6F, 0.45F);
            break;
         case 5:
            for (int var13 = 0; var13 < 4; var13++) {
               if (arg == 4 || arg == var13) {
                  ec var17 = emit(ed.HEART, dX.spot(var13), at + 1600.0, arg == 4 ? 10.0F : 16.0F, 1.0F);
                  var17.role = var13;
               }
            }

            sound(client, class_3417.field_26980, 1.3F, 0.7F);
            break;
         case 6:
            int var12 = 140 * arg;

            for (int var16 = 0; var16 < var12; var16++) {
               ee var10 = spawn(ed.CONFETTI);
               if (var10 == null) {
                  break;
               }

               class_243 var11 = var7.method_1019(var6.method_1021((RANDOM.nextDouble() - 0.5) * 11.0))
                  .method_1019(var5.method_1021((RANDOM.nextDouble() - 0.3) * 8.0))
                  .method_1031(0.0, 6.5 + RANDOM.nextDouble() * 2.5, 0.0);
               var10.x = var11.field_1352;
               var10.y = var11.field_1351;
               var10.z = var11.field_1350;
               var10.vx = (RANDOM.nextDouble() - 0.5) * 0.8;
               var10.vy = -(0.7 + RANDOM.nextDouble() * 0.9);
               var10.vz = (RANDOM.nextDouble() - 0.5) * 0.8;
               var10.max = var10.life = 4.5F + RANDOM.nextFloat() * 2.0F;
               var10.size = 0.07F + RANDOM.nextFloat() * 0.05F;
               var10.spin = RANDOM.nextFloat() * 6.28F;
               var10.spinV = 4.0F + RANDOM.nextFloat() * 8.0F;
               var10.color = PALETTE[RANDOM.nextInt(PALETTE.length)];
            }

            sound(client, class_3417.field_14917, 0.9F, 0.6F);
            break;
         case 7:
            strobeAt = at;
            strobeLen = arg;
            break;
         case 8:
            blackoutAt = at;
            blackoutLen = arg;
            break;
         case 12:
            emit(ed.SMOKE, var7, at + arg, 9.0F, 1.0F);
            sound(client, class_3417.field_15102, 0.5F, 0.3F);
            break;
         case 13:
            int var8 = 0;

            while (var8 < 4) {
               ec var9 = emit(ed.STAR, dX.spot(var8), at + 2600.0, 9 * arg, arg);
               var9.role = var8++;
            }

            sound(client, class_3417.field_43154, 1.5F, 0.45F);
      }
   }

   private ef() {
   }

   private static void beams(class_310 client, Matrix4f m, class_243 cam, double now, float delta) {
      RenderSystem.setShader(class_757::method_34540);
      class_287 var6 = class_289.method_1348().method_1349();
      var6.method_1328(class_5596.field_27379, class_290.field_1576);
      float var7 = strobe(now);
      double var8 = groundY() + 0.03;
      float var10 = client.field_1687 != null ? client.field_1687.method_23783(delta) : 0.0F;
      float var11 = 1.0F + 1.1F * class_3532.method_15363(var10, 0.0F, 1.0F);

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = spotLevel(var12, now) * var11;
         class_243 var14 = aimFor(client, var12, now, delta);
         if (var7 > 0.0F) {
            var13 = Math.max(var13, 1.3F);
         } else if (var7 < 0.0F) {
            var13 *= 0.08F;
         }

         if (!(var13 <= 0.01F)) {
            int var15 = var7 > 0.0F ? 16777215 : COLOR[var12];
            class_243 var16 = lamp(var12, now);
            class_243 var17 = new class_243(var14.field_1352, var8, var14.field_1350);
            beam(var6, m, cam, var16, var17, 0.18F, 1.25F, var15, 0.2F * var13, 0.07F * var13);
            beam(var6, m, cam, var16, var17, 0.07F, 0.55F, mix(var15, 16777215, 0.35F), 0.3F * var13, 0.12F * var13);
            pool(var6, m, cam, var17, 1.15, var15, 0.42F * Math.min(1.3F, var13));
            pool(var6, m, cam, var17, 0.55, mix(var15, 16777215, 0.5F), 0.3F * Math.min(1.3F, var13));
         }
      }

      sweepers(var6, m, cam, now);
      class_286.method_43433(var6.method_1326());
   }

   private static class_243 aimFor(class_310 client, int role, double now, float delta) {
      GirlEntity var5 = dX.girl(client, role);
      class_243 var6 = var5 != null ? var5.method_30950(delta) : dX.spot(role);
      double var7 = ea.soloWeight(role, now) * 7.0 / 16.0 * (var5 == null ? 1.0F : var5.modelScale());
      class_243 var9 = var6.method_1019(dX.audience().method_1021(var7));
      var9 = var9.method_1031(Math.sin(now / 900.0 + role) * 0.12, 0.0, Math.cos(now / 1100.0 + role * 2) * 0.12);
      class_243 var10 = aim[role];
      if (var10 != null && !(var10.method_1025(var9) > 9.0)) {
         var10 = var10.method_35590(var9, 0.12);
      } else {
         var10 = var9;
      }

      aim[role] = var10;
      return var10;
   }

   private static void tri(class_287 b, Matrix4f m, class_243 cam, class_243 p0, float a0, class_243 p1, float a1, class_243 p2, float a2, int color) {
      float var10 = (color >> 16 & 0xFF) / 255.0F;
      float var11 = (color >> 8 & 0xFF) / 255.0F;
      float var12 = (color & 0xFF) / 255.0F;
      b.method_22918(m, (float)(p0.field_1352 - cam.field_1352), (float)(p0.field_1351 - cam.field_1351), (float)(p0.field_1350 - cam.field_1350))
         .method_22915(var10, var11, var12, clamp(a0))
         .method_1344();
      b.method_22918(m, (float)(p1.field_1352 - cam.field_1352), (float)(p1.field_1351 - cam.field_1351), (float)(p1.field_1350 - cam.field_1350))
         .method_22915(var10, var11, var12, clamp(a1))
         .method_1344();
      b.method_22918(m, (float)(p2.field_1352 - cam.field_1352), (float)(p2.field_1351 - cam.field_1351), (float)(p2.field_1350 - cam.field_1350))
         .method_22915(var10, var11, var12, clamp(a2))
         .method_1344();
   }

   private static float clamp(float a) {
      return class_3532.method_15363(a, 0.0F, 1.0F);
   }

   private static class_243 lamp(int role, double now) {
      class_243 var3 = dX.audience();
      class_243 var4 = dX.spot(role);
      double var5 = Math.sin(now / 1700.0 + role * 1.7) * 0.25;
      return new class_243(var4.field_1352, dX.centre().field_1351 + 7.2, var4.field_1350)
         .method_1019(var3.method_1021(3.2))
         .method_1019(dX.side().method_1021(var5));
   }

   private static void beam(class_287 b, Matrix4f m, class_243 cam, class_243 from, class_243 to, float w0, float w1, int color, float a0, float a1) {
      class_243 var10 = to.method_1020(from);
      byte var11 = 6;

      for (int var12 = 0; var12 < var11; var12++) {
         double var13 = (double)var12 / var11;
         double var15 = (double)(var12 + 1) / var11;
         class_243 var17 = from.method_1019(var10.method_1021(var13));
         class_243 var18 = from.method_1019(var10.method_1021(var15));
         class_243 var19 = var17.method_1019(var18).method_1021(0.5).method_1020(cam);
         class_243 var20 = var10.method_1036(var19);
         if (!(var20.method_1027() < 1.0E-8)) {
            var20 = var20.method_1029();
            double var21 = class_3532.method_16436(var13, w0, w1);
            double var23 = class_3532.method_16436(var15, w0, w1);
            float var25 = (float)class_3532.method_16436(var13, a0, a1);
            float var26 = (float)class_3532.method_16436(var15, a0, a1);
            var25 *= (float)(1.0 + 0.8 * Math.exp(-var13 * 8.0));
            var26 *= (float)(1.0 + 0.8 * Math.exp(-var15 * 8.0));
            class_243 var27 = var17.method_1020(var20.method_1021(var21));
            class_243 var28 = var17.method_1019(var20.method_1021(var21));
            class_243 var29 = var18.method_1020(var20.method_1021(var23));
            class_243 var30 = var18.method_1019(var20.method_1021(var23));
            tri(b, m, cam, var27, 0.0F, var17, var25, var18, var26, color);
            tri(b, m, cam, var27, 0.0F, var18, var26, var29, 0.0F, color);
            tri(b, m, cam, var17, var25, var28, 0.0F, var30, 0.0F, color);
            tri(b, m, cam, var17, var25, var30, 0.0F, var18, var26, color);
         }
      }
   }

   private static void sprites(Matrix4f m, class_243 cam, Quaternionf rot, class_2960 texture, ed kind, double now) {
      boolean var7 = false;

      for (ee var9 : PARTICLES) {
         if (var9.kind == kind) {
            var7 = true;
            break;
         }
      }

      if (var7) {
         RenderSystem.setShader(class_757::method_34543);
         RenderSystem.setShaderTexture(0, texture);
         class_287 var16 = class_289.method_1348().method_1349();
         var16.method_1328(class_5596.field_27382, class_290.field_1575);

         for (ee var10 : PARTICLES) {
            if (var10.kind == kind) {
               float var11 = var10.life / var10.max;
               class_243 var12 = new class_243(var10.x, var10.y, var10.z);
               switch (kind) {
                  case SPARK:
                     float var22 = Math.min(1.0F, var11 * 2.5F);
                     int var26 = mix(16734750, var10.color, Math.min(1.0F, var11 * 1.6F));
                     float var27 = 0.75F + 0.25F * (float)Math.sin(var10.life * 40.0F + var10.x * 13.0);
                     quad(var16, m, cam, rot, var12, var10.size * var27, 0.0F, var26, var22, 0.0F, 1.0F);
                     break;
                  case FLAME:
                     float var21 = Math.min(1.0F, (1.0F - var11) * 6.0F) * Math.min(1.0F, var11 * 2.2F);
                     int var25 = Math.min(3, (int)((1.0F - var11) * 4.0F));
                     quad(
                        var16,
                        m,
                        cam,
                        rot,
                        var12.method_1031(0.0, var10.size * 0.3, 0.0),
                        var10.size,
                        var10.spin * 0.05F,
                        16777215,
                        var21 * 0.95F,
                        var25 / 4.0F,
                        (var25 + 1) / 4.0F
                     );
                     break;
                  case HEART:
                     float var20 = Math.min(1.0F, var11 * 3.0F) * Math.min(1.0F, (1.0F - var11) * 8.0F + 0.1F);
                     float var24 = 1.0F + 0.12F * (float)Math.sin(var10.life * 9.0F);
                     quad(var16, m, cam, rot, var12, var10.size * var24, (float)Math.sin(var10.spin + var10.life) * 0.25F, var10.color, var20, 0.0F, 1.0F);
                     break;
                  case SMOKE:
                     float var19 = Math.min(1.0F, (1.0F - var11) * 3.0F) * Math.min(1.0F, var11 * 2.0F) * 0.22F;
                     int var23 = smokeLight(var12, now);
                     quad(var16, m, cam, rot, var12, var10.size, var10.spin, var23, var19, 0.0F, 1.0F);
                     break;
                  case STAR:
                     float var18 = (float)Math.max(0.0, Math.sin((1.0F - var11) * Math.PI));
                     quad(var16, m, cam, rot, var12, var10.size * (0.6F + 0.6F * var18), var10.spin, var10.color, var18, 0.0F, 1.0F);
                     break;
                  case CONFETTI:
                     float var13 = Math.min(1.0F, var11 * 4.0F);
                     float var14 = 0.25F + 0.75F * Math.abs((float)Math.cos(var10.spin));
                     int var15 = mix(var10.color, 0, 0.35F * (1.0F - var14));
                     confetti(var16, m, cam, rot, var12, var10.size * var14, var10.size * 1.5F, var10.spin * 0.6F, var15, var13);
               }
            }
         }

         class_286.method_43433(var16.method_1326());
      }
   }

   public static void render(WorldRenderContext context) {
      if (dX.isActive()) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1687 != null && dX.spot(0) != null) {
            int var2 = GL11.glGetInteger(36006);
            int var3 = GL11.glGetInteger(36010);
            int[] var4 = new int[4];
            GL11.glGetIntegerv(2978, var4);
            var1.method_1522().method_1235(false);

            try {
               drawStage(var1, context);
            } finally {
               GlStateManager._glBindFramebuffer(36008, var3);
               GlStateManager._glBindFramebuffer(36009, var2);
               RenderSystem.viewport(var4[0], var4[1], var4[2], var4[3]);
            }
         }
      }
   }

   private static void simulate(class_310 client, double now, float dt, float delta) {
      class_243 var5 = dX.audience();
      class_243 var6 = dX.side();

      for (int var7 = EMITTERS.size() - 1; var7 >= 0; var7--) {
         ec var8 = EMITTERS.get(var7);
         if (now > var8.until) {
            EMITTERS.remove(var7);
         } else {
            var8.carry = var8.carry + var8.rate * dt;

            while (var8.carry >= 1.0F) {
               var8.carry--;
               ee var9 = spawn(var8.kind);
               if (var9 == null) {
                  var8.carry = 0.0F;
                  break;
               }

               class_243 var10 = var8.at;
               if (var8.role >= 0) {
                  GirlEntity var11 = dX.girl(client, var8.role);
                  if (var11 != null) {
                     var10 = var11.method_30950(delta);
                  }
               }

               switch (var8.kind) {
                  case SPARK:
                     var9.x = var10.field_1352 + RANDOM.nextGaussian() * 0.08;
                     var9.y = var10.field_1351 + 0.1;
                     var9.z = var10.field_1350 + RANDOM.nextGaussian() * 0.08;
                     double var21 = 7.5 + RANDOM.nextDouble() * 3.5 + var8.power;
                     var9.vx = RANDOM.nextGaussian() * 1.1;
                     var9.vy = var21;
                     var9.vz = RANDOM.nextGaussian() * 1.1;
                     var9.max = var9.life = 0.9F + RANDOM.nextFloat() * 0.7F;
                     var9.size = 0.07F + RANDOM.nextFloat() * 0.07F;
                     var9.color = RANDOM.nextInt(4) == 0 ? 16777215 : (RANDOM.nextBoolean() ? 16769162 : 16757575);
                     break;
                  case FLAME:
                     var9.x = var10.field_1352 + RANDOM.nextGaussian() * 0.12;
                     var9.y = var10.field_1351 + 0.1;
                     var9.z = var10.field_1350 + RANDOM.nextGaussian() * 0.12;
                     var9.vx = RANDOM.nextGaussian() * 0.25;
                     var9.vy = 4.6 + RANDOM.nextDouble() * 1.8 + 0.6 * var8.power;
                     var9.vz = RANDOM.nextGaussian() * 0.25;
                     var9.max = var9.life = 0.5F + RANDOM.nextFloat() * 0.3F;
                     var9.size = 0.45F + RANDOM.nextFloat() * 0.2F;
                     var9.grow = 1.4F;
                     var9.spin = RANDOM.nextFloat() * 4.0F;
                     break;
                  case HEART:
                     double var20 = RANDOM.nextDouble() * Math.PI * 2.0;
                     var9.x = var10.field_1352 + Math.cos(var20) * 0.45;
                     var9.y = var10.field_1351 + 1.4 + RANDOM.nextDouble() * 1.0;
                     var9.z = var10.field_1350 + Math.sin(var20) * 0.45;
                     var9.vx = var5.field_1352 * 0.5 + RANDOM.nextGaussian() * 0.15;
                     var9.vy = 0.8 + RANDOM.nextDouble() * 0.5;
                     var9.vz = var5.field_1350 * 0.5 + RANDOM.nextGaussian() * 0.15;
                     var9.max = var9.life = 2.2F + RANDOM.nextFloat() * 0.8F;
                     var9.size = 0.16F + RANDOM.nextFloat() * 0.14F;
                     var9.spin = RANDOM.nextFloat() * 6.28F;
                     int var22 = var8.role >= 0 ? COLOR[var8.role] : 16735370;
                     var9.color = RANDOM.nextInt(3) == 0 ? var22 : (RANDOM.nextBoolean() ? 16735370 : 16752320);
                     break;
                  case SMOKE:
                     class_243 var19 = var10.method_1019(var6.method_1021((RANDOM.nextDouble() - 0.5) * 10.0))
                        .method_1019(var5.method_1021((RANDOM.nextDouble() - 0.6) * 5.0));
                     var9.x = var19.field_1352;
                     var9.y = var19.field_1351 + 0.15 + RANDOM.nextDouble() * 0.3;
                     var9.z = var19.field_1350;
                     var9.vx = var6.field_1352 * (RANDOM.nextDouble() - 0.5) * 0.4 + var5.field_1352 * 0.15;
                     var9.vy = 0.06 + RANDOM.nextDouble() * 0.08;
                     var9.vz = var6.field_1350 * (RANDOM.nextDouble() - 0.5) * 0.4 + var5.field_1350 * 0.15;
                     var9.max = var9.life = 4.5F + RANDOM.nextFloat() * 2.5F;
                     var9.size = 1.3F + RANDOM.nextFloat() * 1.1F;
                     var9.grow = 0.25F;
                     var9.spin = RANDOM.nextFloat() * 6.28F;
                     var9.spinV = (RANDOM.nextFloat() - 0.5F) * 0.3F;
                     break;
                  case STAR:
                     double var18 = RANDOM.nextDouble() * Math.PI * 2.0;
                     double var13 = 0.5 + RANDOM.nextDouble() * 1.5;
                     var9.x = var10.field_1352 + Math.cos(var18) * var13;
                     var9.y = var10.field_1351 + 0.3 + RANDOM.nextDouble() * 3.0;
                     var9.z = var10.field_1350 + Math.sin(var18) * var13;
                     var9.vy = 0.15;
                     var9.max = var9.life = 1.0F + RANDOM.nextFloat() * 1.0F;
                     var9.size = 0.1F + RANDOM.nextFloat() * 0.12F;
                     var9.spin = RANDOM.nextFloat() * 6.28F;
                     var9.color = RANDOM.nextBoolean() ? 16777215 : COLOR[Math.max(0, var8.role)];
               }
            }
         }
      }

      for (int var15 = PARTICLES.size() - 1; var15 >= 0; var15--) {
         ee var16 = PARTICLES.get(var15);
         var16.life -= dt;
         if (var16.life <= 0.0F) {
            PARTICLES.remove(var15);
         } else {
            switch (var16.kind) {
               case SPARK:
                  var16.vy -= 13.0 * dt;
                  double var17 = Math.pow(0.55, dt);
                  var16.vx *= var17;
                  var16.vz *= var17;
                  break;
               case FLAME:
                  var16.vy = var16.vy * Math.pow(0.4, dt);
                  break;
               case HEART:
                  var16.vx = var16.vx + Math.sin(var16.spin + var16.life * 2.6) * 0.5 * dt;
                  var16.vz = var16.vz + Math.cos(var16.spin + var16.life * 2.2) * 0.5 * dt;
                  var16.vx = var16.vx * Math.pow(0.6, dt);
                  var16.vz = var16.vz * Math.pow(0.6, dt);
               case SMOKE:
               case STAR:
               default:
                  break;
               case CONFETTI:
                  var16.vx = var16.vx + Math.sin(var16.spin * 0.7) * 1.5 * dt;
                  var16.vz = var16.vz + Math.cos(var16.spin * 0.6) * 1.5 * dt;
                  var16.vx = var16.vx * Math.pow(0.4, dt);
                  var16.vz = var16.vz * Math.pow(0.4, dt);
                  if (var16.y < groundY() + 0.03) {
                     var16.y = groundY() + 0.03;
                     var16.vx = var16.vy = var16.vz = 0.0;
                     var16.spinV = 0.0F;
                  }
            }

            var16.spin = var16.spin + var16.spinV * dt;
            var16.size = var16.size + var16.grow * var16.size * dt;
            var16.x = var16.x + var16.vx * dt;
            var16.y = var16.y + var16.vy * dt;
            var16.z = var16.z + var16.vz * dt;
         }
      }
   }

   private static void quad(
      class_287 b, Matrix4f m, class_243 cam, Quaternionf rot, class_243 at, float size, float roll, int color, float alpha, float v0, float v1
   ) {
      float var11 = (float)(at.field_1352 - cam.field_1352);
      float var12 = (float)(at.field_1351 - cam.field_1351);
      float var13 = (float)(at.field_1350 - cam.field_1350);
      float var14 = (color >> 16 & 0xFF) / 255.0F;
      float var15 = (color >> 8 & 0xFF) / 255.0F;
      float var16 = (color & 0xFF) / 255.0F;
      float var17 = clamp(alpha);
      float var18 = class_3532.method_15362(roll);
      float var19 = class_3532.method_15374(roll);
      float[][] var20 = new float[][]{{-1.0F, -1.0F, 0.0F, v1}, {-1.0F, 1.0F, 0.0F, v0}, {1.0F, 1.0F, 1.0F, v0}, {1.0F, -1.0F, 1.0F, v1}};

      for (float[] var24 : var20) {
         float var25 = var24[0] * var18 - var24[1] * var19;
         float var26 = var24[0] * var19 + var24[1] * var18;
         Vector3f var27 = new Vector3f(var25, var26, 0.0F).rotate(rot).mul(size).add(var11, var12, var13);
         b.method_22918(m, var27.x, var27.y, var27.z).method_22913(var24[2], var24[3]).method_22915(var14, var15, var16, var17).method_1344();
      }
   }

   private static void confetti(class_287 b, Matrix4f m, class_243 cam, Quaternionf rot, class_243 at, float w, float h, float roll, int color, float alpha) {
      float var10 = (float)(at.field_1352 - cam.field_1352);
      float var11 = (float)(at.field_1351 - cam.field_1351);
      float var12 = (float)(at.field_1350 - cam.field_1350);
      float var13 = (color >> 16 & 0xFF) / 255.0F;
      float var14 = (color >> 8 & 0xFF) / 255.0F;
      float var15 = (color & 0xFF) / 255.0F;
      float var16 = clamp(alpha);
      float var17 = class_3532.method_15362(roll);
      float var18 = class_3532.method_15374(roll);
      float[][] var19 = new float[][]{{-w, -h, 0.0F, 1.0F}, {-w, h, 0.0F, 0.0F}, {w, h, 1.0F, 0.0F}, {w, -h, 1.0F, 1.0F}};

      for (float[] var23 : var19) {
         float var24 = var23[0] * var17 - var23[1] * var18;
         float var25 = var23[0] * var18 + var23[1] * var17;
         Vector3f var26 = new Vector3f(var24, var25, 0.0F).rotate(rot).add(var10, var11, var12);
         b.method_22918(m, var26.x, var26.y, var26.z).method_22913(var23[2], var23[3]).method_22915(var13, var14, var15, var16).method_1344();
      }
   }

   private static class_2960 tex(String name) {
      return new class_2960(
         "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/concert/",".png">(name)
      );
   }

   static void reset() {
      for (int var0 = 0; var0 < 4; var0++) {
         igniteAt[var0] = -1.0;
         aim[var0] = null;
      }

      strobeAt = -1.0E9;
      blackoutAt = -1.0E9;
      PARTICLES.clear();
      EMITTERS.clear();
      lastNanos = 0L;
   }

   private static int smokeLight(class_243 at, double now) {
      int var3 = 6969984;
      float var4 = 0.0F;

      for (int var5 = 0; var5 < 4; var5++) {
         class_243 var6 = aim[var5];
         if (var6 != null) {
            double var7 = Math.hypot(at.field_1352 - var6.field_1352, at.field_1350 - var6.field_1350);
            float var9 = (float)Math.max(0.0, 1.0 - var7 / 2.2) * Math.min(1.0F, spotLevel(var5, now));
            if (var9 > var4) {
               var4 = var9;
               var3 = mix(6969984, COLOR[var5], Math.min(1.0F, var9 * 1.2F));
            }
         }
      }

      return mix(var3, 16777215, 0.15F);
   }

   private static void drawStage(class_310 client, WorldRenderContext context) {
      double var2 = dX.songMsPrecise();
      dX.fireHits(client, var2);
      long var4 = System.nanoTime();
      float var6 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var4 - lastNanos) / 1.0E9F);
      lastNanos = var4;
      float var7 = context.tickDelta();
      simulate(client, var2, var6, var7);
      class_243 var8 = context.camera().method_19326();
      Quaternionf var9 = context.camera().method_23767();
      Matrix4f var10 = context.matrixStack().method_23760().method_23761();
      RenderSystem.enableBlend();
      RenderSystem.enableDepthTest();
      RenderSystem.depthMask(false);
      RenderSystem.disableCull();
      RenderSystem.defaultBlendFunc();
      sprites(var10, var8, var9, SMOKE, ed.SMOKE, var2);
      RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
      beams(client, var10, var8, var2, var7);
      sprites(var10, var8, var9, GLOW, ed.SPARK, var2);
      sprites(var10, var8, var9, FLAME, ed.FLAME, var2);
      sprites(var10, var8, var9, FLARE, ed.STAR, var2);
      lampFlares(var10, var8, var9, var2);
      RenderSystem.defaultBlendFunc();
      sprites(var10, var8, var9, HEART, ed.HEART, var2);
      sprites(var10, var8, var9, SOLID, ed.CONFETTI, var2);
      RenderSystem.enableCull();
      RenderSystem.depthMask(true);
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableBlend();
   }

   private static void lampFlares(Matrix4f m, class_243 cam, Quaternionf rot, double now) {
      RenderSystem.setShader(class_757::method_34543);
      RenderSystem.setShaderTexture(0, FLARE);
      class_287 var5 = class_289.method_1348().method_1349();
      var5.method_1328(class_5596.field_27382, class_290.field_1575);
      float var6 = strobe(now);

      for (int var7 = 0; var7 < 4; var7++) {
         float var8 = spotLevel(var7, now);
         if (var6 > 0.0F) {
            var8 = 1.4F;
         } else if (var6 < 0.0F) {
            var8 *= 0.1F;
         }

         if (!(var8 <= 0.01F)) {
            class_243 var9 = lamp(var7, now);
            int var10 = var6 > 0.0F ? 16777215 : mix(COLOR[var7], 16777215, 0.5F);
            quad(var5, m, cam, rot, var9, 0.9F * Math.min(1.4F, var8), (float)(now / 2400.0 + var7), var10, Math.min(1.0F, 0.85F * var8), 0.0F, 1.0F);
         }
      }

      class_286.method_43433(var5.method_1326());
   }

   private static double groundY() {
      return dX.spot(0).field_1351;
   }

   private static void pool(class_287 b, Matrix4f m, class_243 cam, class_243 centre, double radius, int color, float alpha) {
      byte var8 = 28;

      for (int var9 = 0; var9 < var8; var9++) {
         double var10 = var9 * Math.PI * 2.0 / var8;
         double var12 = (var9 + 1) * Math.PI * 2.0 / var8;
         class_243 var14 = centre.method_1031(Math.cos(var10) * radius, 0.0, Math.sin(var10) * radius);
         class_243 var15 = centre.method_1031(Math.cos(var12) * radius, 0.0, Math.sin(var12) * radius);
         tri(b, m, cam, centre, alpha, var14, 0.0F, var15, 0.0F, color);
      }
   }
}
