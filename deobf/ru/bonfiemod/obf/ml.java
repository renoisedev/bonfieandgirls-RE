package ru.bonfiemod.obf;

import java.util.HashMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_310;

public final class ml {
   private static long observedDay = Long.MIN_VALUE;
   private static long nextRequest;
   private static bT snapshot;

   private ml() {
   }

   public static void clear() {
      snapshot = null;
      nextRequest = 0L;
      observedDay = Long.MIN_VALUE;
   }

   public static void register() {
      ClientPlayConnectionEvents.JOIN.register((Join)(handler, sender, client) -> clear());
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> clear());
      ClientPlayNetworking.registerGlobalReceiver(bV.OFFERS, (client, handler, buf, sender) -> {
         long var4 = buf.readLong();
         int var6 = buf.method_10816();
         HashMap var7 = new HashMap();
         if (var6 >= 0 && var6 <= 5) {
            for (int var8 = 0; var8 < var6; var8++) {
               String var9 = buf.method_10800(64);
               short var10 = buf.readUnsignedByte();
               if (var10 >= 15 && var10 <= 60) {
                  var7.put(var9, Integer.valueOf(var10));
               }
            }

            client.execute(() -> {
               if (client.method_1562() == handler) {
                  snapshot = new bT(var4, var7);
               }
            });
         }
      });
   }

   public static int price(bR offer) {
      return snapshot == null ? offer.price() : snapshot.price(offer);
   }

   public static boolean ready() {
      return snapshot != null;
   }

   public static int discount(String id) {
      return snapshot == null ? 0 : snapshot.discount(id);
   }

   public static long day() {
      return snapshot == null ? Long.MIN_VALUE : snapshot.day();
   }

   public static void refresh() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 != null && ClientPlayNetworking.canSend(bV.REQUEST_OFFERS)) {
         long var1 = Math.floorDiv(var0.field_1687.method_8532(), 24000L);
         long var3 = System.nanoTime();
         if (var3 >= nextRequest || var1 != observedDay) {
            observedDay = var1;
            nextRequest = var3 + 5000000000L;
            ClientPlayNetworking.send(bV.REQUEST_OFFERS, PacketByteBufs.create());
         }
      }
   }
}
