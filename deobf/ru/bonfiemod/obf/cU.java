package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_5321;

public final class cU {
   private static final int LENGTH = 40;
   private static class_5321<class_1937> lastWorld;
   private static int ticksLeft;

   private cU() {
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         if (client.field_1724 == null) {
            lastWorld = null;
         } else {
            class_5321 var1 = client.field_1724.method_37908().method_27983();
            if (lastWorld != null && !lastWorld.equals(var1) && LD.isInner(client.field_1724.method_37908())) {
               ticksLeft = 40;
            }

            lastWorld = var1;
            if (ticksLeft > 0) {
               ticksLeft--;
            }
         }
      });
      HudRenderCallback.EVENT.register((HudRenderCallback)(ctx, tickDelta) -> {
         if (ticksLeft > 0) {
            class_310 var2 = class_310.method_1551();
            float var3 = ticksLeft / 40.0F;
            int var4 = (int)(var3 * var3 * 255.0F);
            ctx.method_25294(0, 0, var2.method_22683().method_4486(), var2.method_22683().method_4502(), var4 << 24);
         }
      });
   }
}
