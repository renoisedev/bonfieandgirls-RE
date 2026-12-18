package ru.bonfiemod.obf;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_2540;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class N {
   private static final Map<UUID, Integer> NEXT = new HashMap<>();
   public static final class_2960 REQUEST = new class_2960("bonfie", "ai_mail_request");
   private static final Set<UUID> PENDING = new HashSet<>();
   public static final class_2960 RESULT = new class_2960("bonfie", "ai_mail_result");

   private static GirlEntity owned(MinecraftServer server, class_3222 player, UUID id) {
      for (class_3218 var4 : server.method_3738()) {
         if (var4.method_14190(id) instanceof GirlEntity var5 && var5.method_5805() && var5.method_6171(player)) {
            return var5;
         }
      }

      return null;
   }

   public static void register() {
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         NEXT.clear();
         PENDING.clear();
      });
      ServerPlayNetworking.registerGlobalReceiver(REQUEST, (server, player, handler, buf, response) -> {
         long var5 = buf.readLong();
         UUID var7 = buf.method_10790();
         UUID var8 = buf.method_10790();
         server.execute(() -> request(server, player, var5, var7, var8));
      });
   }

   private static void request(MinecraftServer server, class_3222 player, long nonce, UUID fromId, UUID toId) {
      UUID var6 = player.method_5667();
      GirlEntity var7 = owned(server, player, fromId);
      GirlEntity var8 = owned(server, player, toId);
      u var9 = u.get();
      if (enabled(var6)
         && var7 != null
         && var8 != null
         && var7 != var8
         && !var7.girlAssetId().equals(var8.girlAssetId())
         && !PENDING.contains(var6)
         && server.method_3780() >= NEXT.getOrDefault(var6, Integer.MIN_VALUE)
         && var9.resolveFor(var6).isUsable()) {
         PENDING.add(var6);
         NEXT.put(var6, server.method_3780() + 2400);
         String var10 = prompt(var7, var8, player);
         s.askWithFailover(var9.chainFor(var6), var9, var10, List.of(), "Напиши новое личное письмо подруге по заданию.", m.NONE, C.CHAT)
            .whenComplete((raw, error) -> server.execute(() -> {
               PENDING.remove(var6);
               class_3222 var9x = server.method_3760().method_14602(var6);
               if (var9x != null && var9x == player) {
                  M var10x = error == null && enabled(var6) && owned(server, player, fromId) != null && owned(server, player, toId) != null ? parse(raw) : null;
                  reply(var9x, nonce, var10x);
               }
            }));
      } else {
         reply(player, nonce, null);
      }
   }

   public static M parse(String raw) {
      if (raw != null && !raw.isBlank()) {
         T var1 = T.parse(raw);
         String var2 = p.sanitize(var1.dialogue(), 80);
         String var3 = var1.reply() == null
            ? null
            : String.join("\n\n", Arrays.stream(var1.reply().split("\\R\\s*\\R")).map(part -> p.sanitize(part, 1800)).filter(part -> !part.isBlank()).toList());
         if (var3 != null && var3.length() > 1800) {
            var3 = var3.substring(0, 1800);
         }

         return var2 != null
               && var2.length() >= 3
               && var3 != null
               && var3.length() >= 40
               && !var2.startsWith("bonfie.")
               && !var3.startsWith("bonfie.")
               && !var3.startsWith("{")
            ? new M(var2, var3)
            : null;
      } else {
         return null;
      }
   }

   private static void reply(class_3222 player, long nonce, M letter) {
      class_2540 var4 = PacketByteBufs.create();
      var4.writeLong(nonce);
      var4.writeBoolean(letter != null);
      if (letter != null) {
         var4.method_10788(letter.subject(), 80);
         var4.method_10788(letter.body(), 1800);
      }

      ServerPlayNetworking.send(player, RESULT, var4);
   }

   public static String prompt(GirlEntity from, GirlEntity to, class_3222 player) {
      return ah.nameFor(from)
         + ah.characterFor(from)
         + ah.instructionFor(from)
         + ah.nameFor(to)
         + ah.characterFor(to)
         + ah.instructionFor(to)
         + ah.capture(from, player).asPromptBlock()
         + L.rule(player);
   }

   private N() {
   }

   public static boolean enabled(UUID owner) {
      return u.get().isEnabled() && P.isMailLetters(owner);
   }
}
