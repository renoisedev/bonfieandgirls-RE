package ru.bonfiemod.obf;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import net.minecraft.class_3675.class_307;

public final class cL {
   private static int total;
   private static int ticksLeft;
   private static class_304 repeatKey;

   public static void hide() {
      ticksLeft = 0;
      total = 0;
   }

   public static boolean visible() {
      return ticksLeft > 0;
   }

   private cL() {
   }

   private static void show(int window) {
      total = Math.max(1, window);
      ticksLeft = total;
   }

   public static void draw(class_332 ctx, class_310 client, int width, int bottom) {
      if (ticksLeft > 0 && repeatKey != null) {
         int var4 = Math.min(4, total - ticksLeft);
         int var5 = (int)(255.0 * Math.min(1.0, var4 / 4.0));
         if (var5 > 8) {
            class_2561 var6 = repeatKey.method_16007();
            class_5250 var7 = class_2561.method_43471("bonfie.contact.repeat_prompt");
            int var8 = Math.max(18, client.field_1772.method_27525(var6) + 10);
            byte var9 = 18;
            int var10 = width / 2;
            int var11 = bottom - 16;
            int var12 = var11 - var9 - 6;
            int var13 = var10 - var8 / 2;
            ctx.method_25294(var13, var12, var13 + var8, var12 + var9, var5 / 2 << 24);
            int var14 = var5 << 24 | 16777215;
            ctx.method_25294(var13, var12, var13 + var8, var12 + 1, var14);
            ctx.method_25294(var13, var12 + var9 - 1, var13 + var8, var12 + var9, var14);
            ctx.method_25294(var13, var12, var13 + 1, var12 + var9, var14);
            ctx.method_25294(var13 + var8 - 1, var12, var13 + var8, var12 + var9, var14);
            ctx.method_27534(client.field_1772, var6, var10, var12 + 5, var5 << 24 | 16777215);
            ctx.method_27534(client.field_1772, var7, var10, var11, var5 << 24 | 16777215);
            int var15 = Math.max(var8, client.field_1772.method_27525(var7));
            int var16 = var10 - var15 / 2;
            int var17 = (int)(var15 * ((double)ticksLeft / total));
            int var18 = var11 + 12;
            ctx.method_25294(var16, var18, var16 + var15, var18 + 1, var5 / 3 << 24 | 16777215);
            ctx.method_25294(var16, var18, var16 + var17, var18 + 1, var5 << 24 | 16777215);
         }
      }
   }

   public static void register() {
      repeatKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.spank_again", class_307.field_1668, 82, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         boolean var1 = false;

         while (repeatKey.method_1436()) {
            var1 = true;
         }

         if (ticksLeft > 0) {
            if (var1) {
               ClientPlayNetworking.send(Ev.CONTACT_REPEAT, PacketByteBufs.create());
               hide();
            } else {
               ticksLeft--;
            }
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.CONTACT_PROMPT, (client, handler, buf, sender) -> {
         boolean var4 = buf.readBoolean();
         int var5 = buf.readInt();
         client.execute(() -> {
            if (var4) {
               show(var5);
            } else {
               hide();
            }
         });
      });
   }
}
