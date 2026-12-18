package ru.bonfiemod.obf;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_1011;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_318;

public final class re {
   private static class_1297 previousCamera;
   private static int armedAt;
   private static boolean broken;
   private static final double RANGE = 64.0;
   private static final int WATCHDOG_TICKS = 10;
   private static Consumer<byte[]> whenReady;

   private static void restore(class_310 client) {
      whenReady = null;
      Object var1 = previousCamera != null ? previousCamera : client.field_1724;
      previousCamera = null;
      if (var1 != null) {
         client.method_1504((class_1297)var1);
      }
   }

   private static GirlEntity nearest(class_310 client) {
      if (client.field_1687 != null && client.field_1724 != null) {
         GirlEntity var1 = null;
         double var2 = 4096.0;

         for (class_1297 var5 : client.field_1687.method_18112()) {
            if (var5 instanceof GirlEntity var6 && var6.method_5805()) {
               double var7 = var6.method_5858(client.field_1724);
               if (var7 < var2) {
                  var2 = var7;
                  var1 = var6;
               }
            }
         }

         return var1;
      } else {
         return null;
      }
   }

   private re() {
   }

   public static boolean request(class_310 client, Consumer<byte[]> ready) {
      if (broken || whenReady != null) {
         return false;
      } else if (!cH.isGirlPointOfView()) {
         return false;
      } else {
         GirlEntity var2 = nearest(client);
         if (var2 == null) {
            return false;
         } else {
            previousCamera = client.method_1560();
            whenReady = ready;
            armedAt = client.field_1724 == null ? 0 : client.field_1724.field_6012;
            client.method_1504(var2);
            return true;
         }
      }
   }

   private static void grab() {
      if (whenReady != null) {
         class_310 var0 = class_310.method_1551();
         Consumer var1 = whenReady;
         byte[] var2 = null;

         try {
            class_1011 var3 = class_318.method_1663(var0.method_1522());

            try {
               var2 = rf.encode(var3);
            } catch (Throwable var12) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var11) {
                     var12.addSuppressed(var11);
                  }
               }

               throw var12;
            }

            if (var3 != null) {
               var3.close();
            }
         } catch (Throwable var13) {
            broken = true;
            System.err.println(var13 + "");
         } finally {
            restore(var0);
         }

         var1.accept(var2);
      }
   }

   private static void watchdog(class_310 client) {
      if (whenReady != null && client.field_1724 != null) {
         if (client.field_1724.field_6012 - armedAt >= 10) {
            Consumer var1 = whenReady;
            restore(client);
            var1.accept(null);
         }
      }
   }

   public static void init() {
      WorldRenderEvents.END.register((End)context -> grab());
      ClientTickEvents.END_CLIENT_TICK.register(re::watchdog);
   }
}
