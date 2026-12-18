package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1429;
import net.minecraft.class_1496;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;
import ru.bonfiemod.chatter.SpeechPriority;

public final class yj {
   private static final Map<class_1309, Long> FOOTING_UNTIL = new WeakHashMap<>();
   private static final int ORE_RADIUS = 12;
   private static final UUID FOOTING_ID = UUID.fromString("a4521175-2916-40cb-8816-bf938ce06ad0");
   private static final int ORE_HEIGHT = 8;

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (now % 600L < 10L && owner.method_5858(girl) < 144.0 && girl.method_24828()) {
         zr.addScale(girl, owner, 0.4F);
      }

      if (now % 6000L < 10L && !zr.busy(girl) && owner.method_5858(girl) < 64.0) {
         girl.sayTo(owner, zr.pick(girl, yk.chatter("idle")), SpeechPriority.AMBIENT, "femmi_trail");
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      if (girl.method_6171(owner) && girl.method_5805() && owner.method_5805() && !girl.isDlcDormant() && owner.method_37908() == world) {
         double var6 = owner.method_5858(girl);
         if (!(var6 > 256.0) || !(var6 > 1024.0) && uk.hasBoundItem(owner, girl)) {
            if (zr.busy(girl)) {
               girl.sayTo(owner, zr.pick(girl, yk.busy()));
            } else if (!zr.waiting(girl, owner, "femmi_action", now, yk.cooldown())) {
               switch (action) {
                  case "femmi_trail_guard":
                     trailGuard(world, girl, owner, now);
                     break;
                  case "femmi_safety_line":
                     safetyLine(world, girl, owner, now);
                     break;
                  case "femmi_horn_ram":
                     hornRam(world, girl, owner, now);
                     break;
                  case "femmi_hoof_stomp":
                     hoofStomp(world, girl, owner, now);
                     break;
                  case "femmi_quarry_rhythm":
                     quarryRhythm(world, girl, owner, now);
                     break;
                  case "femmi_stone_listen":
                     stoneListen(world, girl, owner, now);
                     break;
                  case "femmi_flock_call":
                     flockCall(world, girl, owner, now);
                     break;
                  case "femmi_camp_check":
                     campCheck(world, girl, owner, now);
               }
            }
         }
      }
   }

