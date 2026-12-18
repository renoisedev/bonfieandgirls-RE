package ru.bonfiemod.client.mixin;

import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_4597.class_4598;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.AuthoredContactPlayer;
import ru.bonfiemod.client.render.AuthoredRestPlayer;
import ru.bonfiemod.client.render.LapPlayerRig;
import ru.bonfiemod.client.render.PlayerSweepRig;
import ru.bonfiemod.client.render.RomanticPlayerRig;
import ru.bonfiemod.obf.ex;
import ru.bonfiemod.obf.ou;

@Mixin(class_759.class)
public abstract class ContactHandMixin {
   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void bonfie$authoredHands(float delta, class_4587 matrices, class_4598 consumers, class_746 player, int light, CallbackInfo ci) {
      if (AuthoredContactPlayer.hidesPlayer(player)
         || AuthoredRestPlayer.hidesPlayer(player)
         || RomanticPlayerRig.hidesPlayer(player)
         || LapPlayerRig.hidesPlayer(player)
         || ou.hidesPlayer(player)
         || PlayerSweepRig.hidesPlayer(player)
         || ex.hidesPlayer(player)) {
         ci.cancel();
      }
   }
}
