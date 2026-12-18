package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;

public final class B {
   private static final Map<UUID, Long> NEXT_TRY = new HashMap<>();
   private static final int POLL_TICKS = 200;
   private static final long LATEST_TIME_OF_DAY = 12000L;
   private static final Set<UUID> IN_FLIGHT = new HashSet<>();
   private static final int RETRY_TICKS = 6000;

   private static GirlEntity findGirl(MinecraftServer server, UUID girlId) {
      for (class_3218 var3 : server.method_3738()) {
         if (var3.method_14190(girlId) instanceof GirlEntity var4) {
            return var4;
         }
      }

      return null;
   }

   private static void finish(MinecraftServer server, UUID playerId, UUID girlId, long day, String reply, Throwable error) {
      IN_FLIGHT.remove(girlId);
      if (error == null && reply != null) {
         GirlEntity var7 = findGirl(server, girlId);
         if (var7 != null && var7.method_5805() && !var7.isPoweredOff() && var7.isAutonomous()) {
            if (today(var7) == day) {
               T var8 = T.parse(reply);
               ux var9 = null;

               for (S var11 : var8.actions()) {
                  var9 = ux.byId(var11.id());
                  if (var9 != null) {
                     break;
                  }
               }

               var7.setDayPlan(day, var9 == null ? "" : var9.getId());
               if (var9 != null) {
                  class_3222 var13 = server.method_3760().method_14602(playerId);
                  String var14 = p.sanitize(var8.dialogue(), u.get().getMaxReplyChars());
                  boolean var12 = var13 != null
                     && var14 != null
                     && !var14.isBlank()
                     && co.say(var7, var13, class_2561.method_43470(var14), SpeechPriority.RESPONSE, "ai_day_plan");
                  if (var12) {
                     var7.playTalkSound();
                  }

                  uz.decideAndApply(var7, !var12);
               }
            }
         }
      }
   }

   public static void tick(GirlEntity girl) {
      if (!girl.method_37908().field_9236 && girl.field_6012 % 200 == 0) {
         u var1 = u.get();
         if (var1.isEnabled() && var1.isDayPlan() && var1.isStructuredActions()) {
            if (girl.getDayPlanDay() != today(girl)) {
               if (girl.method_37908().method_8532() % 24000L <= 12000L) {
                  if (!girl.isPoweredOff() && !girl.method_6113() && girl.isChatEnabled()) {
                     if (girl.method_35057() instanceof class_3222 var2) {
                        if (var2.method_37908() == girl.method_37908()) {
                           if (!cd.isQuietPeriod(var2)) {
                              if (var1.resolveFor(var2.method_5667()).isUsable()) {
                                 UUID var6 = girl.method_5667();
                                 if (!IN_FLIGHT.contains(var6)) {
                                    MinecraftServer var4 = girl.method_37908().method_8503();
                                    if (var4 != null) {
                                       Long var5 = NEXT_TRY.get(var6);
                                       if (var5 == null || var4.method_3780() >= var5) {
                                          ask(var4, var2, girl, var1);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void ask(MinecraftServer server, class_3222 owner, GirlEntity girl, u config) {
      String var4 = Q.buildForDayPlan(
         config, ah.capture(girl, owner), aj.capture(girl), girl.getProfile().asPromptBlock(), L.rule(owner), ah.instructionFor(girl)
      );
      UUID var5 = girl.method_5667();
      UUID var6 = owner.method_5667();
      long var7 = today(girl);
      IN_FLIGHT.add(var5);
      NEXT_TRY.put(var5, server.method_3780() + 6000L);
      s.askWithFailover(config.chainFor(var6), config, var4, List.of(), "Plan your day.", m.NONE, C.CHAT)
         .whenComplete((reply, error) -> server.execute(() -> finish(server, var6, var5, var7, reply, error)));
   }

   public static ux plannedToday(GirlEntity girl) {
      return girl.getDayPlanDay() != today(girl) ? null : ux.byId(girl.getDayPlanActivity());
   }

   private B() {
   }

   public static long today(GirlEntity girl) {
      return girl.method_37908().method_8532() / 24000L;
   }
}
