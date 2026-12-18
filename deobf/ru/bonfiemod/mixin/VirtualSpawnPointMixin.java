package ru.bonfiemod.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_3222;
import net.minecraft.class_5321;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.In;

@Mixin(class_3222.class)
public abstract class VirtualSpawnPointMixin {
   @Inject(method = "setSpawnPoint", at = @At("HEAD"), cancellable = true)
   private void bonfie$noVirtualSpawn(class_5321<class_1937> dimension, class_2338 pos, float angle, boolean forced, boolean sendMessage, CallbackInfo ci) {
      if (pos != null && In.isVirtual(dimension)) {
         ci.cancel();
      }
   }
}
