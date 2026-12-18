package ru.bonfiemod.client.render;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1664;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5498;
import net.minecraft.class_638;
import net.minecraft.class_742;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.obf.FX;
import ru.bonfiemod.obf.Gf;
import ru.bonfiemod.obf.Gg;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gm;
import ru.bonfiemod.obf.Gn;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtils;

public final class AuthoredRestPlayer {
   static final Map<Integer, AuthoredRestPlayer.Scene> SCENES = new HashMap<>();
   static final AuthoredRestPlayer.Renderer RENDERER = new AuthoredRestPlayer.Renderer();
   static long instanceId;
   static AuthoredRestPlayer.CameraReturn cameraReturn;

   AuthoredRestPlayer() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK
         .register(
            (EndTick)client -> {
               if (client.field_1687 == null) {
                  SCENES.clear();
                  cameraReturn = null;
               } else {
                  SCENES.values()
                     .removeIf(
                        scene -> {
                           if (scene.refresh(client)) {
                              return false;
                           } else {
                              if (scene.player == client.field_1724 && scene.world == client.field_1687 && scene.player.method_5805()) {
                                 class_4184 var2x = client.field_1773.method_19418();
                                 cameraReturn = new AuthoredRestPlayer.CameraReturn(
                                    scene.world,
                                    scene.player,
                                    var2x.method_19326(),
                                    var2x.method_19330(),
                                    var2x.method_19329(),
                                    scene.player.method_36454(),
                                    scene.player.method_36455(),
                                    System.nanoTime()
                                 );
                              }

                              return true;
                           }
                        }
                     );

                  for (class_1297 var2 : client.field_1687.method_18112()) {
                     if (var2 instanceof GirlEntity var3) {
                        Gm var4 = Gn.snapshot(var3);
                        if (var4 != null && Gn.rigShown(var3) && client.field_1687.method_8469(var4.playerId()) instanceof class_742 var5) {
                           AuthoredRestPlayer.Scene var8 = SCENES.get(var5.method_5628());
                           if (var8 != null && var8.state.nonce() == var4.nonce()) {
                              var8.state = var4;
                           } else {
                              SCENES.put(var5.method_5628(), new AuthoredRestPlayer.Scene(client.field_1687, var5, var3, var4));
                              if (var5 == client.field_1724) {
                                 cameraReturn = null;
                              }
                           }

                           AuthoredRestPlayer.Scene var7 = SCENES.get(var5.method_5628());
                           if (var4.phase() == 4) {
                              var7.releaseView();
                           }
                        }
                     }
                  }
               }
            }
         );
      WorldRenderEvents.AFTER_ENTITIES.register(AuthoredRestPlayer::render);
   }

   public static boolean hidesPlayer(class_742 player) {
      AuthoredRestPlayer.Scene var1 = SCENES.get(player.method_5628());
      return var1 != null && var1.refresh(class_310.method_1551());
   }

   static AuthoredRestPlayer.Scene localScene() {
      class_310 var0 = class_310.method_1551();
      AuthoredRestPlayer.Scene var1 = var0.field_1724 == null ? null : SCENES.get(var0.field_1724.method_5628());
      return var1 != null && var1.refresh(var0) ? var1 : null;
   }

   static boolean beginGirlGeometry(GirlEntity girl) {
      AuthoredRestPlayer.Scene var1 = localScene();
      if (var1 != null && var1.girl == girl) {
         var1.girlBounds.clear();
         return true;
      } else {
         return false;
      }
   }

   static void captureGirlCube(GirlEntity girl, Matrix4f transform, GeoCube cube, float delta) {
      AuthoredRestPlayer.Scene var4 = localScene();
      if (var4 != null && var4.girl == girl) {
         ContactCameraGeometry.Obstacle var5 = ContactCameraGeometry.bounds(new Matrix4f().scale(girl.modelScale()).mul(transform), cube, var4.state.origin());
         if (var5 != null) {
            var4.girlBounds.add(var5);
         }
      }
   }

   public static boolean rotateView(double horizontal, double vertical) {
      class_310 var4 = class_310.method_1551();
      AuthoredRestPlayer.Scene var5 = localScene();
      if (var5 != null && var4.field_1755 == null && var5.state.phase() != 4) {
         var5.viewYaw = class_3532.method_15393(var5.viewYaw + (float)horizontal * 0.15F);
         float var6 = var4.field_1690.method_31044() == class_5498.field_26666 ? -1.0F : 1.0F;
         float var7 = var4.field_1773.method_19418().method_19329() * var6;
         var5.viewPitch = var5.viewPitch + (class_3532.method_15363(var7 + (float)vertical * 0.15F, -90.0F, 90.0F) - var7);
         return true;
      } else {
         return false;
      }
   }

   public static AuthoredRestPlayer.CameraPose firstPersonCamera(class_1297 focused, float delta) {
      class_310 var2 = class_310.method_1551();
      AuthoredRestPlayer.Scene var3 = localScene();
      if (focused != var2.field_1724 || !var2.field_1690.method_31044().method_31034()) {
         return null;
      } else if (var3 == null) {
         return returnCamera(var2, delta);
      } else if (var3.eye == null) {
         return new AuthoredRestPlayer.CameraPose(var3.entryEye, var3.entryYaw, var3.entryPitch);
      } else {
         float var4 = (float)Math.toDegrees(Math.atan2(var3.back.field_1352, -var3.back.field_1350));
         float var5 = (float)Math.toDegrees(Math.atan2(var3.back.field_1351, Math.hypot(var3.back.field_1352, var3.back.field_1350)));
         float var6 = var4 + class_3532.method_15393(var3.player.method_36454() - var3.baseYaw + var3.viewYaw) * (1.0F - var3.exitTurn(delta));
         float var7 = class_3532.method_15363(var5 + var3.player.method_36455() - var3.basePitch + var3.viewPitch, -90.0F, 90.0F);
         double var8 = Gn.poseElapsed(var3.state, (double)var3.world.method_8510() + delta);
         double var10 = 1.0;
         if (var3.state.phase() == 1) {
            var10 = smooth(Math.min(1.0, var8 / 10.0));
         }

         if (var3.state.phase() == 4) {
            int var12 = Gg.of(var3.state.kind()).ticks("exit");
            var10 = smooth(Math.min(1.0, Math.max(0.0, (var12 - var8) / 12.0)));
         }

         class_243 var29 = var3.state.phase() == 1 ? var3.entryEye : var3.player.method_5836(delta);
         float var13 = var3.state.phase() == 1 ? var3.entryYaw : var3.player.method_36454();
         float var14 = var3.state.phase() == 1 ? var3.entryPitch : var3.player.method_36455();
         var6 = class_3532.method_17821((float)var10, var13, var6);
         var7 = class_3532.method_16439((float)var10, var14, var7);
         class_243 var15 = var29.method_35590(var3.eye, var10);
         class_243 var16 = class_243.method_1030(var7, var6).method_1021(-1.0);
         double var17 = (double)var2.method_22683().method_4489() / Math.max(1, var2.method_22683().method_4506());
         double var19 = ContactCameraGeometry.clearance((Integer)var2.field_1690.method_41808().method_41753(), var17);
         double var21 = ContactCameraGeometry.retreat(var15, var16, var3.girlBounds, 0.0, var19);
         var21 = ContactCameraGeometry.retreat(var15, var16, var3.playerBounds, var21, var19);
         long var23 = System.nanoTime();
         double var25 = var3.cameraAt == 0L ? 0.0 : Math.min(0.1, (var23 - var3.cameraAt) / 1.0E9);
         var3.cameraAt = var23;
         var3.retreat = Math.max(var21, var3.retreat - var25 * 1.5);
         return new AuthoredRestPlayer.CameraPose(var15.method_1019(var16.method_1021(var3.retreat * var10)), var6, var7);
      }
   }

   static AuthoredRestPlayer.CameraPose returnCamera(class_310 client, float delta) {
      AuthoredRestPlayer.CameraReturn var2 = cameraReturn;
      if (var2 != null && var2.world == client.field_1687 && var2.player == client.field_1724) {
         double var3 = (System.nanoTime() - var2.started) / 2.5E8;
         if (var3 >= 1.0) {
            cameraReturn = null;
            return null;
         } else {
            float var5 = (float)smooth(class_3532.method_15350(var3, 0.0, 1.0));
            float var6 = var2.yaw + class_3532.method_15393(client.field_1724.method_36454() - var2.playerYaw);
            float var7 = var2.pitch + client.field_1724.method_36455() - var2.playerPitch;
            return new AuthoredRestPlayer.CameraPose(
               var2.eye.method_35590(client.field_1724.method_5836(delta), var5),
               class_3532.method_17821(var5, var6, client.field_1724.method_36454()),
               class_3532.method_16439(var5, var7, client.field_1724.method_36455())
            );
         }
      } else {
         return null;
      }
   }

   static double smooth(double value) {
      return value * value * (3.0 - 2.0 * value);
   }

   public static AuthoredRestPlayer.ThirdPersonView thirdPersonView(class_1297 focused, float delta, class_243 vanillaCentre) {
      AuthoredRestPlayer.Scene var3 = localScene();
      if (var3 != null && focused == var3.player && var3.rig.bounds() != null) {
         double[] var4 = var3.rig.bounds();
         class_243 var5 = Gn.toWorld(var3.state.origin(), var3.state.yaw(), var3.rig.restCentre());
         double var6 = var3.contactWeight(delta);
         return new AuthoredRestPlayer.ThirdPersonView(
            vanillaCentre.method_35590(var5, var6),
            4.0 - 1.8 * var6,
            var3.player.method_36454() + var3.viewYaw,
            class_3532.method_15363(var3.player.method_36455() + var3.viewPitch, -90.0F, 90.0F)
         );
      } else {
         return null;
      }
   }

   static void render(WorldRenderContext context) {
      if (context.consumers() != null) {
         class_310 var1 = class_310.method_1551();

         for (AuthoredRestPlayer.Scene var3 : SCENES.values()) {
            if (var3.refresh(var1)) {
               class_243 var4 = var3.state.origin().method_1020(context.camera().method_19326());
               class_4587 var5 = context.matrixStack();
               var5.method_22903();
               var5.method_22904(var4.field_1352, var4.field_1351 + 0.01, var4.field_1350);
               var3.framePartialTick = context.tickDelta();
               var3.renderRoot = var3.modelTransform(context.tickDelta());
               var5.method_23760().method_23761().mul(var3.renderRoot);
               var5.method_23760().method_23762().mul(new Matrix3f(var3.renderRoot).scale(1.0F / var3.meshScale(context.tickDelta())));
               class_1921 var6 = class_1921.method_23578(var3.player.method_3117());
               RENDERER.render(
                  var5, var3, context.consumers(), var6, context.consumers().getBuffer(var6), var1.method_1561().method_23839(var3.girl, context.tickDelta())
               );
               var5.method_22909();
            }
         }
      }
   }

   public static class CameraPose {
      public final class_243 position;
      public final float yaw;
      public final float pitch;
      public CameraPose(class_243 position, float yaw, float pitch) { this.position = position; this.yaw = yaw; this.pitch = pitch; }
      public class_243 position() { return this.position; }
      public float yaw() { return this.yaw; }
      public float pitch() { return this.pitch; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof CameraPose)) return false; CameraPose o = (CameraPose) other; return java.util.Objects.equals(position, o.position) && yaw == o.yaw && pitch == o.pitch; }
      @Override public int hashCode() { return java.util.Objects.hash(position, yaw, pitch); }
      @Override public String toString() { return "CameraPose[" + "position=" + position + ", " + "yaw=" + yaw + ", " + "pitch=" + pitch + "]"; }

   }

   static class CameraReturn {
      public final class_638 world;
      public final class_742 player;
      public final class_243 eye;
      public final float yaw;
      public final float pitch;
      public final float playerYaw;
      public final float playerPitch;
      public final long started;
      public CameraReturn(class_638 world, class_742 player, class_243 eye, float yaw, float pitch, float playerYaw, float playerPitch, long started) { this.world = world; this.player = player; this.eye = eye; this.yaw = yaw; this.pitch = pitch; this.playerYaw = playerYaw; this.playerPitch = playerPitch; this.started = started; }
      public class_638 world() { return this.world; }
      public class_742 player() { return this.player; }
      public class_243 eye() { return this.eye; }
      public float yaw() { return this.yaw; }
      public float pitch() { return this.pitch; }
      public float playerYaw() { return this.playerYaw; }
      public float playerPitch() { return this.playerPitch; }
      public long started() { return this.started; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof CameraReturn)) return false; CameraReturn o = (CameraReturn) other; return java.util.Objects.equals(world, o.world) && java.util.Objects.equals(player, o.player) && java.util.Objects.equals(eye, o.eye) && yaw == o.yaw && pitch == o.pitch && playerYaw == o.playerYaw && playerPitch == o.playerPitch && started == o.started; }
      @Override public int hashCode() { return java.util.Objects.hash(world, player, eye, yaw, pitch, playerYaw, playerPitch, started); }
      @Override public String toString() { return "CameraReturn[" + "world=" + world + ", " + "player=" + player + ", " + "eye=" + eye + ", " + "yaw=" + yaw + ", " + "pitch=" + pitch + ", " + "playerYaw=" + playerYaw + ", " + "playerPitch=" + playerPitch + ", " + "started=" + started + "]"; }

   }

   static final class Model extends GeoModel<AuthoredRestPlayer.Scene> {
      public class_2960 getModelResource(AuthoredRestPlayer.Scene scene) {
         return new class_2960("bonfie", "geo/" + ("slim".equals(scene.player.method_3121()) ? scene.rig.playerGeoSlim() : scene.rig.playerGeo()) + ".geo.json");
      }

      public class_2960 getTextureResource(AuthoredRestPlayer.Scene scene) {
         return scene.player.method_3117();
      }

      public class_2960 getAnimationResource(AuthoredRestPlayer.Scene scene) {
         return new class_2960("bonfie", "animations/" + scene.rig.playerAnimation() + ".animation.json");
      }

      public void setCustomAnimations(AuthoredRestPlayer.Scene scene, long id, AnimationState<AuthoredRestPlayer.Scene> state) {
         boolean var5 = scene.player == class_310.method_1551().field_1724 && class_310.method_1551().field_1690.method_31044().method_31034();
         this.getBone(scene.rig.eyeBone()).ifPresent(bone -> bone.setHidden(var5));
         String[] var6 = new String[]{
            "head2_overlay",
            "torso_overlay",
            "right_arm_overlay",
            "left_arm_overlay",
            "right_leg_overlay",
            "left_leg_overlay",
            "group3_overlay",
            "group4_overlay",
            "group2_overlay",
            "group_overlay"
         };
         class_1664[] var7 = new class_1664[]{
            class_1664.field_7563,
            class_1664.field_7564,
            class_1664.field_7570,
            class_1664.field_7568,
            class_1664.field_7565,
            class_1664.field_7566,
            class_1664.field_7570,
            class_1664.field_7568,
            class_1664.field_7565,
            class_1664.field_7566
         };

         for (int var8 = 0; var8 < var6.length; var8++) {
            boolean var9 = !scene.player.method_7348(var7[var8]) || var5 && var7[var8] == class_1664.field_7563;
            this.getBone(var6[var8]).ifPresent(bone -> bone.setHidden(var9));
         }
      }
   }

   static final class Renderer extends GeoObjectRenderer<AuthoredRestPlayer.Scene> {
      boolean captureCube;

      Renderer() {
         super(new AuthoredRestPlayer.Model());
      }

      public long getInstanceId(AuthoredRestPlayer.Scene scene) {
         return scene.id;
      }

      public void preRender(
         class_4587 matrices,
         AuthoredRestPlayer.Scene scene,
         BakedGeoModel model,
         class_4597 consumers,
         class_4588 buffer,
         boolean rerender,
         float delta,
         int light,
         int overlay,
         float red,
         float green,
         float blue,
         float alpha
      ) {
         this.objectRenderTranslations = new Matrix4f(matrices.method_23760().method_23761());
         if (!rerender) {
            scene.playerBounds.clear();
         }
      }

      public void renderRecursively(
         class_4587 matrices,
         AuthoredRestPlayer.Scene scene,
         GeoBone bone,
         class_1921 layer,
         class_4597 consumers,
         class_4588 buffer,
         boolean rerender,
         float delta,
         int light,
         int overlay,
         float red,
         float green,
         float blue,
         float alpha
      ) {
         if (!rerender && scene.player == class_310.method_1551().field_1724 && scene.rig.eyeBone().equals(bone.getName())) {
            matrices.method_22903();
            RenderUtils.prepMatrixForBone(matrices, bone);
            Matrix4f var15 = this.worldTransform(matrices, scene);
            class_243 var16 = scene.rig.eyeOffset();
            Vector3f var17 = var15.transformPosition(
               new Vector3f(
                  (float)(bone.getPivotX() - var16.field_1352) / 16.0F,
                  (float)(bone.getPivotY() + var16.field_1351) / 16.0F,
                  (float)(bone.getPivotZ() + var16.field_1350) / 16.0F
               )
            );
            Vector3f var18 = var15.transformDirection(new Vector3f(0.0F, 0.0F, 1.0F)).normalize();
            scene.eye = scene.state.origin().method_1031(var17.x, var17.y + 0.01, var17.z);
            scene.back = new class_243(var18.x, var18.y, var18.z);
            matrices.method_22909();
         }

         boolean var19 = this.captureCube;
         this.captureCube = !bone.getName().startsWith(scene.rig.eyeBone());
         super.renderRecursively(matrices, scene, bone, layer, consumers, buffer, rerender, delta, light, overlay, red, green, blue, alpha);
         this.captureCube = var19;
      }

      Matrix4f worldTransform(class_4587 matrices, AuthoredRestPlayer.Scene scene) {
         Matrix4f var3 = RenderUtils.invertAndMultiplyMatrices(matrices.method_23760().method_23761(), this.objectRenderTranslations);
         return new Matrix4f(scene.renderRoot).mul(var3);
      }

      public void renderCube(class_4587 matrices, GeoCube cube, class_4588 buffer, int light, int overlay, float red, float green, float blue, float alpha) {
         super.renderCube(matrices, cube, buffer, light, overlay, red, green, blue, alpha);
         AuthoredRestPlayer.Scene var10 = (AuthoredRestPlayer.Scene)this.getAnimatable();
         if (this.captureCube && var10.player == class_310.method_1551().field_1724) {
            ContactCameraGeometry.Obstacle var11 = ContactCameraGeometry.bounds(
               this.worldTransform(matrices, var10), cube, var10.state.origin().method_1031(0.0, 0.01, 0.0)
            );
            if (var11 != null) {
               var10.playerBounds.add(var11);
            }
         }
      }
   }

   static final class Scene implements GeoAnimatable {
      final class_638 world;
      final class_742 player;
      final GirlEntity girl;
      final Gf rig;
      final class_243 entryEye;
      final float entryYaw;
      final float entryPitch;
      final float baseYaw;
      final float basePitch;
      Gm state;
      final long id = ++AuthoredRestPlayer.instanceId;
      final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
      final List<ContactCameraGeometry.Obstacle> girlBounds = new ArrayList<>();
      final List<ContactCameraGeometry.Obstacle> playerBounds = new ArrayList<>();
      class_243 eye;
      class_243 back;
      Matrix4f renderRoot = new Matrix4f();
      double retreat;
      long cameraAt;
      long animationAt = Long.MIN_VALUE;
      float framePartialTick;
      float viewYaw;
      float viewPitch;
      boolean viewReleased;

      Scene(class_638 world, class_742 player, GirlEntity girl, Gm state) {
         AuthoredContactPlayer.stop(player.method_5628());
         this.world = world;
         this.player = player;
         this.girl = girl;
         this.state = state;
         this.rig = Gg.rig(state.kind(), state.rig());
         class_4184 var5 = class_310.method_1551().field_1773.method_19418();
         this.entryEye = player == class_310.method_1551().field_1724 ? var5.method_19326() : player.method_33571();
         this.entryYaw = var5.method_19330();
         this.entryPitch = var5.method_19329();
         this.baseYaw = player.method_36454();
         this.basePitch = player.method_36455();
      }

      boolean refresh(class_310 client) {
         Gm var2 = Gn.snapshot(this.girl);
         boolean var3 = client.field_1687 == this.world
            && !this.player.method_31481()
            && !this.girl.method_31481()
            && this.player.method_5805()
            && this.girl.method_5805()
            && Gn.rigShown(this.girl)
            && var2 != null
            && var2.nonce() == this.state.nonce()
            && var2.playerId() == this.player.method_5628();
         if (var3) {
            this.state = var2;
            if (this.state.phase() == 4) {
               this.releaseView();
            }
         }

         return var3;
      }

      void releaseView() {
         if (!this.viewReleased && this.player == class_310.method_1551().field_1724) {
            this.viewReleased = true;
            this.player.method_36456(this.player.method_36454() + this.viewYaw);
            this.player.field_5982 = this.player.method_36454();
            this.player.method_36457(class_3532.method_15363(this.player.method_36455() + this.viewPitch, -90.0F, 90.0F));
            this.player.field_6004 = this.player.method_36455();
            this.viewYaw = this.viewPitch = 0.0F;
         }
      }

      float exitTurn(float delta) {
         if (this.state.phase() != 4) {
            return 0.0F;
         } else {
            int var2 = Gg.of(this.state.kind()).ticks("exit");
            double var3 = Gn.poseElapsed(this.state, (double)this.world.method_8510() + delta);
            return (float)AuthoredRestPlayer.smooth(class_3532.method_15350((var3 - var2 + 12.0) / 12.0, 0.0, 1.0));
         }
      }

      double contactWeight(float delta) {
         double var2 = 1.0;
         double var4 = Gn.poseElapsed(this.state, (double)this.world.method_8510() + delta);
         if (this.state.phase() == 1) {
            var2 = AuthoredRestPlayer.smooth(class_3532.method_15350(var4 / 12.0, 0.0, 1.0));
         } else if (this.state.phase() == 4) {
            int var6 = Gg.of(this.state.kind()).ticks("exit");
            var2 = AuthoredRestPlayer.smooth(class_3532.method_15350((var6 - var4) / 12.0, 0.0, 1.0));
         }

         return var2;
      }

      float meshScale(float delta) {
         return (float)(0.9375 + 0.0625 * this.contactWeight(delta));
      }

      Matrix4f modelTransform(float delta) {
         float var2 = this.state.yaw() + this.rig.standingYaw();
         float var3 = class_3532.method_15393(var2 - this.player.method_36454()) * this.exitTurn(delta);
         if (this.state.phase() == 1) {
            double var4 = Gn.poseElapsed(this.state, (double)this.world.method_8510() + delta);
            var3 = (float)(
               var3 + class_3532.method_15393(var2 - this.entryYaw) * (1.0 - AuthoredRestPlayer.smooth(class_3532.method_15350(var4 / 12.0, 0.0, 1.0)))
            );
         }

         class_243 var6 = Gn.toWorld(class_243.field_1353, this.state.yaw(), this.rig.playerOrigin());
         return new Matrix4f()
            .translate((float)var6.field_1352, (float)var6.field_1351, (float)var6.field_1350)
            .rotateY((float)Math.toRadians(var3))
            .scale(this.meshScale(delta))
            .translate((float)(-var6.field_1352), (float)(-var6.field_1351), (float)(-var6.field_1350))
            .rotateY((float)Math.toRadians(180.0F - this.state.yaw()));
      }

      public void registerControllers(ControllerRegistrar controllers) {
         controllers.add(
            new AnimationController[]{
               new FX<>(
                  this,
                  "pose",
                  0,
                  animation -> {
                     if (this.animationAt != this.state.started()) {
                        this.animationAt = this.state.started();
                        animation.getController().forceAnimationReset();
                     }

                     animation.getController().transitionLength(this.state.interrupted() ? 6 : 0);
                     String var2 = this.rig.playerClips().get(Gg.phaseName(this.state.phase(), this.state.action()));
                     return animation.setAndContinue(
                        this.state.phase() != 2 && this.state.phase() != 3 ? RawAnimation.begin().thenPlayAndHold(var2) : RawAnimation.begin().thenLoop(var2)
                     );
                  },
                  () -> this.girl,
                  () -> this.framePartialTick,
                  () -> this.state
               )
            }
         );
      }

      public AnimatableInstanceCache getAnimatableInstanceCache() {
         return this.cache;
      }

      public double getTick(Object object) {
         return this.world.method_8510();
      }
   }

   public static class ThirdPersonView {
      public final class_243 centre;
      public final double distance;
      public final float yaw;
      public final float pitch;
      public ThirdPersonView(class_243 centre, double distance, float yaw, float pitch) { this.centre = centre; this.distance = distance; this.yaw = yaw; this.pitch = pitch; }
      public class_243 centre() { return this.centre; }
      public double distance() { return this.distance; }
      public float yaw() { return this.yaw; }
      public float pitch() { return this.pitch; }
      @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof ThirdPersonView)) return false; ThirdPersonView o = (ThirdPersonView) other; return java.util.Objects.equals(centre, o.centre) && distance == o.distance && yaw == o.yaw && pitch == o.pitch; }
      @Override public int hashCode() { return java.util.Objects.hash(centre, distance, yaw, pitch); }
      @Override public String toString() { return "ThirdPersonView[" + "centre=" + centre + ", " + "distance=" + distance + ", " + "yaw=" + yaw + ", " + "pitch=" + pitch + "]"; }

   }
}
