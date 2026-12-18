package ru.bonfiemod.client.mixin;

import java.util.Arrays;
import net.minecraft.class_525;
import net.minecraft.class_8087;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.qS;

@Mixin(class_525.class)
public abstract class CreateWorldVibeMixin {
   @Inject(method = "<init>", at = @At("RETURN"))
   private void bonfie$resetVibe(CallbackInfo ci) {
      qS.reset();
   }

   @ModifyArg(
      method = "init",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/widget/TabNavigationWidget$Builder;tabs([Lnet/minecraft/client/gui/tab/Tab;)Lnet/minecraft/client/gui/widget/TabNavigationWidget$Builder;"
      )
   )
   private class_8087[] bonfie$addVibeTab(class_8087[] tabs) {
      class_8087[] var2 = Arrays.copyOf(tabs, tabs.length + 1);
      var2[tabs.length] = new qS();
      return var2;
   }

   @Inject(method = "createLevel", at = @At("HEAD"))
   private void bonfie$commitVibe(CallbackInfo ci) {
      qS.commit();
   }
}
