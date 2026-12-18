package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDamage;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Unload;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1295;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1451;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_2398;
import net.minecraft.class_2400;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_5328;
import net.minecraft.class_8103;
import net.minecraft.class_8111;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_239.class_240;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2394;
import ru.bonfiemod.obf.Bn;
import ru.bonfiemod.obf.EX;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.uk;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.xx;
import ru.bonfiemod.obf.yK;
import ru.bonfiemod.obf.yL;
import ru.bonfiemod.obf.yM;
import ru.bonfiemod.obf.yN;
import ru.bonfiemod.obf.yO;
import ru.bonfiemod.obf.yP;
import ru.bonfiemod.obf.yS;
import ru.bonfiemod.obf.yZ;

public final class yQ {
   static final Map<class_1792, class_1792> COOKING = Map.of(
      class_1802.field_8046,
      class_1802.field_8176,
      class_1802.field_8389,
      class_1802.field_8261,
      class_1802.field_8726,
      class_1802.field_8544,
      class_1802.field_8748,
      class_1802.field_8347,
      class_1802.field_8504,
      class_1802.field_8752,
      class_1802.field_8429,
      class_1802.field_8373,
      class_1802.field_8209,
      class_1802.field_8509,
      class_1802.field_8567,
      class_1802.field_8512
   );
   static final Map<String, List<yN>> CATALOG = Map.of(
      "nyx",
      List.of(
         entry("nyx", "breath", false, 10),
         entry("nyx", "stasis", false, 24),
         entry("nyx", "meteor", false, 35),
         entry("nyx", "sunder", false, 18),
         entry("nyx", "ward", true, 0),
         entry("nyx", "analysis", true, 0),
         entry("nyx", "reflect", true, 0),
         entry("nyx", "gather", false, 18),
         entry("nyx", "repair", false, 60)
      ),
      "skelliga",
      List.of(
         entry("skelliga", "vision", false, 5),
         entry("skelliga", "sonic", false, 6),
         entry("skelliga", "throw", false, 9),
         entry("skelliga", "roar", false, 12),
         entry("skelliga", "aegis", false, 45),
         entry("skelliga", "slam", false, 25),
         entry("skelliga", "challenge", false, 20),
         entry("skelliga", "bodyguard", true, 5),
         entry("skelliga", "tremor", true, 0),
         entry("skelliga", "recovery", true, 0),
         entry("skelliga", "mining", false, 45)
      ),
      "kaboom",
      List.of(
         entry("kaboom", "charge", true, 0),
         entry("kaboom", "burst", false, 20),
         entry("kaboom", "rush", false, 25),
         entry("kaboom", "emberproof", true, 0),
         entry("kaboom", "momentum", true, 0),
         entry("kaboom", "cook", false, 20),
         entry("kaboom", "mine", false, 12),
         entry("kaboom", "ash", false, 30)
      )
   );
   static final String[] CAT_LINES = new String[]{"bonfie.kaboom.ability.cat.1", "bonfie.kaboom.ability.cat.2", "bonfie.kaboom.ability.cat.3"};
   static final Map<UUID, yL> CASTS = new HashMap<>();
   static final Set<xY> TRACKED = Collections.newSetFromMap(new IdentityHashMap<>());
   static final String BREATH_TAG = "bonfie_nyx_breath";
   static final Set<String> OFFENSIVE = Set.of(
      "nyx_breath",
      "nyx_stasis",
      "nyx_meteor",
      "nyx_sunder",
      "skelliga_sonic",
      "skelliga_throw",
      "skelliga_roar",
      "skelliga_slam",
      "skelliga_challenge",
      "kaboom_burst"
   );
   static boolean registered;
   static final Map<UUID, yO> PENDING_MANUAL = new HashMap<>();
   static final Map<String, Map<String, String>> MESSAGES = Map.of(
      "nyx",
      Map.of(
         "passive",
         "bonfie.nyx.ability.passive",
         "busy",
         "bonfie.nyx.ability.busy",
         "cooldown",
         "bonfie.nyx.ability.cooldown",
         "nothing",
         "bonfie.nyx.ability.nothing",
         "ingredient",
         "bonfie.nyx.ability.ingredient",
         "no_target",
         "bonfie.nyx.ability.no_target"
      ),
      "skelliga",
      Map.of(
         "passive",
         "bonfie.skelliga.ability.passive",
         "busy",
         "bonfie.skelliga.ability.busy",
         "cooldown",
         "bonfie.skelliga.ability.cooldown",
         "nothing",
         "bonfie.skelliga.ability.nothing",
         "ingredient",
         "bonfie.skelliga.ability.ingredient",
         "no_target",
         "bonfie.skelliga.ability.no_target"
      ),
      "kaboom",
      Map.of(
         "passive",
         "bonfie.kaboom.ability.passive",
         "busy",
         "bonfie.kaboom.ability.busy",
         "cooldown",
         "bonfie.kaboom.ability.cooldown",
         "nothing",
         "bonfie.kaboom.ability.nothing",
         "ground",
         "bonfie.kaboom.ability.ground",
         "pickaxe",
         "bonfie.kaboom.ability.pickaxe",
         "ingredient",
         "bonfie.kaboom.ability.ingredient",
         "no_target",
         "bonfie.kaboom.ability.no_target"
      )
   );
   static final UUID CHARGE_DAMAGE = UUID.fromString("cf2bbf9e-e9e7-405e-b54f-313d60eab35c");
   static final List<yK> BREATH = new ArrayList<>();

   static class_1308 resolveTarget(class_3218 world, yO pending, boolean requireSight) {
      class_1297 var3 = world.method_14190(pending.target());
      double var4 = targetRange(pending.action());
      return var3 instanceof class_1308 var6
            && xx.canDamage(pending.girl(), var6)
            && !(pending.girl().method_5858(var6) > Math.pow(var4 > 0.0 ? var4 : 32.0, 2.0))
            && (!requireSight || "skelliga_sonic".equals(pending.action()) || pending.girl().method_6057(var6))
         ? var6
         : null;
   }

   static void tickPending(MinecraftServer server, long now) {
      for (yO var4 : List.copyOf(PENDING_MANUAL.values())) {
         xY var5 = var4.girl();
         class_3222 var6 = server.method_3760().method_14602(var4.owner());
         if (now < var4.expires()
            && ownsOffensive(var5, var6)
            && !hardBlocked(var5)
            && !var5.hasRider()
            && var5.method_37908().method_27983().method_29177().toString().equals(var4.dimension())
            && Objects.equals(var4.ownerVehicle(), var6.method_5854() == null ? null : var6.method_5854().method_5667())
            && (var4.target() == null || resolveTarget((class_3218)var5.method_37908(), var4, false) != null)) {
            if (var5.prepareCombatPose()) {
               PENDING_MANUAL.remove(var5.method_5667(), var4);
               request(var5, var6, var4.action(), false, var4);
            }
         } else {
            PENDING_MANUAL.remove(var5.method_5667(), var4);
         }
      }
   }

