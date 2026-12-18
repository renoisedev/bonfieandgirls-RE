package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1324;
import net.minecraft.class_1493;
import net.minecraft.class_1569;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2533;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2743;
import net.minecraft.class_2756;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3481;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4081;
import net.minecraft.class_5134;
import net.minecraft.class_8103;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2561.class_2562;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2374;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2520;
import net.minecraft.class_2596;
import net.minecraft.class_2769;
import ru.bonfiemod.obf.co;
import ru.bonfiemod.obf.tC;
import ru.bonfiemod.obf.xF;
import ru.bonfiemod.obf.xG;
import ru.bonfiemod.obf.xH;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zr;

public final class xI {
   static final double COMMAND_RANGE = 128.0;
   static final Set<String> ACTIONS = Set.of(
      "ari_lockdown",
      "ari_seal",
      "ari_cover",
      "ari_trail",
      "ari_pack",
      "ari_watch",
      "ari_report",
      "ari_moonhowl",
      "ari_shadowstep",
      "siera_brace",
      "siera_haul",
      "siera_hoist",
      "siera_split",
      "siera_shield",
      "siera_breathe",
      "siera_drill",
      "siera_rescue",
      "siera_titan"
   );
   static final Map<UUID, xG> ACTIVE = new HashMap<>();
   public static final double SIERA_BASE_HEALTH = tC.base("siera");

   static void shadowstep(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      if (!owner.method_5765() && !owner.method_5782()) {
         class_239 var6 = owner.method_5745(64.0, 0.0F, false);
         class_243 var7 = var6 instanceof class_3965 var8 && var6.method_17783() == class_240.field_1332
            ? class_243.method_24955(var8.method_17777().method_10093(var8.method_17780()))
            : var6.method_17784();
         class_243 var10 = safeLanding(world, owner, var7, 64.0);
         if (var10 != null && !(var10.method_1025(owner.method_19538()) < 4.0)) {
            class_243 var9 = owner.method_19538();
            owner.method_14251(world, var10.field_1352, var10.field_1351, var10.field_1350, owner.method_36454(), owner.method_36455());
            stopFalling(owner);
            owner.method_6092(new class_1293(class_1294.field_5905, 200, 0));
            owner.method_6092(new class_1293(class_1294.field_5904, 400, 1));
            owner.method_6092(new class_1293(class_1294.field_5906, 200, 0));
            world.method_14199(class_2398.field_11214, var9.field_1352, var9.field_1351 + 1.0, var9.field_1350, 36, 0.4, 0.7, 0.4, 0.1);
            world.method_14199(class_2398.field_11214, var10.field_1352, var10.field_1351 + 1.0, var10.field_1350, 36, 0.4, 0.7, 0.4, 0.1);
            world.method_8396(null, owner.method_24515(), class_3417.field_14879, class_3419.field_15254, 0.8F, 1.3F);
            done(girl, action, now, 25, "shadowsteps", 1);
            say(girl, owner, "shadowstep_done");
         } else {
            say(girl, owner, "shadowstep_space");
         }
      } else {
         say(girl, owner, "shadowstep_space");
      }
   }

