package ru.bonfiemod.client.render;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.class_1664;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import ru.bonfiemod.obf.Cg;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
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

public final class PlayerSweepRig {
   private static final float SCALE = 0.9375F;
   private static final Set<String> FIRST_PERSON_CUT = Set.of("right_arm", "right_arm_overlay", "left_arm", "left_arm_overlay");
   private static final class_2960 BROOM_TEXTURE = new class_2960("bonfie", "textures/item/player_broom.png");
   private static final Set<String> BROOM_BONES = Set.of("broom", "bone", "bone2");
   private static final Map<Integer, PlayerSweepRig.Scene> SCENES = new HashMap<>();
   private static final PlayerSweepRig.Renderer RENDERER = new PlayerSweepRig.Renderer();
   private static long nextInstanceId;

   private PlayerSweepRig() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (client.field_1687 == null) {
            SCENES.clear();
         } else {
            SCENES.values().removeIf(scene -> !sweeping(scene.player, client));

            for (class_742 var2 : client.field_1687.method_18456()) {
               if (sweeping(var2, client) && !SCENES.containsKey(var2.method_5628())) {
                  SCENES.put(var2.method_5628(), new PlayerSweepRig.Scene(var2));
               }
            }
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register(PlayerSweepRig::render);
   }

   private static boolean sweeping(class_742 player, class_310 client) {
      return client.field_1687 == player.method_37908()
         && player.method_5805()
         && !player.method_31481()
         && player.method_6115()
         && player.method_6030().method_7909() instanceof Cg
         && !player.method_5765()
         && !player.method_6113()
         && !player.method_7325();
   }

   public static boolean hidesPlayer(class_742 player) {
      PlayerSweepRig.Scene var1 = SCENES.get(player.method_5628());
      return var1 != null && sweeping(player, class_310.method_1551());
   }