   static void autoSkelliga(class_3218 world, xY girl, class_3222 owner, class_1308 target, long now) {
      String var6 = girl.method_5858(target) <= 16.0 ? "skelliga_throw" : "skelliga_sonic";
      if (!(girl.method_5858(target) > 900.0)
         && girl.mobGirlsState().readyAt(var6) <= now
         && !hardBlocked(girl)
         && !girl.hasRider()
         && girl.prepareCombatPose()
         && canCast(girl, var6)) {
         yM var7 = var6.endsWith("throw") ? yM.THROW : yM.SONIC;
         CASTS.put(
            girl.method_5667(),
            new yL(girl, owner, target, var7, target.method_19538().method_1020(girl.method_19538()).method_1029(), now, var7 == yM.THROW ? 36 : 32)
         );
         girl.mobGirlsState().cooldown(var6, now, var7 == yM.THROW ? 9 : 6);
         girl.requestActionForced(var6);
      }
   }

   static List<class_1542> nearbyItems(class_3218 world, xY girl, class_3222 owner) {
      return world.method_8390(
         class_1542.class,
         girl.method_5829().method_1014(20.0),
         item -> item.method_5805() && !item.method_6977() && (item.method_24921() == null || item.method_24921() == owner)
      );
   }

   static boolean gather(class_3218 world, xY girl, class_3222 owner, long now) {
      List<net.minecraft.class_1542> var5 = nearbyItems(world, girl, owner);
      if (var5.isEmpty()) {
         say(girl, owner, "nothing");
         return false;
      } else {
         girl.mobGirlsState().ready.method_10544("nyx_gather_until", now + 120L);
         attract(world, girl, owner);
         girl.requestActionForced("nyx_gather");
         return true;
      }
   }

   public static void onDamaged(xY girl, class_1282 source, float amount) {
      if ("kaboom".equals(girl.girlAssetId())
         && available(girl)
         && girl.method_37908() instanceof class_3218 var3
         && !(amount <= 0.0F)
         && Float.isFinite(amount)) {
         yP var7 = girl.mobGirlsState();
         long var5 = now(var3);
         if (var7.chargedUntil <= var5) {
            var7.charges = 0;
         }

         var7.charges = Math.min(5, var7.charges + 1);
         var7.chargedUntil = var5 + 400L;
         syncCharge(girl, var5);
         var3.method_14199(class_2398.field_11248, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 10, 0.3, 0.5, 0.3, 0.03);
      }
   }

   static boolean beginTargetCast(class_3218 world, xY girl, class_3222 owner, yM kind, class_1308 target, long now) {
      if (target == null) {
         return noTarget(girl, owner);
      } else {
         CASTS.put(
            girl.method_5667(),
            new yL(girl, owner, target, kind, target.method_19538().method_1020(girl.method_19538()).method_1029(), now, kind == yM.THROW ? 36 : 32)
         );
         girl.requestActionForced(kind == yM.THROW ? "skelliga_throw" : "skelliga_sonic");
         world.method_8396(null, girl.method_24515(), class_3417.field_38075, class_3419.field_15254, 0.8F, kind == yM.THROW ? 0.8F : 1.15F);
         return true;
      }
   }

   static boolean ingredient(xY girl, class_3222 owner, class_1792 item) {
      if (owner.method_31549().field_7477) {
         return true;
      } else {
         for (int var3 = 0; var3 < owner.method_31548().method_5439(); var3++) {
            class_1799 var4 = owner.method_31548().method_5438(var3);
            if (var4.method_31574(item) && !var4.method_7960()) {
               var4.method_7934(1);
               owner.method_31548().method_5431();
               return true;
            }
         }

         say(girl, owner, "ingredient", class_2561.method_43471(item.method_7876()));
         return false;
      }
   }

   public static boolean fireBreath(xY girl, class_3222 owner, class_243 direction) {
      if (girl.getVariant() == CompanionVariant.NYX
         && ownsOffensive(girl, owner)
         && !CASTS.containsKey(girl.method_5667())
         && !yZ.active(girl)
         && !hardBlocked(girl)
         && !girl.hasRider()
         && direction != null
         && Double.isFinite(direction.method_1027())
         && !(direction.method_1027() < 0.01)) {
         long var3 = now((class_3218)girl.method_37908());
         if (girl.mobGirlsState().readyAt("nyx_breath") > var3) {
            return false;
         } else {
            PENDING_MANUAL.remove(girl.method_5667());
            if (!girl.prepareCombatPose()) {
               PENDING_MANUAL.put(
                  girl.method_5667(),
                  new yO(
                     girl,
                     owner.method_5667(),
                     "nyx_breath",
                     null,
                     direction.method_1029(),
                     girl.method_37908().method_27983().method_29177().toString(),
                     owner.method_5854() == null ? null : owner.method_5854().method_5667(),
                     var3 + 200L
                  )
               );
               return true;
            } else {
               return yZ.begin(girl, owner, direction, null, false);
            }
         }
      } else {
         return false;
      }
   }

   public static boolean hasPendingManual(xY girl) {
      return PENDING_MANUAL.containsKey(girl.method_5667());
   }

   static void attract(class_3218 world, xY girl, class_3222 owner) {
      for (class_1542 var4 : nearbyItems(world, girl, owner).stream().limit(64L).toList()) {
         class_243 var5 = owner.method_19538().method_1031(0.0, 0.5, 0.0).method_1020(var4.method_19538());
         var4.method_18799(var5.method_1029().method_1021(Math.min(0.9, var5.method_1033() * 0.3)));
         var4.field_6037 = true;
         if (var5.method_1027() < 2.0) {
            var4.method_5694(owner);
         }
      }
   }

   static boolean ownsOffensive(xY girl, class_3222 owner) {
      return girl.method_37908() instanceof class_3218
         && owner != null
         && owner.method_5805()
         && owner.method_37908() == girl.method_37908()
         && girl.method_6171(owner)
         && girl.method_5858(owner) <= 9216.0
         && !girl.method_31481()
         && !girl.isAwaitingBoot()
         && !girl.isAwakening()
         && girl.canRecoverCombatPose();
   }

   static void cloud(class_3218 world, xY girl, class_243 at, float radius, long now) {
      class_1295 var6 = new class_1295(world, at.field_1352, at.field_1351, at.field_1350);
      var6.method_5607(girl);
      var6.method_5603(radius);
      var6.method_5604(100);
      var6.method_5595(0);
      var6.method_5596(-radius / 110.0F);
      var6.method_5608(EX.BREATH);
      var6.method_5602(10895064);
      var6.method_5780("bonfie_nyx_breath");
      if (world.method_8649(var6)) {
         BREATH.add(new yK(var6, girl, now + 100L));
      }
   }

