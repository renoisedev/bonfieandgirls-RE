package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.ai.AiTask;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;

public final class J {
   private static final Map<UUID, Integer> NEXT_BY_GIRL = new HashMap<>();
   private static final Map<String, Boolean> LAST_RAIN = new HashMap<>();
   private static final int RETRY_TICKS = 1200;
   private static final int GAP_TICKS = 30000;
   private static final Map<String, Integer> RAIN_CHANGED_AT = new HashMap<>();
   private static final int PLAYER_GAP_TICKS = 12000;
   private static final Map<UUID, Integer> NEXT_BY_PLAYER = new HashMap<>();
   private static final Set<UUID> IN_FLIGHT = new HashSet<>();
   private static final int POLL_TICKS = 200;
   private static final int WEATHER_FRESH_TICKS = 3600;
   private static final int IDLE_TICKS = 2400;
   private static final int BACKOFF_TICKS = 6000;
   private static final double RANGE = 12.0;
   private static final int GAP_JITTER_TICKS = 18000;
   private static final int SETTLE_TICKS = 6000;

   private static int weatherChangedAt(class_3218 world) {
      return RAIN_CHANGED_AT.getOrDefault(world.method_27983().method_29177().toString(), -1073741824);
   }

   public static void forgetPlayer(UUID playerId) {
      NEXT_BY_PLAYER.remove(playerId);
      IN_FLIGHT.remove(playerId);
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (server.method_3780() % 200 == 0) {
            u var1 = u.get();
            if (var1.isEnabled() && var1.isInitiative() && var1.isStructuredActions()) {
               trackWeather(server);
               if (!recentlyRefused(server)) {
                  for (class_3222 var3 : server.method_3760().method_14571()) {
                     tryOffer(server, var3, var1);
                  }
               }
            }
         }
      });
   }

   private static void trackWeather(MinecraftServer server) {
      int var1 = server.method_3780();

      for (class_3218 var3 : server.method_3738()) {
         String var4 = var3.method_27983().method_29177().toString();
         boolean var5 = var3.method_8419();
         Boolean var6 = LAST_RAIN.put(var4, var5);
         if (var6 != null && var6 != var5) {
            RAIN_CHANGED_AT.put(var4, var1);
         }
      }
   }

   private static void finish(MinecraftServer server, UUID playerId, UUID girlId, String reply, Throwable error) {
      IN_FLIGHT.remove(playerId);
      if (error == null && reply != null) {
         class_3222 var5 = server.method_3760().method_14602(playerId);
         if (var5 != null) {
            GirlEntity var6 = findGirl(server, girlId);
            if (var6 != null && var6.method_5805() && !var6.isPoweredOff()) {
               T var7 = T.parse(reply);
               String var8 = p.sanitize(var7.dialogue(), u.get().getMaxReplyChars());
               if (var8 != null && !var8.isBlank()) {
                  boolean var9 = co.say(var6, var5, class_2561.method_43470(var8), SpeechPriority.REACTION, "ai_initiative");
                  if (var9) {
                     var6.playTalkSound();
                     i.run(var6, var5, var7);
                  }
               }
            }
         }
      }
   }

   private static void tryOffer(MinecraftServer server, class_3222 player, u config) {
      int var3 = server.method_3780();
      UUID var4 = player.method_5667();
      if (config.resolveFor(var4).isUsable()) {
         if (!IN_FLIGHT.contains(var4)) {
            Integer var5 = NEXT_BY_PLAYER.get(var4);
            if (var5 == null || var3 >= var5) {
               if (!cd.isQuietPeriod(player)) {
                  GirlEntity var6 = pick(player, var3);
                  if (var6 != null) {
                     String var7 = topicFor(var6, player, var3);
                     if (var7 == null) {
                        NEXT_BY_PLAYER.put(var4, var3 + 1200);
                     } else {
                        NEXT_BY_GIRL.put(var6.method_5667(), var3 + 30000 + var6.method_6051().method_43048(18000));
                        NEXT_BY_PLAYER.put(var4, var3 + 12000);
                        ask(server, player, var6, config, var7);
                     }
                  }
               }
            }
         }
      }
   }

   private J() {
   }

   private static GirlEntity findGirl(MinecraftServer server, UUID girlId) {
      for (class_3218 var3 : server.method_3738()) {
         if (var3.method_14190(girlId) instanceof GirlEntity var4) {
            return var4;
         }
      }

      return null;
   }

   private static GirlEntity pick(class_3222 player, int now) {
      if (player.method_37908() instanceof class_3218 var2) {
         for (GirlEntity var4 : var2.method_18198(
            class_5575.method_31795(GirlEntity.class), g -> g.method_5805() && g.method_6181() && g.method_6171(player) && g.method_5858(player) <= 144.0
         )) {
            if (suitable(var4, now)) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static String topicFor(GirlEntity girl, class_3222 player, int now) {
      class_5819 var3 = girl.method_6051();
      float var4 = Eg.of(girl);
      if (var4 < -20.0F && var3.method_43057() < 0.4F) {
         return "you feel low and you would like him to simply be near for a while";
      } else if (girl.getDurability() < 40 && var3.method_43057() < 0.2F) {
         return girl.getDurability() + "";
      } else if (girl.method_37908() instanceof class_3218 var5 && now - weatherChangedAt(var5) < 3600 && var3.method_43057() < 0.25F) {
         return var5.method_8419() ? "the rain has just started" : "the rain has just stopped";
      } else {
         Fm var7 = girl.getProfile().getPrediction();
         if (var7 != null && var3.method_43057() < 0.3F) {
            return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","you have noticed his habits and suspect he is about to "," — you may ask him about it">(
               var7.action().getId()
            );
         } else if (var4 > 50.0F && var3.method_43057() < 0.2F) {
            return "you are unusually happy right now and want to say so";
         } else {
            return girl.ticksSinceInteraction() > 2400 && var3.method_43057() < 0.3F
               ? "he has been silent for a long while and you are wondering if he is all right"
               : null;
         }
      }
   }

   private static boolean suitable(GirlEntity girl, int now) {
      if (girl.isPoweredOff()) {
         return false;
      } else if (!girl.isChatEnabled()) {
         return false;
      } else if (girl.field_6012 < 6000) {
         return false;
      } else {
         Integer var2 = NEXT_BY_GIRL.get(girl.method_5667());
         if (var2 != null && now < var2) {
            return false;
         } else if (girl.method_5968() != null) {
            return false;
         } else if (girl.hasRider() || girl.isHeldStill()) {
            return false;
         } else if (girl.isLyingInBed() || girl.method_6172()) {
            return false;
         } else if (girl.isStormScared()) {
            return false;
         } else if (girl.getTrip().isOnTrip()) {
            return false;
         } else {
            BonfieMode var3 = girl.getMode();
            return var3 == BonfieMode.FOLLOW || var3 == BonfieMode.WANDER || var3 == BonfieMode.REST;
         }
      }
   }

   private static boolean recentlyRefused(MinecraftServer server) {
      D var1 = F.report(C.CHAT);
      if (!var1.hasError()) {
         return false;
      } else {
         long var2 = (System.currentTimeMillis() - var1.lastErrorAt()) / 1000L;
         return var2 * 20L < 6000L;
      }
   }

   private static void ask(MinecraftServer server, class_3222 player, GirlEntity girl, u config, String topic) {
      String var5 = Q.buildForInitiative(
         config,
         ah.capture(girl, player),
         aj.capture(girl),
         girl.getProfile().asPromptBlock(),
         topic,
         AiTask.idsFor(girl),
         K.idsFor(girl),
         L.rule(player),
         ah.instructionFor(girl)
      );
      UUID var6 = player.method_5667();
      UUID var7 = girl.method_5667();
      IN_FLIGHT.add(var6);
      s.askWithFailover(config.chainFor(var6), config, var5, List.of(), "Look around and decide.", m.NONE, C.CHAT)
         .whenComplete((reply, error) -> server.execute(() -> finish(server, var6, var7, reply, error)));
   }
}