   static boolean safeFloor(class_3218 world, class_2338 floor) {
      if (world.method_22340(floor) && world.method_8320(floor).method_26206(world, floor, class_2350.field_11036)) {
         class_2680 var2 = world.method_8320(floor);
         if (!var2.method_27852(class_2246.field_10092)
            && !var2.method_27852(class_2246.field_10029)
            && !var2.method_27852(class_2246.field_17350)
            && !var2.method_27852(class_2246.field_23860)) {
            class_2680 var3 = world.method_8320(floor.method_10084());
            return !var3.method_27852(class_2246.field_10036)
               && !var3.method_27852(class_2246.field_22089)
               && !var3.method_27852(class_2246.field_16999)
               && var3.method_26220(world, floor.method_10084()).method_1110()
               && var3.method_26227().method_15769();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean isActive(xY girl) {
      return ACTIVE.containsKey(girl.method_5667());
   }

   static void lockdown(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      int var6 = 0;
      class_2338 var7 = owner.method_24515();

      for (class_2338 var9 : class_2338.method_10097(var7.method_10069(-12, -4, -12), var7.method_10069(12, 4, 12))) {
         if (world.method_22340(var9) && owner.method_36971(world, var9) && world.method_8505(owner, var9)) {
            class_2680 var10 = world.method_8320(var9);
            if (!var10.method_28498(class_2323.field_10940) || !(Boolean)var10.method_11654(class_2323.field_10940)) {
               if (var10.method_26164(class_3481.field_15494)
                  && var10.method_26204() instanceof class_2323 var11
                  && var10.method_11654(class_2323.field_10946) == class_2756.field_12607
                  && (Boolean)var10.method_11654(class_2323.field_10945)) {
                  var11.method_10033(owner, world, var10, var9, false);
                  var6++;
               } else if (var10.method_26164(class_3481.field_15491)
                  && var10.method_26204() instanceof class_2533
                  && (Boolean)var10.method_11654(class_2533.field_11631)) {
                  world.method_8652(var9, (class_2680)var10.method_11657(class_2533.field_11631, false), 3);
                  var6++;
               } else if (var10.method_26204() instanceof class_2349 && (Boolean)var10.method_11654(class_2349.field_11026)) {
                  world.method_8652(var9, (class_2680)var10.method_11657(class_2349.field_11026, false), 3);
                  var6++;
               }
            }
         }
      }

      if (var6 == 0) {
         say(girl, owner, "lockdown_none");
      } else {
         done(girl, action, now, 15, "locks", var6);
         say(girl, owner, "lockdown_done", var6);
      }
   }

   static class_243 safeLanding(class_3218 world, class_1297 who, class_243 desired, double maxDistance) {
      class_2338 var5 = class_2338.method_49638(desired);
      class_243 var6 = null;
      double var7 = Double.POSITIVE_INFINITY;

      for (int var9 = 0; var9 <= 2; var9++) {
         for (int var10 = -var9; var10 <= var9; var10++) {
            for (int var11 = -var9; var11 <= var9; var11++) {
               if (Math.max(Math.abs(var10), Math.abs(var11)) == var9) {
                  for (int var12 = 2; var12 >= -6; var12--) {
                     class_2338 var13 = var5.method_10069(var10, var12, var11);
                     if (world.method_22340(var13)) {
                        class_243 var14 = class_243.method_24955(var13);
                        double var15 = var14.method_1025(desired);
                        if (!(var15 >= var7)) {
                           class_238 var17 = who.method_18377(who.method_18376()).method_30757(var14);
                           class_2680 var18 = world.method_8320(var13.method_10084());
                           if (var14.method_1025(who.method_19538()) <= maxDistance * maxDistance
                              && safeFloor(world, var13.method_10074())
                              && world.method_8621().method_11966(var17)
                              && !world.method_22345(var17)
                              && !var18.method_26164(class_3481.field_21952)
                              && !var18.method_27852(class_2246.field_27879)
                              && world.method_8587(who, var17)) {
                              var6 = var14;
                              var7 = var15;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var6;
   }

   static void hoist(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      if (!owner.method_5765() && world.method_8587(owner, owner.method_5829().method_1012(0.0, 2.0, 0.0))) {
         owner.method_6092(new class_1293(class_1294.field_5906, 300, 0, false, true, true));
         owner.method_18800(owner.method_18798().field_1352, 1.15, owner.method_18798().field_1350);
         owner.field_6037 = true;
         owner.field_6017 = 0.0F;
         if (owner.field_13987 != null) {
            owner.field_13987.method_14364(new class_2743(owner));
         }

         done(girl, action, now, 8, "hoists", 1);
         say(girl, owner, "hoist_done");
      } else {
         say(girl, owner, "hoist_space");
      }
   }

   static void done(xY girl, String action, long now, int cooldown, String counter, int count) {
      girl.ariSieraState().cooldown(action, now, cooldown);
      girl.ariSieraState().add(counter, count);

      girl.requestAction(switch (action) {
         case "ari_moonhowl" -> "ari_moon_howl";
         case "ari_shadowstep" -> "ari_trail_sign";
         case "siera_brace" -> "siera_stone_guard";
         case "siera_rescue" -> "siera_fist_greeting";
         case "siera_titan" -> "siera_victory";
         default -> "hand_flex";
      });
   }

   static void pack(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      int var6 = 0;

      for (class_1493 var8 : world.method_8390(
         class_1493.class,
         owner.method_5829().method_1014(64.0),
         wolf -> wolf.method_5805() && wolf.method_6181() && owner.method_5667().equals(wolf.method_6139()) && !wolf.method_5765()
      )) {
         var8.method_24346(false);
         var8.method_6179(false);
         var8.method_5942().method_6335(owner, 1.3);
         var8.method_6025(8.0F);
         var8.method_6092(new class_1293(class_1294.field_5910, 1200, 1));
         var8.method_6092(new class_1293(class_1294.field_5904, 1200, 1));
         var8.method_6092(new class_1293(class_1294.field_5907, 1200, 0));
         var6++;
      }

      if (var6 == 0) {
         say(girl, owner, "pack_none");
      } else {
         done(girl, action, now, 20, "wolves", var6);
         say(girl, owner, "pack_done", var6);
      }
   }

   static void syncSieraHealth(xY girl) {
      if (girl.getVariant() == CompanionVariant.SIERA) {
         class_1324 var1 = girl.method_5996(class_5134.field_23716);
         if (var1 != null && var1.method_6201() != SIERA_BASE_HEALTH) {
            float var2 = girl.method_6063() > 0.0F ? girl.method_6032() / girl.method_6063() : 0.0F;
            var1.method_6192(SIERA_BASE_HEALTH);
            girl.method_6033(Math.min(girl.method_6063(), Math.max(0.0F, var2 * girl.method_6063())));
         }
      }
   }

   static void brace(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      List<net.minecraft.class_1308> var6 = enemies(world, owner.method_19538(), 15.0);
      if (var6.isEmpty()) {
         say(girl, owner, "brace_none");
      } else {
         for (class_1308 var8 : var6) {
            class_243 var9 = var8.method_19538().method_1020(owner.method_19538()).method_1029();
            var8.method_5643(world.method_48963().method_48812(girl), 18.0F);
            var8.method_5762(var9.field_1352 * 2.2, 0.6, var9.field_1350 * 2.2);
            var8.method_6092(new class_1293(class_1294.field_5909, 160, 1));
            var8.field_6037 = true;
         }

         world.method_8396(null, girl.method_24515(), class_3417.field_14649, class_3419.field_15254, 0.7F, 0.7F);
         world.method_14199(class_2398.field_11204, girl.method_23317(), girl.method_23318() + 0.1, girl.method_23321(), 18, 1.5, 0.03, 1.5, 0.07);
         done(girl, action, now, 12, "cleared", var6.size());
         say(girl, owner, "brace_done", var6.size());
      }
   }

   public static boolean protectOwner(class_3222 owner, class_1282 source, float amount) {
      if (Float.isFinite(amount) && !(amount <= 0.0F) && !source.method_48789(class_8103.field_42242)) {
         float var3 = amount * 0.5F;

         for (xG var5 : List.copyOf(ACTIVE.values())) {
            xY var6 = var5.girl;
            if (var5.kind == xF.SHIELD
               && var5.owner.equals(owner.method_5667())
               && var6.method_37908() == owner.method_37908()
               && var6.method_5805()
               && !var6.isDlcDormant()
               && var6.method_6171(owner)
               && !zr.busy(var6)
               && !(var6.method_5858(owner) > 2304.0)
               && owner.method_5682().method_30002().method_8510() < var5.until
               && !(var6.method_6032() <= var3 + 2.0F)
               && var6.method_5643(source, var3)) {
               var6.ariSieraState().add("shielded", 1);
               say(var6, owner, "shield_done");
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static void say(xY xY2, class_3222 class_32222, String string, Object ... objectArray) {
        String callSite = ("bonfie." + ((String)xY2.girlAssetId()) + ".ability." + (string));
        String[] stringArray = new String[]{(((String)((Object)callSite)) + ".1"), (((String)((Object)callSite)) + ".2"), (((String)((Object)callSite)) + ".3")};
        xY2.sayTo((class_1657)class_32222, (class_2561)class_2561.method_43469((String)co.pick(xY2, (String)((Object)callSite), stringArray), (Object[])objectArray));
    }

   xI() {
   }

   static void marker(class_3218 world, class_3222 owner, class_243 at) {
      world.method_14166(owner, class_2398.field_11207, false, at.field_1352, at.field_1351, at.field_1350, 1, 0.05, 0.06, 0.05, 0.005);
   }

   static void cover(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      class_243 var6 = owner.method_5828(1.0F);
      class_1308 var7 = enemies(world, owner.method_19538(), 64.0)
         .stream()
         .filter(owner::method_6057)
         .min(
            Comparator.<class_1308>comparingDouble(mob -> -mob.method_33571().method_1020(owner.method_33571()).method_1029().method_1026(var6))
               .thenComparingDouble(owner::method_5858)
         )
         .orElse(null);
      if (var7 == null) {
         say(girl, owner, "cover_none");
      } else if (!take(owner, class_1802.field_8107, 1)) {
         say(girl, owner, "cover_item");
      } else {
         var7.method_5643(world.method_48963().method_48812(girl), 24.0F);
         var7.method_6092(new class_1293(class_1294.field_5909, 120, 1));
         world.method_8396(null, girl.method_24515(), class_3417.field_14600, class_3419.field_15254, 0.7F, 0.85F);
         class_243 var8 = girl.method_33571();
         class_243 var9 = var7.method_19538().method_1031(0.0, var7.method_17682() * 0.5, 0.0);

         for (int var10 = 0; var10 <= 12; var10++) {
            class_243 var11 = var8.method_35590(var9, var10 / 12.0);
            world.method_14199(class_2398.field_11205, var11.field_1352, var11.field_1351, var11.field_1350, 1, 0.01, 0.01, 0.01, 0.0);
         }

         done(girl, action, now, 8, "shots", 1);
         say(girl, owner, "cover_done");
      }
   }

   static void seal(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      class_239 var6 = owner.method_5745(48.0, 0.0F, false);
      if (!(var6 instanceof class_3965 var7 && var6.method_17783() == class_240.field_1332 && safeFloor(world, var7.method_17777()))) {
         say(girl, owner, "seal_ground");
      } else if (!take(owner, class_1802.field_27063, 1)) {
         say(girl, owner, "seal_item");
      } else {
         xG var8 = begin(girl, owner, action, xF.SEAL, now, 300, 45);
         var8.marker = class_243.method_24955(var7.method_17777().method_10084()).method_1031(0.0, 0.08, 0.0);
      }
   }

   static void breathe(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      for (class_1293 var7 : List.copyOf(owner.method_6026())) {
         if (var7.method_5579().method_18792() == class_4081.field_18272) {
            owner.method_6016(var7.method_5579());
         }
      }

      owner.method_6025(8.0F);
      owner.method_6092(new class_1293(class_1294.field_5924, 300, 1));
      owner.method_6092(new class_1293(class_1294.field_5907, 400, 0));
      world.method_14199(class_2398.field_11211, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 20, 0.4, 0.5, 0.4, 0.03);
      done(girl, action, now, 35, "breaths", 1);
      say(girl, owner, "breathe_done");
   }

   static void watch(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      owner.method_6092(new class_1293(class_1294.field_5925, 1800, 0));
      owner.method_6092(new class_1293(class_1294.field_5924, 600, 0));
      begin(girl, owner, action, xF.WATCH, now, 30, 90);
   }

   static void haul(xY girl, class_3222 owner, String action, long now) {
      int var5 = 0;
      int var6 = 0;
      class_1661 var7 = owner.method_31548();

      for (int var8 = 0; var8 < 36 && var5 < 12; var8++) {
         if (var8 != var7.field_7545) {
            class_1799 var9 = var7.method_5438(var8);
            if (!var9.method_7960() && var9.method_7946()) {
               class_1799 var10 = girl.getBonfieInventory().method_5491(var9);
               int var11 = var9.method_7947() - var10.method_7947();
               if (var11 > 0) {
                  var9.method_7934(var11);
                  var6 += var11;
                  var5++;
               }
            }
         }
      }

      if (var6 == 0) {
         say(girl, owner, "haul_none");
      } else {
         var7.method_5431();
         done(girl, action, now, 5, "carried", var6);
         say(girl, owner, "haul_done", var6);
      }
   }

   public static void tickGlobal(MinecraftServer server, long now) {
      for (xG var4 : List.copyOf(ACTIVE.values())) {
         xY var5 = var4.girl;
         class_3222 var6 = server.method_3760().method_14602(var4.owner);
         if (var6 != null
            && var6.method_5805()
            && var5.method_5805()
            && !var5.method_31481()
            && var5.method_37908() == var6.method_37908()
            && var5.method_6171(var6)
            && !var5.isDlcDormant()
            && !zr.busy(var5)
            && !(var5.method_5858(var6) > 16384.0)) {
            class_3218 var7 = (class_3218)var5.method_37908();
            if (var4.kind == xF.SEAL) {
               if (now >= var4.until) {
                  end(var4, var6, "seal_end");
               } else {
                  marker(var7, var6, var4.marker);
                  List var12 = enemies(var7, var4.marker, 12.0)
                     .stream()
                     .filter(mob -> now >= var4.alarmReady.getOrDefault(mob.method_5667(), 0L))
                     .filter(
                        mob -> var7.method_17742(
                                 new class_3959(var4.marker.method_1031(0.0, 0.7, 0.0), mob.method_33571(), class_3960.field_17558, class_242.field_1348, var5)
                              )
                              .method_17783()
                           == class_240.field_1333
                     )
                     .toList();

                  for (class_1308 var10 : (Iterable<class_1308>)(var12)) {
                     var10.method_6092(new class_1293(class_1294.field_5912, 300, 0));
                     var10.method_6092(new class_1293(class_1294.field_5909, 120, 2));
                     var10.method_5643(var7.method_48963().method_48812(var5), 6.0F);
                     var4.alarmReady.put(var10.method_5667(), now + 100L);
                     var5.ariSieraState().add("alarms", 1);
                  }

                  if (!var12.isEmpty()) {
                     say(var5, var6, "seal_trigger");
                  }
               }
            } else if (var4.kind == xF.TRAIL) {
               if (now >= var4.until) {
                  var5.ariSieraState().add("trails", 1);
                  end(var4, var6, "trail_end");
               } else {
                  if (now >= var4.nextSample) {
                     var4.nextSample = now + 20L;
                     if (var6.method_24828()
                        && safeFloor(var7, var6.method_24515().method_10074())
                        && (var4.points.isEmpty() || var4.points.get(var4.points.size() - 1).method_1025(var6.method_19538()) >= 1.0)) {
                        var4.points.add(var6.method_19538());
                        if (var4.points.size() > 128) {
                           var4.points.remove(0);
                        }
                     }
                  }

                  var6.method_6092(new class_1293(class_1294.field_5904, 40, 0));

                  for (class_243 var9 : var4.points) {
                     marker(var7, var6, var9.method_1031(0.0, 0.1, 0.0));
                  }
               }
            } else if (var4.kind == xF.SHIELD) {
               if (now >= var4.until) {
                  end(var4, var6, "shield_end");
               }
            } else if (var4.kind == xF.WATCH) {
               if (now >= var4.until) {
                  var6.method_7266(class_3468.field_15419.method_14956(class_3468.field_15429));
                  var6.method_6025(8.0F);
                  var5.ariSieraState().add("watches", 1);
                  end(var4, var6, "watch_done");
               }
            } else if (var4.kind == xF.DRILL) {
               if (now >= var4.until) {
                  end(var4, var6, "drill_end");
               } else {
                  class_243 var8 = var4.steps[var4.step];
                  marker(var7, var6, var8.method_1031(0.0, 0.15, 0.0));
                  if (!(var6.method_19538().method_1025(var8) > 1.5625)) {
                     var4.step++;
                     if (var4.step == var4.steps.length) {
                        var6.method_7255(12);
                        var6.method_6092(new class_1293(class_1294.field_5904, 1200, 1));
                        var6.method_6092(new class_1293(class_1294.field_5907, 1200, 0));
                        var5.ariSieraState().add("drills", 1);
                        end(var4, var6, "drill_done");
                     } else {
                        say(var5, var6, var4.step == 1 ? "drill_right" : "drill_back");
                     }
                  }
               }
            }
         } else {
            ACTIVE.remove(var5.method_5667());
         }
      }
   }

   public static void request(xY girl, class_3222 owner, String action) {
      if (isAction(action) && action.startsWith((girl.girlAssetId()) + "_")) {
         if (girl.method_37908() instanceof class_3218 var3
            && owner.method_37908() == var3
            && girl.method_5805()
            && owner.method_5805()
            && girl.method_6171(owner)
            && !girl.isDlcDormant()
            && !(girl.method_5858(owner) > 16384.0)) {
            if (!zr.busy(girl) && (!isSessionAction(action) || !ACTIVE.containsKey(girl.method_5667()))) {
               long var10 = var3.method_8503().method_30002().method_8510();
               long var6 = girl.ariSieraState().readyAt(action) - var10;
               if (var6 > 0L) {
                  say(girl, owner, "cooldown", Math.max(1L, (var6 + 19L) / 20L));
               } else {
                  switch (action) {
                     case "ari_lockdown":
                        lockdown(var3, girl, owner, action, var10);
                        break;
                     case "ari_seal":
                        seal(var3, girl, owner, action, var10);
                        break;
                     case "ari_cover":
                        cover(var3, girl, owner, action, var10);
                        break;
                     case "ari_trail":
                        begin(girl, owner, action, xF.TRAIL, var10, 180, 45);
                        break;
                     case "ari_pack":
                        pack(var3, girl, owner, action, var10);
                        break;
                     case "ari_watch":
                        watch(var3, girl, owner, action, var10);
                        break;
                     case "ari_report":
                        report(girl, owner, action, var10);
                        break;
                     case "ari_moonhowl":
                        moonhowl(var3, girl, owner, action, var10);
                        break;
                     case "ari_shadowstep":
                        shadowstep(var3, girl, owner, action, var10);
                        break;
                     case "siera_brace":
                        brace(var3, girl, owner, action, var10);
                        break;
                     case "siera_haul":
                        haul(girl, owner, action, var10);
                        break;
                     case "siera_hoist":
                        hoist(var3, girl, owner, action, var10);
                        break;
                     case "siera_split":
                        split(var3, girl, owner, action, var10);
                        break;
                     case "siera_shield":
                        begin(girl, owner, action, xF.SHIELD, var10, 45, 60);
                        break;
                     case "siera_breathe":
                        breathe(var3, girl, owner, action, var10);
                        break;
                     case "siera_drill":
                        drill(var3, girl, owner, action, var10);
                        break;
                     case "siera_rescue":
                        rescue(var3, girl, owner, action, var10);
                        break;
                     case "siera_titan":
                        titan(girl, owner, action, var10);
                  }
               }
            } else {
               say(girl, owner, "busy");
            }
         }
      }
   }

   static void split(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      class_239 var6 = owner.method_5745(24.0, 0.0F, false);
      if (var6 instanceof class_3965 var7 && var6.method_17783() == class_240.field_1332 && breakable(world, owner, var7.method_17777())) {
         ArrayDeque<net.minecraft.class_2338> var8 = new ArrayDeque();
         HashSet<net.minecraft.class_2338> var9 = new HashSet();
         var8.add(var7.method_17777().method_10062());
         int var10 = 0;

         while (!var8.isEmpty() && var10 < 24) {
            class_2338 var11 = (class_2338)var8.removeFirst();
            if (var9.add(var11) && breakable(world, owner, var11) && !(var11.method_10262(owner.method_24515()) > 576.0)) {
               class_2680 var12 = world.method_8320(var11);
               if (world.method_8651(var11, false, girl)) {
                  class_2248.method_9511(var12, world, var11, null, girl, new class_1799(class_1802.field_8403));
                  var10++;

                  for (class_2350 var16 : class_2350.values()) {
                     var8.add(var11.method_10093(var16));
                  }
               }
            }
         }

         if (var10 == 0) {
            say(girl, owner, "split_stone");
         } else {
            done(girl, action, now, 15, "stones", var10);
            say(girl, owner, "split_done", var10);
         }
      } else {
         say(girl, owner, "split_stone");
      }
   }

   static void drill(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      double var6 = Math.toRadians(owner.method_36454());
      class_243 var8 = new class_243(Math.cos(var6), 0.0, Math.sin(var6));
      class_243 var9 = new class_243(-Math.sin(var6), 0.0, Math.cos(var6));
      class_243 var10 = owner.method_19538();
      class_243[] var11 = new class_243[]{
         var10.method_1020(var8.method_1021(2.0)), var10.method_1019(var8.method_1021(2.0)), var10.method_1020(var9.method_1021(2.0))
      };

      for (class_243 var15 : var11) {
         if (!safeFloor(world, class_2338.method_49638(var15).method_10074())
            || !world.method_8587(owner, owner.method_18377(owner.method_18376()).method_30757(var15))) {
            say(girl, owner, "drill_space");
            return;
         }
      }

      xG var16 = begin(girl, owner, action, xF.DRILL, now, 45, 90);
      var16.steps = var11;
      say(girl, owner, "drill_left");
   }

   static void rescue(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      if (!owner.method_5765() && !owner.method_5782()) {
         class_243 var6 = safeLanding(world, owner, girl.method_19538().method_1031(1.5, 0.0, 0.0), Double.POSITIVE_INFINITY);
         if (var6 == null) {
            say(girl, owner, "rescue_space");
         } else {
            owner.method_14251(world, var6.field_1352, var6.field_1351, var6.field_1350, owner.method_36454(), owner.method_36455());
            stopFalling(owner);
            owner.method_5646();
            owner.method_6025(10.0F);
            owner.method_6092(new class_1293(class_1294.field_5907, 400, 1));
            owner.method_6092(new class_1293(class_1294.field_5906, 300, 0));
            world.method_14199(class_2398.field_11204, var6.field_1352, var6.field_1351 + 0.5, var6.field_1350, 28, 0.8, 0.4, 0.8, 0.04);
            done(girl, action, now, 30, "rescues", 1);
            say(girl, owner, "rescue_done");
         }
      } else {
         say(girl, owner, "rescue_space");
      }
   }

   static boolean take(class_3222 owner, class_1792 item, int count) {
      if (owner.method_31549().field_7477) {
         return true;
      } else {
         class_1661 var3 = owner.method_31548();
         if (var3.method_18861(item) < count) {
            return false;
         } else {
            for (int var4 = 0; var4 < var3.method_5439() && count > 0; var4++) {
               class_1799 var5 = var3.method_5438(var4);
               if (var5.method_31574(item)) {
                  int var6 = Math.min(count, var5.method_7947());
                  var5.method_7934(var6);
                  count -= var6;
               }
            }

            var3.method_5431();
            return true;
         }
      }
   }

   static boolean isSessionAction(String action) {
      return switch (action) {
         case "ari_seal", "ari_trail", "ari_watch", "siera_shield", "siera_drill" -> true;
         default -> false;
      };
   }

   static void end(xG session, class_3222 owner, String event) {
      ACTIVE.remove(session.girl.method_5667());
      say(session.girl, owner, event);
   }

   static xG begin(xY girl, class_3222 owner, String action, xF kind, long now, int seconds, int cooldown) {
      xG var8 = new xG(girl, owner, kind, now, seconds);
      ACTIVE.put(girl.method_5667(), var8);
      girl.ariSieraState().cooldown(action, now, cooldown);

      girl.requestAction(switch (action) {
         case "ari_trail" -> "ari_trail_sign";
         case "ari_watch" -> "ari_moon_bow";
         case "siera_shield" -> "siera_stone_guard";
         default -> "nod_smile";
      });
      say(girl, owner, (action.substring(action.indexOf(95) + 1)) + "_start");
      return var8;
   }

   static void moonhowl(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      List<net.minecraft.class_1308> var6 = enemies(world, owner.method_19538(), 48.0);

      for (class_1308 var8 : var6) {
         var8.method_5643(world.method_48963().method_48812(girl), 12.0F);
         var8.method_6092(new class_1293(class_1294.field_5911, 200, 2));
         var8.method_6092(new class_1293(class_1294.field_5909, 200, 2));
         var8.method_6092(new class_1293(class_1294.field_5912, 600, 0));
      }

      owner.method_6092(new class_1293(class_1294.field_5925, 1800, 0));
      owner.method_6092(new class_1293(class_1294.field_5904, 600, 1));
      girl.method_6092(new class_1293(class_1294.field_5904, 600, 1));
      world.method_8396(null, girl.method_24515(), class_3417.field_15117, class_3419.field_15254, 1.1F, 0.8F);
      world.method_14199(class_2398.field_11207, girl.method_23317(), girl.method_23323(0.7), girl.method_23321(), 36, 1.5, 0.6, 1.5, 0.06);
      done(girl, action, now, 35, "howls", 1);
      say(girl, owner, "moonhowl_done", var6.size());
   }

   static void stopFalling(class_3222 owner) {
      owner.method_18799(class_243.field_1353);
      owner.field_6037 = true;
      owner.field_6017 = 0.0F;
      if (owner.field_13987 != null) {
         owner.field_13987.method_14364(new class_2743(owner));
      }
   }

   public static boolean isAction(String action) {
      return action != null && ACTIONS.contains(action);
   }

   static void report(xY girl, class_3222 owner, String action, long now) {
      if (!take(owner, class_1802.field_8674, 1)) {
         say(girl, owner, "report_item");
      } else {
         xH var5 = girl.ariSieraState();
         class_1799 var6 = new class_1799(class_1802.field_8360);
         class_2487 var7 = var6.method_7948();
         var7.method_10582("title", "ARI");
         var7.method_10582("author", "Ari");
         var7.method_10556("resolved", true);
         class_2499 var8 = new class_2499();
         var8.add(
            class_2519.method_23256(
               class_2562.method_10867(
                  class_2561.method_43469(
                     "bonfie.ari.report.page",
                     new Object[]{
                        var5.count("locks"), var5.count("alarms"), var5.count("shots"), var5.count("wolves"), var5.count("watches"), var5.count("trails")
                     }
                  )
               )
            )
         );
         var7.method_10566("pages", var8);
         var6.method_7977(class_2561.method_43471("bonfie.ari.report.title"));
         owner.method_31548().method_7398(var6);
         done(girl, action, now, 30, "reports", 1);
         say(girl, owner, "report_done");
      }
   }

   public static void register() {
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> ACTIVE.clear());
   }

   static void titan(xY girl, class_3222 owner, String action, long now) {
      girl.method_6092(new class_1293(class_1294.field_5910, 1200, 3));
      girl.method_6092(new class_1293(class_1294.field_5907, 1200, 2));
      girl.method_6092(new class_1293(class_1294.field_5924, 400, 1));
      girl.method_6092(new class_1293(class_1294.field_5918, 1200, 0));
      owner.method_6092(new class_1293(class_1294.field_5910, 1200, 1));
      owner.method_6092(new class_1293(class_1294.field_5917, 1200, 2));
      owner.method_6092(new class_1293(class_1294.field_5907, 1200, 1));
      owner.method_6092(new class_1293(class_1294.field_5898, 1200, 2));
      done(girl, action, now, 90, "titan", 1);
      say(girl, owner, "titan_done");
   }

   static boolean breakable(class_3218 world, class_3222 owner, class_2338 pos) {
      if (world.method_22340(pos) && owner.method_36971(world, pos) && world.method_8505(owner, pos)) {
         class_2680 var3 = world.method_8320(pos);
         return (var3.method_26164(class_3481.field_25806) || var3.method_26164(class_3481.field_25807))
            && var3.method_26214(world, pos) >= 0.0F
            && var3.method_26214(world, pos) <= 3.0F
            && !var3.method_31709();
      } else {
         return false;
      }
   }

   static List<class_1308> enemies(class_3218 world, class_243 at, double radius) {
      return world.method_8390(
         class_1308.class,
         class_238.method_30048(at, radius * 2.0, radius * 2.0, radius * 2.0),
         mob -> mob.method_5805() && mob instanceof class_1569 && mob.method_5707(at) <= radius * radius
      );
   }
}
