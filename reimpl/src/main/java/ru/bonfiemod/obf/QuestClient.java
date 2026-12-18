package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_3675.class_307;

public final class QuestClient {
   static class_304 questKey;

   public static void init() {
      questKey = KeyBindingHelper.registerKeyBinding(new class_304("key.bonfie.quest_list", class_307.field_1668, 73, "key.category.bonfie"));
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
         while (questKey.method_1436()) {
            if (client.field_1724 != null) {
               ClientPlayNetworking.send(Ev.REQUEST_QUESTS, PacketByteBufs.create());
            }
         }
      });
      ClientPlayNetworking.registerGlobalReceiver(Ev.QUEST_LIST, (client, handler, buf, sender) -> {
         UUID var4 = buf.readBoolean() ? buf.method_10790() : null;
         int var5 = buf.readInt();
         ArrayList var6 = new ArrayList(var5);

         for (int var7 = 0; var7 < var5; var7++) {
            byte var8 = buf.readByte();
            UUID var9 = buf.method_10790();
            class_2561 var10 = buf.method_10808();
            class_2561 var11 = buf.method_10808();
            class_2561 var12 = buf.method_10808();
            byte var13 = buf.readByte();
            int var14 = buf.readInt();
            boolean var15 = buf.readBoolean();
            int var16 = buf.method_10816();
            ArrayList var17 = new ArrayList(var16);

            for (int var18 = 0; var18 < var16; var18++) {
               var17.add(new jd(buf.method_10808(), buf.readBoolean()));
            }

            var6.add(new je(var8, var9, var10, var11, var12, var13, var14, var15, var17));
         }

         client.execute(() -> client.method_1507(new jf(var6, var4)));
      });
   }

   QuestClient() {
   }
}
