package ru.bonfiemod.obf;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import net.minecraft.class_5617.class_5618;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.bonfiemod.client.render.CompanionGirlRenderer;
import ru.bonfiemod.client.render.PartialTick;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class oG extends GeoEntityRenderer<FT> {
   private static final float EYE_ABOVE_PIVOT = 1.92F;

   public void renderRecursively(
      class_4587 matrices,
      FT entity,
      GeoBone bone,
      class_1921 type,
      class_4597 buffers,
      class_4588 vertices,
      boolean reRender,
      float partialTick,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      if (bone.getParent() == null
         && entity.method_5854() instanceof xY var15
         && FD.isNyx(var15)
         && var15.nyxFlight().active()
         && class_310.method_1551().method_1561().method_3953(var15) instanceof CompanionGirlRenderer var16) {
         GeoModel var26 = var16.getGeoModel();
         BakedGeoModel var18 = var26.getBakedModel(var26.getModelResource(var15));
         BakedGeoModel var19 = this.getGeoModel().getBakedModel(this.getGeoModel().getModelResource(entity));

         try (oC var20 = new oC(var19, var18, var15.modelScale(), 1.24243773, 0.64692224)) {
            super.renderRecursively(matrices, entity, bone, type, buffers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
         }
      } else {
         super.renderRecursively(matrices, entity, bone, type, buffers, vertices, reRender, partialTick, light, overlay, red, green, blue, alpha);
      }
   }

   public void render(FT entity, float entityYaw, float partialTick, class_4587 matrices, class_4597 buffers, int light) {
      if (!isOwnNyxFirstPerson(entity)) {
         super.method_3936(entity, entityYaw, partialTick, matrices, buffers, light);
      } else {
         BakedGeoModel var7 = this.getGeoModel().getBakedModel(this.getGeoModel().getModelResource(entity));

         try (oF var8 = new oF(var7)) {
            super.method_3936(entity, entityYaw, partialTick, matrices, buffers, light);
         }
      }
   }

   private static boolean isOwnFirstPerson(FT entity) {
      class_310 var1 = class_310.method_1551();
      class_1297 var2 = var1.method_1560();
      return var2 != null && entity.method_5854() != null && var2.method_5854() == entity.method_5854() && var1.field_1690.method_31044().method_31034();
   }

   public boolean shouldRender(FT entity, class_4604 frustum, double x, double y, double z) {
      if (isOwnNyxFirstPerson(entity)) {
         return true;
      } else {
         return isOwnFirstPerson(entity) && entity.carrier() == null ? false : super.method_3933(entity, frustum, x, y, z);
      }
   }

   public class_243 getPositionOffset(FT entity, float partialTick) {
      class_243 var3 = super.method_23169(entity, partialTick);
      return entity.method_5854() instanceof xY var4 && FD.isNyx(var4) && !var4.isCarryingInArms()
         ? var3.method_1019(
            oB.riderOffset(
               var4.method_19538(),
               new class_243(var4.field_6038, var4.field_5971, var4.field_5989),
               var4.field_6220,
               var4.field_6283,
               entity.method_19538(),
               new class_243(entity.field_6038, entity.field_5971, entity.field_5989),
               partialTick
            )
         )
         : var3;
   }

   protected void applyRotations(FT animatable, class_4587 poseStack, float ageInTicks, float rotationYaw, float partialTick) {
      float var6 = animatable.method_5854() instanceof class_1309 var7 ? class_3532.method_17821(partialTick, var7.field_6220, var7.field_6283) : rotationYaw;
      super.applyRotations(animatable, poseStack, ageInTicks, var6, partialTick);
   }

   private static boolean isOwnNyxFirstPerson(FT entity) {
      class_310 var1 = class_310.method_1551();
      return entity.carrier() == null
         && var1.field_1724 != null
         && entity.method_5854() != null
         && entity.method_5854() == var1.field_1724.method_5854()
         && dw.nyxRiderHandsShown(var1.field_1724);
   }

   public oG(class_5618 context) {
      super(context, new oD());
      this.field_4673 = 0.0F;
   }

   public void postRender(
      class_4587 poseStack,
      FT animatable,
      BakedGeoModel model,
      class_4597 bufferSource,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int packedLight,
      int packedOverlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      super.postRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
      GirlEntity var14 = animatable.carrier();
      if (!isReRender && var14 != null && !var14.isCarryLifting() && !var14.carryWalkingClient) {
         class_1297 var15 = class_310.method_1551().method_1560();
         if (var15 != null && var15.method_5854() == var14) {
            model.getBone("head").ifPresent(head -> {
               if (!head.isTrackingMatrices()) {
                  head.setTrackingMatrices(true);
               } else {
                  Matrix4f var2 = new Matrix4f(head.getLocalSpaceMatrix()).sub(new Matrix4f());
                  Vector3f var3 = var2.transformPosition(new Vector3f(0.0F, 0.12F, 0.0F));
                  float var4 = class_3532.method_17821(PartialTick.now(), var14.field_6220, var14.field_6283) * (float) (Math.PI / 180.0);
                  double var5 = Math.sin(var4);
                  double var7 = Math.cos(var4);
                  Fx.capture(var14.method_5628(), var3.x * var7 + var3.z * var5, var3.y, -var3.x * var5 + var3.z * var7);
               }
            });
         }
      }
   }

   public void preRender(
      class_4587 poseStack,
      FT animatable,
      BakedGeoModel model,
      class_4597 bufferSource,
      class_4588 buffer,
      boolean isReRender,
      float partialTick,
      int packedLight,
      int packedOverlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      boolean var14 = isOwnFirstPerson(animatable);
      model.getBone("head").ifPresent(bone -> bone.setHidden(var14));
      super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
   }
}
