package ru.bonfiemod.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_7833;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import ru.bonfiemod.client.render.TeaSipPose;
import ru.bonfiemod.obf.Kn;

@Mixin(class_759.class)
public abstract class TeaFirstPersonMixin {
   @WrapOperation(
      method = "renderFirstPersonItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;)V"
      )
   )
   private void bonfie$teaSip(class_759 self, class_4587 matrices, float tickDelta, class_1306 arm, class_1799 stack, Operation<Void> original) {
      class_746 var7 = class_310.method_1551().field_1724;
      if (var7 != null && stack.method_7909() instanceof Kn) {
         float var8 = TeaSipPose.usedTicks(var7, tickDelta);
         float var9 = TeaSipPose.lift(var8);
         float var10 = TeaSipPose.sip(var8);
         float var11 = arm == class_1306.field_6183 ? 1.0F : -1.0F;
         matrices.method_46416(-0.42F * var11 * var9, (0.2F + 0.03F * var10) * var9, (0.24F + 0.04F * var10) * var9);
         float var12 = 0.56F * var11;
         float var13 = -0.52F;
         float var14 = -0.72F;
         matrices.method_46416(var12, var13, var14);
         matrices.method_22907(class_7833.field_40714.rotationDegrees((34.0F + 12.0F * var10) * var9));
         matrices.method_22907(class_7833.field_40718.rotationDegrees(-6.0F * var11 * var9));
         matrices.method_46416(-var12, -var13, -var14);
      } else {
         original.call(new Object[]{self, matrices, tickDelta, arm, stack});
      }
   }
}
