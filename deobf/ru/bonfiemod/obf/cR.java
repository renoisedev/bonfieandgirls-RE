package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_437;

public final class cR {
   private static final Map<Integer, cQ> STATES = new HashMap<>();

   public static int signature(int entityId) {
      cQ var1 = state(entityId);
      return var1 == null ? 0 : (var1.automatic ? 1 : 2);
   }

   private static void send(int entityId, byte operation, String action, boolean enabled) {
      class_310 var4 = class_310.method_1551();
      if (var4.field_1687 != null && var4.field_1687.method_8469(entityId) instanceof GirlEntity var5) {
         class_2540 var7 = PacketByteBufs.create();
         var7.writeByte(operation);
         var7.method_10804(entityId);
         var7.method_10797(var5.method_5667());
         if (operation == 1) {
            var7.method_10814(action);
         }

         if (operation == 2) {
            var7.writeBoolean(enabled);
         }

         ClientPlayNetworking.send(uk.REQUEST, var7);
      }
   }

   public static boolean automatic(int entityId) {
      cQ var1 = state(entityId);
      return var1 == null || var1.automatic;
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(
         uk.STATE,
         (client, handler, buf, sender) -> {
            int var4 = buf.method_10816();
            UUID var5 = buf.method_10790();
            String var6 = buf.method_10800(32);
            boolean var7 = buf.readBoolean();
            boolean var8 = buf.readBoolean();
            client.execute(
               () -> {
                  if (client.field_1687 != null
                     && client.field_1687.method_8469(var4) instanceof GirlEntity var6x
                     && var6x.method_5667().equals(var5)
                     && var6x.girlAssetId().equals(var6)) {
                     STATES.put(var4, new cQ(var5, var7));
                     if (var8) {
                        client.method_1507((class_437)(uo.entries(var6).isEmpty() ? new jI(var4) : new hS(var4)));
                     }
                  }
               }
            );
         }
      );
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> STATES.clear());
   }

   public static void reissue(int entityId) {
      send(entityId, (byte)3, "", false);
   }

   public static void automatic(int entityId, boolean enabled) {
      send(entityId, (byte)2, "", enabled);
   }

   public static boolean known(int entityId) {
      return state(entityId) != null;
   }

   public static void request(int entityId, String action) {
      send(entityId, (byte)1, action, false);
   }

   private static cQ state(int entityId) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1687.method_8469(entityId) instanceof GirlEntity var2) {
         cQ var4 = STATES.get(entityId);
         return var4 != null && var4.girl.equals(var2.method_5667()) ? var4 : null;
      } else {
         return null;
      }
   }

   private cR() {
   }

   public static void query(int entityId) {
      send(entityId, (byte)0, "", false);
   }
}
