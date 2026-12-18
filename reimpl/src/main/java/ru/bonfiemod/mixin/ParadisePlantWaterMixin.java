package ru.bonfiemod.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.bonfiemod.obf.EV;

@Mixin(class_1937.class)
public abstract class ParadisePlantWaterMixin {
   @ModifyVariable(method = "setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;II)Z", at = @At("HEAD"), argsOnly = true)
   class_2680 bonfie$plantLeavesSpring(class_2680 state, class_2338 pos, class_2680 original, int flags, int depth) {
      if (!state.method_27852(class_2246.field_10382)) {
         return state;
      } else {
         class_1937 var6 = (class_1937)(Object)this;
         return var6.field_9236 ? state : EV.dissolvePlant(var6, pos, state);
      }
   }
}
