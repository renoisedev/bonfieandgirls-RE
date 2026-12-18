package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.survival.SecretEvent;
import ru.bonfiemod.survival.SurvivalEvent;

public final class HD {
   private static final int INTERVAL = 40;
   public static final double ACTIVATION_RADIUS = 12.0;
   private static final int DEATH_WINDOW = 5;
   private static int ticks;

   private static void checkGirl(MinecraftServer server, HN state, GirlEntity girl, long worldDay) {
      HM var5 = state.getOrCreate(girl.method_6139(), girl.girlAssetId(), worldDay);
      int var6 = state.dayOf(girl.method_6139(), girl.girlAssetId(), worldDay);
      SurvivalEvent var7 = null;

      for (SurvivalEvent var11 : SurvivalEvent.values()) {
         if (var11.day() > var6) {
            break;
         }

         if (!var5.isTriggered(var11.day())) {
            var7 = var11;
            break;
         }
      }

      class_3222 var12 = server.method_3760().method_14602(girl.method_6139());
      if (var12 != null && var12.method_37908() == girl.method_37908() && !(var12.method_5858(girl) > 144.0)) {
         if (var7 != null) {
            HK.startMilestone(girl, var12, var7, true);
         } else {
            HE.checkOffer(var12, girl, var6);
            rollSecret(state, var5, girl, var12, var6);
         }
      }
   }

   public static void register() {
      HB.register();
      ServerTickEvents.END_SERVER_TICK.register(HD::tick);
      ServerLivingEntityEvents.AFTER_DEATH.register((AfterDeath)(entity, source) -> {
         if (entity instanceof class_3222 var2) {
            noteDeath(var2);
         }
      });
   }

   private static void rollSecret(HN state, HM pair, GirlEntity girl, class_3222 owner, int day) {
      if (day >= 5) {
         if (state.claimSecretRoll(girl.method_6139(), girl.girlAssetId(), day)) {
            if (pair.getLastSecretDay() < 0 || day - pair.getLastSecretDay() >= 20) {
               SurvivalEvent var5 = SurvivalEvent.after(day);
               if (var5 == null || var5.day() - day > 3) {
                  if (pair.getLastEventDay() <= 0 || day - pair.getLastEventDay() > 3) {
                     if (!(girl.method_6051().method_43058() >= 0.02)) {
                        SecretEvent var6 = SecretEvent.pick(girl.method_6051());
                        if (HK.startSecret(girl, owner, var6, day, true)) {
                           state.noteSecret(girl.method_6139(), girl.girlAssetId(), day);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void tick(MinecraftServer server) {
      HK.tick(server);
      HB.tick(server);
      if (++ticks >= 40) {
         ticks = 0;
         long var1 = server.method_30002().method_8532() / 24000L;
         HN var3 = HN.get(server);

         for (class_3218 var5 : server.method_3738()) {
            for (GirlEntity var7 : var5.method_18198(
               class_5575.method_31795(GirlEntity.class),
               candidate -> candidate.method_5805()
                  && candidate.method_6181()
                  && candidate.method_6139() != null
                  && !candidate.isPoweredOff()
                  && !candidate.isDlcDormant()
            )) {
               checkGirl(server, var3, var7, var1);
            }
         }
      }
   }

   private HD() {
   }

   private static void noteDeath(class_3222 player) {
      MinecraftServer var1 = player.method_5682();
      if (var1 != null) {
         HN var2 = HN.get(var1);
         long var3 = var1.method_30002().method_8532() / 24000L;

         for (GirlEntity var6 : player.method_37908()
            .method_18023(
               class_5575.method_31795(GirlEntity.class),
               player.method_5829().method_1014(24.0),
               candidate -> candidate.method_5805() && candidate.method_6171(player)
            )) {
            HM var7 = var2.find(player.method_5667(), var6.girlAssetId());
            if (var7 != null) {
               int var8 = (int)Math.max(0L, var3 - var7.getCreationDay());
               SurvivalEvent var9 = SurvivalEvent.after(var8);
               if (var9 != null && var9.day() - var8 <= 5) {
                  String var10 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.survival.death.">(
                     var6.girlAssetId()
                  );
                  var6.sayTo(player, var10, SpeechPriority.REACTION, null);
                  return;
               }
            }
         }
      }
   }
}
