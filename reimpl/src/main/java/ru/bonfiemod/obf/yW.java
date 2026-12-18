package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1675;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2256;
import net.minecraft.class_2282;
import net.minecraft.class_2338;
import net.minecraft.class_2344;
import net.minecraft.class_238;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2494;
import net.minecraft.class_2499;
import net.minecraft.class_2512;
import net.minecraft.class_2513;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3830;
import net.minecraft.class_3966;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_8113.class_8115;
import net.minecraft.server.MinecraftServer;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2520;
import net.minecraft.class_2769;
import net.minecraft.class_4538;
import net.minecraft.class_8113;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.yU;
import ru.bonfiemod.obf.yV;

public final class yW {
   static final int GIFT_COOLDOWN = 2400;
   static final Map<class_1308, Long> HYPNOTIZED = new HashMap<>();
   static final int ATTENTION_COOLDOWN = 3600;
   static final List<yV> TREASURES = new ArrayList<>();
   static final Set<UUID> TREASURE_IDS = new HashSet<>();
   static final String TREASURE_TAG = "bonfie_nile_treasure";
   static final int ATTENTION_TICKS = 1200;
   static final int CURSE_COOLDOWN = 800;
   static final double STORM_RADIUS = 7.0;
   static final Map<UUID, yU> ATTENTION = new HashMap<>();
   static final double GAZE_RADIUS = 12.0;
   static final int ATTENTION_PATIENCE = 60;
   static final int GAZE_TICKS = 160;
   static final double ATTENTION_RANGE = 20.0;
   static final double CURSE_RANGE = 32.0;
   static final int CURSE_TICKS = 300;
   static final int TREASURE_TICKS = 600;
   static final int TREASURE_RADIUS = 20;
   static final int ATTENTION_STEP = 100;
   static final int GAZE_COOLDOWN = 900;
   static final int STORM_COOLDOWN = 600;
   static final int GIFT_LIMIT = 48;
   static final int GIFT_RADIUS = 7;
   static final int ATTENTION_MAX_LEVEL = 4;
   static final Map<String, Long> READY = new HashMap<>();
   static final int TREASURE_LIMIT = 96;
   static final int TREASURE_COOLDOWN = 1800;

   static void cooldown(xY xY2, String string, long l, int n) {
        READY.put((String)((Object)(((UUID)xY2.method_5667()) + ":" + (string))), l + (long)n);
    }

