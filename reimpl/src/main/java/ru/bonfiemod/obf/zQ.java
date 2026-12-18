package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.AfterRespawn;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1324;
import net.minecraft.class_1427;
import net.minecraft.class_1496;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3988;
import net.minecraft.class_5134;
import net.minecraft.class_7;
import net.minecraft.class_8103;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.software.GirlSoftware;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import ru.bonfiemod.obf.EW;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.sS;
import ru.bonfiemod.obf.tC;
import ru.bonfiemod.obf.td;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.zD;
import ru.bonfiemod.obf.zE;
import ru.bonfiemod.obf.zP;
import ru.bonfiemod.obf.zR;
import ru.bonfiemod.obf.zr;
import ru.bonfiemod.obf.zy;
import ru.bonfiemod.obf.zz;

public final class zQ {
   static final double LOCK_RADIUS = 5.0;
   static final Map<UUID, Long> CHARGE_REFUSED = new HashMap<>();
   static final int LOCK_COOLDOWN = 900;
   static final int RITE_COOLDOWN = 9600;
   static final Set<UUID> ARMED = new HashSet<>();
   static final Set<UUID> WARNED_90 = new HashSet<>();
   public static final float GROWTH_BASE = 1.0F;
   static final int KILL_MEMORY = 6000;
   static final Map<UUID, UUID> HUNT = new HashMap<>();
   static final int HURT_MEMORY = 2400;
   static final Map<UUID, Long> USED_DAY = new HashMap<>();
   public static final float GROWTH_LEGENDARY = 0.35F;
   static final int AXE_HIT_TICK = 16;
   static final Set<UUID> RESPAWNED = new HashSet<>();
   public static final String AXE_CLIP = "vilma_axe_swing";
   public static final float GROWTH_SOFTWARE = 0.6F;
   static final float KILL_AT = 99.5F;
   static final int NEGLECT_MIN = 3;
   static final int HUNT_COOLDOWN = 1200;
   static final String[] LEGENDARY_LINES = new String[]{
      "bonfie.vilma.legendary.1", "bonfie.vilma.legendary.2", "bonfie.vilma.legendary.3", "bonfie.vilma.legendary.4"
   };
   public static final double BASE_HEALTH = tC.base("vilma");
   static final Map<UUID, Long> HURT_BY_HER = new HashMap<>();
   static final int OFFERING_COOLDOWN = 3600;
   static final Map<UUID, Long> REPAIR_REFUSED = new HashMap<>();
   static final long REPAIR_REFUSE_GAP = 60L;
   static final Map<String, Long> RETALIATED = new HashMap<>();
   static final Map<UUID, Long> KILLED_BY_HER = new HashMap<>();
   static final Map<String, int[]> HITS = new HashMap<>();
   static final Map<UUID, Long> ATTENTION = new HashMap<>();
   static final Map<UUID, UUID> PENDING_RETURN = new HashMap<>();
   static final Map<String, Long> HIT_START = new HashMap<>();
   static final List<zP> PENDING = new ArrayList<>();
   static final int HARVEST_COOLDOWN = 12000;
   static final int BURN_PERIOD = 10;
   public static final Set<String> SCENE_CLIPS = Set.of(
      "vilma_axe_swing", "vilma_dismantle_ask", "vilma_dismantle_nod", "vilma_dismantle_strike", "vilma_face_punch"
   );
   public static final int AXE_COOLDOWN = 28;
   static final String[] SCARY = new String[]{
      "vilma_head_twitch",
      "vilma_head_shake",
      "vilma_maniac_stare",
      "vilma_neck_crack",
      "vilma_spasm",
      "vilma_broken_doll",
      "vilma_claw_fingers",
      "vilma_slow_turn",
      "vilma_shoulder_jerk"
   };
   static final int SCENT_COOLDOWN = 2400;
   static final float STRUCK_OBSESSION = 5.0F;
   static final Map<UUID, Long> AXE_UNTIL = new HashMap<>();
   static final Map<String, Long> WARNED = new HashMap<>();
   static final String[] SOFTWARE_LINES = new String[]{
      "bonfie.vilma.software_done.1", "bonfie.vilma.software_done.2", "bonfie.vilma.software_done.3", "bonfie.vilma.software_done.4"
   };

