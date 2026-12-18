package ru.bonfiemod.obf;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Join;
import net.minecraft.class_1799;
import net.minecraft.class_18;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class AI extends class_18 {
   private final Set<UUID> given = new HashSet<>();
   private static final String NBT_LIST = "Given";
   private static final String KEY = "bonfie_guidebook";

   private static AI get(MinecraftServer server) {
      return (AI)server.method_30002().method_17983().method_17924(AI::fromNbt, AI::new, "bonfie_guidebook");
   }

   public static void register() {
      ServerPlayConnectionEvents.JOIN.register((Join)(handler, sender, server) -> grantIfNeeded(server, handler.field_14140));
   }

   private static AI fromNbt(class_2487 nbt) {
      AI var1 = new AI();
      class_2499 var2 = nbt.method_10554("Given", 8);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         try {
            var1.given.add(UUID.fromString(var2.method_10608(var3)));
         } catch (IllegalArgumentException var5) {
         }
      }

      return var1;
   }

   private static void grantIfNeeded(MinecraftServer server, class_3222 player) {
      AI var2 = get(server);
      if (var2.given.add(player.method_5667())) {
         var2.method_80();
         class_1799 var3 = new class_1799(CH.GUIDEBOOK);
         if (!player.method_31548().method_7394(var3)) {
            player.method_7328(var3, false);
         }
      }
   }

   public class_2487 method_75(class_2487 nbt) {
      class_2499 var2 = new class_2499();

      for (UUID var4 : this.given) {
         var2.add(class_2519.method_23256(var4.toString()));
      }

      nbt.method_10566("Given", var2);
      return nbt;
   }
}
