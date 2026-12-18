package ru.bonfiemod.client.mixin;

import net.minecraft.class_1087;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import net.minecraft.class_918;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.bonfiemod.client.render.HeldItem3D;

@Mixin(class_918.class)
public abstract class ItemRenderer3DMixin {
   @ModifyVariable(
      method = "renderItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/render/model/BakedModel;)V",
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_1087 bonfie$heldItem3d(
      class_1087 model, class_1799 stack, class_811 mode, boolean leftHanded, class_4587 matrices, class_4597 vertexConsumers, int light, int overlay
   ) {
      return HeldItem3D.swap(stack, mode, model);
   }
}