   static void prey(class_3218 world, xY girl, class_3222 owner, long now) {
      BonfieMode var5 = girl.getMode();
      if (var5 == BonfieMode.FOLLOW || var5 == BonfieMode.REST || var5 == BonfieMode.WANDER) {
         if (girl.method_5968() == null && !zr.busy(girl) && zr.ready(girl, "prey", now)) {
            class_1308 var6 = null;
            double var7 = Double.MAX_VALUE;

            for (class_1308 var10 : world.method_8390(class_1308.class, girl.method_5829().method_1014(10.0), zQ::isPrey)) {
               double var11 = var10.method_5858(girl);
               if (var11 < var7) {
                  var7 = var11;
                  var6 = var10;
               }
            }

            if (var6 == null) {
               zr.cooldown(girl, "prey", now, 100);
            } else {
               zr.cooldown(girl, "prey", now, 600);
               girl.method_5980(var6);
               if (girl.method_5968() == var6) {
                  holdAxe(girl, now);
                  girl.sayTo(owner, zr.pick(girl, zR.obsessionPrey()), SpeechPriority.REACTION, "vilma_prey");
               }
            }
         }
      }
   }

   static long day(class_3218 world) {
      return world.method_8532() / 24000L;
   }

   public static void onStruck(xY xY2, class_3222 class_32222) {
        class_3218 class_32182;
        block12: {
            block11: {
                class_1937 class_19372 = xY2.method_37908();
                if (!(class_19372 instanceof class_3218)) break block11;
                class_32182 = (class_3218)class_19372;
                if (!class_32222.method_7325()) break block12;
            }
            return;
        }
        if (xY2.isPoweredOff() || zD.active((class_1657)class_32222) || zy.active((class_1657)class_32222)) {
            return;
        }
        if (xY2.method_6171((class_1309)class_32222)) {
            zr.addScale(xY2, (class_1657)class_32222, 5.0f);
        }
        if (class_32222.method_7337()) {
            return;
        }
        long l = zr.now(class_32182);
        String callSite = (((UUID)xY2.method_5667()) + ":" + ((UUID)class_32222.method_5667()));
        Long l2 = WARNED.get(callSite);
        if (l2 != null && l < l2) {
            Long l3 = RETALIATED.get(callSite);
            boolean bl = l3 != null && l < l3 || class_32222.method_6032() <= 1.0f;
            RETALIATED.put((String)((Object)callSite), l + 12000L);
            WARNED.put((String)((Object)callSite), l + 12000L);
            zQ.retaliate(class_32182, xY2, class_32222, bl, l);
            return;
        }
        long l4 = HIT_START.getOrDefault(callSite, 0L);
        int[] nArray = HITS.computeIfAbsent((String)((Object)callSite), string -> new int[1]);
        if (l - l4 > 600L) {
            nArray[0] = 0;
            HIT_START.put((String)((Object)callSite), l);
        }
        nArray[0] = nArray[0] + 1;
        if (nArray[0] >= 3) {
            nArray[0] = 0;
            WARNED.put((String)((Object)callSite), l + 6000L);
            xY2.method_5988().method_6226((class_1297)class_32222, 60.0f, 60.0f);
            xY2.requestActionForced("vilma_slow_turn");
            xY2.sayTo((class_1657)class_32222, zr.pick(xY2, zR.traitWarn()), SpeechPriority.URGENT, "vilma_warn");
            class_32182.method_8396(null, xY2.method_24515(), (class_3414)class_3417.field_14564.comp_349(), class_3419.field_15251, 0.8f, 0.7f);
        } else if (nArray[0] == 1 && zr.ready(xY2, "struck_line", l)) {
            zr.cooldown(xY2, "struck_line", l, 400);
            xY2.sayTo((class_1657)class_32222, zr.pick(xY2, zR.traitStruck()), SpeechPriority.REACTION, "vilma_struck");
        }
    }

   static void markKilled(class_3222 player) {
      long var1 = zr.now(player.method_51469());
      KILLED_BY_HER.put(player.method_5667(), var1 + 6000L);
      HURT_BY_HER.put(player.method_5667(), var1 + 2400L);
   }

