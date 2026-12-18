package ru.bonfiemod.obf;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.AfterTranslucent;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_4184;
import net.minecraft.class_5250;
import net.minecraft.class_5498;
import net.minecraft.class_5819;
import net.minecraft.class_744;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.cache.object.GeoBone;

@Environment(EnvType.CLIENT)
public final class oP {
   private static int sceneId = -1;
   private static final double CAM_ZOOM = 0.6;
   private static int stageTicks;
   private static float fpBasePitch;
   private static final Vector4f EYE_FROM_PIVOT = new Vector4f(0.0F, 0.15625F, 0.0F, 1.0F);
   private static final int CUT_REVEAL_TICKS = 24;
   private static final float FP_YAW_LIMIT = 80.0F;
   private static Float savedYaw;
   private static final int ZOOM_TICKS = 1400;
   private static float fpBaseYaw;
   private static boolean ending;
   private static final float CAM_START_PITCH = 12.0F;
   private static Boolean savedHudHidden;
   private static final float FP_PITCH_LIMIT = 60.0F;
   private static class_5498 savedPerspective;
   private static int fadeOut;
   private static boolean firstPerson;
   private static int fadeTicks;
   private static int ticks;
   private static float savedHeadYaw;
   private static float savedBodyYaw;
   private static final int FADE = 10;
   private static double[] centreOffset = new double[]{0.0, 1.15, 0.0};
   private static boolean skipHeld;
   private static final double CENTRE_GLIDE = 0.04;
   private static int seenStage = -1;
   private static int autoOrbitAt = -1;
   private static boolean viewHint = true;
   private static dR camera;
   private static final float PITCH_MAX = 55.0F;
   private static final double CAM_TARGET_Y = 1.15;
   private static int phantomWaitTicks;
   private static Matrix4f headMatrix;
   private static final double CAM_SIDE_DEG = 25.0;
   private static final float PITCH_MIN = -25.0F;
   private static final int CUT_DARKEN_TICKS = 24;
   private static boolean sceneRead;
   private static final double CAM_DIST = 4.2;
   private static double focusDistance = 4.2;
   private static int fadeFromStage = -1;
   private static class_744 savedInput;
   private static float savedPitch;
   private static boolean skipTimed;
   private static final int HEART_INTERVAL = 6;

   public static void stop(class_310 client, boolean tellServer) {
      release(client, tellServer, false);
   }

   public static boolean active() {
      return camera != null;
   }

   private static void tick(class_310 client) {
      if (fadeOut > 0) {
         fadeOut--;
      }

      if (camera != null) {
         if (client.field_1687 != null && client.field_1724 != null) {
            class_1297 var1 = client.field_1687.method_8469(sceneId);
            if (!(var1 instanceof GX)) {
               if (ending || ticks != 0 || ++phantomWaitTicks > 40) {
                  if (!ending) {
                     stop(client, true);
                  }
               }
            } else {
               class_2960 var2 = missingSceneResource(client, var1);
               if (var2 != null) {
                  reportMissingSceneResource(client, var2);
                  stop(client, true);
               } else {
                  phantomWaitTicks = 0;
                  ticks++;
                  readScene(var1);
                  GX var3 = (GX)var1;
                  if (var3.stage() != seenStage) {
                     seenStage = var3.stage();
                     stageTicks = 0;
                  } else {
                     stageTicks++;
                  }

                  if (fadeFromStage >= 0) {
                     fadeTicks++;
                     if (var3.stage() != fadeFromStage && stageTicks >= 24 || fadeTicks > 100) {
                        fadeFromStage = -1;
                     }
                  }

                  double[] var4 = GX.orbitCentre(var3.girl(), var3.scene(), var3.stage());
                  if (sceneRead && GX.glidesCentre(var3.girl(), var3.scene())) {
                     double[] var5 = (double[])centreOffset.clone();

                     for (int var6 = 0; var6 < 3; var6++) {
                        var5[var6] += (var4[var6] - var5[var6]) * 0.04;
                     }

                     centreOffset = var5;
                  } else {
                     centreOffset = var4;
                  }

                  if (autoOrbitAt >= 0 && (ticks >= autoOrbitAt || ((GX)var1).stage() > 1)) {
                     autoOrbitAt = -1;
                     if (firstPerson) {
                        firstPerson = false;
                        client.field_1724.method_36456(camera.method_36454());
                        client.field_1724.method_36457(12.0F);
                     }
                  }

                  if (client.field_1690.method_31044() != class_5498.field_26664) {
                     client.field_1690.method_31043(class_5498.field_26664);
                  }

                  pq.keepPlaying(client);
                  aim(client, var1, 1.0F);
                  pp.tick(client, (GX)var1);
                  oU.tick(client, var1, ticks);
                  boolean var7 = client.field_1755 == null && class_3675.method_15987(client.method_22683().method_4490(), 262);
                  if (!ending && var7 && !skipHeld) {
                     Ev.sendSceneSkip();
                  }

                  skipHeld = var7;
                  if (cI.isSceneHearts() && cI.getSceneHeartCount() > 0 && ticks % 6 == 0) {
                     spawnHearts(client, var1);
                  }
               }
            }
         } else {
            stop(client, false);
         }
      }
   }

