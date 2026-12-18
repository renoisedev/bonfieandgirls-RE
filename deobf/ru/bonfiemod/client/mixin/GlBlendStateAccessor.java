package ru.bonfiemod.client.mixin;

import net.minecraft.class_277;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_277.class)
public interface GlBlendStateAccessor {
   @Accessor("activeBlendState")
   static class_277 bonfie$getActiveBlendState() {
      throw new AssertionError();
   }

   @Accessor("activeBlendState")
   static void bonfie$setActiveBlendState(class_277 state) {
      throw new AssertionError();
   }
}