   static boolean revive(xY girl, class_1282 source) {
      if (girl.getVariant() == CompanionVariant.VILMA && ARMED.contains(girl.method_5667())) {
         if (girl.method_37908() instanceof class_3218 var2) {
            ARMED.remove(girl.method_5667());
            USED_DAY.put(girl.method_5667(), day(var2));
            girl.method_6033(girl.method_6063() / 3.0F);
            girl.method_5646();
            girl.method_6092(new class_1293(class_1294.field_5907, 60, 4, false, false, true));
            var2.method_14199(class_2398.field_23114, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 30, 0.4, 0.8, 0.4, 0.05);
            var2.method_8396(null, girl.method_24515(), class_3417.field_23118, class_3419.field_15254, 1.0F, 0.8F);
            if (girl.method_35057() instanceof class_3222 var5 && var5.method_37908() == var2 && var5.method_5858(girl) < 1024.0) {
               girl.sayTo(var5, zr.pick(girl, zR.traitRevive()), SpeechPriority.URGENT, "vilma_revive");
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      syncBaseHealth(girl);
      if (girl.method_5944(class_7.field_9) < 16.0F) {
         girl.method_5941(class_7.field_9, 16.0F);
         girl.method_5941(class_7.field_3, -1.0F);
         girl.method_5941(class_7.field_14, -1.0F);
      }

      if (girl.method_5968() != null && girl.method_5968().method_5805()) {
         holdAxe(girl, now);
      } else if (isAxe(girl.getCookHeld()) && now > AXE_UNTIL.getOrDefault(girl.method_5667(), 0L) && !zD.isKiller(girl)) {
         girl.setCookHeld(class_1799.field_8037);
      }

      if (!girl.isPoweredOff() && girl.method_35057() instanceof class_3222 var4) {
         ATTENTION.putIfAbsent(girl.method_5667(), now);
         boolean var10 = var4.method_37908() == world && var4.method_5858(girl) < 1024.0;
         UUID var6 = PENDING_RETURN.get(girl.method_5667());
         if (var6 != null) {
            if (var6.equals(var4.method_5667())
               && RESPAWNED.contains(var6)
               && var4.method_5805()
               && var4.method_37908() == world
               && var4.method_5858(girl) < 576.0
               && !zr.busy(girl)) {
               PENDING_RETURN.remove(girl.method_5667());
               RESPAWNED.remove(var6);
               ATTENTION.put(girl.method_5667(), now);
               WARNED_90.remove(girl.method_5667());
               setObsession(girl, var4, 30.0F);
               girl.method_5988().method_6226(var4, 30.0F, 30.0F);
               girl.requestActionForced("vilma_broken_doll");
               girl.sayTo(var4, zr.pick(girl, zR.obsessionReturn()), SpeechPriority.URGENT, "vilma_return_talk");
            }
         } else {
            if (now % 600L < 10L && !zD.isKiller(girl)) {
               long var7 = now - ATTENTION.getOrDefault(girl.method_5667(), now);
               float var9 = 0.0F;
               if (var7 > 3600L) {
                  var9++;
               }

               if (!var10) {
                  var9++;
               }

               if (var10 && var7 <= 3600L) {
                  var9 -= 0.75F;
               }

               if (var9 != 0.0F) {
                  zr.addScale(girl, var10 ? var4 : null, var9);
               }
            }

            float var11 = girl.sisterScale().value();
            if (var11 < 80.0F) {
               WARNED_90.remove(girl.method_5667());
            } else if (var11 >= 90.0F && var10 && WARNED_90.add(girl.method_5667())) {
               girl.requestActionForced("vilma_maniac_stare");
               girl.sayTo(var4, zr.pick(girl, zR.obsessionWarn()), SpeechPriority.URGENT, "vilma_obsession_warn");
            }

            if (var11 >= 99.5F
               && var4.method_5805()
               && !var4.method_7337()
               && !var4.method_7325()
               && var4.method_37908() == world
               && var4.method_5858(girl) < 2304.0
               && !zr.busy(girl)) {
               zD.start(girl, var4, false);
            }
         }
      }
   }

   static void refuseRepair(xY girl, class_1657 player) {
      if (girl.method_37908() instanceof class_3218 var2) {
         long var6 = zr.now(var2);
         Long var5 = REPAIR_REFUSED.get(girl.method_5667());
         if (var5 == null || var6 - var5 >= 60L) {
            REPAIR_REFUSED.put(girl.method_5667(), var6);
            var2.method_43128(null, girl.method_23317(), girl.method_23318(), girl.method_23321(), Hn.FAULT_GLITCH, class_3419.field_15254, 0.6F, 0.7F);
            var2.method_14199(
               EW.FAULT_SPARK, girl.method_23317(), girl.method_23318() + girl.method_17682() * 0.7, girl.method_23321(), 6, 0.15, 0.2, 0.15, 0.12
            );
            girl.requestAction(SCARY[girl.method_6051().method_43048(SCARY.length)]);
            if (player != null) {
               girl.sayTo(player, zr.pick(girl, zR.traitUnfixable()));
            }
         }
      }
   }

   public static boolean refusesToHeal(GirlEntity girl, class_1309 owner) {
      return girl instanceof xY var3
         && var3.getVariant() == CompanionVariant.VILMA
         && owner != null
         && girl.method_37908() instanceof class_3218 var2
         && zr.now(var2) < HURT_BY_HER.getOrDefault(owner.method_5667(), 0L);
   }

   static void later(long now, int delay, Runnable action) {
      PENDING.add(new zP(now + delay, action));
   }

   static void setObsession(xY girl, class_3222 owner, float value) {
      zr.addScaleExact(girl, owner, value - girl.sisterScale().value());
   }

   static void springlock(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, zR.busy()));
      } else if (!zr.waiting(girl, owner, "springlock", now, zR.cooldown())) {
         class_1308 var5 = nearestMonster(world, girl, 5.0);
         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, zR.abilitySpringlockNone()));
         } else {
            zr.cooldown(girl, "springlock", now, 900);
            var5.method_5980(null);
            var5.method_5942().method_6340();
            var5.method_18800(0.0, var5.method_18798().field_1351, 0.0);
            zr.hidden(var5, class_1294.field_5909, 80, 9);
            zr.hidden(var5, class_1294.field_5911, 80, 2);
            girl.method_5988().method_6226(var5, 30.0F, 30.0F);
            world.method_14199(class_2398.field_11205, var5.method_23317(), var5.method_23323(0.6), var5.method_23321(), 14, 0.3, 0.5, 0.3, 0.1);
            world.method_8396(null, var5.method_24515(), class_3417.field_15228, class_3419.field_15254, 1.0F, 0.6F);
            world.method_8396(null, var5.method_24515(), class_3417.field_21872, class_3419.field_15254, 0.8F, 0.6F);
            girl.requestActionForced("vilma_claw_fingers");
            girl.sayTo(owner, zr.pick(girl, zR.abilitySpringlock()));
         }
      }
   }

   static void offering(class_3218 world, xY girl, class_3222 owner, long now) {
      if (owner.method_6032() <= 7.0F) {
         girl.sayTo(owner, zr.pick(girl, zR.abilityOfferingWeak()));
      } else if (!zr.waiting(girl, owner, "offering", now, zR.cooldown())) {
         zr.cooldown(girl, "offering", now, 3600);
         owner.method_5643(owner.method_48923().method_48831(), 0.01F);
         owner.method_6033(Math.max(1.0F, owner.method_6032() - 6.0F));
         markHurt(owner);
         girl.method_6092(new class_1293(class_1294.field_5910, 2400, 1));
         girl.method_6092(new class_1293(class_1294.field_5924, 2400, 1));
         world.method_14199(class_2398.field_11209, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 10, 0.3, 0.4, 0.3, 0.1);
         world.method_14199(class_2398.field_23114, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 14, 0.3, 0.6, 0.3, 0.02);
         world.method_8396(null, girl.method_24515(), class_3417.field_20613, class_3419.field_15254, 0.8F, 0.5F);
         girl.requestActionForced("vilma_maniac_stare");
         girl.sayTo(owner, zr.pick(girl, zR.abilityOffering()));
         ATTENTION.put(girl.method_5667(), now);
         zr.addScale(girl, owner, -20.0F);
      }
   }

   static void boneCrunch(class_3218 world, class_1309 who) {
      world.method_8396(null, who.method_24515(), class_3417.field_21872, class_3419.field_15251, 1.3F, 0.55F);
      world.method_8396(null, who.method_24515(), class_3417.field_14742, class_3419.field_15251, 0.55F, 1.6F);
      world.method_8396(null, who.method_24515(), class_3417.field_15016, class_3419.field_15251, 1.0F, 0.6F);
      world.method_14199(class_2398.field_11209, who.method_23317(), who.method_23323(0.6), who.method_23321(), 12, 0.3, 0.4, 0.3, 0.15);
   }

   static void appease(xY girl, class_1657 player, float amount) {
      if (girl.method_37908() instanceof class_3218 var3) {
         long var7 = zr.now(var3);
         ATTENTION.put(girl.method_5667(), var7);
         float var6 = girl.sisterScale().value();
         zr.addScale(girl, player, -amount);
         if (var6 >= 70.0F && girl.sisterScale().value() < var6 && zr.ready(girl, "calm_line", var7) && player != null) {
            zr.cooldown(girl, "calm_line", var7, 1200);
            girl.sayTo(player, zr.pick(girl, zR.obsessionCalm()), SpeechPriority.REACTION, "vilma_calm");
         }
      }
   }

   static void onAttack(xY girl, class_1297 target) {
      if (target instanceof class_1309 var2 && var2.method_5805()) {
         if (girl.method_37908() instanceof class_3218 var3) {
            long var11 = zr.now(var3);
            holdAxe(girl, var11);
            float var6 = 4.0F;
            UUID var7 = HUNT.get(girl.method_5667());
            boolean var8 = var7 != null && var7.equals(target.method_5667());
            if (var8) {
               HUNT.remove(girl.method_5667());
               var6 += (float)girl.method_26825(class_5134.field_23721);
            }

            var2.field_6008 = 0;
            var2.method_5643(girl.method_48923().method_48812(girl), var6);
            var3.method_8396(null, var2.method_24515(), class_3417.field_14675, class_3419.field_15251, 0.7F, 0.6F);
            if (var8 && girl.method_35057() instanceof class_3222 var9 && var9.method_5858(girl) < 576.0) {
               girl.sayTo(var9, zr.pick(girl, zR.traitAmbush()), SpeechPriority.REACTION, "vilma_ambush");
            }

            if (!var2.method_5805()) {
               zr.addScale(girl, null, -1.0F);
            }
         }
      }
   }

   public static void onLegendaryInstalled(GirlEntity girl, class_3222 owner) {
      if (girl instanceof xY var2 && var2.getVariant() == CompanionVariant.VILMA && owner != null) {
         var2.requestActionForced("vilma_maniac_stare");
         if (var2.method_37908() instanceof class_3218 var3) {
            var3.method_43128(null, var2.method_23317(), var2.method_23318(), var2.method_23321(), class_3417.field_38068, class_3419.field_15254, 1.0F, 0.6F);
            var3.method_14199(class_2398.field_23114, var2.method_23317(), var2.method_23323(0.7), var2.method_23321(), 16, 0.3, 0.6, 0.3, 0.02);
         }

         var2.sayTo(owner, zr.pick(var2, LEGENDARY_LINES), SpeechPriority.URGENT, "vilma_legendary");
      }
   }

   static void register() {
      ServerTickEvents.END_SERVER_TICK.register(zQ::serverTick);
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> {
         zz.clearTransientState();
         zE.clearTransientState();
         PENDING.clear();
      });
      ServerPlayerEvents.AFTER_RESPAWN.register((AfterRespawn)(oldPlayer, newPlayer, alive) -> {
         if (PENDING_RETURN.containsValue(newPlayer.method_5667())) {
            RESPAWNED.add(newPlayer.method_5667());
         }

         zy.onRespawn(newPlayer);
      });
   }

   zQ() {
   }

   static boolean burns(xY girl, class_1282 source, float amount) {
      if (source.method_48789(class_8103.field_42246) && girl.method_37908() instanceof class_3218 var3) {
         long var8 = zr.now(var3);
         if (zr.ready(girl, "burn", var8)) {
            zr.cooldown(girl, "burn", var8, 10);
            girl.method_5643(girl.method_48923().method_48830(), Math.max(1.0F, amount) * 2.0F);
            if (zr.ready(girl, "fire_line", var8)
               && girl.method_35057() instanceof class_3222 var6
               && var6.method_37908() == var3
               && var6.method_5858(girl) < 1024.0) {
               zr.cooldown(girl, "fire_line", var8, 600);
               girl.sayTo(var6, zr.pick(girl, zR.traitFire()), SpeechPriority.REACTION, "vilma_fire");
            }
         }

         return true;
      } else {
         return false;
      }
   }

   static void syncBaseHealth(xY girl) {
      class_1324 var1 = girl.method_5996(class_5134.field_23716);
      if (var1 != null && var1.method_6201() != BASE_HEALTH) {
         float var2 = girl.method_6063() > 0.0F ? girl.method_6032() / girl.method_6063() : 0.0F;
         var1.method_6192(BASE_HEALTH);
         girl.method_6033(Math.min(girl.method_6063(), Math.max(0.0F, var2 * girl.method_6063())));
      }
   }

   static void serverTick(MinecraftServer server) {
      long var1 = server.method_30002().method_8510();
      if (!PENDING.isEmpty()) {
         ArrayList<zP> var3 = new ArrayList();
         Iterator var4 = PENDING.iterator();

         while (var4.hasNext()) {
            zP var5 = (zP)var4.next();
            if (var1 >= var5.at()) {
               var3.add(var5);
               var4.remove();
            }
         }

         for (zP var11 : var3) {
            var11.action().run();
         }
      }

      zD.tick(server, var1);
      zy.tick(server, var1);
      if (!td.ENDED_MADNESS.isEmpty()) {
         for (UUID var10 : List.copyOf(td.ENDED_MADNESS)) {
            td.ENDED_MADNESS.remove(var10);
            class_3222 var12 = server.method_3760().method_14602(var10);
            if (var12 != null && var12.method_5805()) {
               var12.method_6092(new class_1293(sS.DEVASTATION, 2400, 0));
               var12.method_6092(new class_1293(class_1294.field_5911, 2400, 0));
               var12.method_6092(new class_1293(class_1294.field_5909, 2400, 0));
               Iterator var6 = var12.method_51469()
                  .method_8390(xY.class, var12.method_5829().method_1014(32.0), g -> g.getVariant() == CompanionVariant.VILMA && g.method_6171(var12))
                  .iterator();
               if (var6.hasNext()) {
                  xY var7 = (xY)var6.next();
                  var7.sayTo(var12, zr.pick(var7, zR.abilityHarvestEnd()), SpeechPriority.REACTION, "vilma_harvest_end");
               }
            }
         }
      }
   }

   static void harvest(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, zR.busy()));
      } else if (!zr.waiting(girl, owner, "harvest", now, zR.cooldown())) {
         zr.cooldown(girl, "harvest", now, 12000);
         owner.method_6092(new class_1293(sS.MADNESS, 1200, 0));
         owner.method_6092(new class_1293(class_1294.field_38092, 80, 0));
         world.method_14199(class_2398.field_11209, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 16, 0.4, 0.5, 0.4, 0.15);
         world.method_8396(null, owner.method_24515(), class_3417.field_38068, class_3419.field_15251, 1.0F, 0.8F);
         world.method_8396(null, owner.method_24515(), class_3417.field_15115, class_3419.field_15248, 0.8F, 0.7F);
         girl.requestActionForced("vilma_spasm");
         girl.sayTo(owner, zr.pick(girl, zR.abilityHarvest()));
         zr.addScale(girl, owner, -10.0F);
      }
   }

   static boolean isPrey(class_1308 m) {
      if (m.method_5805() && !(m instanceof GirlEntity) && !m.method_16914()) {
         if (m instanceof class_1321 var1 && var1.method_6181()) {
            return false;
         } else if (m instanceof class_1496 var2 && var2.method_6727()) {
            return false;
         } else {
            return !(m instanceof class_3988) && !(m instanceof class_1427) ? !m.method_6109() || m instanceof class_1569 : false;
         }
      } else {
         return false;
      }
   }

   static void refuseCharge(xY girl, class_1657 player) {
      if (girl.method_37908() instanceof class_3218 var2) {
         long var6 = zr.now(var2);
         Long var5 = CHARGE_REFUSED.get(girl.method_5667());
         if (var5 == null || var6 - var5 >= 60L) {
            CHARGE_REFUSED.put(girl.method_5667(), var6);
            var2.method_43128(null, girl.method_23317(), girl.method_23318(), girl.method_23321(), Hn.FAULT_GLITCH, class_3419.field_15254, 0.5F, 1.3F);
            girl.requestAction(SCARY[girl.method_6051().method_43048(SCARY.length)]);
            if (player != null) {
               girl.sayTo(player, zr.pick(girl, zR.traitEndless()));
            }
         }
      }
   }

   public static float growthFor(GirlSoftware software, boolean legendary) {
      if (legendary) {
         return 0.35F;
      } else {
         return software.version() >= GirlSoftware.UPDATE_2.version() ? 0.6F : 1.0F;
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "vilma_return":
            arm(world, girl, owner);
            break;
         case "vilma_springlock":
            springlock(world, girl, owner, now);
            break;
         case "vilma_rite":
            rite(world, girl, owner, now);
            break;
         case "vilma_harvest":
            harvest(world, girl, owner, now);
            break;
         case "vilma_offering":
            offering(world, girl, owner, now);
            break;
         case "vilma_scent":
            scent(world, girl, owner, now);
            break;
         case "vilma_hunt":
            hunt(world, girl, owner, now);
            break;
         case "vilma_unfixable":
            refuseRepair(girl, owner);
            break;
         case "vilma_admin_up":
         case "vilma_admin_down":
         case "vilma_admin_kill":
            if (!owner.method_5687(2)) {
               return;
            }

            if ("vilma_admin_kill".equals(action)) {
               zD.start(girl, owner, true);
            } else {
               adminStep(girl, owner, "vilma_admin_up".equals(action));
            }
      }
   }

   static void rite(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, zR.busy()));
      } else if (!zr.waiting(girl, owner, "rite", now, zR.cooldown())) {
         zr.cooldown(girl, "rite", now, 9600);
         short var5 = 3600;
         owner.method_6092(new class_1293(class_1294.field_5910, var5, 1));
         owner.method_6092(new class_1293(class_1294.field_5907, var5, 1));
         owner.method_6092(new class_1293(class_1294.field_5924, var5, 1));
         owner.method_6092(new class_1293(class_1294.field_5904, var5, 0));
         owner.method_6092(new class_1293(class_1294.field_5917, var5, 0));
         owner.method_6092(new class_1293(class_1294.field_38092, 160, 0));
         owner.method_6092(new class_1293(class_1294.field_5903, 600, 1));
         world.method_14199(class_2398.field_23114, owner.method_23317(), owner.method_23323(0.5), owner.method_23321(), 30, 0.5, 0.8, 0.5, 0.02);
         world.method_14199(class_2398.field_11209, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 8, 0.3, 0.4, 0.3, 0.1);
         world.method_8396(null, owner.method_24515(), class_3417.field_15193, class_3419.field_15251, 0.8F, 0.6F);
         girl.method_5988().method_6226(owner, 30.0F, 30.0F);
         girl.requestActionForced("vilma_claw_fingers");
         girl.sayTo(owner, zr.pick(girl, zR.abilityRite()));
         zr.addScale(girl, owner, 12.0F);
      }
   }

   static void adminStep(xY girl, class_3222 owner, boolean up) {
      float var3 = girl.sisterScale().value();
      float[] var4 = new float[]{15.0F, 50.0F, 85.0F, 100.0F};
      float var5 = up ? 100.0F : 15.0F;
      if (up) {
         for (float var9 : var4) {
            if (var9 > var3 + 0.5F) {
               var5 = var9;
               break;
            }
         }
      } else {
         for (int var10 = var4.length - 1; var10 >= 0; var10--) {
            if (var4[var10] < var3 - 0.5F) {
               var5 = var4[var10];
               break;
            }
         }
      }

      if (!up && var5 >= 99.5F) {
         var5 = 85.0F;
      }

      setObsession(girl, owner, var5);
      WARNED_90.remove(girl.method_5667());
      girl.requestActionForced(SCARY[girl.method_6051().method_43048(SCARY.length)]);
      zr.request(girl, owner, "vilma_scale");
   }

   static void arm(class_3218 world, xY girl, class_3222 owner) {
      Long var3 = USED_DAY.get(girl.method_5667());
      if (!ARMED.contains(girl.method_5667()) && (var3 == null || var3 != day(world))) {
         ARMED.add(girl.method_5667());
         world.method_14199(class_2398.field_23114, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 12, 0.3, 0.6, 0.3, 0.02);
         girl.requestActionForced("vilma_neck_crack");
         girl.sayTo(owner, zr.pick(girl, zR.abilityReturn()));
      } else {
         girl.sayTo(owner, zr.pick(girl, zR.abilityReturnUsed()));
      }
   }

   static void holdAxe(xY girl, long now) {
      AXE_UNTIL.put(girl.method_5667(), now + 120L);
      if (girl.getCookHeld().method_7960()) {
         class_1799 var3 = new class_1799(class_1802.field_8475);
         var3.method_7948().method_10556("BonfieSpringyAxe", true);
         girl.setCookHeld(var3);
      }
   }

   public static boolean onSoftwareInstalled(GirlEntity girl, class_3222 owner) {
      if (!(girl instanceof xY var2 && var2.getVariant() == CompanionVariant.VILMA)) {
         return false;
      } else if (owner == null) {
         return true;
      } else {
         var2.requestActionForced("vilma_neck_crack");
         if (var2.method_37908() instanceof class_3218 var3) {
            var3.method_43128(null, var2.method_23317(), var2.method_23318(), var2.method_23321(), Hn.FAULT_GLITCH, class_3419.field_15254, 0.7F, 0.55F);
         }

         var2.sayTo(owner, zr.pick(var2, SOFTWARE_LINES), SpeechPriority.URGENT, "software");
         return true;
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      int var5 = girl.sisterScale().tier();
      if (girl.method_6051().method_43057() < 0.0013888889F) {
         String[] var6 = girl.method_6051().method_43056() ? zR.mannerHehe() : zR.mannerWait();
         girl.sayTo(owner, zr.pick(girl, var6), SpeechPriority.AMBIENT, "vilma_manner");
      }

      float var7 = var5 >= 3 ? 40.0F : (var5 == 2 ? 90.0F : 200.0F);
      if (girl.method_5968() == null && girl.method_6051().method_43057() < 10.0F / (20.0F * var7)) {
         girl.requestAction(SCARY[girl.method_6051().method_43048(SCARY.length)]);
      }

      if (var5 >= 2 && girl.method_6051().method_43057() < 10.0F / (20.0F * (var5 >= 3 ? 75.0F : 180.0F))) {
         world.method_43128(
            null,
            girl.method_23317(),
            girl.method_23320(),
            girl.method_23321(),
            (class_3414)class_3417.field_14564.comp_349(),
            class_3419.field_15256,
            var5 >= 3 ? 0.9F : 0.6F,
            0.7F + girl.method_6051().method_43057() * 0.3F
         );
      }

      if (var5 >= 3) {
         prey(world, girl, owner, now);
      }
   }

   public static boolean killedOwner(GirlEntity girl, class_1657 owner) {
      return girl instanceof xY var3
         && var3.getVariant() == CompanionVariant.VILMA
         && owner != null
         && girl.method_37908() instanceof class_3218 var2
         && zr.now(var2) < KILLED_BY_HER.getOrDefault(owner.method_5667(), 0L);
   }

   static boolean isAxe(class_1799 s) {
      return s.method_31574(class_1802.field_8475) && s.method_7985() && s.method_7969().method_10577("BonfieSpringyAxe");
   }

   static String axeSwing(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         holdAxe(girl, zr.now(var1));
      }

      return "vilma_axe_swing";
   }

   static class_1308 nearestMonster(class_3218 world, xY girl, double radius) {
      class_1308 var4 = null;
      double var5 = Double.MAX_VALUE;

      for (class_1308 var8 : zr.monsters(world, girl, radius)) {
         double var9 = var8.method_5858(girl);
         if (var9 < var5) {
            var5 = var9;
            var4 = var8;
         }
      }

      return var4;
   }

   public static float obsessionGrowth(GirlEntity girl) {
      return growthFor(girl.getSoftware(), girl.isLegendary());
   }

   static void markHurt(class_3222 player) {
      HURT_BY_HER.put(player.method_5667(), zr.now(player.method_51469()) + 2400L);
   }

   static void scent(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "scent", now, zR.cooldown())) {
         List<net.minecraft.class_1308> var5 = zr.monsters(world, girl, 32.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, zR.abilityHuntNone()));
         } else {
            zr.cooldown(girl, "scent", now, 2400);

            for (class_1308 var7 : var5) {
               var7.method_6092(new class_1293(class_1294.field_5912, 600, 0, false, false));
            }

            owner.method_6092(new class_1293(class_1294.field_38092, 120, 0));
            world.method_8396(null, girl.method_24515(), class_3417.field_38076, class_3419.field_15251, 1.0F, 0.7F);
            girl.requestActionForced("vilma_slow_turn");
            girl.sayTo(owner, zr.pick(girl, zR.abilityScent()));
         }
      }
   }

   static void hunt(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, zR.busy()));
      } else if (!zr.waiting(girl, owner, "hunt", now, zR.cooldown())) {
         class_1308 var5 = nearestMonster(world, girl, 24.0);
         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, zR.abilityHuntNone()));
         } else {
            zr.cooldown(girl, "hunt", now, 1200);
            HUNT.put(girl.method_5667(), var5.method_5667());
            var5.method_6092(new class_1293(class_1294.field_5912, 300, 0, false, false));
            girl.method_6092(new class_1293(class_1294.field_5904, 300, 1, false, false));
            girl.method_5980(var5);
            holdAxe(girl, now);
            owner.method_6092(new class_1293(class_1294.field_38092, 60, 0));
            world.method_8396(null, girl.method_24515(), class_3417.field_14733, class_3419.field_15251, 0.5F, 1.4F);
            girl.sayTo(owner, zr.pick(girl, zR.abilityHunt()));
         }
      }
   }

   static void retaliate(class_3218 world, xY girl, class_3222 player, boolean lethal, long now) {
      girl.method_5988().method_6226(player, 90.0F, 90.0F);
      holdAxe(girl, now);
      girl.requestActionForced("vilma_axe_swing");
      later(now, 16, () -> {
         if (player.method_5805() && player.method_37908() == girl.method_37908() && girl.method_5805()) {
            boneCrunch(world, player);
            if (lethal) {
               markKilled(player);
               player.method_5643(zD.axeSource(world, girl), Float.MAX_VALUE);
               girl.sayTo(player, zr.pick(girl, zR.traitRetaliateKill()), SpeechPriority.URGENT, "vilma_retaliate");
            } else {
               markHurt(player);
               player.method_5643(zD.axeSource(world, girl), 0.01F);
               player.method_6033(1.0F);
               player.method_6092(new class_1293(class_1294.field_38092, 200, 0));
               player.method_6092(new class_1293(sS.STUPOR, 1000, 0));
               girl.sayTo(player, zr.pick(girl, zR.traitRetaliate()), SpeechPriority.URGENT, "vilma_retaliate");
            }
         }
      });
   }
}