   private static void quarryRhythm(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "quarry_rhythm", now)) {
         zr.hidden(owner, class_1294.field_5917, 1800, 1);
         zr.hidden(owner, class_1294.field_5925, 1800, 0);
         zr.hidden(girl, class_1294.field_5917, 1800, 1);
         zr.hidden(girl, class_1294.field_5925, 1800, 0);
         finish(world, girl, owner, "quarry_rhythm", now, 120);
         girl.sayTo(owner, zr.pick(girl, yk.ability("quarry_rhythm")));
      }
   }

   private static void hornRam(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "horn_ram", now)) {
         class_1308 var5 = zr.monsters(world, girl, 8.0)
            .stream()
            .filter(m -> girl.method_5858(m) <= 64.0 && girl.method_6057(m))
            .min(Comparator.comparingDouble(girl::method_5858))
            .orElse(null);
         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, yk.noTarget()));
         } else if (!var5.method_5643(world.method_48963().method_48812(girl), 18.0F)) {
            girl.sayTo(owner, zr.pick(girl, yk.noTarget()));
         } else {
            class_243 var6 = var5.method_19538().method_1020(girl.method_19538());
            var5.method_6005(1.5, -var6.field_1352, -var6.field_1350);
            zr.hidden(var5, class_1294.field_5909, 100, 2);
            world.method_14199(class_2398.field_11205, var5.method_23317(), var5.method_23323(0.6), var5.method_23321(), 16, 0.3, 0.4, 0.3, 0.1);
            finish(world, girl, owner, "horn_ram", now, 22);
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yk.ability("horn_ram")), new Object[]{var5.method_5476()}));
         }
      }
   }

   private static boolean ore(class_2680 state) {
      return state.method_26164(class_3481.field_28989)
         || state.method_26164(class_3481.field_29194)
         || state.method_26164(class_3481.field_23062)
         || state.method_26164(class_3481.field_28988)
         || state.method_26164(class_3481.field_29195)
         || state.method_26164(class_3481.field_28990)
         || state.method_26164(class_3481.field_28991)
         || state.method_26164(class_3481.field_29193);
   }

   private static void flockCall(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "flock_call", now)) {
         List var5 = world.method_8390(
               class_1429.class,
               girl.method_5829().method_1014(16.0),
               a -> a.method_5805()
                  && !(a instanceof GirlEntity)
                  && girl.method_5858(a) <= 256.0
                  && !(a instanceof class_1321 var4 && var4.method_6181() && !var4.method_6171(owner))
                  && !(a instanceof class_1496 var3 && var3.method_6727() && !owner.method_5667().equals(var3.method_6139()))
            )
            .stream()
            .limit(24L)
            .toList();
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yk.noFlock()));
         } else {
            for (class_1429 var7 : var5) {
               var7.method_6025(8.0F);
               var7.method_6016(class_1294.field_5899);
               zr.hidden(var7, class_1294.field_5907, 1200, 1);
               zr.hidden(var7, class_1294.field_5924, 600, 0);

               for (class_1308 var9 : world.method_8390(class_1308.class, var7.method_5829().method_1014(12.0), m -> m.method_5805() && m.method_5968() == var7)) {
                  var9.method_5980(null);
                  zr.hidden(var9, class_1294.field_5911, 300, 1);
               }
            }

            finish(world, girl, owner, "flock_call", now, 80);
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yk.ability("flock_call")), new Object[]{var5.size()}));
         }
      }
   }

   static void register() {
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> expireFooting(server.method_30002().method_8510()));
   }

   static void selfTick(class_3218 world, xY girl, long now) {
   }

   private static void footing(class_1309 who, long now) {
      class_1324 var3 = who.method_5996(class_5134.field_23718);
      if (var3 != null) {
         var3.method_6200(FOOTING_ID);
         var3.method_26835(new class_1322(FOOTING_ID, "femmi_footing", 1.0, class_1323.field_6328));
         FOOTING_UNTIL.put(who, now + 1200L);
      }
   }

   private static boolean waitFor(xY girl, class_3222 owner, String action, long now) {
      return zr.waiting(girl, owner, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","femmi_">(action), now, yk.cooldown());
   }

   private yj() {
   }

   private static void stoneListen(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "stone_listen", now)) {
         class_2338 var5 = girl.method_24515();
         class_2338 var6 = null;
         double var7 = Double.MAX_VALUE;
         int var9 = 0;

         for (class_2338 var11 : class_2338.method_10097(var5.method_10069(-12, -8, -12), var5.method_10069(12, 8, 12))) {
            if (!world.method_31606(var11) && world.method_22340(var11) && ore(world.method_8320(var11))) {
               var9++;
               double var12 = var11.method_10262(var5);
               if (var12 < var7) {
                  var7 = var12;
                  var6 = var11.method_10062();
               }
            }
         }

         if (var6 == null) {
            zr.cooldown(girl, "femmi_stone_listen", now, 100);
            girl.sayTo(owner, zr.pick(girl, yk.noOre()));
         } else {
            finish(world, girl, owner, "stone_listen", now, 35);
            girl.sayTo(
               owner,
               class_2561.method_43469(
                  zr.pick(girl, yk.ability("stone_listen")),
                  new Object[]{var9, world.method_8320(var6).method_26204().method_9518(), var6.method_10263(), var6.method_10264(), var6.method_10260()}
               )
            );
         }
      }
   }

   private static void trailGuard(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "trail_guard", now)) {
         footing(owner, now);
         footing(girl, now);
         zr.hidden(owner, class_1294.field_5907, 1200, 0);
         zr.hidden(girl, class_1294.field_5907, 1200, 0);
         finish(world, girl, owner, "trail_guard", now, 100);
         girl.sayTo(owner, zr.pick(girl, yk.ability("trail_guard")));
      }
   }

   private static void finish(class_3218 world, xY girl, class_3222 owner, String action, long now, int seconds) {
      zr.cooldown(girl, StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","femmi_">(action), now, seconds * 20);
      zr.cooldown(girl, "femmi_action", now, 60);
      girl.requestAction(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","femmi_">(action));
      zr.addScale(girl, owner, 1.0F);
      world.method_8396(null, girl.method_24515(), class_3417.field_26980, class_3419.field_15254, 0.55F, 0.8F);
   }

   private static void safetyLine(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "safety_line", now)) {
         owner.field_6017 = 0.0F;
         girl.field_6017 = 0.0F;
         zr.hidden(owner, class_1294.field_5906, 1500, 0);
         zr.hidden(girl, class_1294.field_5906, 1500, 0);
         zr.hidden(owner, class_1294.field_5913, 1500, 1);
         zr.hidden(girl, class_1294.field_5913, 1500, 1);
         finish(world, girl, owner, "safety_line", now, 110);
         girl.sayTo(owner, zr.pick(girl, yk.ability("safety_line")));
      }
   }

   private static void hoofStomp(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "hoof_stomp", now)) {
         List var5 = zr.monsters(world, girl, 7.0).stream().filter(m -> girl.method_5858(m) <= 49.0 && girl.method_6057(m)).limit(24L).toList();
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yk.noTarget()));
         } else {
            for (class_1308 var7 : var5) {
               var7.method_5643(world.method_48963().method_48812(girl), 8.0F);
               class_243 var8 = var7.method_19538().method_1020(girl.method_19538());
               var7.method_6005(1.2, -var8.field_1352, -var8.field_1350);
               zr.hidden(var7, class_1294.field_5909, 120, 2);
               zr.hidden(var7, class_1294.field_5911, 120, 1);
            }

            world.method_14199(class_2398.field_11204, girl.method_23317(), girl.method_23318() + 0.1, girl.method_23321(), 32, 2.5, 0.15, 2.5, 0.08);
            world.method_8396(null, girl.method_24515(), class_3417.field_14649, class_3419.field_15254, 1.0F, 0.7F);
            finish(world, girl, owner, "hoof_stomp", now, 40);
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yk.ability("hoof_stomp")), new Object[]{var5.size()}));
         }
      }
   }

   private static void campCheck(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waitFor(girl, owner, "camp_check", now)) {
         owner.method_6025(8.0F);
         girl.method_6025(8.0F);
         owner.method_7344().method_7585(8, 0.8F);

         for (class_1309 var8 : new class_1309[]{owner, girl}) {
            var8.method_6016(class_1294.field_5899);
            var8.method_6016(class_1294.field_5916);
            var8.method_6016(class_1294.field_5903);
            var8.method_32317(0);
            zr.hidden(var8, class_1294.field_5924, 400, 1);
            zr.hidden(var8, class_1294.field_5898, 1800, 1);
         }

         finish(world, girl, owner, "camp_check", now, 140);
         girl.sayTo(owner, zr.pick(girl, yk.ability("camp_check")));
      }
   }

   private static void expireFooting(long now) {
      FOOTING_UNTIL.entrySet().removeIf(entry -> {
         class_1309 var3 = entry.getKey();
         if (!var3.method_31481() && now < entry.getValue()) {
            return false;
         } else {
            class_1324 var4 = var3.method_5996(class_5134.field_23718);
            if (var4 != null) {
               var4.method_6200(FOOTING_ID);
            }

            return true;
         }
      });
   }
}
