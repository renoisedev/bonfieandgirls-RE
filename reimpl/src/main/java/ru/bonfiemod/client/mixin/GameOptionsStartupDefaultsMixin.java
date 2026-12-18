package ru.bonfiemod.client.mixin;

import java.io.File;
import net.minecraft.class_310;
import net.minecraft.class_315;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.py;

@Mixin(class_315.class)
public abstract class GameOptionsStartupDefaultsMixin {
   @Unique
   private static boolean bonfie$fullscreenChecked;
   @Inject(method = "<init>", at = @At("TAIL"))
   private void bonfie$fullscreenDefault(class_310 client, File gameDirectory, CallbackInfo ci) {      if (!bonfie$fullscreenChecked && !client.method_22108()) {
         bonfie$fullscreenChecked = true;
         class_315 var4 = (class_315)(Object)this;
         py.prepare(gameDirectory.toPath(), () -> var4.method_42447().method_41748(true));
      }
   }
}
