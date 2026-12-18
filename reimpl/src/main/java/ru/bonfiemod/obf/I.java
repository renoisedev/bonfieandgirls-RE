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
import net.minecraft.class_1657;
import ru.bonfiemod.obf.C;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.H;
import ru.bonfiemod.obf.L;
import ru.bonfiemod.obf.Q;
import ru.bonfiemod.obf.T;
import ru.bonfiemod.obf.ah;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.m;
import ru.bonfiemod.obf.p;
import ru.bonfiemod.obf.s;
import ru.bonfiemod.obf.u;

public final class I {
   static long backoffUntil = -2305843009213693952L;
   static final Map<UUID, Long> LAST_BY_GIRL = new HashMap<>();
   static final Set<UUID> IN_FLIGHT = new HashSet<>();
   static long lastRequestTick = -2305843009213693952L;
   static final int BACKOFF_TICKS = 1200;

   static String promptFor(H event) {
      return "React to this event now: " + (event.describe());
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

   I() {
   }

   static boolean ready(u config, GirlEntity girl, class_3222 player) {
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

   static void finish(MinecraftServer minecraftServer, UUID uUID, UUID uUID2, GirlEntity girlEntity, class_2561 class_25612, SpeechPriority speechPriority, String string, boolean bl, String string2, Throwable throwable) {
        IN_FLIGHT.remove(uUID);
        class_3222 class_32222 = minecraftServer.method_3760().method_14602(uUID2);
        if (class_32222 == null) {
            return;
        }
        if (throwable != null) {
            backoffUntil = minecraftServer.method_3780() + 1200;
            System.err.println((String)((Object)("[Bonfie] Реплика на событие не сочинилась, минуту говорю заготовками — " + ((Throwable)throwable))));
            co.enqueueDeferred(girlEntity, class_32222, class_25612, speechPriority, string, bl);
            return;
        }
        String string3 = AiTaskOffer.parse(T.parse(string2).dialogue(), girlEntity).text();
        String string4 = p.sanitize(string3, u.get().getMaxReplyChars());
        if (string4 == null || string4.isBlank()) {
            co.enqueueDeferred(girlEntity, class_32222, class_25612, speechPriority, string, bl);
            return;
        }
        co.enqueueDeferred(girlEntity, class_32222, (class_2561)class_2561.method_43470((String)string4), speechPriority, string, true);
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