   static void sandstorm(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waiting(girl, owner, "sandstorm", "bonfie.nile.ability.sandstorm_wait", now)) {
         List<net.minecraft.class_1308> var5 = foes(world, girl, 7.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, "bonfie.nile.ability.sandstorm_none");
         } else {
            cooldown(girl, "sandstorm", now, 600);
            class_2388 var6 = new class_2388(class_2398.field_11206, class_2246.field_10102.method_9564());
            world.method_14199(var6, girl.method_23317(), girl.method_23318() + 1.0, girl.method_23321(), 220, 4.2, 1.2, 4.2, 0.05);

            for (class_1308 var8 : var5) {
               var8.method_6005(2.2, girl.method_23317() - var8.method_23317(), girl.method_23321() - var8.method_23321());
               var8.method_5762(0.0, 0.35, 0.0);
               var8.field_6037 = true;
               var8.method_6092(new class_1293(class_1294.field_5919, 100, 0));
               var8.method_5980(null);
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_15074, class_3419.field_15254, 1.4F, 0.6F);
            girl.requestAction("uppercut");
            girl.sayTo(owner, "bonfie.nile.ability.sandstorm");
         }
      }
   }

   yW() {
   }

   static void gaze(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waiting(girl, owner, "gaze", "bonfie.nile.ability.gaze_wait", now)) {
         List<net.minecraft.class_1308> var5 = foes(world, girl, 12.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, "bonfie.nile.ability.gaze_none");
         } else {
            cooldown(girl, "gaze", now, 900);

            for (class_1308 var7 : var5) {
               HYPNOTIZED.put(var7, now + 160L);
               freeze(var7);
               var7.method_6092(new class_1293(class_1294.field_5909, 160, 9, false, false, false));
               world.method_14199(class_2398.field_11215, var7.method_23317(), var7.method_23320() + 0.3, var7.method_23321(), 20, 0.3, 0.3, 0.3, 0.6);
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_14589, class_3419.field_15254, 1.0F, 0.7F);
            girl.requestAction("fix_hair");
            girl.triggerWinkFace(60);
            girl.sayTo(owner, "bonfie.nile.ability.gaze");
         }
      }
   }

   static class_2499 floats(float... values) {
      class_2499 var1 = new class_2499();

      for (float var5 : values) {
         var1.add(class_2494.method_23244(var5));
      }

      return var1;
   }

   static void register() {
      ServerEntityEvents.ENTITY_LOAD.register((Load)(entity, world) -> {
         if (entity.method_5752().contains("bonfie_nile_treasure") && !TREASURE_IDS.contains(entity.method_5667())) {
            entity.method_31472();
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> TREASURE_IDS.clear());
   }

   static List<class_1308> foes(class_3218 world, class_1297 around, double radius) {
      return world.method_8390(
         class_1308.class,
         around.method_5829().method_1014(radius),
         m -> m.method_5805() && m instanceof class_1569 && m.method_5858(around) <= radius * radius
      );
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now, int period) {
      yU var6 = ATTENTION.get(girl.method_5667());
      if (var6 != null && var6.owner.equals(owner.method_5667())) {
         if (now >= var6.until) {
            ATTENTION.remove(girl.method_5667());
            girl.sayTo(owner, "bonfie.nile.ability.attention_done");
         } else {
            if (looksAt(owner, girl)) {
               var6.away = 0;
               var6.looked += period;
               if (var6.looked >= 100 && var6.level < 4) {
                  var6.looked = 0;
                  var6.level++;
                  owner.method_6092(new class_1293(class_1294.field_5898, 2400, var6.level - 1, true, false, false));
                  world.method_14199(class_2398.field_11201, girl.method_23317(), girl.method_23320() + 0.5, girl.method_23321(), 2, 0.2, 0.1, 0.2, 0.0);
                  girl.triggerBlushFace(40);
               }
            } else {
               var6.away += period;
               if (var6.away >= 60) {
                  ATTENTION.remove(girl.method_5667());
                  girl.triggerAngryFace(80);
                  girl.sayTo(owner, "bonfie.nile.ability.attention_offended");
               }
            }
         }
      }
   }

   static boolean cooldownReady(xY xY2, String string, long l) {
        if (!string.startsWith("nile_")) {
            return false;
        }
        return l >= READY.getOrDefault((((UUID)xY2.method_5667()) + ":" + (string.substring(5))), 0L);
    }

   static boolean looksAt(class_3222 owner, xY girl) {
      if (owner.method_37908() != girl.method_37908()) {
         return false;
      } else {
         class_243 var2 = girl.method_33571().method_1020(owner.method_33571());
         double var3 = var2.method_1033();
         return !(var3 > 20.0) && !(var3 < 0.001)
            ? owner.method_5828(1.0F).method_1026(var2.method_1021(1.0 / var3)) > 0.95 && owner.method_6057(girl)
            : var3 < 0.001;
      }
   }

   static void curse(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waiting(girl, owner, "curse", "bonfie.nile.ability.curse_wait", now)) {
         class_243 var5 = owner.method_33571();
         class_243 var6 = var5.method_1019(owner.method_5828(1.0F).method_1021(32.0));
         class_238 var7 = owner.method_5829().method_18804(owner.method_5828(1.0F).method_1021(32.0)).method_1014(1.0);
         class_3966 var8 = class_1675.method_18075(
            owner, var5, var6, var7, e -> e instanceof class_1309 var1 && var1.method_5805() && e instanceof class_1569, 1024.0
         );
         if (var8 != null && var8.method_17782() instanceof class_1309 var9 && owner.method_6057(var9)) {
            cooldown(girl, "curse", now, 800);
            var9.method_6092(new class_1293(class_1294.field_5920, 300, 1));
            var9.method_6092(new class_1293(class_1294.field_5909, 300, 1));
            var9.method_6092(new class_1293(class_1294.field_5912, 300, 0));
            world.method_14199(class_2398.field_23114, var9.method_23317(), var9.method_23323(0.6), var9.method_23321(), 24, 0.4, 0.6, 0.4, 0.02);
            world.method_8396(null, var9.method_24515(), class_3417.field_15163, class_3419.field_15254, 0.5F, 1.6F);
            girl.requestAction("bang");
            girl.sayTo(owner, "bonfie.nile.ability.curse");
         } else {
            girl.sayTo(owner, "bonfie.nile.ability.curse_none");
         }
      }
   }

   static int glowColor(class_2680 s) {
      if (s.method_26164(class_3481.field_28989)) {
         return 6288872;
      } else if (s.method_26164(class_3481.field_29194)) {
         return 3989616;
      } else if (s.method_26164(class_3481.field_23062)) {
         return 16764976;
      } else if (s.method_27852(class_2246.field_22109)) {
         return 11563068;
      } else if (s.method_26164(class_3481.field_28991)) {
         return 3166463;
      } else if (s.method_26164(class_3481.field_28990)) {
         return 16719904;
      } else if (s.method_26164(class_3481.field_28988)) {
         return 14727320;
      } else if (s.method_26164(class_3481.field_29195)) {
         return 14711360;
      } else if (s.method_26164(class_3481.field_29193)) {
         return 5263440;
      } else {
         return s.method_27852(class_2246.field_10213) ? 15790320 : 0;
      }
   }

   static void attention(xY girl, class_3222 owner, long now) {
      if (ATTENTION.containsKey(girl.method_5667())) {
         girl.sayTo(owner, "bonfie.nile.ability.attention_busy");
      } else if (!waiting(girl, owner, "attention", "bonfie.nile.ability.attention_wait", now)) {
         cooldown(girl, "attention", now, 3600);
         ATTENTION.put(girl.method_5667(), new yU(owner.method_5667(), now + 1200L));
         girl.requestAction("stretch");
         girl.triggerBlushFace(60);
         girl.sayTo(owner, "bonfie.nile.ability.attention");
      }
   }

   static void treasure(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waiting(girl, owner, "treasure", "bonfie.nile.ability.treasure_wait", now)) {
         class_2338 var5 = girl.method_24515();
         ArrayList<net.minecraft.class_2338> var6 = new ArrayList();
         class_2339 var7 = new class_2339();

         for (int var8 = -20; var8 <= 20; var8++) {
            for (int var9 = -20; var9 <= 20; var9++) {
               for (int var10 = -20; var10 <= 20; var10++) {
                  var7.method_10103(var5.method_10263() + var8, var5.method_10264() + var9, var5.method_10260() + var10);
                  if (world.method_8393(var7.method_10263() >> 4, var7.method_10260() >> 4) && glowColor(world.method_8320(var7)) != 0) {
                     var6.add(var7.method_10062());
                  }
               }
            }
         }

         if (var6.isEmpty()) {
            girl.sayTo(owner, "bonfie.nile.ability.treasure_none");
         } else {
            cooldown(girl, "treasure", now, 1800);
            var6.sort(Comparator.comparingDouble(p -> p.method_10262(var5)));

            for (class_2338 var15 : var6.subList(0, Math.min(96, var6.size()))) {
               class_2680 var16 = world.method_8320(var15);
               class_8115 var11 = (class_8115)class_1299.field_42460.method_5883(world);
               if (var11 != null) {
                  class_2487 var12 = new class_2487();
                  var11.method_5647(var12);
                  var12.method_10566("block_state", class_2512.method_10686(var16));
                  var12.method_10569("glow_color_override", glowColor(var16));
                  class_2487 var13 = new class_2487();
                  var13.method_10566("translation", floats(0.02F, 0.02F, 0.02F));
                  var13.method_10566("scale", floats(0.96F, 0.96F, 0.96F));
                  var13.method_10566("left_rotation", floats(0.0F, 0.0F, 0.0F, 1.0F));
                  var13.method_10566("right_rotation", floats(0.0F, 0.0F, 0.0F, 1.0F));
                  var12.method_10566("transformation", var13);
                  var11.method_5651(var12);
                  var11.method_5808(var15.method_10263(), var15.method_10264(), var15.method_10260(), 0.0F, 0.0F);
                  var11.method_5834(true);
                  var11.method_5780("bonfie_nile_treasure");
                  TREASURE_IDS.add(var11.method_5667());
                  world.method_8649(var11);
                  TREASURES.add(new yV(world, var11, now + 600L));
               }
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_26980, class_3419.field_15254, 1.0F, 1.2F);
            girl.requestAction("nod_smile");
            girl.sayTo(owner, class_2561.method_43469("bonfie.nile.ability.treasure", new Object[]{Math.min(96, var6.size())}));
         }
      }
   }

   static void gift(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!waiting(girl, owner, "gift", "bonfie.nile.ability.gift_wait", now)) {
         class_2338 var5 = girl.method_24515();
         int var6 = 0;
         int var7 = 0;

         for (class_2338 var9 : class_2338.method_25996(var5, 7, 3, 7)) {
            if (var6 >= 48) {
               break;
            }

            class_2680 var10 = world.method_8320(var9);
            if (var10.method_26204() instanceof class_2344 && (Integer)var10.method_11654(class_2344.field_11009) < 7) {
               world.method_8652(var9, (class_2680)var10.method_11657(class_2344.field_11009, 7), 2);
               var7++;
            } else {
               class_2248 var11 = var10.method_26204();
               boolean var12 = var10.method_26164(class_3481.field_20341)
                  || var10.method_26164(class_3481.field_15462)
                  || var11 instanceof class_2513
                  || var11 instanceof class_3830
                  || var11 instanceof class_2282;
               if (var12
                  && var11 instanceof class_2256 var13
                  && var13.method_9651(world, var9, var10, false)
                  && var13.method_9650(world, world.field_9229, var9, var10)) {
                  var13.method_9652(world, world.field_9229, var9, var10);
                  world.method_14199(
                     class_2398.field_11211, var9.method_10263() + 0.5, var9.method_10264() + 0.6, var9.method_10260() + 0.5, 6, 0.3, 0.3, 0.3, 0.0
                  );
                  var6++;
               }
            }
         }

         if (var6 == 0 && var7 == 0) {
            girl.sayTo(owner, "bonfie.nile.ability.gift_none");
         } else {
            cooldown(girl, "gift", now, 2400);
            world.method_8396(null, girl.method_24515(), class_3417.field_33433, class_3419.field_15254, 1.0F, 1.0F);
            girl.requestAction("wave");
            girl.sayTo(owner, class_2561.method_43469("bonfie.nile.ability.gift", new Object[]{var6}));
         }
      }
   }

   static boolean waiting(xY xY2, class_3222 class_32222, String string, String string2, long l) {
        Long l2 = READY.get((((UUID)xY2.method_5667()) + ":" + (string)));
        if (l2 == null || l >= l2) {
            return false;
        }
        long l3 = Math.max(1L, (l2 - l + 19L) / 20L);
        xY2.sayTo((class_1657)class_32222, (class_2561)class_2561.method_43469((String)string2, (Object[])new Object[]{l3}));
        return true;
    }

   static void tickGlobal(MinecraftServer server, long now) {
      if (!HYPNOTIZED.isEmpty()) {
         Iterator var3 = HYPNOTIZED.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            class_1308 var5 = (class_1308)var4.getKey();
            if (var5.method_5805() && !var5.method_31481() && now < (Long)var4.getValue() && var5.method_5682() == server) {
               freeze(var5);
            } else {
               var3.remove();
            }
         }
      }

      if (!TREASURES.isEmpty()) {
         Iterator var6 = TREASURES.iterator();

         while (var6.hasNext()) {
            yV var7 = (yV)var6.next();
            if (now >= var7.until() || var7.world().method_8503() != server) {
               TREASURE_IDS.remove(var7.display().method_5667());
               var7.display().method_31472();
               var6.remove();
            }
         }
      }
   }

   static void freeze(class_1308 mob) {
      mob.method_5980(null);
      mob.method_19540(false);
      mob.method_5942().method_6340();
      mob.method_18800(0.0, Math.min(0.0, mob.method_18798().field_1351), 0.0);
   }

   public static void request(xY girl, class_3222 owner, String action) {
      if (girl.method_37908() instanceof class_3218 var3) {
         long var8 = var3.method_8503().method_30002().method_8510();
         switch (action) {
            case "nile_gaze":
               gaze(var3, girl, owner, var8);
               break;
            case "nile_treasure":
               treasure(var3, girl, owner, var8);
               break;
            case "nile_curse":
               curse(var3, girl, owner, var8);
               break;
            case "nile_sandstorm":
               sandstorm(var3, girl, owner, var8);
               break;
            case "nile_gift":
               gift(var3, girl, owner, var8);
               break;
            case "nile_attention":
               attention(girl, owner, var8);
         }
      }
   }
}