   public static void requestAutomatic(xY girl, class_3222 owner, String action) {
      if (uk.automaticEnabled(girl)) {
         request(girl, owner, action, true);
      }
   }

   public static void tickGlobal(MinecraftServer server, long now) {
      tickPending(server, now);
      yZ.tickAll(server, now);

      for (yL var4 : List.copyOf(CASTS.values())) {
         tickCast(server, var4, now);
      }

      if (now % 5L == 0L) {
         tickClouds(now);
      }

      for (xY var10 : List.copyOf(TRACKED)) {
         if (var10.method_5805() && !var10.method_31481()) {
            if ("kaboom".equals(var10.girlAssetId())) {
               syncCharge(var10, now);
            }

            if (available(var10)) {
               if (isFireImmune(var10)) {
                  var10.method_5646();
               }

               if (var10.method_37908() instanceof class_3218 var5
                  && var10.method_35057() instanceof class_3222 var11
                  && var11.method_37908() == var5
                  && var11.method_5805()
                  && !(var10.method_5858(var11) > 1024.0)) {
                  if (now % 5L == 0L && var10.mobGirlsState().readyAt("nyx_gather_until") > now) {
                     attract(var5, var10, var11);
                  }

                  if (now % 10L == 0L && var10.mobGirlsState().readyAt("kaboom_rush_until") > now) {
                     for (class_1308 var8 : enemies(var5, var10.method_19538(), 3.0).stream().limit(8L).toList()) {
                        var8.method_5643(var5.method_48963().method_48812(var10), 6.0F);
                        var8.method_5639(6);
                     }

                     var5.method_14199(class_2398.field_11240, var10.method_23317(), var10.method_23323(0.3), var10.method_23321(), 5, 0.4, 0.2, 0.4, 0.015);
                  }

                  if (now % 20L == 0L) {
                     passives(var5, var10, var11, now);
                  }

                  if (now % 20L == 0L
                     && uk.automaticEnabled(var10)
                     && var10.method_5968() instanceof class_1308 var13
                     && xx.canAutomaticallyTarget(var10, var13)
                     && !hasPendingManual(var10)
                     && !CASTS.containsKey(var10.method_5667())
                     && !yZ.active(var10)) {
                     if ("nyx".equals(var10.girlAssetId())
                        && !var10.hasRider()
                        && var10.method_5858(var13) >= 25.0
                        && var10.method_5858(var13) <= 324.0
                        && var10.method_6057(var13)) {
                        yZ.begin(var10, var11, var13.method_5829().method_1005().method_1020(var10.method_33571()), var13, false);
                     } else if ("skelliga".equals(var10.girlAssetId())) {
                        autoSkelliga(var5, var10, var11, var13, now);
                     }
                  }
               }
            }
         } else {
            TRACKED.remove(var10);
         }
      }
   }

   static boolean stasis(class_3218 world, xY girl, class_3222 owner) {
      List<net.minecraft.class_1308> var3 = enemies(world, girl.method_19538(), 18.0);
      if (var3.isEmpty()) {
         return noTarget(girl, owner);
      } else {
         for (class_1308 var5 : var3.stream().limit(6L).toList()) {
            var5.method_5643(world.method_48963().method_48815(girl, owner), 14.0F);
            effect(var5, class_1294.field_5909, 120, 4);
            effect(var5, class_1294.field_5911, 120, 1);
            var5.method_18800(0.0, 0.12, 0.0);
            var5.field_6037 = true;
            world.method_14199(class_2398.field_11214, var5.method_23317(), var5.method_23323(0.5), var5.method_23321(), 25, 0.4, 0.8, 0.4, 0.03);
         }

         girl.requestActionForced("nyx_stasis");
         return true;
      }
   }

   static boolean noTarget(xY girl, class_3222 owner) {
      say(girl, owner, "no_target");
      return false;
   }

   static void request(xY girl, class_3222 owner, String action, boolean automatic, yO savedIntent) {
      yN var5 = entries(girl).stream().filter(e -> e.action().equals(action)).findFirst().orElse(null);
      if (var5 != null && (OFFENSIVE.contains(action) ? ownsOffensive(girl, owner) : owns(girl, owner))) {
         if (var5.passive()) {
            say(girl, owner, "passive", class_2561.method_43471(var5.descriptionKey()));
         } else if (!automatic || !hasPendingManual(girl)) {
            if (!automatic) {
               PENDING_MANUAL.remove(girl.method_5667());
            }

            if (!CASTS.containsKey(girl.method_5667()) && !yZ.active(girl)) {
               class_3218 var6 = (class_3218)girl.method_37908();
               long var7 = var6.method_8503().method_30002().method_8510();
               long var9 = girl.mobGirlsState().readyAt(action) - var7;
               if (var9 > 0L) {
                  if (!automatic) {
                     say(girl, owner, "cooldown", (var9 + 19L) / 20L);
                  }
               } else {
                  yO var11 = savedIntent == null ? captureIntent(var6, girl, owner, action, automatic, var7) : savedIntent;
                  if (OFFENSIVE.contains(action)) {
                     if (var11 == null || hardBlocked(girl) || girl.hasRider()) {
                        return;
                     }

                     if (!girl.prepareCombatPose()) {
                        if (!automatic) {
                           PENDING_MANUAL.put(girl.method_5667(), var11);
                        }

                        return;
                     }
                  }

                  if (!canCast(girl, action)) {
                     if (!automatic) {
                        say(girl, owner, "busy");
                     }
                  } else {
                     class_1308 var12 = var11 != null && var11.target() != null ? resolveTarget(var6, var11, true) : null;
                     if (var11 == null || var11.target() == null || var12 != null) {
                        boolean var13 = switch (action) {
                           case "nyx_breath" -> yZ.begin(
                              girl, owner, var12 == null ? var11.direction() : var12.method_5829().method_1005().method_1020(girl.method_33571()), var12, false
                           );
                           case "nyx_stasis" -> stasis(var6, girl, owner);
                           case "nyx_meteor" -> meteor(var6, girl, owner, var12);
                           case "nyx_sunder" -> sunder(var6, girl, owner, var12);
                           case "nyx_gather" -> gather(var6, girl, owner, var7);
                           case "nyx_repair" -> repair(girl, owner);
                           case "skelliga_vision" -> vision(girl, owner);
                           case "skelliga_sonic" -> beginTargetCast(var6, girl, owner, yM.SONIC, var12, var7);
                           case "skelliga_throw" -> beginTargetCast(var6, girl, owner, yM.THROW, var12, var7);
                           case "skelliga_roar" -> roar(var6, girl, owner);
                           case "skelliga_aegis" -> aegis(var6, girl, owner);
                           case "skelliga_slam" -> slam(var6, girl, owner);
                           case "skelliga_challenge" -> challenge(var6, girl, owner);
                           case "skelliga_mining" -> mining(girl, owner);
                           case "kaboom_burst" -> burst(var6, girl, owner);
                           case "kaboom_rush" -> rush(var6, girl, owner, var7);
                           case "kaboom_cook" -> cook(girl, owner);
                           case "kaboom_mine" -> mine(var6, girl, owner);
                           case "kaboom_ash" -> ash(var6, girl, owner);
                           default -> false;
                        };
                        if (var13) {
                           if (!"nyx_breath".equals(action)) {
                              girl.mobGirlsState().cooldown(action, var7, var5.cooldownSeconds());
                           }

                           girl.mobGirlsState().add(action, 1);
                           String[] var14 = yS.ability(girl.girlAssetId(), action);
                           girl.sayTo(owner, var14[girl.method_6051().method_43048(var14.length)]);
                        }
                     }
                  }
               }
            } else {
               if (!automatic) {
                  say(girl, owner, "busy");
               }
            }
         }
      }
   }

