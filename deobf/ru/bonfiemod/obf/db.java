package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.End;
import net.minecraft.class_310;

public final class db {
   private static final int HOLD = 20;
   private static int fade;
   private static final int FADE = 100;

   public static void init() {
      ClientPlayNetworking.registerGlobalReceiver(GN.OPEN, (client, handler, buf, sender) -> client.execute(() -> client.method_1507(new lu())));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (fade > 0) {
            fade--;
         }
      });
      WorldRenderEvents.END.register((End)context -> {
         if (fade > 0) {
            float var1 = fade > 100 ? 1.0F : fade / 100.0F;
            int var2 = Math.max(0, Math.min(255, (int)(var1 * 255.0F)));
            dT.draw(class_310.method_1551(), (ctx, w, h) -> ctx.method_25294(0, 0, w, h, var2 << 24));
         }
      });
   }

   public static void startFade() {
      fade = 120;
   }

   private db() {
   }
}
