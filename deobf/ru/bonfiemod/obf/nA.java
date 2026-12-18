package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_310;

public final class nA {
   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(Ev.HOME_MAP, (client, handler, buf, sender) -> {
         int var4 = buf.readInt();
         BI var5 = BI.read(buf);
         client.execute(() -> apply(client, var4, var5));
      });
   }

   private nA() {
   }

   private static void apply(class_310 client, int entityId, BI layout) {
      if (client.field_1755 instanceof ib var3 && var3.entityId() == entityId) {
         var3.refresh(layout);
      } else {
         client.method_1507(new ib(entityId, layout));
      }
   }
}
