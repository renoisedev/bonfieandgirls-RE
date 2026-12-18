package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.ai.AiTaskOffer;
import ru.bonfiemod.chatter.SpeechPriority;

public final class I {
   private static long backoffUntil = -2305843009213693952L;
   private static final Map<UUID, Long> LAST_BY_GIRL = new HashMap<>();
   private static final Set<UUID> IN_FLIGHT = new HashSet<>();
   private static long lastRequestTick = -2305843009213693952L;
   private static final int BACKOFF_TICKS = 1200;

   private static String promptFor(H event) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","React to this event now: ">(event.describe());
   }

   public static boolean canOverride(GirlEntity girl, class_3222 player, SpeechPriority priority) {
      u var3 = u.get();
      if (!var3.isEnabled() || !var3.isEventLines()) {
         return false;
      } else if (!priority.isUnsolicited()) {
         return false;
      } else if (!ready(var3, girl, player)) {
         return false;
      } else {
         MinecraftServer var4 = girl.method_37908().method_8503();
         return var4.method_3780() - lastRequestTick >= var3.getEventGapSeconds() * 20L;
      }
   }

   private I() {
   }

   private static boolean ready(u config, GirlEntity girl, class_3222 player) {
      if (!config.resolveFor(player == null ? null : player.method_5667()).isUsable()) {
         return false;
      } else {
         MinecraftServer var3 = girl.method_37908().method_8503();
         if (var3 == null) {
            return false;
         } else {
            long var4 = var3.method_3780();
            return var4 < backoffUntil ? false : !IN_FLIGHT.contains(girl.method_5667());
         }
      }
   }

   public static void override(GirlEntity girl, class_3222 player, class_2561 canned, H event, SpeechPriority priority, String tag, boolean forceVoice) {
      u var7 = u.get();
      MinecraftServer var8 = girl.method_37908().method_8503();
      if (var8 == null) {
         co.enqueueDeferred(girl, player, canned, priority, tag, forceVoice);
      } else {
         long var9 = var8.method_3780();
         IN_FLIGHT.add(girl.method_5667());
         lastRequestTick = var9;
         LAST_BY_GIRL.put(girl.method_5667(), var9);
         String var11 = Q.buildForEvent(var7, ah.capture(girl, player), event, canned.getString(), L.rule(player), ah.instructionFor(girl));
         UUID var12 = girl.method_5667();
         UUID var13 = player.method_5667();
         s.askWithFailover(var7.chainFor(var13), var7, var11, List.of(), promptFor(event), m.NONE, C.EVENT)
            .whenComplete((reply, error) -> var8.execute(() -> finish(var8, var12, var13, girl, canned, priority, tag, forceVoice, reply, error)));
      }
   }

   private static void finish(
      MinecraftServer server,
      UUID girlId,
      UUID playerId,
      GirlEntity girl,
      class_2561 canned,
      SpeechPriority priority,
      String tag,
      boolean forceVoice,
      String reply,
      Throwable error
   ) {
      IN_FLIGHT.remove(girlId);
      class_3222 var10 = server.method_3760().method_14602(playerId);
      if (var10 != null) {
         if (error != null) {
            backoffUntil = server.method_3780() + 1200;
            System.err.println(error + "");
            co.enqueueDeferred(girl, var10, canned, priority, tag, forceVoice);
         } else {
            String var11 = AiTaskOffer.parse(T.parse(reply).dialogue(), girl).text();
            String var12 = p.sanitize(var11, u.get().getMaxReplyChars());
            if (var12 != null && !var12.isBlank()) {
               co.enqueueDeferred(girl, var10, class_2561.method_43470(var12), priority, tag, true);
            } else {
               co.enqueueDeferred(girl, var10, canned, priority, tag, forceVoice);
            }
         }
      }
   }

   public static boolean canOverrideGreeting(GirlEntity girl, class_3222 player) {
      u var2 = u.get();
      return !var2.isEnabled() ? false : ready(var2, girl, player);
   }

   public static void override(GirlEntity girl, class_3222 player, class_2561 canned, H event, SpeechPriority priority, String tag) {
      override(girl, player, canned, event, priority, tag, false);
   }

   public static void forget(UUID girlId) {
      IN_FLIGHT.remove(girlId);
      LAST_BY_GIRL.remove(girlId);
   }
}
