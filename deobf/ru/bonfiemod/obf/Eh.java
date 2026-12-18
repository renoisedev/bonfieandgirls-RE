package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.Disconnect;
import net.minecraft.class_2960;

public final class Eh {
   private static final Map<UUID, List<Ei>> BY_PLAYER = new HashMap<>();
   private static boolean registered;

   public static void set(UUID playerId, List<Ei> tracks) {
      BY_PLAYER.put(playerId, Ei.sanitize(tracks));
   }

   public static List<Ei> get(UUID playerId) {
      return BY_PLAYER.getOrDefault(playerId, List.of());
   }

   public static boolean has(UUID playerId, class_2960 soundId) {
      for (Ei var3 : get(playerId)) {
         if (var3.soundId().equals(soundId)) {
            return true;
         }
      }

      return false;
   }

   public static void register() {
      if (!registered) {
         registered = true;
         ServerPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, server) -> BY_PLAYER.remove(handler.field_14140.method_5667()));
      }
   }

   private Eh() {
   }
}
