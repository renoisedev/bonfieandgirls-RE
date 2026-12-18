package ru.bonfiemod.virtual.fauna.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.class_1299;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_5617.class_5618;
import ru.bonfiemod.obf.IS;
import ru.bonfiemod.obf.IU;
import ru.bonfiemod.obf.IV;
import ru.bonfiemod.obf.IY;
import ru.bonfiemod.obf.Ja;
import ru.bonfiemod.obf.Js;
import ru.bonfiemod.obf.Kv;
import ru.bonfiemod.virtual.fauna.VirtualFauna;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public final class FaunaClient implements ClientModInitializer {
   public void onInitializeClient() {
      for (class_1299<? extends IY> var2 : VirtualFauna.TYPES.values()) {
         register(var2);
      }

      Js.init();
      Kv.init();
   }

   static <T extends IY> void register(class_1299<T> type) {
      EntityRendererRegistry.register(type, FaunaClient.Renderer::new);
   }

   public static final class Model<T extends IY> extends GeoModel<T> {
      public class_2960 getModelResource(T animal) {
         return VirtualFauna.id("geo/fauna/" + animal.kind.id + ".geo.json");
      }

      public class_2960 getTextureResource(T animal) {
         return animal instanceof IV var2
            ? VirtualFauna.id("textures/entity/fauna/virtual_butterfly_" + var2.color() + ".png")
            : VirtualFauna.id("textures/entity/fauna/" + animal.kind.id + ".png");
      }

      public class_2960 getAnimationResource(T animal) {
         return VirtualFauna.id("animations/fauna/" + animal.kind.id + ".animation.json");
      }

      public void setCustomAnimations(T animal, long instanceId, AnimationState<T> state) {
         super.setCustomAnimations(animal, instanceId, state);
         CoreGeoBone var5 = this.getAnimationProcessor().getBone("bank");
         if (var5 != null) {
            var5.setRotZ(
               animal.kind == Ja.VIRTUAL_WOODPECKER && animal.motion() == 10
                  ? 0.0F
                  : (animal instanceof IU var6 ? var6.bank() * (float) (Math.PI / 180.0) : 0.0F)
            );
         }

         if (animal instanceof IS var7) {
            BearAnimator.apply(this, var7, state.getPartialTick());
         }

         if (animal.kind == Ja.PEARL_CRAB || animal.kind == Ja.JADE_BEETLE || animal.kind == Ja.AMBER_BEETLE) {
            ArthropodAnimator.apply(this, animal, state.getPartialTick());
         }

         CreatureAnimator.apply(this, animal, state.getPartialTick());
      }
   }

   public static final class Renderer<T extends IY> extends GeoEntityRenderer<T> {
      public Renderer(class_5618 context) {
         super(context, new FaunaClient.Model());
         this.field_4673 = 0.3F;
         this.addRenderLayer(new FaunaClient.Sheen(this));
      }

      public void method_3936(T animal, float yaw, float partial, class_4587 matrices, class_4597 buffers, int light) {
         this.field_4673 = animal.kind.width * 0.42F;
         if (!animal.method_5767()) {
            super.method_3936(animal, yaw, partial, matrices, buffers, light);
         }
      }
   }

   static final class Sheen<T extends IY> extends GeoRenderLayer<T> {
      Sheen(GeoRenderer<T> renderer) {
         super(renderer);
      }

      public void method_3936(
         class_4587 matrices, T animal, BakedGeoModel model, class_1921 type, class_4597 buffers, class_4588 buffer, float partial, int light, int overlay
      ) {
         if (animal.kind == Ja.SHIMMER_SALMON || animal.kind == Ja.AMBER_BEETLE) {
            float var10 = (animal.field_6012 + partial) * 0.035F + animal.method_5628() * 0.37F;
            float var11 = 0.72F + 0.22F * class_3532.method_15374(var10);
            float var12 = 0.8F + 0.17F * class_3532.method_15374(var10 + 2.1F);
            float var13 = 0.84F + 0.15F * class_3532.method_15374(var10 + 4.2F);
            class_1921 var14 = class_1921.method_42600(VirtualFauna.id("textures/entity/fauna/" + animal.kind.id + "_glow.png"));
            this.getRenderer()
               .reRender(
                  model,
                  matrices,
                  buffers,
                  animal,
                  var14,
                  buffers.getBuffer(var14),
                  partial,
                  15728880,
                  overlay,
                  var11,
                  var12,
                  var13,
                  animal.kind == Ja.AMBER_BEETLE ? 0.72F : 0.48F
               );
         }
      }
   }
}
