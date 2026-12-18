package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675.class_307;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class dn {
   private static class_304 remoteKey;

   public static xY nearestPoppi(class_310 client) {
      xY var1 = null;
      double var2 = 4096.0;

      for (class_1297 var5 : client.field_1687.method_18112()) {
         if (var5 instanceof xY var6 && var6.getVariant() == CompanionVariant.POPPI && var6.method_6171(client.field_1724)) {
            double var7 = var6.method_5858(client.field_1724);
            if (var7 < var2) {
               var1 = var6;
               var2 = var7;
            }
         }
      }

      return var1;
   }

   public static void register() {
      remoteKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.circus_remote", class_307.field_1668, 74, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         while (remoteKey.method_1436()) {
            if (client.field_1724 != null && client.field_1687 != null && client.field_1755 == null) {
               xY var1 = nearestPoppi(client);
               if (var1 == null) {
                  client.field_1724.method_7353(class_2561.method_43471("bonfie.circus.remote.none"), true);
               } else {
                  cC.request(var1.method_5628(), "remote");
               }
            }
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(zg.LIST, (client, handler, buffer, sender) -> {
         int var4 = buffer.readInt();
         boolean var5 = buffer.readBoolean();
         boolean var6 = buffer.readBoolean();
         int var7 = buffer.method_10816();
         ArrayList var8 = new ArrayList(var7);

         for (int var9 = 0; var9 < var7; var9++) {
            var8.add(new lG(buffer.readByte(), buffer.method_10811(), buffer.readByte(), buffer.method_19772()));
         }

         client.execute(() -> {
            if (client.field_1755 instanceof lH var5x && var5x.entityId() == var4) {
               var5x.update(var8, var6);
            } else if (var5) {
               client.method_1507(new lH(var4, var8, var6));
            }
         });
      });
   }

   private dn() {
   }
}
