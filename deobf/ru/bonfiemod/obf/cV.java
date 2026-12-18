package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class cV {
   private static double prevX;
   private static final int LENGTH = 30;
   private static double prevY;
   private static int ticksLeft;
   private static final double AMPLITUDE = 1.9;

   private cV() {
   }

   private static void tick(class_310 client) {
      if (ticksLeft > 0) {
         class_746 var1 = client.field_1724;
         if (var1 == null) {
            ticksLeft = 0;
         } else {
            ticksLeft--;
            double var2 = (30 - ticksLeft) / 30.0;
            double var4 = 1.0 - var2;
            double var6 = 1.9 * var4 * Math.sin(var2 * Math.PI * 6.0);
            double var8 = 1.14 * var4 * Math.sin(var2 * Math.PI * 12.0);
            var1.method_5872(var6 - prevX, var8 - prevY);
            prevX = var6;
            prevY = var8;
            if (ticksLeft == 0) {
               var1.method_5872(-prevX, -prevY);
               prevX = 0.0;
               prevY = 0.0;
            }
         }
      }
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> tick(client));
   }

   public static void begin() {
      ticksLeft = 30;
      prevX = 0.0;
      prevY = 0.0;
   }
}
