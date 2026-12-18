package ru.bonfiemod.client.render;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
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
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.obf.GT;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.tP;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtils;

public final class LapPlayerRig {
   private static final float SCALE = 0.9375F;
   private static final String FIRST_PERSON_HIDDEN_ARM = "left_arm";
   private static final String[] BODY_BONES = new String[]{"head2", "torso", "right_leg", "left_leg", "right_arm", "left_arm"};
   private static final Map<Integer, LapPlayerRig.Scene> SCENES = new HashMap<>();
   private static final LapPlayerRig.Renderer RENDERER = new LapPlayerRig.Renderer();
   private static long nextInstanceId;

   private static float scale(GirlEntity girl) {
      return tP.thighs(girl) ? 1.0F : 0.9375F;
   }

   public static void showWholeBody(GeoModel<?> model) {
      for (String var4 : BODY_BONES) {
         CoreGeoBone var5 = model.getAnimationProcessor().getBone(var4);
         if (var5 != null) {
            var5.setHidden(false);
            var5.setChildrenHidden(false);
         }
      }
   }

   private LapPlayerRig() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (client.field_1687 == null) {
            SCENES.clear();
         } else {
            SCENES.values().removeIf(scene -> !scene.valid(client));

            for (class_1297 var2 : client.field_1687.method_18112()) {
               if (var2 instanceof GirlEntity var3 && tP.rigShown(var3) && client.field_1687.method_8469(var3.getLapPlayerId()) instanceof class_742 var4) {
                  LapPlayerRig.Scene var6 = SCENES.get(var4.method_5628());
                  if (var6 == null || var6.girl != var3 || !Objects.equals(var6.prepared, GW.preparedLap(var3))) {
                     SCENES.put(var4.method_5628(), var6 = new LapPlayerRig.Scene(var4, var3));
                  }

                  var6.trackLoop();
               }
            }
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register(LapPlayerRig::render);
   }

   public static boolean hidesPlayer(class_742 player) {
      LapPlayerRig.Scene var1 = SCENES.get(player.method_5628());
      return var1 != null && var1.valid(class_310.method_1551());
   }

