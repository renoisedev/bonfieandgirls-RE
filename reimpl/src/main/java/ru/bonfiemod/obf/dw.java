package ru.bonfiemod.obf;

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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_1657;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_742;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_1297;
import net.minecraft.class_3675;
import ru.bonfiemod.obf.Ev;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.FT;
import ru.bonfiemod.obf.Fx;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.xY;

public final class dw {
   static class_304 musicKey;
   static class_304 bulletKey;
   static boolean carryHandHidden;
   static final class_2960 LAYER_ID = new class_2960("bonfie", "ride_layer");
   static class_304 runKey;
   static final int MUSIC_HOLD_TICKS = 40;
   static class_304 nextTrackKey;
   static class_304 missileKey;
   static class_304 storyKey;
   static final Map<UUID, class_2960> POSED = new HashMap<>();
   static boolean musicHoldConsumed;
   static final int LAYER_PRIORITY = 880;
   static final class_2960 CLIP = new class_2960("bonfie", "shoulder_ride");
   static int musicHeldTicks;

   public static void init() {
      PlayerAnimationAccess.REGISTER_ANIMATION_EVENT.register((AnimationRegister)(player, stack) -> {
         ModifierLayer var2 = new ModifierLayer();
         stack.addAnimLayer(880, var2);
         PlayerAnimationAccess.getPlayerAssociatedData(player).set(LAYER_ID, var2);
      });
      missileKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.ride_missile", class_307.field_1668, 86, "key.category.bonfie"));
      runKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.ride_run", class_307.field_1668, 342, "key.category.bonfie"));
      bulletKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.ride_bullet", class_307.field_1668, 90, "key.category.bonfie"));
      musicKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.ride_music", class_307.field_1668, 88, "key.category.bonfie"));
      nextTrackKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.ride_next_track", class_307.field_1668, 67, "key.category.bonfie"));
      storyKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.ride_story", class_307.field_1668, 66, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         boolean var1 = client.field_1724 != null && client.field_1724.method_5854() instanceof GirlEntity;

         while (missileKey.method_1436()) {
            if (var1) {
               send(Ev.RIDE_MISSILE);
            }
         }

         while (runKey.method_1436()) {
            if (var1) {
               send(Ev.TOGGLE_RIDE_RUN);
            }
         }

         while (bulletKey.method_1436()) {
            if (var1 && !FD.isNyx((GirlEntity)client.field_1724.method_5854())) {
               sendAction((byte)0);
            }
         }

         while (nextTrackKey.method_1436()) {
            if (var1) {
               sendAction((byte)1);
            }
         }

         while (storyKey.method_1436()) {
            if (var1) {
               sendAction((byte)3);
            }
         }

         tickMusicKey(var1);
         syncPoses(client);
         tickCarryHand(client);
      });
   }

   dw() {
   }

   static void send(class_2960 channel) {
      ClientPlayNetworking.send(channel, PacketByteBufs.create());
   }

   static void syncPoses(class_310 client) {
      if (client.field_1687 == null) {
         POSED.clear();
      } else {
         for (class_1657 var2 : client.field_1687.method_18456()) {
            if (var2 instanceof class_742 var3) {
               class_2960 var4 = var2.method_5854() instanceof GirlEntity var5 && !var5.isCarryingInArms()
                  ? (FD.isNyx(var5) ? new class_2960("bonfie", "nyx_ride") : CLIP)
                  : null;
               class_2960 var7 = POSED.get(var2.method_5667());
               if (!Objects.equals(var4, var7)) {
                  if (var4 != null) {
                     if (applyPose(var3, var4)) {
                        POSED.put(var2.method_5667(), var4);
                     }
                  } else {
                     clearPose(var3);
                     POSED.remove(var2.method_5667());
                  }
               }
            }
         }

         POSED.keySet().removeIf(id -> client.field_1687.method_18470(id) == null);
      }
   }

   public static class_2561 missileBoundKey() {
      return (class_2561)(missileKey == null ? class_2561.method_43471("key.keyboard.v") : missileKey.method_16007());
   }

   static void sendAction(byte what) {
      class_2540 var1 = PacketByteBufs.create();
      var1.writeByte(what);
      ClientPlayNetworking.send(Ev.RIDE_ACTION, var1);
   }

   static void tickMusicKey(boolean riding) {
      if (!riding) {
         musicHeldTicks = 0;
         musicHoldConsumed = false;
      } else if (musicKey.method_1434()) {
         musicHeldTicks++;
         if (!musicHoldConsumed && musicHeldTicks >= 40) {
            musicHoldConsumed = true;
            sendAction((byte)2);
         }
      } else {
         if (musicHeldTicks > 0 && !musicHoldConsumed) {
            sendAction((byte)4);
         }

         musicHeldTicks = 0;
         musicHoldConsumed = false;

         while (musicKey.method_1436()) {
         }
      }
   }

   static void clearPose(class_742 player) {
      IAnimation var1 = PlayerAnimationAccess.getPlayerAssociatedData(player).get(LAYER_ID);
      if (var1 instanceof ModifierLayer) {
         ((ModifierLayer)var1).replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(8, Ease.INOUTSINE), null);
      }
   }

   public static boolean nyxRiderHandsShown(class_1657 player) {
      class_310 var1 = class_310.method_1551();
      return player != null
         && player == var1.field_1724
         && var1.method_1560() == player
         && var1.field_1690.method_31044().method_31034()
         && player.method_5854() instanceof GirlEntity var2
         && FD.isNyx(var2)
         && !var2.isCarryingInArms()
         && ((xY)var2).nyxFlight().active()
         && FT.ridesOn(var2);
   }

   public static class_2561 bulletBoundKey() {
      return (class_2561)(bulletKey == null ? class_2561.method_43471("key.keyboard.z") : bulletKey.method_16007());
   }

   public static boolean bulletHeld() {
      return bulletKey != null && bulletKey.method_1434();
   }

   public static class_2561 runBoundKey() {
      return (class_2561)(runKey == null ? class_2561.method_43471("key.keyboard.left.alt") : runKey.method_16007());
   }

   static boolean applyPose(class_742 class_7422, class_2960 class_29602) {
        KeyframeAnimation keyframeAnimation = PlayerAnimationRegistry.getAnimation((class_2960)class_29602);
        if (keyframeAnimation == null) {
            System.out.println((String)((Object)("[Bonfie] Не найден клип игрока " + ((class_2960)class_29602) + " (assets/bonfie/player_animation, поле name внутри)")));
            return false;
        }
        IAnimation iAnimation = PlayerAnimationAccess.getPlayerAssociatedData((class_742)class_7422).get(LAYER_ID);
        if (!(iAnimation instanceof ModifierLayer)) {
            return false;
        }
        ((ModifierLayer)iAnimation).replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn((int)8, (Ease)Ease.INOUTSINE), (IAnimation)new KeyframeAnimationPlayer(keyframeAnimation).setFirstPersonMode("nyx_ride".equals(class_29602.method_12832()) ? FirstPersonMode.DISABLED : FirstPersonMode.THIRD_PERSON_MODEL).setFirstPersonConfiguration(new FirstPersonConfiguration().setShowRightArm(true).setShowLeftArm(true).setShowRightItem(false).setShowLeftItem(false)));
        return true;
    }

   static void tickCarryHand(class_310 client) {
      boolean var1 = client.field_1724 != null && client.field_1724.method_5854() instanceof GirlEntity var2 && var2.isCarryingInArms();
      if (var1) {
         client.field_1773.method_35768(false);
         carryHandHidden = true;
      } else if (carryHandHidden) {
         client.field_1773.method_35768(true);
         Fx.clear();
         carryHandHidden = false;
      }
   }
}
