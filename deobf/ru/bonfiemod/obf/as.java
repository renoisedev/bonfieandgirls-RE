package ru.bonfiemod.obf;

import java.time.LocalDate;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1304;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5575;
import net.minecraft.class_5819;
import net.minecraft.server.MinecraftServer;

public final class as {
   public static final long MORNING_TIME = 6000L;
   private static long seenWorldDay = Long.MIN_VALUE;
   public static final double ACTIVATION_RADIUS = 15.0;
   private static final ar NO_EVENTS = new aq();
   private static LocalDate seenRealDate;
   public static final long EVENING_TIME = 18000L;
   private static int ticks;
   private static final long FIREWORK_INTERVAL = 1800L;
   private static ar events = NO_EVENTS;
   public static final int HAT_BONUS = 15;

   private static void checkGirls(MinecraftServer server, aM state, long worldDay, long timeOfDay) {
      for (class_3218 var7 : server.method_3738()) {
         for (GirlEntity var9 : var7.method_18198(
            class_5575.method_31795(GirlEntity.class), candidate -> candidate.method_5805() && candidate.method_6181() && candidate.method_6139() != null
         )) {
            if (var7.method_27983() == class_1937.field_25179) {
               aJ var10 = state.getOrCreateGirl(var9.method_6139(), var9.girlAssetId(), worldDay);
               if (timeOfDay >= 6000L) {
                  state.startGirlBirthday(var9.method_6139(), var9.girlAssetId(), worldDay);
               }

               if (var10.getActiveDay() != worldDay) {
                  var9.setBirthdayActive(false);
                  var9.setBirthdayFestivity(0);
                  updateFestiveHat(state, var9, var10, false);
               } else {
                  class_3222 var11 = server.method_3760().method_14602(var9.method_6139());
                  if (var9.isPoweredOff()) {
                     boolean var13 = var10.getPhase() != aK.FINISHED;
                     var9.setBirthdayActive(var13);
                     var9.setBirthdayFestivity(var13 ? var10.getFestivity() : 0);
                     if (!var13) {
                        updateFestiveHat(state, var9, var10, false);
                     }
                  } else {
                     if (var10.getPhase() == aK.DAY) {
                        state.decayGirlFestivity(var9.method_6139(), var9.girlAssetId(), var7.method_8532() / 1000L);
                     }

                     if (timeOfDay >= 18000L && var10.getPhase() == aK.MORNING_SCENE) {
                        aI.finishMorningFor(state, var9, var9.method_6139());
                     }

                     if (timeOfDay >= 18000L && (var10.getPhase() == aK.DAY || var10.getPhase() == aK.MORNING_PENDING)) {
                        var10.beginEvening();
                        state.method_80();
                        events.girlEvening(var9, var11, var10);
                     }

                     boolean var12 = var10.getPhase() != aK.FINISHED;
                     var9.setBirthdayActive(var12);
                     var9.setBirthdayFestivity(var12 ? var10.getFestivity() : 0);
                     updateFestiveHat(state, var9, var10, var12);
                     if (var12 && var10.getPhase() == aK.DAY) {
                        launchFirework(var7, var9);
                     }

                     if (var11 != null && var11.method_37908() == var7 && !(var11.method_5858(var9) > 225.0)) {
                        checkHatBonus(state, var9, var11, worldDay);
                        if (var10.getPhase() == aK.MORNING_PENDING
                           && events.startGirlMorning(var9, var11, var10)
                           && state.beginGirlMorning(var9.method_6139(), var9.girlAssetId(), worldDay)) {
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void tick(MinecraftServer server) {
      class_3218 var1 = server.method_30002();
      long var2 = var1.method_8532() / 24000L;
      aM var4 = aM.get(server);
      if (var2 != seenWorldDay) {
         seenWorldDay = var2;
         var4.expireGirlsBefore(var2);
         checkPlayerMonthly(server, var4, var2);
      }

      LocalDate var5 = LocalDate.now();
      if (!var5.equals(seenRealDate)) {
         seenRealDate = var5;
         checkPlayerYearly(server, var4, var5);
      }

      aI.tickShots();
      if (++ticks >= 20) {
         ticks = 0;
         checkGirls(server, var4, var2, var1.method_8532() % 24000L);
         checkPendingPlayerBirthdays(server, var4, var2, var1.method_8532() % 24000L);
         aI.tick(server, var4, var2, var1.method_8532() % 24000L);
      }
   }

   private static void updateFestiveHat(aM state, GirlEntity girl, aJ birthday, boolean active) {
      if (active) {
         if (girl.getFestiveHatColor() == 0) {
            int var4 = 1 + girl.method_6051().method_43048(5);
            girl.setFestiveHatColor(var4);
            state.setGirlAutoHat(girl.method_6139(), girl.girlAssetId(), var4);
         }
      } else {
         if (birthday.getAutoHat() != 0 && girl.getFestiveHatColor() == birthday.getAutoHat()) {
            girl.setFestiveHatColor(0);
            state.setGirlAutoHat(girl.method_6139(), girl.girlAssetId(), 0);
         }
      }
   }

   private as() {
   }

   static class_1799 festiveRocket(class_5819 random) {
      int[] var1 = new int[]{16731498, 16765286, 7064439, 5084927, 13073919, 16777215};
      new class_2499();
      class_2487 var3 = new class_2487();
      int[] var4 = new int[1 + random.method_43048(3)];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = var1[random.method_43048(var1.length)];
      }

      var3.method_10539("Colors", var4);
      var3.method_10539("FadeColors", new int[]{var1[random.method_43048(var1.length)]});
      var3.method_10567("Type", (byte)random.method_43048(5));
      var3.method_10556("Flicker", random.method_43056());
      var3.method_10556("Trail", random.method_43056());
      class_2499 var8 = new class_2499();
      var8.add(var3);
      class_2487 var6 = new class_2487();
      var6.method_10566("Explosions", var8);
      var6.method_10567("Flight", (byte)(1 + random.method_43048(2)));
      class_1799 var7 = new class_1799(class_1802.field_8639);
      var7.method_7948().method_10566("Fireworks", var6);
      return var7;
   }

   private static void checkPlayerYearly(MinecraftServer server, aM state, LocalDate today) {
      for (class_3222 var4 : server.method_3760().method_14571()) {
         aD var5 = state.getPlayer(var4.method_5667());
         if (var5.getMode() == aB.YEARLY
            && var5.getRealDay() == today.getDayOfMonth()
            && var5.getRealMonth() == today.getMonthValue()
            && var5.isBirthdayYear(today.getYear())) {
            var5.markYearlyCelebrated(today.getYear(), today.toEpochDay());
            var5.scheduleBirthdayScene(worldDayOf(server));
            state.method_80();
         }
      }
   }

   public static void register() {
      ServerTickEvents.END_SERVER_TICK.register(as::tick);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         seenWorldDay = Long.MIN_VALUE;
         seenRealDate = null;
         ticks = 0;
      });
   }

   private static void checkHatBonus(aM state, GirlEntity girl, class_3222 owner, long worldDay) {
      if (owner.method_6118(class_1304.field_6169).method_7909() instanceof Ce) {
         if (state.claimHatBonus(owner.method_5667(), girl.girlAssetId(), worldDay, 15)) {
            aJ var5 = state.findGirl(owner.method_5667(), girl.girlAssetId());
            if (var5 != null) {
               girl.setBirthdayFestivity(var5.getFestivity());
            }

            girl.triggerGiftWowFace(120);
            girl.requestAction("gift_wow");
            girl.sayTo(owner, "bonfie.birthday.hat.worn");
         }
      }
   }

   private static long worldDayOf(MinecraftServer server) {
      return server.method_30002().method_8532() / 24000L;
   }

   private static void checkPendingPlayerBirthdays(MinecraftServer server, aM state, long worldDay, long timeOfDay) {
      if (timeOfDay >= 6000L) {
         for (class_3222 var7 : server.method_3760().method_14571()) {
            aD var8 = state.getPlayer(var7.method_5667());
            if (var8.claimBirthdayScene(worldDay)) {
               state.method_80();
               events.playerBirthday(var7, var8);
            }
         }
      }
   }

   public static void setEvents(ar value) {
      events = value == null ? NO_EVENTS : value;
   }

   private static void launchFirework(class_3218 world, GirlEntity girl) {
      if (world.method_8311(girl.method_24515().method_10084())) {
         aM var2 = aM.get(world.method_8503());
         if (var2.claimFirework(girl.method_6139(), girl.girlAssetId(), world.method_8510(), 1800L)) {
            world.method_8649(new class_1671(world, girl.method_23317(), girl.method_23323(1.0), girl.method_23321(), festiveRocket(girl.method_6051())));
            girl.requestAction("wave");
            girl.triggerDynamicSmile();
         }
      }
   }

   private static void checkPlayerMonthly(MinecraftServer server, aM state, long worldDay) {
      if (aM.dayOfMonth(worldDay) >= 1) {
         long var4 = aM.monthOf(worldDay);

         for (class_3222 var7 : server.method_3760().method_14571()) {
            aD var8 = state.getPlayer(var7.method_5667());
            if (var8.getMode() == aB.MONTHLY && var8.getDayOfMonth() == aM.dayOfMonth(worldDay) && var8.isBirthdayMonth(var4)) {
               var8.markMonthlyCelebrated(var4, worldDay);
               var8.scheduleBirthdayScene(worldDay);
               state.method_80();
            }
         }
      }
   }
}