   static yN entry(String string, String string2, boolean bl, int n) {
        return new yN((String)((Object)(((String)string) + "_" + (string2))), (String)((Object)("bonfie." + ((String)string) + ".ability." + (string2) + ".title")), (String)((Object)("bonfie." + ((String)string) + ".ability." + (string2) + ".description")), bl, n);
    }

   static boolean roar(class_3218 world, xY girl, class_3222 owner) {
      for (class_1308 var4 : enemies(world, girl.method_19538(), 16.0).stream().limit(10L).toList()) {
         effect(var4, class_1294.field_5911, 160, 1);
         effect(var4, class_1294.field_5909, 100, 1);
         push(var4, girl.method_19538(), 0.65, 0.15);
      }

      girl.requestActionForced("skelliga_roar");
      world.method_8396(null, girl.method_24515(), class_3417.field_38075, class_3419.field_15254, 1.6F, 0.85F);
      return true;
   }

   static long now(class_3218 world) {
      return world.method_8503().method_30002().method_8510();
   }

   static void effect(class_1309 target, class_1291 type, int ticks, int strength) {
      target.method_6092(new class_1293(type, ticks, strength, true, false, false));
   }

   static boolean naturalStone(class_2680 state) {
      return state.method_26164(class_3481.field_25806)
         || state.method_26164(class_3481.field_25807)
         || state.method_26164(class_3481.field_29193)
         || state.method_26164(class_3481.field_28988)
         || state.method_26164(class_3481.field_29195)
         || state.method_26164(class_3481.field_23062)
         || state.method_26164(class_3481.field_28990)
         || state.method_26164(class_3481.field_29194)
         || state.method_26164(class_3481.field_28991)
         || state.method_26164(class_3481.field_28989);
   }

   static boolean sunder(class_3218 world, xY girl, class_3222 owner, class_1308 target) {
      if (target == null) {
         return noTarget(girl, owner);
      } else {
         target.method_5643(world.method_48963().method_48815(girl, owner), 28.0F);
         effect(target, class_1294.field_5911, 200, 2);
         effect(target, class_1294.field_5912, 200, 0);
         line(world, girl.method_33571(), target.method_33571(), class_2398.field_23190, 30);
         girl.requestActionForced("nyx_sunder");
         return true;
      }
   }

   static List<class_1308> enemies(class_3218 world, class_243 at, double radius) {
      return world.method_8390(
            class_1308.class,
            class_238.method_30048(at, radius * 2.0, radius * 2.0, radius * 2.0),
            target -> hostile(target) && target.method_5707(at) <= radius * radius
         )
         .stream()
         .sorted(Comparator.comparingDouble(target -> target.method_5707(at)))
         .toList();
   }

   static void syncCharge(xY girl, long now) {
      yP var3 = girl.mobGirlsState();
      if (now >= var3.chargedUntil) {
         var3.charges = 0;
      }

      class_1324 var4 = girl.method_5996(class_5134.field_23721);
      if (var4 != null) {
         class_1322 var5 = var4.method_6199(CHARGE_DAMAGE);
         double var6 = 0.12 * var3.charges;
         if (var5 != null && Math.abs(var5.method_6186() - var6) > 1.0E-6) {
            var4.method_6200(CHARGE_DAMAGE);
         }

         if (var6 > 0.0 && var4.method_6199(CHARGE_DAMAGE) == null) {
            var4.method_26835(new class_1322(CHARGE_DAMAGE, "kaboom_charge", var6, class_1323.field_6331));
         }
      }

      if (var3.charges >= 4) {
         effect(girl, class_1294.field_5904, 30, 1);
      }

      if (var3.charges >= 5) {
         effect(girl, class_1294.field_5907, 30, 0);
      }
   }

   static boolean vision(xY girl, class_3222 owner) {
      effect(owner, class_1294.field_5925, 12000, 0);
      effect(girl, class_1294.field_5925, 12000, 0);
      girl.requestActionForced("skelliga_vision");
      return true;
   }

   static void line(class_3218 world, class_243 from, class_243 to, class_2400 particle, int points) {
      for (int var5 = 0; var5 <= points; var5++) {
         class_243 var6 = from.method_35590(to, (double)var5 / points);
         world.method_14199(particle, var6.field_1352, var6.field_1351, var6.field_1350, 1, 0.025, 0.025, 0.025, 0.01);
      }
   }

   static class_1308 combatTarget(class_3218 world, xY girl, class_3222 owner, double range) {
      return world.method_8390(
            class_1308.class,
            girl.method_5829().method_1014(range),
            target -> xx.canAutomaticallyTarget(girl, target) && girl.method_5858(target) <= range * range
         )
         .stream()
         .filter(girl::method_6057)
         .min(Comparator.<class_1308>comparingInt(target -> target == girl.method_5968() ? 0 : 1).thenComparingDouble(girl::method_5858))
         .orElse(null);
   }

   public static class_1271<class_1799> collectBreath(class_1657 player, class_1937 world, class_1268 hand) {
      class_1799 var3 = player.method_5998(hand);
      if (!world.field_9236 && var3.method_31574(class_1802.field_8469)) {
         class_1295 var4 = world.method_8390(
               class_1295.class,
               player.method_5829().method_1014(2.5),
               cloud -> cloud.method_5805() && cloud.method_5599() >= 0.5F && cloud.method_5752().contains("bonfie_nyx_breath")
            )
            .stream()
            .min(Comparator.comparingDouble(player::method_5858))
            .orElse(null);
         if (var4 == null) {
            return class_1271.method_22430(var3);
         } else {
            var4.method_5603(Math.max(0.0F, var4.method_5599() - 0.5F));
            if (var4.method_5599() < 0.5F) {
               var4.method_31472();
            }

            world.method_8396(null, player.method_24515(), class_3417.field_15029, class_3419.field_15248, 1.0F, 1.0F);
            class_1799 var5 = class_5328.method_30012(var3, player, new class_1799(class_1802.field_8613));
            player.method_6122(hand, var5);
            return class_1271.method_22427(var5);
         }
      } else {
         return class_1271.method_22430(var3);
      }
   }