   private static void render(WorldRenderContext context) {
      if (context.consumers() != null && !SCENES.isEmpty()) {
         class_310 var1 = class_310.method_1551();
         float var2 = context.tickDelta();

         for (PlayerSweepRig.Scene var4 : SCENES.values()) {
            class_742 var5 = var4.player;
            if (sweeping(var5, var1) && !var5.method_5756(var1.field_1724)) {
               class_243 var6 = var5.method_30950(var2).method_1020(context.camera().method_19326());
               float var7 = class_3532.method_17821(var2, var5.field_6220, var5.field_6283);
               int var8 = var1.method_1561().method_23839(var5, var2);
               class_4587 var9 = context.matrixStack();
               var9.method_22903();
               var9.method_22904(var6.field_1352, var6.field_1351, var6.field_1350);
               var9.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var7));
               var9.method_22905(0.9375F, 0.9375F, 0.9375F);
               var4.delta = var2;
               RENDERER.firstPerson = var5 == var1.field_1724 && var1.field_1690.method_31044().method_31034();

               for (boolean var13 : new boolean[]{false, true}) {
                  RENDERER.broomPass = var13;
                  class_1921 var14 = class_1921.method_23578(var13 ? BROOM_TEXTURE : var5.method_3117());
                  RENDERER.render(var9, var4, context.consumers(), var14, context.consumers().getBuffer(var14), var8);
               }

               RENDERER.broomPass = false;
               var9.method_22909();
            }
         }
      }
   }

   private static final class Model extends GeoModel<PlayerSweepRig.Scene> {
      public class_2960 getModelResource(PlayerSweepRig.Scene scene) {
         return new class_2960("bonfie", "geo/player_sweep" + ("slim".equals(scene.player.method_3121()) ? "_slim" : "") + ".geo.json");
      }

      public class_2960 getTextureResource(PlayerSweepRig.Scene scene) {
         return scene.player.method_3117();
      }

      public class_2960 getAnimationResource(PlayerSweepRig.Scene scene) {
         return new class_2960("bonfie", "animations/player_sweep.animation.json");
      }

      public void setCustomAnimations(PlayerSweepRig.Scene scene, long instanceId, AnimationState<PlayerSweepRig.Scene> state) {
         class_310 var5 = class_310.method_1551();
         class_742 var6 = scene.player;
         float var7 = scene.delta;
         boolean var8 = var6 == var5.field_1724 && var5.field_1690.method_31044().method_31034();
         float var9 = class_3532.method_17821(var7, var6.field_6220, var6.field_6283);
         float var10 = class_3532.method_17821(var7, var6.field_6259, var6.field_6241);
         float var11 = class_3532.method_16439(var7, var6.field_6004, var6.method_36455());
         LapPlayerRig.showWholeBody(this);
         CoreGeoBone var12 = this.getAnimationProcessor().getBone("head2");
         var12.setHidden(var8);
         var12.setRotY(class_3532.method_15393(var10 - var9) * (float) (Math.PI / 180.0));
         var12.setRotX(-var11 * (float) (Math.PI / 180.0));
         float var13 = var6.field_42108.method_48572(var7);
         float var14 = Math.min(1.0F, var6.field_42108.method_48570(var7));
         float var15 = class_3532.method_15362(var13 * 0.6662F) * 1.4F * var14;
         this.getAnimationProcessor().getBone("right_leg").setRotX(-var15);
         this.getAnimationProcessor().getBone("left_leg").setRotX(var15);

         for (class_1664 var19 : class_1664.values()) {
            String var20 = switch (var19) {
               case field_7563 -> "head2_overlay";
               case field_7564 -> "torso_overlay";
               case field_7570 -> "right_arm_overlay";
               case field_7568 -> "left_arm_overlay";
               case field_7565 -> "right_leg_overlay";
               case field_7566 -> "left_leg_overlay";
               default -> null;
            };
            if (var20 != null) {
               this.getAnimationProcessor().getBone(var20).setHidden(!var6.method_7348(var19) || var19 == class_1664.field_7563 && var8);
            }
         }

         this.getAnimationProcessor().getBone("group3_overlay").setHidden(!var6.method_7348(class_1664.field_7570));
         this.getAnimationProcessor().getBone("group4_overlay").setHidden(!var6.method_7348(class_1664.field_7568));
         this.getAnimationProcessor().getBone("group2_overlay").setHidden(!var6.method_7348(class_1664.field_7565));
         this.getAnimationProcessor().getBone("group_overlay").setHidden(!var6.method_7348(class_1664.field_7566));
      }
   }

   private static final class Renderer extends GeoObjectRenderer<PlayerSweepRig.Scene> {
      boolean broomPass;
      boolean firstPerson;

      Renderer() {
         super(new PlayerSweepRig.Model());
      }

      public long getInstanceId(PlayerSweepRig.Scene scene) {
         return scene.instanceId;
      }

      public void preRender(
         class_4587 matrices,
         PlayerSweepRig.Scene scene,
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
      }

      public void renderCubesOfBone(class_4587 poses, GeoBone bone, class_4588 buffer, int light, int overlay, float red, float green, float blue, float alpha) {
         if (PlayerSweepRig.BROOM_BONES.contains(bone.getName()) == this.broomPass) {
            if (!this.firstPerson || !PlayerSweepRig.FIRST_PERSON_CUT.contains(bone.getName())) {
               super.renderCubesOfBone(poses, bone, buffer, light, overlay, red, green, blue, alpha);
            }
         }
      }
   }

   static final class Scene implements GeoAnimatable {
      final class_742 player;
      final long instanceId = ++PlayerSweepRig.nextInstanceId;
      final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
      float delta;

      Scene(class_742 player) {
         this.player = playerx;
      }

      public void registerControllers(ControllerRegistrar controllers) {
         controllers.add(
            new AnimationController[]{
               new AnimationController(this, "sweep", 4, state -> state.setAndContinue(RawAnimation.begin().thenLoop("animation.player_sweep.sweep")))
            }
         );
      }

      public AnimatableInstanceCache getAnimatableInstanceCache() {
         return this.cache;
      }

      public double getTick(Object object) {
         return (float)this.player.method_37908().method_8510() + this.delta;
      }
   }
}
