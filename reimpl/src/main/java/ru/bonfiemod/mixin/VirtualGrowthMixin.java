package ru.bonfiemod.mixin;

import net.minecraft.class_2248;
import net.minecraft.class_2256;
import net.minecraft.class_2261;
import net.minecraft.class_2266;
import net.minecraft.class_2338;
import net.minecraft.class_2500;
import net.minecraft.class_2523;
import net.minecraft.class_2541;
import net.minecraft.class_3218;
import net.minecraft.class_4863;
import net.minecraft.class_5819;
import net.minecraft.class_4970.class_4971;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.In;

@Mixin(class_4971.class)
public abstract class VirtualGrowthMixin {
   @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
   private void bonfie$noGrowth(class_3218 world, class_2338 pos, class_5819 random, CallbackInfo ci) {      if (In.isVirtual(world) && !HY.allows(world, Ib.ALLOW_GROWTH)) {
         class_2248 var5 = ((class_4971)(Object)this).method_26204();
         if (!(var5 instanceof class_2500)) {
            if (var5 instanceof class_2261
               || var5 instanceof class_2256
               || var5 instanceof class_2523
               || var5 instanceof class_2266
               || var5 instanceof class_4863
               || var5 instanceof class_2541) {
               ci.cancel();
            }
         }
      }
   }
}