   public static double meleeCooldownMultiplier(String id) {
      return "skelliga".equals(id) ? 2.0 : 1.0;
   }

   static void request(xY girl, class_3222 owner, String action, boolean automatic) {
      request(girl, owner, action, automatic, null);
   }

   public static boolean isFireImmune(xY girl) {
      return "nyx".equals(girl.girlAssetId()) || "kaboom".equals(girl.girlAssetId());
   }

   static boolean ash(class_3218 world, xY girl, class_3222 owner) {
      ArrayList<net.minecraft.class_2338> var3 = new ArrayList();
      class_2338 var4 = owner.method_24515();

      for (class_2338 var6 : class_2338.method_10097(var4.method_10069(-4, -2, -4), var4.method_10069(4, 2, 4))) {
         if (world.method_22340(var6) && owner.method_36971(world, var6) && world.method_8505(owner, var6)) {
            class_2680 var7 = world.method_8320(var6);
            if (var7.method_26204() instanceof class_2302 var8 && !var8.method_9825(var7)) {
               var3.add(var6.method_10062());
            }
         }
      }

      if (var3.isEmpty()) {
         say(girl, owner, "nothing");
         return false;
      } else if (!ingredient(girl, owner, class_1802.field_8054)) {
         return false;
      } else {
         for (class_2338 var11 : var3.stream().limit(16L).toList()) {
            class_2680 var12 = world.method_8320(var11);
            if (var12.method_26204() instanceof class_2302 var13) {
               world.method_8652(var11, var13.method_9828(var13.method_9827()), 2);
               world.method_14199(
                  class_2398.field_11211, var11.method_10263() + 0.5, var11.method_10264() + 0.7, var11.method_10260() + 0.5, 3, 0.2, 0.2, 0.2, 0.01
               );
            }
         }

         girl.requestActionForced("kaboom_ash");
         return true;
      }
   }

   static boolean meteor(class_3218 world, xY girl, class_3222 owner, class_1308 target) {
      if (target == null) {
         return noTarget(girl, owner);
      } else {
         class_243 var4 = target.method_19538();

         for (class_1308 var6 : enemies(world, var4, 6.0).stream().limit(10L).toList()) {
            var6.method_5643(world.method_48963().method_48815(girl, owner), 32.0F);
            push(var6, var4, 1.0, 0.45);
         }

         cloud(world, girl, var4.method_1031(0.0, 0.1, 0.0), 3.0F, now(world));
         world.method_14199(class_2398.field_11221, var4.field_1352, var4.field_1351 + 0.7, var4.field_1350, 1, 0.0, 0.0, 0.0, 0.0);
         world.method_8396(null, target.method_24515(), class_3417.field_14803, class_3419.field_15254, 1.0F, 0.85F);
         girl.requestActionForced("nyx_meteor");
         return true;
      }
   }

   static boolean cook(xY girl, class_3222 owner) {
      boolean var2 = false;

      for (int var3 = 0; var3 < owner.method_31548().method_5439(); var3++) {
         if (COOKING.containsKey(owner.method_31548().method_5438(var3).method_7909())) {
            var2 = true;
            break;
         }
      }

      if (!var2) {
         say(girl, owner, "nothing");
         return false;
      } else if (!ingredient(girl, owner, class_1802.field_8054)) {
         return false;
      } else {
         int var9 = 32;
         ArrayList<net.minecraft.class_1799> var4 = new ArrayList();

         for (int var5 = 0; var5 < owner.method_31548().method_5439() && var9 > 0; var5++) {
            class_1799 var6 = owner.method_31548().method_5438(var5);
            class_1792 var7 = COOKING.get(var6.method_7909());
            if (var7 != null && !var6.method_7960()) {
               int var8 = Math.min(var9, var6.method_7947());
               var4.add(new class_1799(var7, var8));
               var6.method_7934(var8);
               var9 -= var8;
            }
         }

         for (class_1799 var11 : var4) {
            if (!owner.method_31548().method_7394(var11)) {
               owner.method_7328(var11, false);
            }
         }

         owner.method_31548().method_5431();
         girl.requestActionForced("kaboom_cook");
         return true;
      }
   }

   static double targetRange(String action) {
      return switch (action) {
         case "nyx_meteor" -> 32.0;
         case "nyx_sunder" -> 24.0;
         case "skelliga_sonic" -> 30.0;
         case "skelliga_throw" -> 8.0;
         default -> 0.0;
      };
   }

   static boolean slam(class_3218 world, xY girl, class_3222 owner) {
      List<net.minecraft.class_1308> var3 = enemies(world, girl.method_19538(), 8.0);
      if (var3.isEmpty()) {
         return noTarget(girl, owner);
      } else {
         for (class_1308 var5 : var3.stream().limit(8L).toList()) {
            var5.method_5643(world.method_48963().method_48812(girl), 24.0F);
            push(var5, girl.method_19538(), 0.8, 0.8);
            effect(var5, class_1294.field_5909, 120, 2);
         }

         world.method_14199(class_2398.field_38908, girl.method_23317(), girl.method_23323(0.4), girl.method_23321(), 1, 0.0, 0.0, 0.0, 0.0);
         world.method_8396(null, girl.method_24515(), class_3417.field_38830, class_3419.field_15254, 1.0F, 0.6F);
         girl.requestActionForced("skelliga_slam");
         return true;
      }
   }

