package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;

public final class pX {
   private static final Map<Long, pW> PENDING = new HashMap<>();
   private static long sequence;

   private pX() {
   }

   private static void deliver(pW pending, qf letter) {
      qe.deliverLetter(pending.from(), pending.to(), letter, System.currentTimeMillis());
   }

   public static boolean request(qb from, qb to, qf fallback) {
      if (PENDING.isEmpty() && ClientPlayNetworking.canSend(N.REQUEST)) {
         UUID var3;
         UUID var4;
         try {
            var3 = UUID.fromString(from.id);
            var4 = UUID.fromString(to.id);
         } catch (IllegalArgumentException var8) {
            return false;
         }

         long var5 = ++sequence;
         class_2540 var7 = PacketByteBufs.create();
         var7.writeLong(var5);
         var7.method_10797(var3);
         var7.method_10797(var4);
         PENDING.put(var5, new pW(from, to, fallback, System.currentTimeMillis() + 240000L));
         ClientPlayNetworking.send(N.REQUEST, var7);
         return true;
      } else {
         return false;
      }
   }

   public static void register() {
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> {
         PENDING.values().forEach(p -> deliver(p, p.fallback()));
         PENDING.clear();
      });
      ClientPlayNetworking.registerGlobalReceiver(N.RESULT, (client, handler, buf, sender) -> {
         long var4 = buf.readLong();
         boolean var6 = buf.readBoolean();
         String var7 = var6 ? buf.method_10800(80) : "";
         String var8 = var6 ? buf.method_10800(1800) : "";
         client.execute(() -> {
            pW var5 = PENDING.remove(var4);
            if (var5 != null) {
               deliver(var5, var6 ? new qf(var7, var8) : var5.fallback());
            }
         });
      });
   }

   public static void tick(long now) {
      Iterator var2 = PENDING.values().iterator();

      while (var2.hasNext()) {
         pW var3 = (pW)var2.next();
         if (now >= var3.deadline()) {
            var2.remove();
            deliver(var3, var3.fallback());
         }
      }
   }
}
