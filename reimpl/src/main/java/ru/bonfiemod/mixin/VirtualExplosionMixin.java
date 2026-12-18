package ru.bonfiemod.mixin;

import net.minecraft.class_1927;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.Id;
import ru.bonfiemod.obf.In;

@Mixin(class_1927.class)
public abstract class VirtualExplosionMixin {
   @Shadow
   @Final
   private class_1937 field_9187;

   @Inject(method = "affectWorld", at = @At("HEAD"))
   private void bonfie$keepBlocks(boolean particles, CallbackInfo ci) {      if (In.isVirtual(this.field_9187)) {
         if (!HY.allows(this.field_9187, Ib.ALLOW_EXPLOSIONS)) {
            ((class_1927)(Object)this).method_8346().clear();
         } else {
            ((class_1927)(Object)this).method_8346().removeIf(Id::isStructure);
         }
      }
   }
}
