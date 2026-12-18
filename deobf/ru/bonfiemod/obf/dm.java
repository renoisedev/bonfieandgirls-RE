package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_310;

public final class dm {
   private static int beatIn;
   private static final int BEAT_INTERVAL = 20;
   private static boolean wasBusy;

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(dm::tick);
   }

   private static boolean isBusy(class_310 client) {
      return client.field_1755 != null || client.field_1690.field_1842;
   }

   private static void send(boolean busy) {
      if (ClientPlayNetworking.canSend(Ev.PLAYER_BUSY)) {
         class_2540 var1 = PacketByteBufs.create();
         var1.writeBoolean(busy);
         ClientPlayNetworking.send(Ev.PLAYER_BUSY, var1);
      }
   }

   private static void tick(class_310 client) {
      if (client.field_1724 != null && client.field_1687 != null) {
         boolean var1 = isBusy(client);
         if (var1) {
            if (--beatIn <= 0) {
               beatIn = 20;
               send(true);
            }
         } else if (wasBusy) {
            beatIn = 0;
            send(false);
         }

         wasBusy = var1;
      } else {
         wasBusy = false;
         beatIn = 0;
      }
   }

   private dm() {
   }
}
