package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class am {
   static final int TIMEOUT_TICKS = 30;
   static final af INBOX = new af(786432, 48, 200);
   static final Map<UUID, al> WAITING = new HashMap<>();
   static int nextToken = 1;
   static final String[] CUES = new String[]{
      "как тебе",
      "как я выгл",
      "оцени",
      "нравится ли",
      "нравится тебе",
      "смотри",
      "посмотри",
      "видишь",
      "что скажешь",
      "как выгляд",
      "мой дом",
      "моя база",
      "мой наряд",
      "моя броня",
      "мой меч",
      "постро",
      "look at",
      "how do i look",
      "do you like",
      "what do you think of",
      "see this",
      "check this",
      "my house",
      "my base",
      "my outfit",
      "my armor",
      "my armour",
      "rate my",
      "built"
   };

   public static void forgetPlayer(UUID playerId) {
      al var1 = WAITING.remove(playerId);
      if (var1 != null) {
         var1.whenReady.accept(null);
      }

      INBOX.forgetPlayer(playerId);
   }

   public static boolean wanted(String question) {
      u var1 = u.get();
      if (!var1.isVisionEnabled()) {
         return false;
      } else if (var1.isVisionAlways()) {
         return true;
      } else if (question != null && !question.isBlank()) {
         String var2 = question.toLowerCase(Locale.ROOT);

         for (String var6 : CUES) {
            if (var2.contains(var6)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static void request(class_3222 player, Consumer<byte[]> whenReady) {
      MinecraftServer var2 = player.method_5682();
      if (var2 == null) {
         whenReady.accept(null);
      } else {
         al var3 = WAITING.remove(player.method_5667());
         if (var3 != null) {
            var3.whenReady.accept(null);
         }

         int var4 = nextToken++;
         WAITING.put(player.method_5667(), new al(var4, whenReady, var2.method_3780() + 30));
         Ev.sendScreenshotRequest(player, var4);
      }
   }

   public static void acceptChunk(class_3222 player, int token, int index, int total, byte[] data) {
      MinecraftServer var5 = player.method_5682();
      if (var5 != null) {
         al var6 = WAITING.get(player.method_5667());
         if (var6 != null && var6.token == token) {
            byte[] var7 = INBOX.accept(player.method_5667(), token, index, total, data, var5.method_3780());
            if (var7 != null) {
               WAITING.remove(player.method_5667());
               var6.whenReady.accept(var7);
            }
         }
      }
   }

   static void tick(MinecraftServer server) {
      if (!WAITING.isEmpty()) {
         int var1 = server.method_3780();
         Iterator<java.util.Map.Entry<java.util.UUID, al>> var2 = WAITING.entrySet().iterator();

         while (var2.hasNext()) {
            Entry<java.util.UUID, al> var3 = (Entry)var2.next();
            if (var1 >= ((al)var3.getValue()).deadline) {
               var2.remove();
               INBOX.forgetPlayer((UUID)var3.getKey());
               ((al)var3.getValue()).whenReady.accept(null);
            }
         }

         INBOX.sweep(var1);
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(am::tick);
   }

   am() {
   }
}