   public static class_243 firstPersonCamera(class_1297 focused, float delta) {
      class_310 var2 = class_310.method_1551();
      if (focused == var2.field_1724 && var2.field_1690.method_31044().method_31034()) {
         LapPlayerRig.Scene var3 = SCENES.get(var2.field_1724.method_5628());
         if (var3 != null && var3.valid(var2)) {
            float var4 = tP.elapsed(var3.girl, delta);
            String var5 = phaseClip(var3.girl);
            float var6 = tP.blackout(var3.girl) ? var3.thighSeconds(delta) : var4 / 20.0F;
            class_243 var7 = LapEyePath.eye(tP.sceneId(var3.girl), var5, var6);
            class_243 var8 = var7 == null ? var3.eye : sceneToWorld(var3.girl, delta, var7);
            if (var8 == null) {
               return null;
            } else {
               float var10000;
               if (tP.blackout(var3.girl)) {
                  var10000 = 1.0F;
               } else {
                  switch (var3.girl.getLapPhase()) {
                     case 3:
                        var10000 = var4 / 10.0F;
                        break;
                     case 5:
                        var10000 = (tP.upTicks(var3.girl) - var4) / 10.0F;
                        break;
                     default:
                        var10000 = 1.0F;
                  }
               }

               float var9 = var10000;
               var9 = Math.max(0.0F, Math.min(1.0F, var9));
               var9 = var9 * var9 * (3.0F - 2.0F * var9);
               class_243 var10 = var2.field_1724.method_5836(delta);
               return var10.method_1019(var8.method_1020(var10).method_1021(var9));
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   static String phaseClip(GirlEntity girl) {
      if (tP.thighs(girl)) {
         return "thighs_" + thighClip(girl);
      } else if (tP.squish(girl)) {
         return "squish_" + squishClip(girl);
      } else {
         String var1 = tP.kindName(girl.getLapKind());
         if (var1 == null) {
            return switch (girl.getLapPhase()) {
               case 3 -> "lie";
               case 5 -> "rise";
               default -> "rest";
            };
         } else {
            return var1 + "_" + switch (girl.getLapPhase()) {
               case 3 -> "down";
               case 5 -> "up";
               default -> tP.hisStroke(girl, 0.0F) ? "stroke_" + tP.strokeSpotName(girl) : "rest";
            };
         }
      }
   }

   static String thighClip(GirlEntity girl) {
      if (girl.getLapPhase() != 4) {
         return "loop";
      } else if (tP.hisStroke(girl, 0.0F)) {
         return "pet";
      } else {
         String var1 = tP.actName(girl.getLapKind(), tP.moment(girl, 0.0F));
         return var1 != null ? var1 : "loop";
      }
   }

   static String squishClip(GirlEntity girl) {
      return girl.getLapPhase() == 4 && tP.hisStroke(girl, 0.0F) ? tP.strokeSpotName(girl) : "loop";
   }

   static String blackoutClip(GirlEntity girl) {
      return tP.thighs(girl) ? thighClip(girl) : squishClip(girl);
   }

   private static class_243 sceneToWorld(GirlEntity girl, float delta, class_243 p) {
      double var3 = Math.toRadians(GW.lapSceneYaw(girl));
      double var5 = p.field_1352 / 16.0;
      double var7 = p.field_1351 / 16.0;
      double var9 = p.field_1350 / 16.0;
      return GW.lapSceneOrigin(girl, delta).method_1031(var5 * Math.cos(var3) + var9 * Math.sin(var3), var7, var5 * Math.sin(var3) - var9 * Math.cos(var3));
   }

   private static void render(WorldRenderContext context) {
      if (context.consumers() != null) {
         class_310 var1 = class_310.method_1551();

         for (LapPlayerRig.Scene var3 : SCENES.values()) {
            if (var3.valid(var1)) {
               class_243 var4 = GW.lapSceneOrigin(var3.girl, context.tickDelta()).method_1020(context.camera().method_19326());
               class_4587 var5 = context.matrixStack();
               var5.method_22903();
               var5.method_22904(var4.field_1352, var4.field_1351 + 0.01, var4.field_1350);
               var5.method_22907(class_7833.field_40716.rotationDegrees(180.0F - GW.lapSceneYaw(var3.girl)));
               float var6 = scale(var3.girl);
               var5.method_22905(var6, var6, var6);
               class_1921 var7 = class_1921.method_23578(var3.player.method_3117());
               RENDERER.render(
                  var5, var3, context.consumers(), var7, context.consumers().getBuffer(var7), var1.method_1561().method_23839(var3.player, context.tickDelta())
               );
               var5.method_22909();
            }
         }
      }
   }

   private static final class Model extends GeoModel<LapPlayerRig.Scene> {
      public class_2960 getModelResource(LapPlayerRig.Scene scene) {
         return new class_2960("bonfie", "geo/lap_player" + ("slim".equals(scene.player.method_3121()) ? "_slim" : "") + ".geo.json");
      }

      public class_2960 getTextureResource(LapPlayerRig.Scene scene) {
         return scene.player.method_3117();
      }

      public class_2960 getAnimationResource(LapPlayerRig.Scene scene) {
         if (tP.thighs(scene.girl)) {
            return new class_2960("bonfie", "animations/thigh_player.animation.json");
         } else {
            return tP.squish(scene.girl)
               ? new class_2960("bonfie", "animations/squish_player.animation.json")
               : new class_2960(
                  "bonfie", tP.kindName(scene.girl.getLapKind()) == null ? "animations/lap_player.animation.json" : "animations/sit_player.animation.json"
               );
         }
      }

      public void setCustomAnimations(LapPlayerRig.Scene scene, long instanceId, AnimationState<LapPlayerRig.Scene> state) {
         class_310 var5 = class_310.method_1551();
         boolean var6 = scene.player == var5.field_1724 && var5.field_1690.method_31044().method_31034();
         boolean var7 = var6 && tP.squish(scene.girl);
         LapPlayerRig.showWholeBody(this);
         this.getAnimationProcessor().getBone("head2").setHidden(var6);
         CoreGeoBone var8 = this.getAnimationProcessor().getBone("torso");
         var8.setHidden(var7);
         var8.setChildrenHidden(false);

         for (String var12 : new String[]{"right_leg", "left_leg"}) {
            CoreGeoBone var13 = this.getAnimationProcessor().getBone(var12);
            var13.setHidden(var7);
            var13.setChildrenHidden(var7);
         }

         for (class_1664 var18 : class_1664.values()) {
            String var19 = switch (var18) {
               case field_7563 -> "head2_overlay";
               case field_7564 -> "torso_overlay";
               case field_7570 -> "right_arm_overlay";
               case field_7568 -> "left_arm_overlay";
               case field_7565 -> "right_leg_overlay";
               case field_7566 -> "left_leg_overlay";
               default -> null;
            };
            if (var19 != null) {
               this.getAnimationProcessor()
                  .getBone(var19)
                  .setHidden(!scene.player.method_7348(var18) || var18 == class_1664.field_7563 && var6 || var18 == class_1664.field_7564 && var7);
            }
         }

         this.getAnimationProcessor().getBone("group3_overlay").setHidden(!scene.player.method_7348(class_1664.field_7570));
         this.getAnimationProcessor().getBone("group4_overlay").setHidden(!scene.player.method_7348(class_1664.field_7568));
         this.getAnimationProcessor().getBone("group2_overlay").setHidden(!scene.player.method_7348(class_1664.field_7565));
         this.getAnimationProcessor().getBone("group_overlay").setHidden(!scene.player.method_7348(class_1664.field_7566));
         if (var6 && tP.ownSit(scene.girl) && scene.girl.getLapKind() == 3) {
            CoreGeoBone var15 = this.getAnimationProcessor().getBone("left_arm");
            var15.setHidden(true);
            var15.setChildrenHidden(true);
         }
      }
   }

   private static final class Renderer extends GeoObjectRenderer<LapPlayerRig.Scene> {
      private class_243 origin = class_243.field_1353;

      Renderer() {
         super(new LapPlayerRig.Model());
      }

      public long getInstanceId(LapPlayerRig.Scene scene) {
         return scene.instanceId;
      }

      public void preRender(
         class_4587 matrices,
         LapPlayerRig.Scene scene,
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
         this.origin = GW.lapSceneOrigin(scene.girl, delta);
      }

      public void renderRecursively(
         class_4587 matrices,
         LapPlayerRig.Scene scene,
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
            Matrix4f var15 = RenderUtils.invertAndMultiplyMatrices(matrices.method_23760().method_23761(), this.objectRenderTranslations);
            Matrix4f var16 = new Matrix4f()
               .rotationY((float)Math.toRadians(180.0F - GW.lapSceneYaw(scene.girl)))
               .scale(LapPlayerRig.scale(scene.girl))
               .mul(var15);
            Vector3f var17 = var16.transformPosition(
               new Vector3f(bone.getPivotX() / 16.0F, (bone.getPivotY() + 4.5F) / 16.0F, (bone.getPivotZ() - 3.5F) / 16.0F)
            );
            scene.eye = this.origin.method_1031(var17.x, var17.y + 0.01, var17.z);
            matrices.method_22909();
         }

         super.renderRecursively(matrices, scene, bone, layer, consumers, buffer, reRender, delta, light, overlay, red, green, blue, alpha);
      }
   }

   static final class Scene implements GeoAnimatable {
      final class_742 player;
      final GirlEntity girl;
      final GT prepared;
      final long instanceId = ++LapPlayerRig.nextInstanceId;
      final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
      class_243 eye;
      private long loopStart;
      private String lastClip;
      private int lastSquishStroke = -1;

      void trackLoop() {
         if (tP.blackout(this.girl)) {
            String var1 = LapPlayerRig.blackoutClip(this.girl);
            if (!var1.equals(this.lastClip)) {
               if ("loop".equals(var1) && this.lastClip != null) {
                  this.loopStart = this.player.method_37908().method_8510();
               } else if (this.lastClip == null) {
                  this.loopStart = this.girl.getLapStart();
               }

               this.lastClip = var1;
            }
         }
      }

      float thighSeconds(float delta) {
         long var2 = this.player.method_37908().method_8510();
         String var6 = this.lastClip == null ? "loop" : this.lastClip;

         long var4 = switch (var6) {
            case "pet", "face", "ear" -> this.girl.getLapStroke();
            case "light", "strong" -> this.girl.getLapMomentStart();
            default -> this.loopStart;
         };
         return Math.max(0.0F, (float)(var2 - var4) + delta) / 20.0F;
      }

      Scene(class_742 player, GirlEntity girl) {
         this.player = playerx;
         this.girl = girlx;
         this.prepared = GW.preparedLap(girlx);
      }

      boolean valid(class_310 client) {
         return client.field_1687 == this.player.method_37908()
            && this.player.method_5805()
            && !this.player.method_31481()
            && this.girl.method_5805()
            && !this.girl.method_31481()
            && tP.rigShown(this.girl)
            && this.girl.getLapPlayerId() == this.player.method_5628()
            && Objects.equals(this.prepared, GW.preparedLap(this.girl));
      }

      public void registerControllers(ControllerRegistrar controllers) {
         controllers.add(new AnimationController[]{new AnimationController(this, "lap", 6, state -> {
            int var2 = tP.squish(this.girl) && this.girl.getLapPhase() == 4 && tP.hisStroke(this.girl, 0.0F) ? this.girl.getLapStroke() : -1;
            if (var2 >= 0 && var2 != this.lastSquishStroke) {
               state.getController().forceAnimationReset();
            }

            this.lastSquishStroke = var2;
            state.getController().transitionLength(tP.squish(this.girl) ? (this.girl.getLapStroke() < 0 ? 4 : 0) : 6);
            byte var3 = this.girl.getLapPhase();
            if (var3 != 3 && var3 != 4 && var3 != 5) {
               return PlayState.STOP;
            } else if (tP.blackout(this.girl)) {
               String var7 = LapPlayerRig.blackoutClip(this.girl);
               String var8 = (tP.thighs(this.girl) ? "animation.thigh_player." : "animation.squish_player.") + var7 + "_" + this.girl.rigId();
               return state.setAndContinue("loop".equals(var7) ? RawAnimation.begin().thenLoop(var8) : RawAnimation.begin().thenPlayAndHold(var8));
            } else {
               String var4 = LapPlayerRig.phaseClip(this.girl);
               String var5 = tP.kindName(this.girl.getLapKind()) == null ? "lap_player" : "sit_player";
               String var6 = "animation." + var5 + "." + var4 + "_" + tP.sceneId(this.girl);
               return state.setAndContinue(var3 == 4 ? RawAnimation.begin().thenLoop(var6) : RawAnimation.begin().thenPlayAndHold(var6));
            }
         })});
      }

      public AnimatableInstanceCache getAnimatableInstanceCache() {
         return this.cache;
      }

      public double getTick(Object object) {
         return this.player.method_37908().method_8510();
      }
   }
}
