package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_7923;

public final class cz {
   private static double prevY;
   private static int nearUntil;
   private static double prevX;
   private static boolean inside;

   private static void tick(class_310 client) {
      class_746 var1 = client.field_1724;
      boolean var2 = var1 != null && client.field_1687 != null && isBody(client);
      if (!var2) {
         unwind(var1);
         inside = false;
      } else {
         inside = true;
         if (client.field_1687.method_8510() % 10L == 0L) {
            nearUntil = nearScreen(client) ? 12 : 0;
         } else if (nearUntil > 0) {
            nearUntil--;
         }

         double var3 = client.field_1687.method_8510();
         double var5 = (nearUntil > 0 ? 0.34 : 0.12) * (0.76 + 0.24 * Math.sin(var3 * 0.17));
         double var7 = Math.sqrt(var1.method_19538().method_1025(Lj.reactorCenter()));
         double var9 = Math.max(0.0, Math.min(1.0, (18.0 - var7) / 18.0));
         if (var9 > 0.0) {
            double var11 = 0.62 + 0.38 * Math.sin(var3 * 0.31) * Math.sin(var3 * 0.31);
            var5 += 2.75 * var9 * var9 * var11;
         }

         double var15 = var5 * Math.sin(var3 * 0.85);
         double var13 = var5 * 0.62 * Math.sin(var3 * 1.45);
         var1.method_5872(var15 - prevX, var13 - prevY);
         prevX = var15;
         prevY = var13;
      }
   }

   private static boolean isBody(class_310 client) {
      class_2960 var1 = client.field_1687.method_27983().method_29177();
      return "bonfie".equals(var1.method_12836()) && var1.method_12832().startsWith("body_");
   }

   private static void unwind(class_746 player) {
      if (inside && player != null) {
         player.method_5872(-prevX, -prevY);
         prevX = 0.0;
         prevY = 0.0;
      } else {
         prevX = 0.0;
         prevY = 0.0;
      }
   }

   private cz() {
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(cz::tick);
   }

   private static boolean nearScreen(class_310 client) {
      class_2338 var1 = client.field_1724.method_24515();

      for (class_2338 var3 : class_2338.method_10097(var1.method_10069(-5, -2, -5), var1.method_10069(5, 2, 5))) {
         class_2680 var4 = client.field_1687.method_8320(var3);
         class_2960 var5 = class_7923.field_41175.method_10221(var4.method_26204());
         if (var5 != null && "bonfie".equals(var5.method_12836())) {
            String var6 = var5.method_12832();
            if (var6.startsWith("terminal_") || var6.equals("global_terminal") || var6.equals("factory_screen")) {
               return true;
            }
         }
      }

      return false;
   }
}
