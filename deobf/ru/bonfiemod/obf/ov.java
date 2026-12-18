package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_310;

public final class ov {
   private static byte state = -1;

   public static void choose(boolean simple) {
      if (ClientPlayNetworking.canSend(Fj.SET)) {
         class_2540 var1 = PacketByteBufs.create();
         var1.writeBoolean(simple);
         ClientPlayNetworking.send(Fj.SET, var1);
         state = (byte)(simple ? 2 : 1);
      }
   }

   public static boolean isSimple() {
      return state == 2;
   }

   private ov() {
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(Fj.SYNC, (client, handler, buf, sender) -> {
         byte var4 = buf.readByte();
         client.execute(() -> {
            state = var4;
            if (client.field_1755 instanceof iX var2) {
               var2.rebuild();
            }
         });
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> state = -1);
      ClientTickEvents.END_CLIENT_TICK.register(ov::tick);
   }

   public static boolean isKnown() {
      return state == 1 || state == 2;
   }

   private static void tick(class_310 client) {
      if (state == 0) {
         if (client.field_1687 != null
            && client.field_1724 != null
            && client.field_1755 == null
            && client.method_18506() == null
            && client.method_1560() == client.field_1724) {
            if (lP.isDone(client)) {
               client.method_1507(new jc(null, true));
            }
         }
      }
   }
}
