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
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.obf.FV;
import ru.bonfiemod.obf.GL;
import ru.bonfiemod.obf.GirlEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtils;

public final class AuthoredContactPlayer {
   private static final Map<Integer, AuthoredContactPlayer.Scene> SCENES = new HashMap<>();
   private static final AuthoredContactPlayer.Renderer RENDERER = new AuthoredContactPlayer.Renderer();
   private static long nextInstanceId;

   private AuthoredContactPlayer() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> SCENES.values().removeIf(scene -> {
         if (scene.valid(client)) {
            return false;
         } else {
            scene.restoreTransition();
            return true;
         }
      }));
      WorldRenderEvents.AFTER_ENTITIES.register(AuthoredContactPlayer::render);
   }

   public static boolean play(class_310 client, int playerId, int girlId, String clip) {
      FV var4 = FV.byClip(clip);
      if (var4 != null
         && client.field_1687 != null
         && client.field_1687.method_8469(playerId) instanceof class_742 var5
         && client.field_1687.method_8469(girlId) instanceof GirlEntity var6) {
         SCENES.put(playerId, new AuthoredContactPlayer.Scene(client.field_1687, var5, var6, var4));
         ((AnimationController)var6.getAnimatableInstanceCache().getManagerForId(var6.method_5628()).getAnimationControllers().get("action"))
            .transitionLength(0);
         return true;
      } else {
         return false;
      }
   }

   public static void stop(int playerId) {
      AuthoredContactPlayer.Scene var1 = SCENES.remove(playerId);
      if (var1 != null) {
         var1.restoreTransition();
      }
   }

   public static boolean hidesPlayer(class_742 player) {
      AuthoredContactPlayer.Scene var1 = SCENES.get(player.method_5628());
      return var1 != null && var1.valid(class_310.method_1551());
   }

   private static AuthoredContactPlayer.Scene localScene() {
      class_310 var0 = class_310.method_1551();
      AuthoredContactPlayer.Scene var1 = var0.field_1724 == null ? null : SCENES.get(var0.field_1724.method_5628());
      return var1 != null && var1.valid(var0) ? var1 : null;
   }

   static boolean beginGirlGeometry(GirlEntity girl) {
      AuthoredContactPlayer.Scene var1 = localScene();
      if (var1 != null && var1.girl == girl) {
         var1.girlBounds.clear();
         return true;
      } else {
         return false;
      }
   }

   static void captureGirlCube(GirlEntity girl, Matrix4f transform, GeoCube cube, float delta) {
      AuthoredContactPlayer.Scene var4 = localScene();
      if (var4 != null && var4.girl == girl) {
         Matrix4f var5 = new Matrix4f().scale(girl.modelScale()).translate(0.0F, girl.bellyLiftBlocks(delta), 0.0F).mul(transform);
         ContactCameraGeometry.Obstacle var6 = ContactCameraGeometry.bounds(var5, cube, girl.method_30950(delta));
         if (var6 != null) {
            var4.girlBounds.add(var6);
         }
      }
   }

   public static class_243 firstPersonCamera(class_1297 focused, float delta) {
      class_310 var2 = class_310.method_1551();
      if (focused == var2.field_1724 && var2.field_1690.method_31044().method_31034()) {
         AuthoredContactPlayer.Scene var3 = localScene();
         if (var3 == null) {
            return null;
         } else {
            class_243 var4;
            class_243 var5;
            if (var3.eye == null) {
               var5 = var3.player.method_5828(delta).method_1021(-1.0).method_1029();
               var4 = var3.player.method_30950(delta).method_1031(0.0, 1.8, 0.0).method_1019(var5.method_1021(0.6));
            } else {
               var4 = var3.eye;
               var5 = var3.back;
            }

            if (var3.definition == FV.KISS) {
               float var6 = (float)(var3.world.method_8510() - var3.started) + delta;
               String var7 = "celestia".equals(var3.girl.girlAssetId()) ? "celestia" : var3.girl.rigId();
               var4 = var4.method_1031(0.0, GL.cameraY(var7, var6), 0.0);
            }

            double var17 = (double)var2.method_22683().method_4489() / Math.max(1, var2.method_22683().method_4506());
            double var8 = ContactCameraGeometry.clearance((Integer)var2.field_1690.method_41808().method_41753(), var17);
            double var10 = ContactCameraGeometry.retreat(var4, var5, var3.girlBounds, 0.0, var8);
            var10 = ContactCameraGeometry.retreat(var4, var5, var3.playerBounds, var10, var8);
            long var12 = System.nanoTime();
            double var14 = var3.cameraFrame == 0L ? 0.0 : Math.min(0.1, (var12 - var3.cameraFrame) / 1.0E9);
            var3.cameraFrame = var12;
            var3.retreat = Math.max(var10, var3.retreat - var14 * 1.5);
            ArrayList var16 = new ArrayList<>(var3.girlBounds);
            var16.addAll(var3.playerBounds);
            var3.retreat = ContactCameraGeometry.retreat(var4, var5, var16, var3.retreat, var8);
            return var4.method_1019(var5.method_1021(var3.retreat));
         }
      } else {
         return null;
      }
   }

   private static void render(WorldRenderContext context) {
      if (context.consumers() != null) {
         class_310 var1 = class_310.method_1551();

         for (AuthoredContactPlayer.Scene var3 : SCENES.values()) {
            if (var3.valid(var1)) {
               if (var3.world.method_8510() - var3.started < var3.definition.ticks()) {
                  var3.origin = var3.girl.method_30950(context.tickDelta());
                  var3.yaw = class_3532.method_17821(context.tickDelta(), var3.girl.field_6220, var3.girl.method_43078());
               }

               class_243 var4 = var3.origin.method_1020(context.camera().method_19326());
               class_4587 var5 = context.matrixStack();
               var5.method_22903();
               var5.method_22904(var4.field_1352, var4.field_1351 + 0.01, var4.field_1350);
               var5.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var3.yaw));
               class_1921 var6 = class_1921.method_23578(var3.player.method_3117());
               RENDERER.render(
                  var5, var3, context.consumers(), var6, context.consumers().getBuffer(var6), var1.method_1561().method_23839(var3.girl, context.tickDelta())
               );
               var5.method_22909();
            }
         }
      }
   }

   private static final class Model extends GeoModel<AuthoredContactPlayer.Scene> {
      public class_2960 getModelResource(AuthoredContactPlayer.Scene scene) {
         return new class_2960(
            "bonfie", "geo/contact_player_" + scene.definition.clip() + ("slim".equals(scene.player.method_3121()) ? "_slim" : "") + ".geo.json"
         );
      }

      public class_2960 getTextureResource(AuthoredContactPlayer.Scene scene) {
         return scene.player.method_3117();
      }

      public class_2960 getAnimationResource(AuthoredContactPlayer.Scene scene) {
         return new class_2960("bonfie", "animations/contact_player_" + scene.definition.clip() + ".animation.json");
      }

      public void setCustomAnimations(AuthoredContactPlayer.Scene scene, long instanceId, AnimationState<AuthoredContactPlayer.Scene> state) {
         class_310 var5 = class_310.method_1551();
         boolean var6 = scene.player == var5.field_1724 && var5.field_1690.method_31044().method_31034();
         CoreGeoBone var7 = this.getAnimationProcessor().getBone("head2");
         var7.setHidden(var6);

         for (class_1664 var11 : class_1664.values()) {
            String var12 = switch (var11) {
               case field_7563 -> "head2_overlay";
               case field_7564 -> "torso_overlay";
               case field_7570 -> "right_arm_overlay";
               case field_7568 -> "left_arm_overlay";
               case field_7565 -> "right_leg_overlay";
               case field_7566 -> "left_leg_overlay";
               default -> null;
            };
            if (var12 != null) {
               this.getAnimationProcessor().getBone(var12).setHidden(!scene.player.method_7348(var11) || var11 == class_1664.field_7563 && var6);
            }
         }

         this.getAnimationProcessor().getBone("group3_overlay").setHidden(!scene.player.method_7348(class_1664.field_7570));
         this.getAnimationProcessor().getBone("group4_overlay").setHidden(!scene.player.method_7348(class_1664.field_7568));
         this.getAnimationProcessor().getBone("group2_overlay").setHidden(!scene.player.method_7348(class_1664.field_7565));
         this.getAnimationProcessor().getBone("group_overlay").setHidden(!scene.player.method_7348(class_1664.field_7566));
      }
   }

   private static final class Renderer extends GeoObjectRenderer<AuthoredContactPlayer.Scene> {
      private boolean captureCube;

      Renderer() {
         super(new AuthoredContactPlayer.Model());
      }

      public long getInstanceId(AuthoredContactPlayer.Scene scene) {
         return scene.instanceId;
      }

      public void preRender(
         class_4587 matrices,
         AuthoredContactPlayer.Scene scene,
         BakedGeoModel model,
         class_4597 consumers,
         class_4588 buffer,
         boolean reRender,
         float delta,
         int light,
         int overlay,
         float red,
         float green,
         float blue,
         float alpha
      ) {
         this.objectRenderTranslations = new Matrix4f(matrices.method_23760().method_23761());
         if (!reRender) {
            scene.playerBounds.clear();
         }
      }

      public void renderRecursively(
         class_4587 matrices,
         AuthoredContactPlayer.Scene scene,
         GeoBone bone,
         class_1921 layer,
         class_4597 consumers,
         class_4588 buffer,
         boolean reRender,
         float delta,
         int light,
         int overlay,
         float red,
         float green,
         float blue,
         float alpha
      ) {
         if (!reRender && scene.player == class_310.method_1551().field_1724 && "head2".equals(bone.getName())) {
            matrices.method_22903();
            RenderUtils.prepMatrixForBone(matrices, bone);
            Matrix4f var15 = this.worldTransform(matrices, scene);
            Vector3f var16 = var15.transformPosition(
               new Vector3f(bone.getPivotX() / 16.0F, (bone.getPivotY() + 4.5F) / 16.0F, (bone.getPivotZ() - 3.5F) / 16.0F)
            );
            Vector3f var17 = var15.transformDirection(new Vector3f(0.0F, 0.0F, 1.0F)).normalize();
            scene.eye = scene.origin.method_1031(var16.x, var16.y + 0.01, var16.z);
            scene.back = new class_243(var17.x, var17.y, var17.z);
            matrices.method_22909();
         }

         boolean var18 = this.captureCube;
         this.captureCube = !bone.getName().startsWith("head2");
         super.renderRecursively(matrices, scene, bone, layer, consumers, buffer, reRender, delta, light, overlay, red, green, blue, alpha);
         this.captureCube = var18;
      }

      private Matrix4f worldTransform(class_4587 matrices, AuthoredContactPlayer.Scene scene) {
         Matrix4f var3 = RenderUtils.invertAndMultiplyMatrices(matrices.method_23760().method_23761(), this.objectRenderTranslations);
         return new Matrix4f().rotationY((float)Math.toRadians(180.0F - scene.yaw)).mul(var3);
      }

      public void renderCube(class_4587 matrices, GeoCube cube, class_4588 buffer, int light, int overlay, float red, float green, float blue, float alpha) {
         AuthoredContactPlayer.Scene var10 = (AuthoredContactPlayer.Scene)this.getAnimatable();
         class_310 var11 = class_310.method_1551();
         if (var10.definition != FV.KISS || var10.player != var11.field_1724 || !var11.field_1690.method_31044().method_31034()) {
            super.renderCube(matrices, cube, buffer, light, overlay, red, green, blue, alpha);
            if (this.captureCube && var10.player == class_310.method_1551().field_1724) {
               ContactCameraGeometry.Obstacle var12 = ContactCameraGeometry.bounds(
                  this.worldTransform(matrices, var10), cube, var10.origin.method_1031(0.0, 0.01, 0.0)
               );
               if (var12 != null) {
                  var10.playerBounds.add(var12);
               }
            }
         }
      }
   }

   private static final class Scene implements GeoAnimatable {
      final class_638 world;
      final class_742 player;
      final GirlEntity girl;
      final FV definition;
      final String animationClip;
      final long started;
      final long instanceId = ++AuthoredContactPlayer.nextInstanceId;
      final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
      class_243 origin;
      float yaw;
      class_243 eye;
      class_243 back;
      final List<ContactCameraGeometry.Obstacle> girlBounds = new ArrayList<>();
      final List<ContactCameraGeometry.Obstacle> playerBounds = new ArrayList<>();
      double retreat;
      long cameraFrame;

      Scene(class_638 world, class_742 player, GirlEntity girl, FV definition) {
         this.world = worldx;
         this.player = playerx;
         this.girl = girlx;
         this.definition = definitionx;
         this.animationClip = definitionx.animationClipFor(girlx);
         this.started = worldx.method_8510();
         this.origin = girlx.method_19538();
         this.yaw = girlx.method_43078();
      }

      boolean valid(class_310 client) {
         long var2 = this.world.method_8510() - this.started;
         return client.field_1687 == this.world
            && this.player.method_5805()
            && this.girl.method_5805()
            && !this.player.method_31481()
            && !this.girl.method_31481()
            && (var2 < 5L || this.girl.inContactSequence());
      }

      void restoreTransition() {
         ((AnimationController)this.girl.getAnimatableInstanceCache().getManagerForId(this.girl.method_5628()).getAnimationControllers().get("action"))
            .transitionLength(5);
      }

      public void registerControllers(ControllerRegistrar controllers) {
         controllers.add(
            new AnimationController[]{
               new AnimationController(
                  this,
                  "clip",
                  0,
                  state -> state.setAndContinue(
                     RawAnimation.begin()
                        .thenPlay("animation.contact_player." + this.animationClip)
                        .thenPlayAndHold("animation.contact_player." + this.animationClip + "_return")
                  )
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
}