   static void breathRibbon(class_3218 world, class_243 mouth, class_243 direction, double length, long phase) {
      class_243 var7 = direction.method_1036(Math.abs(direction.field_1351) > 0.95 ? new class_243(1.0, 0.0, 0.0) : new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var8 = var7.method_1036(direction).method_1029();

      for (int var9 = 0; var9 < 8; var9++) {
         double var10 = length * (var9 + world.field_9229.method_43058() * 0.5) / 8.0;
         double var12 = phase * 0.55 + var9 * 2.399963;
         double var14 = 0.045 + var10 * 0.035;
         class_243 var16 = var7.method_1021(Math.cos(var12)).method_1019(var8.method_1021(Math.sin(var12)));
         class_243 var17 = mouth.method_1019(direction.method_1021(var10)).method_1019(var16.method_1021(var14));
         class_243 var18 = direction.method_1021(0.14).method_1019(var16.method_1021(0.012));
         world.method_14199(EX.BREATH, var17.field_1352, var17.field_1351, var17.field_1350, 0, var18.field_1352, var18.field_1351, var18.field_1350, 1.0);
      }
   }

   static void say(xY xY2, class_3222 class_32222, String string, Object ... objectArray) {
        String string2;
        Map<String, String> map = MESSAGES.get(xY2.girlAssetId());
        String string3 = string2 = map == null ? null : map.get(string);
        if (string2 == null) {
            throw new IllegalArgumentException((String)((Object)("Нет реплики умения: " + ((String)xY2.girlAssetId()) + ":" + (string))));
        }
        xY2.sayTo((class_1657)class_32222, (class_2561)class_2561.method_43469((String)string2, (Object[])objectArray));
    }

   public static double healthMultiplier(String id) {
      return switch (id) {
         case "nyx" -> 2.0;
         case "skelliga" -> 2.5;
         case "kaboom" -> 0.75;
         default -> 1.0;
      };
   }

   static boolean repair(xY girl, class_3222 owner) {
      ArrayList<net.minecraft.class_1799> var2 = new ArrayList();

      for (int var3 = 0; var3 < owner.method_31548().method_5439(); var3++) {
         class_1799 var4 = owner.method_31548().method_5438(var3);
         if (var4.method_7963() && var4.method_7986()) {
            var2.add(var4);
         }
      }

      for (int var5 = 0; var5 < girl.getBonfieInventory().method_5439(); var5++) {
         class_1799 var6 = girl.getBonfieInventory().method_5438(var5);
         if (var6.method_7963() && var6.method_7986()) {
            var2.add(var6);
         }
      }

      if (var2.isEmpty()) {
         say(girl, owner, "nothing");
         return false;
      } else if (!ingredient(girl, owner, class_1802.field_27063)) {
         return false;
      } else {
         var2.sort(Comparator.comparingInt(class_1799::method_7919).reversed());
         var2.stream().limit(3L).forEach(stack -> stack.method_7974(Math.max(0, stack.method_7919() - 100)));
         owner.method_31548().method_5431();
         girl.getBonfieInventory().method_5431();
         girl.requestActionForced("nyx_repair");
         return true;
      }
   }

   static boolean mining(xY girl, class_3222 owner) {
      if (!ingredient(girl, owner, class_1802.field_8287)) {
         return false;
      } else {
         effect(owner, class_1294.field_5917, 6000, 2);
         effect(owner, class_1294.field_5925, 6000, 0);
         effect(girl, class_1294.field_5917, 6000, 2);
         girl.requestActionForced("skelliga_mining");
         return true;
      }
   }

   static boolean rush(class_3218 world, xY girl, class_3222 owner, long now) {
      girl.mobGirlsState().ready.method_10544("kaboom_rush_until", now + 200L);
      effect(girl, class_1294.field_5904, 200, 2);
      effect(girl, class_1294.field_5907, 200, 0);
      if (girl.method_5858(owner) <= 256.0) {
         effect(owner, class_1294.field_5904, 200, 1);
      }

      girl.requestActionForced("kaboom_rush");
      world.method_8396(null, girl.method_24515(), class_3417.field_15057, class_3419.field_15254, 0.7F, 1.4F);
      return true;
   }

   static boolean hostile(class_1308 target) {
      return target.method_5805() && target instanceof class_1569;
   }

   public static boolean isMobGirl(xY girl) {
      return CATALOG.containsKey(girl.girlAssetId());
   }

   static void tickClouds(long now) {
      BREATH.removeIf(breath -> breath.cloud.method_31481() || now > breath.until || !breath.girl.method_5805());
      if (now % 10L == 0L) {
         for (yK var3 : BREATH) {
            class_1295 var4 = var3.cloud;
            if (var4.method_37908() instanceof class_3218 var5 && !(var4.method_5599() < 0.4)) {
               for (class_1308 var7 : var5.method_8390(
                     class_1308.class,
                     var4.method_5829().method_1009(0.0, 2.5, 0.0),
                     mob -> xx.canDamage(var3.girl, mob) && mob.method_5707(var4.method_19538()) <= var4.method_5599() * var4.method_5599()
                  )
                  .stream()
                  .limit(12L)
                  .toList()) {
                  if (!(Math.abs(var7.method_23318() - var4.method_23318()) > 2.5)) {
                     var7.method_5643(var5.method_48963().method_48796(class_8111.field_42351, var3.girl), 5.0F);
                  }
               }
            }
         }
      }
   }

   static boolean challenge(class_3218 world, xY girl, class_3222 owner) {
      List<net.minecraft.class_1308> var3 = enemies(world, girl.method_19538(), 24.0);
      if (var3.isEmpty()) {
         return noTarget(girl, owner);
      } else {
         for (class_1308 var5 : var3.stream().limit(12L).toList()) {
            var5.method_5980(girl);
            effect(var5, class_1294.field_5911, 240, 0);
            effect(var5, class_1294.field_5912, 240, 0);
         }

         effect(girl, class_1294.field_5907, 240, 0);
         girl.requestActionForced("skelliga_challenge");
         world.method_8396(null, girl.method_24515(), class_3417.field_38075, class_3419.field_15254, 1.5F, 0.9F);
         return true;
      }
   }

   public static void register() {
      if (!registered) {
         registered = true;
         ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
            if (entity instanceof xY var2 && isMobGirl(var2)) {
               TRACKED.add(var2);
            }
         });
         ServerEntityEvents.ENTITY_UNLOAD.register((Unload)(entity, world) -> {
            if (entity instanceof xY var2) {
               TRACKED.remove(var2);
               CASTS.remove(var2.method_5667());
               PENDING_MANUAL.remove(var2.method_5667());
               yZ.forget(var2);
            }
         });
         ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
            TRACKED.clear();
            CASTS.clear();
            PENDING_MANUAL.clear();
            BREATH.clear();
            yZ.clear();
         });
         yZ.register();
         ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> tickGlobal(server, server.method_30002().method_8510()));
         ServerLivingEntityEvents.ALLOW_DAMAGE
            .register(
               (AllowDamage)(entity, source, amount) -> !(
                  entity instanceof xY var3 && isFireImmune(var3) && !var3.isDlcDormant() && source.method_48789(class_8103.field_42246)
               )
            );
         UseItemCallback.EVENT.register(yQ::collectBreath);
      }
   }

   static void passives(class_3218 world, xY girl, class_3222 owner, long now) {
      double var5 = girl.method_5858(owner);
      String var7 = girl.girlAssetId();
      switch (var7) {
         case "nyx":
            if (var5 <= 144.0) {
               effect(owner, class_1294.field_5907, 50, 0);
               if (owner.field_6017 > 2.5F) {
                  effect(owner, class_1294.field_5906, 80, 0);
               }
            }

            List<class_1308> var12 = enemies(world, girl.method_19538(), 24.0);
            if (!var12.isEmpty()) {
               var12.stream().limit(8L).forEach(target -> effect(target, class_1294.field_5912, 60, 0));
               effect(girl, class_1294.field_5910, 60, 0);
               if (var5 <= 256.0) {
                  effect(owner, class_1294.field_5910, 60, 0);
               }
            }
            break;
         case "skelliga":
            for (class_1308 var10 : enemies(world, girl.method_19538(), 24.0).stream().limit(10L).toList()) {
               effect(var10, class_1294.field_5912, 60, 0);
            }

            if (girl.method_5968() == null && girl.method_18798().method_37268() < 0.0025) {
               girl.method_6025(3.0F);
            }
            break;
         case "kaboom":
            if (var5 <= 100.0) {
               effect(owner, class_1294.field_5918, 60, 0);
            }

            if (var5 <= 256.0 && girl.method_18798().method_37268() > 0.0025) {
               effect(owner, class_1294.field_5904, 50, 0);
               effect(owner, class_1294.field_5917, 50, 0);
            }

            if (girl.mobGirlsState().readyAt("kaboom_cat") <= now
               && !world.method_8390(class_1451.class, girl.method_5829().method_1014(10.0), cat -> cat.method_5805() && girl.method_6057(cat)).isEmpty()) {
               girl.mobGirlsState().cooldown("kaboom_cat", now, 75);
               int var9 = girl.method_6051().method_43048(CAT_LINES.length);
               girl.sayTo(owner, CAT_LINES[var9]);
               girl.requestAction("nod_smile");
            }
      }
   }

   public static boolean isAction(String action) {
      return action != null && CATALOG.values().stream().flatMap(Collection::stream).anyMatch(e -> e.action().equals(action));
   }

   static boolean canCast(xY girl, String action) {
      return girl.canPerformMobAbility(action);
   }

   static void tickCast(MinecraftServer server, yL cast, long now) {
      xY var4 = cast.girl;
      class_3222 var5 = server.method_3760().method_14602(cast.owner);

      String var6 = switch (cast.kind) {
         case SONIC -> "skelliga_sonic";
         case THROW -> "skelliga_throw";
      };
      if (now <= cast.until && owns(var4, var5) && var4.isCombatPoseReady() && canCast(var4, var6)) {
         class_3218 var7 = (class_3218)var4.method_37908();
         long var8 = now - cast.start;
         if ((cast.target == null ? null : var7.method_14190(cast.target)) instanceof class_1308 var11 && xx.canDamage(var4, var11)) {
            if (cast.kind == yM.SONIC && !cast.hit && var8 >= 22L) {
               cast.hit = true;
               if (var4.method_5858(var11) <= 1024.0) {
                  var11.method_5643(var7.method_48963().method_48821(var4), 32.0F);
                  push(var11, var4.method_19538(), 0.9, 0.3);
                  line(var7, var4.method_33571(), var11.method_33571(), class_2398.field_38908, 18);
                  var7.method_8396(null, var4.method_24515(), class_3417.field_38830, class_3419.field_15254, 1.4F, 1.0F);
               }
            } else if (cast.kind == yM.THROW) {
               if (!cast.lifted && var8 >= 10L) {
                  cast.lifted = true;
                  if (var4.method_5858(var11) > 100.0 || !var4.method_6057(var11)) {
                     CASTS.remove(var4.method_5667());
                     return;
                  }

                  var11.method_18800(0.0, 0.85, 0.0);
                  var11.field_6037 = true;
                  effect(var11, class_1294.field_5909, 50, 4);
                  var7.method_14199(class_2398.field_38002, var11.method_23317(), var11.method_23323(0.5), var11.method_23321(), 18, 0.3, 0.6, 0.3, 0.04);
               }

               if (!cast.hit && var8 >= 24L) {
                  cast.hit = true;
                  var11.method_5643(var7.method_48963().method_48812(var4), 28.0F);
                  push(var11, var4.method_19538(), 1.9, 0.8);
                  var7.method_8396(null, var4.method_24515(), class_3417.field_38064, class_3419.field_15254, 1.2F, 0.7F);
               }
            }
         } else {
            CASTS.remove(var4.method_5667());
         }
      } else {
         CASTS.remove(var4.method_5667());
      }
   }

   static void worldShield(class_3218 world, xY girl, class_3222 owner) {
      line(world, girl.method_33571(), owner.method_33571(), class_2398.field_38002, 12);
      world.method_8396(null, girl.method_24515(), class_3417.field_38068, class_3419.field_15254, 0.8F, 1.3F);
   }

   static boolean mine(class_3218 world, xY girl, class_3222 owner) {
      class_239 var3 = owner.method_5745(8.0, 0.0F, false);
      if (var3 instanceof class_3965 var4 && var3.method_17783() == class_240.field_1332) {
         ArrayList<net.minecraft.class_2338> var5 = new ArrayList();

         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               class_2338 var8 = switch (var4.method_17780().method_10166()) {
                  case field_11048 -> var4.method_17777().method_10069(0, var6, var7);
                  case field_11052 -> var4.method_17777().method_10069(var6, 0, var7);
                  case field_11051 -> var4.method_17777().method_10069(var6, var7, 0);
                  default -> throw new IncompatibleClassChangeError();
               };
               if (world.method_22340(var8)
                  && owner.method_36971(world, var8)
                  && world.method_8505(owner, var8)
                  && world.method_8321(var8) == null
                  && naturalStone(world.method_8320(var8))) {
                  var5.add(var8);
               }
            }
         }

         if (var5.isEmpty()) {
            say(girl, owner, "ground");
            return false;
         } else if (owner.method_6047().method_7909() == class_1802.field_8162 || !owner.method_6047().method_7951(world.method_8320((class_2338)var5.get(0)))) {
            say(girl, owner, "pickaxe");
            return false;
         } else if (!ingredient(girl, owner, class_1802.field_8054)) {
            return false;
         } else {
            int var9 = 0;

            for (class_2338 var12 : var5) {
               if (owner.method_6047().method_7951(world.method_8320(var12)) && owner.field_13974.method_14266(var12)) {
                  var9++;
               }
            }

            if (var9 == 0) {
               if (!owner.method_31549().field_7477) {
                  class_1799 var11 = new class_1799(class_1802.field_8054);
                  if (!owner.method_31548().method_7394(var11)) {
                     owner.method_7328(var11, false);
                  }
               }

               say(girl, owner, "ground");
               return false;
            } else {
               girl.mobGirlsState().add("mined", var9);
               world.method_14199(
                  class_2398.field_11236, var4.method_17784().field_1352, var4.method_17784().field_1351, var4.method_17784().field_1350, 4, 0.4, 0.4, 0.4, 0.0
               );
               world.method_8396(null, var4.method_17777(), class_3417.field_15152, class_3419.field_15254, 0.7F, 1.7F);
               girl.requestActionForced("kaboom_mine");
               return true;
            }
         }
      } else {
         say(girl, owner, "ground");
         return false;
      }
   }

   static yO captureIntent(class_3218 world, xY girl, class_3222 owner, String action, boolean automatic, long now) {
      if (!OFFENSIVE.contains(action)) {
         return null;
      } else {
         double var7 = targetRange(action);
         class_1308 var9 = automatic
            ? combatTarget(world, girl, owner, var7 > 0.0 ? var7 : 32.0)
            : (var7 > 0.0 ? aimTarget(world, girl, owner, var7, !"skelliga_sonic".equals(action)) : null);
         if ((automatic || var7 > 0.0) && var9 == null) {
            if (!automatic) {
               noTarget(girl, owner);
            }

            return null;
         } else {
            return new yO(
               girl,
               owner.method_5667(),
               action,
               var9 == null ? null : var9.method_5667(),
               owner.method_5828(1.0F).method_1029(),
               world.method_27983().method_29177().toString(),
               owner.method_5854() == null ? null : owner.method_5854().method_5667(),
               now + 200L
            );
         }
      }
   }

   public static boolean protectOwner(class_3222 owner, class_1282 source, float amount) {
      if (source.method_5529() instanceof class_1569 && Float.isFinite(amount) && !(amount <= 0.0F) && !source.method_48789(class_8103.field_42242)) {
         long var3 = now(owner.method_51469());

         for (xY var6 : List.copyOf(TRACKED)) {
            if ("skelliga".equals(var6.girlAssetId())
               && owns(var6, owner)
               && !(var6.method_5858(owner) > 100.0)
               && var6.mobGirlsState().readyAt("skelliga_bodyguard") <= var3
               && !(var6.method_6032() <= amount + 2.0F)
               && var6.method_5643(source, amount * 0.6F)) {
               var6.mobGirlsState().cooldown("skelliga_bodyguard", var3, 5);
               var6.mobGirlsState().add("interceptions", 1);
               effect(owner, class_1294.field_5907, 60, 0);
               worldShield(owner.method_51469(), var6, owner);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static boolean aegis(class_3218 world, xY girl, class_3222 owner) {
      effect(girl, class_1294.field_5907, 400, 1);
      effect(girl, class_1294.field_5898, 400, 9);
      if (girl.method_5858(owner) <= 256.0) {
         effect(owner, class_1294.field_5898, 400, 7);
         effect(owner, class_1294.field_5907, 200, 0);
      }

      girl.requestActionForced("skelliga_aegis");
      world.method_8396(null, girl.method_24515(), class_3417.field_38068, class_3419.field_15254, 1.0F, 0.8F);
      return true;
   }

   static boolean owns(xY girl, class_3222 owner) {
      return girl.method_37908() instanceof class_3218
         && owner != null
         && owner.method_5805()
         && owner.method_37908() == girl.method_37908()
         && girl.method_6171(owner)
         && girl.method_5858(owner) <= 9216.0
         && available(girl);
   }

   static boolean available(xY girl) {
      return girl.method_5805()
         && !girl.method_31481()
         && !girl.isDlcDormant()
         && !girl.isPoweredOff()
         && !girl.method_6113()
         && !girl.isLyingInBed()
         && !girl.isInNovelScene()
         && !girl.isComplexAnimationPlaying()
         && girl.getContactAction() == null;
   }

   static class_1308 aimTarget(class_3218 world, xY girl, class_3222 owner, double range, boolean visible) {
      class_243 var6 = owner.method_5828(1.0F);
      return enemies(world, girl.method_19538(), range)
         .stream()
         .filter(target -> !visible || girl.method_6057(target))
         .filter(target -> target.method_33571().method_1020(owner.method_33571()).method_1029().method_1026(var6) >= 0.45)
         .min(
            Comparator.<class_1308>comparingDouble(target -> -target.method_33571().method_1020(owner.method_33571()).method_1029().method_1026(var6))
               .thenComparingDouble(owner::method_5858)
         )
         .orElse(null);
   }

   static boolean burst(class_3218 world, xY girl, class_3222 owner) {
      List<net.minecraft.class_1308> var3 = enemies(world, girl.method_19538(), 7.0);
      if (var3.isEmpty()) {
         return noTarget(girl, owner);
      } else {
         for (class_1308 var5 : var3.stream().limit(12L).toList()) {
            var5.method_5643(world.method_48963().method_48819(girl, owner), 28.0F);
            push(var5, girl.method_19538(), 1.1, 0.5);
         }

         world.method_14199(class_2398.field_11221, girl.method_23317(), girl.method_23323(0.5), girl.method_23321(), 1, 0.0, 0.0, 0.0, 0.0);
         world.method_8396(null, girl.method_24515(), class_3417.field_15152, class_3419.field_15254, 1.4F, 1.15F);
         girl.requestActionForced("kaboom_burst");
         return true;
      }
   }

   public static boolean queued(xY girl, String action) {
      yO var2 = PENDING_MANUAL.get(girl.method_5667());
      return var2 != null && var2.action().equals(action);
   }

   public static double attackDamageMultiplier(String id) {
      return switch (id) {
         case "nyx" -> 1.25;
         case "skelliga" -> 2.0;
         default -> 1.0;
      };
   }

   static void push(class_1309 target, class_243 from, double horizontal, double vertical) {
      class_243 var6 = target.method_19538().method_1020(from).method_18805(1.0, 0.0, 1.0).method_1029();
      target.method_18800(var6.field_1352 * horizontal, vertical, var6.field_1350 * horizontal);
      target.field_6037 = true;
      target.field_6017 = 0.0F;
   }

   yQ() {
   }

   public static List<yN> entries(xY girl) {
      return entries(girl.girlAssetId());
   }

   public static void request(xY girl, class_3222 owner, String action) {
      request(girl, owner, action, false);
   }

   public static void onMeleeHit(xY girl, class_1297 victim) {
      if ("kaboom".equals(girl.girlAssetId()) && victim instanceof class_1308 var2 && hostile(var2) && girl.method_37908() instanceof class_3218 var3) {
         syncCharge(girl, now(var3));
         int var5 = girl.mobGirlsState().charges;
         if (var5 >= 2) {
            var2.method_5639(6);
         }

         if (var5 >= 3) {
            push(var2, girl.method_19538(), 0.9, 0.35);
         }
      }
   }

   public static List<yN> entries(String girlId) {
      return CATALOG.getOrDefault(girlId, List.of());
   }

   static boolean hardBlocked(xY girl) {
      return !girl.canRecoverCombatPose()
         || girl.isAwaitingBoot()
         || girl.isAwakening()
         || girl.getContactAction() != null
         || girl.inContactSequence()
         || Gn.active(girl)
         || GW.active(girl)
         || Bn.playing(girl);
   }
}
