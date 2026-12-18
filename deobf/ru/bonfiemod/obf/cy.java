package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_2338;
import ru.bonfiemod.world.BodyFactory;

public final class cy {
   private static cx monitor;

   public static cx monitor(int entityId) {
      return monitor != null && monitor.entityId() == entityId ? monitor : null;
   }

   private cy() {
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(Ep.FACTORY_SCREEN, (client, handler, buf, sender) -> {
         short var4 = buf.readUnsignedByte();
         short var5 = buf.readUnsignedByte();
         boolean var6 = buf.readBoolean();
         short var7 = buf.readUnsignedByte();
         int var8 = buf.readInt();
         int[] var9 = buf.method_10787();
         short var10 = buf.readUnsignedByte();
         boolean var11 = buf.readBoolean();
         double var12 = buf.readDouble();
         long var14 = buf.readLong();
         int[] var16 = buf.method_10787();
         if (var4 >= 0 && var4 < BodyFactory.values().length) {
            gm var17 = new gm(BodyFactory.values()[var4], var5, var6, var7, var8, var9, var10, var11, var12, var14, var16);
            client.execute(() -> {
               if (client.field_1755 instanceof go var2 && var2.factory() == var17.factory() && var2.copy() == var17.copy()) {
                  var2.update(var17);
               } else {
                  client.method_1507(new go(var17));
               }
            });
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(Ep.GLOBAL_SCREEN, (client, handler, buf, sender) -> {
         lm[] var4 = new lm[BodyFactory.values().length * 2];
         int var5 = 0;

         for (BodyFactory var9 : BodyFactory.values()) {
            for (int var10 = 0; var10 < 2; var10++) {
               var4[var5++] = new lm(var9, var10, buf.readBoolean(), buf.readUnsignedByte(), buf.readInt());
            }
         }

         short var14 = buf.readUnsignedByte();
         boolean var15 = buf.readBoolean();
         double var16 = buf.readDouble();
         long var17 = buf.readLong();
         int[] var12 = buf.method_10787();
         ln var13 = new ln(var4, var14, var15, var16, var17, var12);
         client.execute(() -> {
            if (client.field_1755 instanceof lo var2) {
               var2.update(var13);
            } else {
               client.method_1507(new lo(var13));
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(Ep.TELEPORT_SCREEN, (client, handler, buf, sender) -> {
         class_2338 var4 = buf.method_10811();
         short var5 = buf.readUnsignedByte();
         boolean var6 = buf.readBoolean();
         client.execute(() -> client.method_1507(new gp(var4, var5, var6)));
      });
      ClientPlayNetworking.registerGlobalReceiver(Ep.MONITOR_SNAPSHOT, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         boolean var5 = buf.readBoolean();
         if (!var5) {
            client.execute(() -> monitor = new cx(var4, false, 0, false, 0.0, 0L, new int[0], List.of()));
         } else {
            short var6 = buf.readUnsignedByte();
            boolean var7 = buf.readBoolean();
            double var8 = buf.readDouble();
            long var10 = buf.readLong();
            int[] var12 = buf.method_10787();
            ArrayList var13 = new ArrayList();

            for (BodyFactory var17 : BodyFactory.values()) {
               for (int var18 = 0; var18 < 2; var18++) {
                  var13.add(new cw(var17, var18, buf.readBoolean(), buf.readUnsignedByte(), buf.readDouble()));
               }
            }

            cx var19 = new cx(var4, true, var6, var7, var8, var10, var12, var13);
            client.execute(() -> monitor = var19);
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(Ep.BODY_EVENT, (client, handler, buf, sender) -> {
         short var4 = buf.readUnsignedByte();
         client.execute(() -> nC.show(var4));
      });
      nC.register();
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> monitor = null);
   }
}
