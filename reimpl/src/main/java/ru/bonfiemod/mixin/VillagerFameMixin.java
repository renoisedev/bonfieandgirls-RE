package ru.bonfiemod.mixin;

import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_1914;
import net.minecraft.class_3988;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.sS;

@Mixin(class_1646.class)
public abstract class VillagerFameMixin {
   private static final double FAME_DISCOUNT = 0.75;

   @Inject(method = "prepareOffersFor", at = @At("TAIL"))
   private void bonfie$worldFame(class_1657 player, CallbackInfo ci) {      if (player.method_6059(sS.WORLD_FAME)) {
         for (class_1914 var5 : ((class_3988)(Object)this).method_8264()) {
            int var6 = (int)Math.floor(0.75 * var5.method_8246().method_7947());
            var5.method_8245(-Math.max(var6, 1));
         }
      }
   }
}
