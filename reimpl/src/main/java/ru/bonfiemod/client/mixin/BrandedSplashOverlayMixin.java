package ru.bonfiemod.client.mixin;

import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4011;
import net.minecraft.class_4071;
import net.minecraft.class_425;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.pV;

@Mixin(class_425.class)
public abstract class BrandedSplashOverlayMixin {
   @Shadow
   @Final
   private class_310 field_18217;
   @Shadow
   @Final
   private class_4011 field_17767;
   @Shadow
   @Final
   private boolean field_18219;
   @Shadow
   private long field_17771;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void bonfie$attachStartup(CallbackInfo ci) {      pV.attach((class_4071)(Object)this, this.field_18217, this.field_17767, this.field_18219);
   }

   @Inject(method = "render", at = @At("TAIL"))
   private void bonfie$brandAfterNativeReload(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {      pV.render((class_4071)(Object)this, context, this.field_17771);
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V", ordinal = 1, remap = false))
   private void bonfie$noticeNativeFailure(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {      pV.reloadFailed((class_4071)(Object)this);
   }

   @Redirect(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;setOverlay(Lnet/minecraft/client/gui/screen/Overlay;)V")
   )
   private void bonfie$finishAfterPresentation(class_310 client, class_4071 overlay) {      if (overlay != null || pV.allowNativeRemoval((class_4071)(Object)this)) {
         client.method_18502(overlay);
      }
   }

   @Redirect(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V")
   )
   private void bonfie$skipHiddenTitle(class_437 screen, class_332 context, int mouseX, int mouseY, float delta) {      if (pV.renderUnderlyingScreen((class_4071)(Object)this)) {
         screen.method_25394(context, mouseX, mouseY, delta);
      }
   }
}
