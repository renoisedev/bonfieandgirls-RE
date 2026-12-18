package ru.bonfiemod.client.mixin;

import java.util.Map;
import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_304.class)
public abstract class NyxDashKeyBindingMixin {
   @Shadow
   public abstract String method_1431();

   @Redirect(method = "updateKeysByCode", at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
   private static Object bonfie$registerInputKey(Map<Object, class_304> bindings, Object key, Object value) {      class_304 var3 = (class_304)value;
      return "key.bonfie.nyx_dash".equals(var3.method_1431()) ? null : bindings.put(key, var3);
   }

   @Inject(method = "equals(Lnet/minecraft/client/option/KeyBinding;)Z", at = @At("HEAD"), cancellable = true)
   private void bonfie$allowSharedDashKey(class_304 other, CallbackInfoReturnable<Boolean> cir) {      if ((Object)(Object)this != other && ("key.bonfie.nyx_dash".equals(this.method_1431()) || "key.bonfie.nyx_dash".equals(other.method_1431()))) {
         cir.setReturnValue(false);
      }
   }
}