   public static float fogRed() {
      return class_3532.method_15363(0.72F * fogLight(), 0.0F, 1.0F);
   }

   public static boolean pinkFog() {
      return dreamy() && cI.isSceneFog();
   }

   private static void quitPendingScene(class_310 client) {
      if (client.method_1562() != null) {
         Ev.sendSceneQuit();
      }
   }

   public static void beforeCameraUpdate(float tickDelta) {
      if (camera != null) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1687 != null && var1.field_1724 != null) {
            class_1297 var2 = var1.field_1687.method_8469(sceneId);
            if (var2 instanceof GX) {
               aim(var1, var2, tickDelta);
            }
         }
      }
   }

   private static class_243 center(class_243 at) {
      return new class_243(at.field_1352 + centreOffset[0], at.field_1351 + centreOffset[1], at.field_1350 + centreOffset[2]);
   }

   private static class_243 orbit(class_243 at, float yaw, float pitch, double dist) {
      double var5 = Math.toRadians(yaw);
      double var7 = Math.toRadians(class_3532.method_15363(pitch, -25.0F, 55.0F));
      double var9 = Math.cos(var7) * dist;
      class_243 var11 = center(at);
      return new class_243(var11.field_1352 + Math.sin(var5) * var9, var11.field_1351 + Math.sin(var7) * dist, var11.field_1350 - Math.cos(var5) * var9);
   }

   private static void release(class_310 client, boolean tellServer, boolean keepTransition) {
      if (tellServer && sceneId >= 0) {
         Ev.sendSceneQuit();
      }

      sceneId = -1;
      ticks = 0;
      phantomWaitTicks = 0;
      fadeOut = 10;
      ending = false;
      skipHeld = false;
      focusDistance = 4.2;
      firstPerson = false;
      sceneRead = false;
      autoOrbitAt = -1;
      headMatrix = null;
      oQ.close();
      pp.reset(client);
      if (camera != null) {
         camera.despawn(client);
         camera = null;
      }

      pq.stop(client);
      if (!keepTransition) {
         oT.sceneStopped();
      }

      if (savedInput != null && client.field_1724 != null) {
         client.field_1724.field_3913 = savedInput;
      }

      savedInput = null;
      if (savedPerspective != null) {
         client.field_1690.method_31043(savedPerspective);
         savedPerspective = null;
      }

      if (savedHudHidden != null) {
         client.field_1690.field_1842 = savedHudHidden;
         savedHudHidden = null;
      }

      if (savedYaw != null && client.field_1724 != null) {
         client.field_1724.method_36456(savedYaw);
         client.field_1724.method_36457(savedPitch);
         client.field_1724.method_5847(savedHeadYaw);
         client.field_1724.method_5636(savedBodyYaw);
         client.field_1724.field_5982 = savedYaw;
         client.field_1724.field_6004 = savedPitch;
         client.field_1724.field_6259 = savedHeadYaw;
         client.field_1724.field_6220 = savedBodyYaw;
         savedYaw = null;
      }
   }

   private static void swallowInput(class_310 client) {
      if (camera != null && client.field_1724 != null) {
         class_315 var1;
         for (var1 = client.field_1690; var1.field_1824.method_1436(); fpBasePitch = client.field_1724.method_36455()) {
            firstPerson = !firstPerson;
            autoOrbitAt = -1;
            fpBaseYaw = client.field_1724.method_36454();
         }

         for (class_304 var5 : new class_304[]{var1.field_1822, var1.field_1869, var1.field_1831, var1.field_1904, var1.field_1886, var1.field_1871}) {
            var5.method_23481(false);

            while (var5.method_1436()) {
            }
         }
      }
   }

   private static void draw() {
      if (camera != null || fadeOut > 0) {
         class_310 var0 = class_310.method_1551();
         if (blurOn()) {
            oQ.render(var0.method_1488(), focusDistance, cI.getSceneBlur() == 2, cI.getSceneBlurStrength());
         }

         double var1 = camera == null ? fadeOut / 10.0 : Math.min(1.0, ticks / 10.0);
         float var3 = cutDarkness(var0);
         dT.draw(
            var0,
            (ctx, width, height) -> {
               if (camera != null) {
                  oU.draw(ctx, width, height, ticks + var0.method_1488());
               }

               if (var3 > 0.0F) {
                  ctx.method_25294(0, 0, width, height, ((int)(var3 * 255.0F) & 0xFF) << 24);
               }

               int var7 = dT.barHeight(height, var1);
               dT.bars(ctx, width, height, var7);
               if (camera != null && var7 > 0) {
                  boolean var9 = (var0.field_1687 == null ? null : var0.field_1687.method_8469(sceneId)) instanceof GX var10
                     && var10.girl() == 5
                     && GX.isLoopStage(var10.girl(), var10.scene(), var10.stage());
                  class_5250 var12 = class_2561.method_43471("bonfie.scene.exit_hint")
                     .method_27693("     ")
                     .method_10852(class_2561.method_43471(skipTimed && !var9 ? "bonfie.scene.skip_hint" : "bonfie.scene.next_hint"));
                  if (viewHint) {
                     var12.method_27693("     ").method_10852(class_2561.method_43471("bonfie.scene.view_hint"));
                  }

                  int var11 = var0.field_1772.method_27525(var12);
                  ctx.method_27535(var0.field_1772, var12, (width - var11) / 2, height - var7 / 2 - 4, -4473925);
               }
            }
         );
      }
   }

   private static void readScene(class_1297 phantom) {
      if (!sceneRead && phantom instanceof GX var1) {
         sceneRead = true;
         centreOffset = GX.orbitCentre(var1.girl(), var1.scene());
         viewHint = GX.showsViewHint(var1.girl(), var1.scene());
         autoOrbitAt = GX.autoOrbitTick(var1.girl(), var1.scene());
         if (autoOrbitAt >= 0) {
            firstPerson = true;
         }
      }
   }

   private static float yawTo(class_243 from, class_243 to) {
      return (float)(Math.toDegrees(Math.atan2(to.field_1350 - from.field_1350, to.field_1352 - from.field_1352)) - 90.0);
   }

   public static boolean firstPersonView() {
      return camera != null && firstPerson;
   }

   private static class_2960 missingSceneResource(class_310 client, class_1297 phantom) {
      return phantom instanceof GX var2 && var2.girl() == 5 ? oN.missingCelestiaResource(client.method_1478(), var2.scene()) : null;
   }

   public static float fogEnd() {
      float var0 = cI.getSceneFogDensity() / 100.0F;
      return fogStart() + 2.3F / var0;
   }

   public static float fogBlue() {
      return class_3532.method_15363(0.55F * fogLight(), 0.0F, 1.0F);
   }

   private static void spawnHearts(class_310 client, class_1297 phantom) {
      class_4184 var2 = client.field_1773.method_19418();
      class_243 var3 = center(phantom.method_19538());
      class_243 var4 = class_243.method_1030(0.0F, var2.method_19330());
      class_243 var5 = new class_243(-var4.field_1350, 0.0, var4.field_1352);
      class_5819 var6 = client.field_1687.field_9229;
      double var7 = cI.getSceneHeartDistanceTenths() / 10.0;
      int var9 = cI.getSceneHeartCount();

      for (int var10 = 0; var10 < var9; var10++) {
         class_243 var11 = var3.method_1019(var4.method_1021(var7 + var6.method_43058() * 1.5))
            .method_1019(var5.method_1021((var6.method_43058() - 0.5) * 5.0));
         client.field_1687
            .method_8406(EW.CONTACT_HEART, var11.field_1352, phantom.method_23318() + 0.2 + var6.method_43058() * 3.0, var11.field_1350, 0.0, 0.004, 0.0);
      }
   }

   public static void captureHead(GX part, GeoBone head) {
      class_310 var2 = class_310.method_1551();
      if (camera != null && var2.field_1724 != null && part.ownerId() == var2.field_1724.method_5628()) {
         if (!head.isTrackingMatrices()) {
            head.setTrackingMatrices(true);
         } else {
            Matrix4f var3 = new Matrix4f(head.getLocalSpaceMatrix()).sub(new Matrix4f());
            class_243 var4 = part.method_19538();
            headMatrix = new Matrix4f().translation((float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350).mul(var3);
         }
      }
   }

   private static boolean blurOn() {
      return dreamy() && cI.getSceneBlur() != 0 && !oQ.shaderPackActive();
   }

   private static float cutDarkness(class_310 client) {
      if (camera != null && client.field_1687 != null) {
         if (client.field_1687.method_8469(sceneId) instanceof GX var1) {
            float var4 = stageTicks + client.method_1488();
            if (fadeFromStage >= 0) {
               if (var1.stage() == fadeFromStage) {
                  return class_3532.method_15363((fadeTicks + client.method_1488()) / 24.0F, 0.0F, 1.0F);
               } else {
                  float var5 = class_3532.method_15363(var4 / 24.0F, 0.0F, 1.0F);
                  return 1.0F - var5 * var5 * (3.0F - 2.0F * var5);
               }
            } else if (GX.poseCut(var1.girl(), var1.scene(), var1.stage())) {
               return class_3532.method_15363(var4 / 24.0F, 0.0F, 1.0F);
            } else if (GX.opensFromCut(var1.girl(), var1.scene(), var1.stage())) {
               float var3 = class_3532.method_15363(var4 / 24.0F, 0.0F, 1.0F);
               return 1.0F - var3 * var3 * (3.0F - 2.0F * var3);
            } else {
               return 0.0F;
            }
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   public static void finish() {
      if (camera != null && !ending) {
         ending = true;
         if (!oT.sceneEnding(() -> release(class_310.method_1551(), false, true))) {
            stop(class_310.method_1551(), false);
         }
      }
   }

   public static float fogGreen() {
      return class_3532.method_15363(0.4F * fogLight(), 0.0F, 1.0F);
   }

   private static void aim(class_310 client, class_1297 phantom, float tickDelta) {
      if (camera != null && client.field_1724 != null) {
         if (!firstPerson || !aimFromEyes(client, phantom)) {
            double var3 = Math.min(1.0, (ticks + tickDelta) / 1400.0);
            class_243 var5 = phantom.method_19538();
            class_243 var6 = orbit(var5, client.field_1724.method_36454(), client.field_1724.method_36455(), 4.2 - 0.6 * var3);
            class_243 var7 = center(var5);
            focusDistance = var6.method_1022(var7);
            camera.snap(var6, yawTo(var6, var7), pitchTo(var6, var7));
         }
      }
   }

   public static boolean hidesHeadOf(GX part) {
      class_310 var1 = class_310.method_1551();
      return firstPerson
         && camera != null
         && var1.field_1724 != null
         && part.ownerId() == var1.field_1724.method_5628()
         && !GX.eyesBlocked(part.girl(), part.scene(), part.stage());
   }

   private static void reportMissingSceneResource(class_310 client, class_2960 missing) {
      LoggerFactory.getLogger("bonfie").warn("Сцена Селестии отменена: в паке mobs нет ресурса {}", missing);
      if (client.field_1724 != null) {
         client.field_1724.method_7353(class_2561.method_43471("bonfie.scene.resources_missing"), false);
      }
   }

   public static float fogStart() {
      float var0 = cI.getSceneFogProximity() / 100.0F;
      return (float)focusDistance + 0.9F / var0;
   }

   private oP() {
   }

   private static float pitchTo(class_243 from, class_243 to) {
      double var2 = Math.sqrt(
         (to.field_1352 - from.field_1352) * (to.field_1352 - from.field_1352) + (to.field_1350 - from.field_1350) * (to.field_1350 - from.field_1350)
      );
      return (float)(-Math.toDegrees(Math.atan2(to.field_1351 - from.field_1351, Math.max(0.1, var2))));
   }

   public static void begin(int scene, boolean timedSkip) {
      class_310 var2 = class_310.method_1551();
      if (!dV.canStart(var2)) {
         quitPendingScene(var2);
      } else {
         if (camera != null) {
            stop(var2, false);
         }

         class_1297 var3 = var2.field_1687.method_8469(scene);
         class_2960 var4 = missingSceneResource(var2, var3);
         if (var4 != null) {
            reportMissingSceneResource(var2, var4);
            quitPendingScene(var2);
         } else {
            sceneId = scene;
            ticks = 0;
            phantomWaitTicks = 0;
            fadeOut = 0;
            ending = false;
            pp.reset(var2);
            sceneRead = false;
            seenStage = -1;
            stageTicks = 0;
            fadeFromStage = -1;
            fadeTicks = 0;
            skipTimed = timedSkip;
            centreOffset = new double[]{0.0, 1.15, 0.0};
            viewHint = true;
            autoOrbitAt = -1;
            class_243 var5 = var3 == null ? var2.field_1724.method_19538() : var3.method_19538();
            float var6 = var3 == null ? var2.field_1724.method_36454() : var3.method_36454();
            savedPerspective = var2.field_1690.method_31044();
            var2.field_1690.method_31043(class_5498.field_26664);
            savedHudHidden = var2.field_1690.field_1842;
            var2.field_1690.field_1842 = true;
            savedYaw = var2.field_1724.method_36454();
            savedPitch = var2.field_1724.method_36455();
            savedHeadYaw = var2.field_1724.method_5791();
            savedBodyYaw = var2.field_1724.method_43078();
            savedInput = var2.field_1724.field_3913;
            var2.field_1724.field_3913 = new class_744();
            pq.start(var2);
            var2.field_1724.method_36456((float)(var6 + 25.0));
            var2.field_1724.method_36457(12.0F);
            firstPerson = cI.isSceneFirstPerson();
            readScene(var3);
            headMatrix = null;
            fpBaseYaw = var2.field_1724.method_36454();
            fpBasePitch = var2.field_1724.method_36455();
            class_243 var7 = orbit(var5, var2.field_1724.method_36454(), var2.field_1724.method_36455(), 4.2);
            class_243 var8 = center(var5);
            camera = dR.spawn(var2, var7, yawTo(var7, var8), pitchTo(var7, var8));
            var2.method_1507(null);
            oT.sceneStarted();
         }
      }
   }

   public static void stageFade() {
      class_310 var0 = class_310.method_1551();
      if (camera != null && var0.field_1687 != null) {
         if (var0.field_1687.method_8469(sceneId) instanceof GX var1) {
            fadeFromStage = var1.stage();
            fadeTicks = 0;
         }
      }
   }

   public static boolean dreamy() {
      return camera != null;
   }

   private static float fogLight() {
      return cI.getSceneFogBrightness() / 100.0F;
   }

   private static boolean aimFromEyes(class_310 client, class_1297 phantom) {
      Matrix4f var2 = headMatrix;
      if (var2 == null) {
         return false;
      } else if (phantom instanceof GX var3 && GX.eyesBlocked(var3.girl(), var3.scene(), var3.stage())) {
         return false;
      } else {
         Vector4f var14 = var2.transform(new Vector4f(EYE_FROM_PIVOT));
         Vector3f var4 = var2.transformDirection(new Vector3f(0.0F, 0.0F, -1.0F));
         if (var4.lengthSquared() < 1.0E-8F) {
            return false;
         } else {
            var4.normalize();
            float var5 = phantom instanceof GX var6 ? GX.eyeForwardBlocks(var6.girl(), var6.scene()) : 0.2F;
            class_243 var15 = new class_243(var14.x + var4.x * var5, var14.y + var4.y * var5, var14.z + var4.z * var5);
            float var7 = (float)Math.toDegrees(Math.atan2(-var4.x, var4.z));
            float var8 = (float)(-Math.toDegrees(Math.asin(class_3532.method_15363(var4.y, -1.0F, 1.0F))));
            float var9 = class_3532.method_15393(client.field_1724.method_36454() - fpBaseYaw);
            float var10 = class_3532.method_15363(var9, -80.0F, 80.0F);
            float var11 = class_3532.method_15363(client.field_1724.method_36455() - fpBasePitch, -60.0F, 60.0F);
            if (var10 != var9) {
               client.field_1724.method_36456(fpBaseYaw + var10);
            }

            client.field_1724.method_36457(fpBasePitch + var11);
            float var12 = var7 + var10;
            float var13 = class_3532.method_15363(var8 + var11, -90.0F, 90.0F);
            focusDistance = Math.max(1.6, var15.method_1022(center(phantom.method_19538())));
            camera.snap(var15, var12, var13);
            return true;
         }
      }
   }

   public static void register() {
      ClientTickEvents.START_CLIENT_TICK.register(oP::swallowInput);
      ClientTickEvents.END_CLIENT_TICK.register(oP::tick);
      WorldRenderEvents.AFTER_TRANSLUCENT.register((AfterTranslucent)ctx -> {
         if (blurOn()) {
            oQ.captureDepth();
         }
      });
      WorldRenderEvents.END.register((End)ctx -> draw());
      oT.register();
   }
}
