package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_744;

public final class dx {
   private static class_744 savedInput;
   private static class_5498 savedPerspective;
   private static int ticksLeft;
   private static int watchGirl = -1;

   private dx() {
   }

   private static void release(class_310 client) {
      watchGirl = -1;
      if (ticksLeft > 0 || savedInput != null) {
         ticksLeft = 0;
         if (client.field_1724 != null && savedInput != null) {
            client.field_1724.field_3913 = savedInput;
         }

         savedInput = null;
         if (savedPerspective != null) {
            client.field_1690.method_31043(savedPerspective);
         }

         savedPerspective = null;
      }
   }

   public static boolean watching() {
      return ticksLeft > 0 && watchGirl >= 0;
   }

   public static void register() {
      ClientPlayNetworking.registerGlobalReceiver(zD.PACKET, (client, handler, buf, sender) -> {
         boolean var4 = buf.readBoolean();
         buf.method_10816();
         int var5 = buf.method_10816();
         client.execute(() -> {
            if (var4) {
               begin(client, var5);
            } else {
               release(client);
            }
         });
      });
      ClientPlayNetworking.registerGlobalReceiver(zy.PACKET, (client, handler, buf, sender) -> {
         byte var4 = buf.readByte();
         int var5 = buf.method_10816();
         int var6 = buf.method_10816();
         client.execute(() -> {
            if (var4 == 0) {
               watchGirl = var5;
               begin(client, var6);
            } else if (var4 == 1) {
               client.method_1507(new lU(var5));
            } else {
               if (client.field_1755 instanceof lU) {
                  client.method_1507(null);
               }

               release(client);
            }
         });
      });
      ClientTickEvents.START_CLIENT_TICK
         .register(
            (StartTick)client -> {
               if (ticksLeft > 0) {
                  if (client.field_1724 != null && client.field_1687 != null && --ticksLeft > 0) {
                     while (client.field_1690.field_1886.method_1436()) {
                     }

                     while (client.field_1690.field_1904.method_1436()) {
                     }

                     while (client.field_1690.field_1824.method_1436()) {
                     }

                     client.field_1690.field_1886.method_23481(false);
                     client.field_1690.field_1904.method_23481(false);
                     client.field_1690.method_31043(watchGirl >= 0 ? class_5498.field_26664 : class_5498.field_26665);
                     if (watchGirl >= 0) {
                        lookAtHer(client);
                     }

                     if (client.field_1724.field_3913 != null
                        && client.field_1724.field_3913 != savedInput
                        && client.field_1724.field_3913.getClass() != class_744.class) {
                        savedInput = client.field_1724.field_3913;
                        client.field_1724.field_3913 = new class_744();
                     }
                  } else {
                     release(client);
                  }
               }
            }
         );
   }

   private static void lookAtHer(class_310 client) {
      class_1297 var1 = client.field_1687.method_8469(watchGirl);
      if (var1 != null) {
         class_243 var2 = client.field_1724.method_33571();
         class_243 var3 = new class_243(var1.method_23317(), var1.method_23320() - 0.15, var1.method_23321()).method_1020(var2);
         float var4 = (float)(class_3532.method_15349(var3.field_1350, var3.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
         float var5 = (float)(
            -(
               class_3532.method_15349(var3.field_1351, Math.sqrt(var3.field_1352 * var3.field_1352 + var3.field_1350 * var3.field_1350))
                  * 180.0F / (float)Math.PI
            )
         );
         float var6 = client.field_1724.method_36454();
         float var7 = var6 + class_3532.method_15393(var4 - var6) * 0.5F;
         float var8 = client.field_1724.method_36455() + (var5 - client.field_1724.method_36455()) * 0.5F;
         client.field_1724.method_36456(var7);
         client.field_1724.method_36457(var8);
         client.field_1724.method_5847(var7);
         client.field_1724.field_5982 = var7;
         client.field_1724.field_6004 = var8;
      }
   }

   private static void begin(class_310 client, int limit) {
      if (client.field_1724 != null) {
         if (ticksLeft <= 0) {
            savedPerspective = client.field_1690.method_31044();
            savedInput = client.field_1724.field_3913;
            client.field_1724.field_3913 = new class_744();
         }

         ticksLeft = limit;
         client.field_1690.method_31043(watchGirl >= 0 ? class_5498.field_26664 : class_5498.field_26665);
      }
   }

   public static boolean active() {
      return ticksLeft > 0;
   }
}
