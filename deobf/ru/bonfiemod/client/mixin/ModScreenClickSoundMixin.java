package ru.bonfiemod.client.mixin;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.kJ;

@Mixin(class_339.class)
public abstract class ModScreenClickSoundMixin {
   @Shadow
   public abstract class_2561 method_25369();

   @Inject(method = "playDownSound", at = @At("HEAD"), cancellable = true)
   private void bonfie$modClick(class_1144 manager, CallbackInfo ci) {
      class_437 var3 = class_310.method_1551().field_1755;
      if (var3 != null && var3.getClass().getName().startsWith("ru.bonfiemod.")) {
         kJ.play(manager, isBack(this.method_25369()));
         ci.cancel();
      }
   }

   private static boolean isBack(class_2561 message) {
      if (message != null && message.method_10851() instanceof class_2588 var1) {
         String var3 = var1.method_11022();
         return var3.equals("bonfie.settings_screen.14")
            || var3.equals("gui.cancel")
            || var3.equals("gui.back")
            || var3.equals("gui.done")
            || var3.endsWith(".back")
            || var3.endsWith(".close")
            || var3.endsWith(".close_button")
            || var3.endsWith(".exit")
            || var3.endsWith(".cancel");
      } else {
         return false;
      }
   }
}
