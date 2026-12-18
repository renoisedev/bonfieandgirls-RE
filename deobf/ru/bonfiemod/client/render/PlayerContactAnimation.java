package ru.bonfiemod.client.render;

import dev.kosmx.playerAnim.api.firstPerson.FirstPersonConfiguration;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.api.layered.modifier.AbstractFadeModifier;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.core.util.Ease;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess.AnimationRegister;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_742;
import ru.bonfiemod.obf.dV;

public final class PlayerContactAnimation {
   private static final class_2960 LAYER_ID = new class_2960("bonfie", "contact_layer");
   private static final int LAYER_PRIORITY = 1200;

   private PlayerContactAnimation() {
   }

   public static void init() {
      AuthoredContactPlayer.init();
      PlayerAnimationAccess.REGISTER_ANIMATION_EVENT.register((AnimationRegister)(player, stack) -> {
         ModifierLayer var2 = new ModifierLayer();
         stack.addAnimLayer(1200, var2);
         PlayerAnimationAccess.getPlayerAssociatedData(player).set(LAYER_ID, var2);
      });
   }

   public static void play(class_310 client, int playerId, int girlId, String clip) {
      if (client.field_1687 != null) {
         if (client.field_1687.method_8469(playerId) instanceof class_742 var5) {
            if (var5 != client.field_1724 || dV.canStart(client)) {
               AuthoredContactPlayer.stop(playerId);
               if (AuthoredContactPlayer.play(client, playerId, girlId, clip)) {
                  IAnimation var10 = PlayerAnimationAccess.getPlayerAssociatedData(var5).get(LAYER_ID);
                  if (var10 instanceof ModifierLayer) {
                     ((ModifierLayer)var10).setAnimation(null);
                  }
               } else if (clip.isEmpty()) {
                  IAnimation var9 = PlayerAnimationAccess.getPlayerAssociatedData(var5).get(LAYER_ID);
                  if (var9 instanceof ModifierLayer) {
                     ((ModifierLayer)var9).setAnimation(null);
                  }
               } else {
                  KeyframeAnimation var6 = PlayerAnimationRegistry.getAnimation(new class_2960("bonfie", clip));
                  if (var6 == null) {
                     System.out
                        .println("[Bonfie] Не найден клип игрока bonfie:" + clip + " (assets/bonfie/player_animation/" + clip + ".json, поле name внутри)");
                  } else if (PlayerAnimationAccess.getPlayerAssociatedData(var5).get(LAYER_ID) instanceof ModifierLayer var8) {
                     var8.replaceAnimationWithFade(
                        AbstractFadeModifier.standardFadeIn(6, Ease.INOUTSINE),
                        new KeyframeAnimationPlayer(var6)
                           .setFirstPersonMode(FirstPersonMode.THIRD_PERSON_MODEL)
                           .setFirstPersonConfiguration(firstPersonFor(clip))
                     );
                  }
               }
            }
         }
      }
   }

   private static FirstPersonConfiguration firstPersonFor(String clip) {
      FirstPersonConfiguration var1 = new FirstPersonConfiguration().setShowRightArm(true).setShowLeftArm(false).setShowRightItem(false).setShowLeftItem(false);
      if ("hug".equals(clip)) {
         var1.setShowLeftArm(true);
      }

      return var1;
   }
}
