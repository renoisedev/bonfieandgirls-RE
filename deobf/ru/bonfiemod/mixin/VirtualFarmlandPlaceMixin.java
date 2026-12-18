package ru.bonfiemod.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2344;
import net.minecraft.class_2680;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.In;

@Mixin(class_4970.class)
public abstract class VirtualFarmlandPlaceMixin {
   @Inject(method = "onBlockAdded", at = @At("HEAD"))
   private void bonfie$wetOnPlace(class_2680 state, class_1937 world, class_2338 pos, class_2680 oldState, boolean notify, CallbackInfo ci) {
      if (!world.field_9236 && state.method_27852(class_2246.field_10362) && In.isVirtual(world)) {
         if ((Integer)state.method_11654(class_2344.field_11009) < 7) {
            world.method_8652(pos, (class_2680)state.method_11657(class_2344.field_11009, 7), 2);
         }
      }
   }
}
