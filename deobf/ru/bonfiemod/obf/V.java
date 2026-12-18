package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;

public final class V {
   private static final int POLL_TICKS = 200;
   private static final float CHANCE = 0.5F;
   private static final double RANGE = 12.0;
   private static final Map<UUID, Integer> NEXT_BY_PLAYER = new HashMap<>();
   private static final int BACKOFF_TICKS = 6000;
   private static final List<U> PENDING = new ArrayList<>();
   private static final int GAP_JITTER_TICKS = 24000;
   private static final int REPLY_DELAY_TICKS = 80;
   private static final int GAP_TICKS = 36000;

   private static void tryTalk(MinecraftServer server, class_3222 player, u config) {
      int var3 = server.method_3780();
      Integer var4 = NEXT_BY_PLAYER.get(player.method_5667());
      if (var4 == null || var3 >= var4) {
         if (!cd.isQuietPeriod(player)) {
            List var5 = pair(player);
            if (var5 != null) {
               NEXT_BY_PLAYER.put(player.method_5667(), var3 + 36000 + ((GirlEntity)var5.get(0)).method_6051().method_43048(24000));
               if (!(((GirlEntity)var5.get(0)).method_6051().method_43057() > 0.5F)) {
                  ask(server, player, (GirlEntity)var5.get(0), (GirlEntity)var5.get(1), config);
               }
            }
         }
      }
   }

   private static GirlEntity find(MinecraftServer server, UUID id) {
      for (class_3218 var3 : server.method_3738()) {
         if (var3.method_14190(id) instanceof GirlEntity var4) {
            return var4;
         }
      }

      return null;
   }

   private static List<GirlEntity> pair(class_3222 player) {
      if (!(player.method_37908() instanceof class_3218 var1)) {
         return null;
      } else {
         ArrayList var5 = new ArrayList();

         for (GirlEntity var4 : var1.method_18198(
            class_5575.method_31795(GirlEntity.class), g -> g.method_5805() && g.method_6181() && g.method_6171(player) && g.method_5858(player) <= 144.0
         )) {
            if (free(var4)) {
               var5.add(var4);
            }

            if (var5.size() >= 2) {
               break;
            }
         }

         if (var5.size() < 2) {
            return null;
         } else {
            return ((GirlEntity)var5.get(0)).method_5858((class_1297)var5.get(1)) > 144.0 ? null : var5;
         }
      }
   }

   public static void forgetPlayer(UUID playerId) {
      NEXT_BY_PLAYER.remove(playerId);
      PENDING.removeIf(pending -> pending.player().equals(playerId));
   }

   private static void ask(MinecraftServer server, class_3222 player, GirlEntity first, GirlEntity second, u config) {
      String var5 = Q.buildForDuet(
         config,
         ah.capture(first, player),
         ah.nameFor(first),
         ah.characterFor(first),
         ah.instructionFor(first),
         ah.nameFor(second),
         ah.characterFor(second),
         ah.instructionFor(second),
         L.rule(player)
      );
      UUID var6 = player.method_5667();
      UUID var7 = first.method_5667();
      UUID var8 = second.method_5667();
      s.askWithFailover(config.chainFor(var6), config, var5, List.of(), "Write their exchange.", m.NONE, C.CHAT)
         .whenComplete((reply, error) -> server.execute(() -> finish(server, var6, var7, var8, reply, error)));
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         flushPending(server);
         if (server.method_3780() % 200 == 0) {
            u var1 = u.get();
            if (var1.isEnabled() && var1.isSisterTalk() && var1.isStructuredActions()) {
               if (!recentlyRefused()) {
                  for (class_3222 var3 : server.method_3760().method_14571()) {
                     if (var1.resolveFor(var3.method_5667()).isUsable()) {
                        tryTalk(server, var3, var1);
                     }
                  }
               }
            }
         }
      });
   }

   private V() {
   }

   private static void flushPending(MinecraftServer server) {
      if (!PENDING.isEmpty()) {
         int var1 = server.method_3780();
         Iterator var2 = PENDING.iterator();

         while (var2.hasNext()) {
            U var3 = (U)var2.next();
            if (var1 >= var3.at()) {
               var2.remove();
               class_3222 var4 = server.method_3760().method_14602(var3.player());
               if (var4 != null) {
                  GirlEntity var5 = find(server, var3.girl());
                  if (var5 != null && var5.method_5805()) {
                     co.sayVoiced(var5, var4, var3.text(), SpeechPriority.AMBIENT, "sister_duet");
                     var5.playTalkSound();
                  }
               }
            }
         }
      }
   }

   private static void finish(MinecraftServer server, UUID playerId, UUID firstId, UUID secondId, String reply, Throwable error) {
      if (error == null && reply != null) {
         class_3222 var6 = server.method_3760().method_14602(playerId);
         if (var6 != null) {
            GirlEntity var7 = find(server, firstId);
            GirlEntity var8 = find(server, secondId);
            if (var7 != null && var8 != null) {
               T var9 = T.parse(reply);
               int var10 = u.get().getMaxReplyChars();
               String var11 = p.sanitize(var9.dialogue(), var10);
               String var12 = p.sanitize(var9.reply(), var10);
               if (var11 != null && !var11.isBlank() && var12 != null && !var12.isBlank()) {
                  if (co.sayVoiced(var7, var6, class_2561.method_43470(var11), SpeechPriority.AMBIENT, "sister_duet")) {
                     var7.playTalkSound();
                     PENDING.add(new U(playerId, secondId, class_2561.method_43470(var12), server.method_3780() + 80));
                  }
               }
            }
         }
      }
   }

   private static boolean free(GirlEntity girl) {
      if (!girl.isChatEnabled()) {
         return false;
      } else if (girl.method_5968() != null) {
         return false;
      } else if (girl.hasRider() || girl.isHeldStill()) {
         return false;
      } else if (!girl.isLyingInBed() && !girl.isStormScared()) {
         BonfieMode var1 = girl.getMode();
         return var1 == BonfieMode.FOLLOW || var1 == BonfieMode.WANDER || var1 == BonfieMode.REST;
      } else {
         return false;
      }
   }

   private static boolean recentlyRefused() {
      D var0 = F.report(C.CHAT);
      return !var0.hasError() ? false : (System.currentTimeMillis() - var0.lastErrorAt()) / 1000L * 20L < 6000L;
   }
}
