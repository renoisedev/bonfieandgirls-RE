package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_304;
import net.minecraft.class_3675.class_307;

public final class dA {
   private static class_304 rocketKey;
   private static boolean ring;
   private static boolean amulet;

   private dA() {
   }

   public static boolean hasRing() {
      return ring;
   }

   public static boolean hasAmulet() {
      return amulet;
   }

   public static void init() {
      rocketKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.amulet_rocket", class_307.field_1668, 75, "key.category.bonfie"));
      Hw.setClientProbe(dA::hasRing);
      ClientPlayNetworking.registerGlobalReceiver(Ev.SURVIVAL_GEAR, (client, handler, buf, sender) -> {
         boolean var4 = buf.readBoolean();
         boolean var5 = buf.readBoolean();
         client.execute(() -> {
            amulet = var4;
            ring = var5;
         });
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         while (rocketKey.method_1436()) {
            if (amulet && client.field_1724 != null) {
               ClientPlayNetworking.send(Ev.SURVIVAL_ROCKET, PacketByteBufs.create());
            }
         }
      });
   }

   public static void forget() {
      amulet = false;
      ring = false;
   }
}
