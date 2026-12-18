package ru.bonfiemod.client.mixin;

import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import net.minecraft.class_1007;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.AuthoredContactPlayer;
import ru.bonfiemod.client.render.AuthoredRestPlayer;
import ru.bonfiemod.client.render.LapPlayerRig;
import ru.bonfiemod.client.render.PlayerSweepRig;
import ru.bonfiemod.client.render.RomanticPlayerRig;
import ru.bonfiemod.obf.FT;
import ru.bonfiemod.obf.ex;
import ru.bonfiemod.obf.ou;

@Mixin(class_1007.class)
public abstract class RiderBodyMixin {
   @Inject(
      method = "render(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void bonfie$hideWhileRiderFigureShown(
      class_742 player, float yaw, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, int light, CallbackInfo ci
   ) {
      if (AuthoredContactPlayer.hidesPlayer(player)
         || AuthoredRestPlayer.hidesPlayer(player)
         || RomanticPlayerRig.hidesPlayer(player)
         || LapPlayerRig.hidesPlayer(player)
         || ou.hidesPlayer(player)
         || PlayerSweepRig.hidesPlayer(player)
         || ex.hidesPlayer(player)) {
         ci.cancel();
      } else if (!FirstPersonMode.isFirstPersonPass()) {
         if (FT.ridesOn(player.method_5854())) {
            ci.cancel();
         }
      }
   }
}
