package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents.ChatMessage;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1560;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3730;
import net.minecraft.class_5134;
import net.minecraft.class_5250;
import net.minecraft.class_5819;
import net.minecraft.class_7045;
import net.minecraft.class_8103;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_2902.class_2903;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.entity.companion.CompanionVariant;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_2374;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2902;
import net.minecraft.class_5425;
import ru.bonfiemod.obf.Fb;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.k;
import ru.bonfiemod.obf.l;
import ru.bonfiemod.obf.rV;
import ru.bonfiemod.obf.tP;
import ru.bonfiemod.obf.tU;
import ru.bonfiemod.obf.u;
import ru.bonfiemod.obf.xO;
import ru.bonfiemod.obf.xQ;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.xq;

public final class xN {
   static final float WATER_FLOOR = 0.33333334F;
   static final int STATURE_HEALTH = 50;
   static final double ENDER_RADIUS = 32.0;
   static final int CHUCKLE_COOLDOWN = 3600;
   static final float CHUCKLE_CHANCE = 0.12F;
   static final int FOLLOW_BLINK = 20;
   static final int DRY_SEARCH_COOLDOWN = 40;
   static final int GATHER_COOLDOWN = 8400;
   static final UUID STATURE_HEALTH_ID = UUID.fromString("c3e1a7d2-5b4f-4e8a-9f60-1c2d3e4f5a61");
   static final double GUARD_RANGE = 24.0;
   static final UUID STATURE_ARMOR_ID = UUID.fromString("c3e1a7d2-5b4f-4e8a-9f60-1c2d3e4f5a62");
   static final int WATER_LINE_COOLDOWN = 1200;
   static final int GATHER_TICKS = 100;
   static final int ENDER_PERIOD_S = 20;
   static final Map<UUID, Long> CALM_UNTIL = new HashMap<>();
   static final int STATURE_ARMOR = 5;
   static final String[] TIER_NAMES = new String[]{
      "bonfie.celestia.favor.tier.1",
      "bonfie.celestia.favor.tier.2",
      "bonfie.celestia.favor.tier.3",
      "bonfie.celestia.favor.tier.4",
      "bonfie.celestia.favor.tier.5"
   };
   static final float WATER_DAMAGE = 3.0F;
   static final int STRONGHOLD_COOLDOWN = 1200;
   static final float SIGH_CHANCE = 0.0020833334F;
   static final int STARE_COOLDOWN = 2400;
   static final double CARRY_RANGE = 8.0;
   static final Map<UUID, Float> OWNER_HEALTH = new HashMap<>();
   static final float RAIN_DAMAGE = 1.0F;
   static final Map<UUID, Integer> STARE = new HashMap<>();
   static final Map<String, Long> READY = new HashMap<>();
   static final Map<UUID, Long> GATHERING = new HashMap<>();
   static final int TELEPORT_COOLDOWN = 100;
   static final int CALM_GRACE = 40;
   static final int HOME_COOLDOWN = 1200;
   static final int STARE_TICKS = 100;
   static final int GUARD_COOLDOWN_S = 10;
   static final String[] DIRECTIONS = new String[]{
      "bonfie.celestia.dir.s",
      "bonfie.celestia.dir.sw",
      "bonfie.celestia.dir.w",
      "bonfie.celestia.dir.nw",
      "bonfie.celestia.dir.n",
      "bonfie.celestia.dir.ne",
      "bonfie.celestia.dir.e",
      "bonfie.celestia.dir.se"
   };

   static boolean waiting(xY xY2, class_3222 class_32222, String string, long l) {
        Long l2 = READY.get((((UUID)xY2.method_5667()) + ":" + (string)));
        if (l2 == null || l >= l2) {
            return false;
        }
        long l3 = Math.max(1L, (l2 - l + 19L) / 20L);
        xY2.sayTo((class_1657)class_32222, (class_2561)class_2561.method_43469((String)xN.pick(xY2, xQ.cooldown()), (Object[])new Object[]{l3}));
        return true;
    }

   static void manners(class_3218 class_32182, xY xY2, class_3222 class_32222, long l, int n) {
        if (xN.looksInFace(class_32222, xY2)) {
            int n2 = STARE.merge(xY2.method_5667(), n, Integer::sum);
            if (n2 >= 100) {
                STARE.put(xY2.method_5667(), 0);
                if (l >= READY.getOrDefault((((UUID)xY2.method_5667()) + ":stare"), 0L)) {
                    xN.cooldown(xY2, "stare", l, 2400);
                    xY2.triggerAngryFace(60);
                    xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.stare()), SpeechPriority.REACTION, "celestia_stare");
                }
            }
        } else {
            STARE.remove(xY2.method_5667());
        }
        float f = class_32222.method_6032();
        Float f2 = OWNER_HEALTH.put(class_32222.method_5667(), Float.valueOf(f));
        if (f2 != null && f < f2.floatValue() - 0.5f && class_32222.field_6235 > 0 && f > 0.0f && xY2.method_6051().method_43057() < 0.12f && l >= READY.getOrDefault((((UUID)xY2.method_5667()) + ":chuckle"), 0L)) {
            xN.cooldown(xY2, "chuckle", l, 3600);
            xY2.triggerWinkFace(40);
            xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.chuckle()), SpeechPriority.REACTION, "celestia_chuckle");
        }
        if (xY2.method_6051().method_43057() < 0.0020833334f) {
            xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.sigh()), SpeechPriority.AMBIENT, "celestia_sigh");
        }
    }

   static void calmEndermen(class_3218 world, xY girl, class_3222 owner) {
      for (class_1560 var4 : world.method_8390(class_1560.class, girl.method_5829().method_1014(32.0), e -> e.method_5805() && e.method_5968() == owner)) {
         if (var4.method_6065() != owner) {
            var4.method_5980(null);
            var4.method_29922();
         }
      }
   }

   public static void request(xY girl, class_3222 owner, String action) {
      if (girl.method_37908() instanceof class_3218 var3) {
         long var8 = var3.method_8503().method_30002().method_8510();
         switch (action) {
            case "celestia_home":
               carryHome(var3, girl, owner, var8, true);
               break;
            case "celestia_stronghold":
               stronghold(var3, girl, owner, var8);
               break;
            case "celestia_gather":
               gather(var3, girl, owner, var8);
               break;
            case "celestia_favor":
               favorStatus(girl, owner);
         }
      }
   }

   static boolean looksInFace(class_3222 owner, xY girl) {
      if (owner.method_37908() != girl.method_37908()) {
         return false;
      } else {
         class_243 var2 = girl.method_33571().method_1020(owner.method_33571());
         double var3 = var2.method_1033();
         return !(var3 > 8.0) && !(var3 < 0.5) ? owner.method_5828(1.0F).method_1026(var2.method_1021(1.0 / var3)) > 0.985 && owner.method_6057(girl) : false;
      }
   }

   static xY nearestOwned(class_3222 player) {
      if (player.method_37908() instanceof class_3218 var1) {
         xY var9 = null;
         double var3 = Double.MAX_VALUE;

         for (xY var6 : var1.method_18198(tU.CELESTIA, g -> g.method_5805() && g.method_6171(player))) {
            double var7 = var6.method_5858(player);
            if (var7 < var3) {
               var3 = var7;
               var9 = var6;
            }
         }

         return var9;
      } else {
         return null;
      }
   }

   static List<class_1799> rollLoot(class_5819 random, int tier) {
      Object[][] var2 = new Object[][]{
         {class_1802.field_8583, 8, 16, 10, 1},
         {class_1802.field_20412, 16, 32, 10, 1},
         {class_1802.field_8713, 6, 12, 9, 1},
         {class_1802.field_33401, 4, 10, 7, 1},
         {class_1802.field_33400, 3, 8, 8, 1},
         {class_1802.field_8725, 4, 10, 6, 1},
         {class_1802.field_8759, 3, 8, 5, 1},
         {class_1802.field_8634, 1, 2, 5, 1},
         {class_1802.field_33402, 2, 5, 5, 2},
         {class_1802.field_8281, 2, 4, 4, 2},
         {class_1802.field_8687, 1, 2, 3, 3},
         {class_1802.field_8477, 1, 1, 2, 4},
         {class_1802.field_8233, 2, 4, 3, 2}
      };
      HashMap<net.minecraft.class_1792, java.lang.Integer> var3 = new HashMap();
      int var4 = 0;

      for (Object[] var8 : var2) {
         if ((Integer)var8[4] <= tier) {
            var4 += (Integer)var8[3];
         }
      }

      for (int var13 = 0; var13 < 3 + tier; var13++) {
         int var15 = random.method_43048(var4);

         for (Object[] var10 : var2) {
            if ((Integer)var10[4] <= tier) {
               var15 -= (Integer)var10[3];
               if (var15 < 0) {
                  int var11 = (Integer)var10[1];
                  int var12 = (Integer)var10[2];
                  var3.merge((class_1792)var10[0], var11 + random.method_43048(var12 - var11 + 1), Integer::sum);
                  break;
               }
            }
         }
      }

      ArrayList var14 = new ArrayList();
      var3.forEach((item, count) -> {
         int var3x = count;

         while (var3x > 0) {
            int var4x = Math.min(var3x, item.method_7882());
            var14.add(new class_1799(item, var4x));
            var3x -= var4x;
         }
      });
      return var14;
   }

   static void gather(class_3218 world, xY girl, class_3222 owner, long now) {
      if (busy(girl)) {
         girl.sayTo(owner, pick(girl, xQ.busy()));
      } else if (!waiting(girl, owner, "gather", now)) {
         cooldown(girl, "gather", now, 8400);
         GATHERING.put(girl.method_5667(), now + 100L);
         girl.sayTo(owner, pick(girl, xQ.gatherStart()));
         blinkFx(world, girl.method_19538());
         girl.method_6092(new class_1293(class_1294.field_5905, 110, 0, false, false, false));
         girl.method_5942().method_6340();
         girl.setFrozen(true);
      }
   }

   static void favorStatus(xY girl, class_3222 owner) {
      xO var2 = girl.celestiaFavor();
      if (var2.tier() >= 5) {
         girl.sayTo(owner, class_2561.method_43469("bonfie.celestia.favor.status_max", new Object[]{class_2561.method_43471(TIER_NAMES[var2.tier() - 1])}));
      } else {
         int var3 = Math.round(var2.progress() * 100.0F);
         girl.sayTo(
            owner,
            class_2561.method_43469("bonfie.celestia.favor.status", new Object[]{class_2561.method_43471(TIER_NAMES[var2.tier() - 1]), var2.tier(), var3})
         );
      }
   }

   static void stronghold(class_3218 world, xY girl, class_3222 owner, long now) {
      if (world.method_27983() != class_1937.field_25179) {
         girl.sayTo(owner, pick(girl, xQ.strongholdNone()));
      } else if (!waiting(girl, owner, "stronghold", now)) {
         class_2338 var5 = world.method_8487(class_7045.field_37040, girl.method_24515(), 100, false);
         if (var5 == null) {
            girl.sayTo(owner, pick(girl, xQ.strongholdNone()));
         } else {
            cooldown(girl, "stronghold", now, 1200);
            double var6 = var5.method_10263() + 0.5 - girl.method_23317();
            double var8 = var5.method_10260() + 0.5 - girl.method_23321();
            int var10 = (int)Math.round(Math.sqrt(var6 * var6 + var8 * var8));
            double var11 = Math.toDegrees(Math.atan2(-var6, var8));
            int var13 = Math.floorMod((int)Math.round(var11 / 45.0), 8);
            class_243 var14 = new class_243(var6, 0.0, var8).method_1029();

            for (int var15 = 1; var15 <= 16; var15++) {
               class_243 var16 = girl.method_19538().method_1019(var14.method_1021(var15 * 0.6)).method_1031(0.0, 1.5 + 0.03 * var15, 0.0);
               world.method_14199(class_2398.field_23190, var16.field_1352, var16.field_1351, var16.field_1350, 4, 0.05, 0.05, 0.05, 0.01);
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_15155, class_3419.field_15254, 1.0F, 0.9F);
            girl.method_5988().method_20248(girl.method_23317() + var6, girl.method_23320(), girl.method_23321() + var8);
            girl.sayTo(owner, class_2561.method_43469(pick(girl, xQ.strongholdFound()), new Object[]{class_2561.method_43471(DIRECTIONS[var13]), var10}));
         }
      }
   }

   static void syncStature(xY girl) {
      double var1 = stat(girl, class_5134.field_23716, STATURE_HEALTH_ID, "celestia_stature_health", 50.0);
      if (var1 > 0.0) {
         girl.method_6033((float)Math.min((double)girl.method_6063(), girl.method_6032() + var1));
      }

      stat(girl, class_5134.field_23724, STATURE_ARMOR_ID, "celestia_stature_armor", 5.0);
   }

   static class_243 randomSpot(class_3218 world, xY girl, double min, double max, boolean dry) {
      class_5819 var7 = girl.method_6051();

      for (int var8 = 0; var8 < 20; var8++) {
         double var9 = var7.method_43058() * Math.PI * 2.0;
         double var11 = min + var7.method_43058() * (max - min);
         int var13 = class_3532.method_15357(girl.method_23317() + Math.cos(var9) * var11);
         int var14 = class_3532.method_15357(girl.method_23321() + Math.sin(var9) * var11);
         if (world.method_8393(var13 >> 4, var14 >> 4)) {
            for (int var15 = 4; var15 >= -4; var15--) {
               class_2338 var16 = new class_2338(var13, class_3532.method_15357(girl.method_23318()) + var15, var14);
               if (!world.method_8320(var16.method_10074()).method_26220(world, var16.method_10074()).method_1110()
                  && world.method_8316(var16).method_15769()
                  && world.method_8316(var16.method_10084()).method_15769()
                  && world.method_8316(var16.method_10086(2)).method_15769()
                  && (!dry || !world.method_8520(var16) && !world.method_8520(var16.method_10086(2)))) {
                  class_243 var17 = class_243.method_24955(var16);
                  if (world.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(var17))) {
                     return var17;
                  }
               }
            }
         }
      }

      return null;
   }

   static void gatherReturn(class_3218 world, xY girl, class_3222 owner) {
      GATHERING.remove(girl.method_5667());
      girl.method_6016(class_1294.field_5905);
      girl.setFrozen(false);
      blinkFx(world, girl.method_19538());
      int var3 = girl.celestiaFavor().tier();
      List<net.minecraft.class_1799> var4 = rollLoot(girl.method_6051(), var3);
      ArrayList<net.minecraft.class_2561> var5 = new ArrayList();

      for (class_1799 var7 : var4) {
         var5.add(class_2561.method_43469("bonfie.celestia.ability.loot_item", new Object[]{var7.method_7947(), var7.method_7964()}));
         class_1799 var8 = var7.method_7972();
         if (!owner.method_31548().method_7394(var8)) {
            owner.method_7328(var8, false);
         }
      }

      class_5250 var9 = class_2561.method_43473();

      for (int var10 = 0; var10 < var5.size(); var10++) {
         if (var10 > 0) {
            var9.method_10852(class_2561.method_43471("bonfie.celestia.ability.loot_sep"));
         }

         var9.method_10852((class_2561)var5.get(var10));
      }

      girl.requestAction("gift_soft");
      girl.triggerWinkFace(60);
      girl.sayTo(owner, class_2561.method_43469(pick(girl, xQ.gatherDone()), new Object[]{var9}));
      world.method_8396(null, girl.method_24515(), class_3417.field_15197, class_3419.field_15254, 0.8F, 0.8F);
   }

   static void blinkTo(class_3218 world, xY girl, class_243 to) {
      girl.method_5942().method_6340();
      blinkFx(world, girl.method_19538());
      girl.method_5808(to.field_1352, to.field_1351, to.field_1350, girl.method_36454(), 0.0F);
      blinkFx(world, to);
   }

   static boolean dodgeProjectile(xY girl, class_1282 source) {
      if (!source.method_48789(class_8103.field_42247)) {
         return false;
      } else if (girl.method_37908() instanceof class_3218 var2 && !pinned(girl)) {
         class_243 var6 = randomSpot(var2, girl, 4.0, 10.0, false);
         if (var6 == null) {
            return false;
         } else {
            blinkTo(var2, girl, var6);
            if (girl.method_35057() instanceof class_3222 var4 && var4.method_5858(girl) < 576.0 && girl.method_6051().method_43057() < 0.5F) {
               girl.sayTo(var4, pick(girl, xQ.traitDodge()), SpeechPriority.REACTION, "celestia_dodge");
            }

            return true;
         }
      } else {
         return false;
      }
   }

   xN() {
   }

   static boolean phrase(String text, String words) {
      int var2 = 0;

      while (true) {
         int var3 = text.indexOf(words, var2);
         if (var3 < 0) {
            return false;
         }

         int var4 = var3 + words.length();
         boolean var5 = var3 == 0 || !Character.isLetter(text.charAt(var3 - 1));
         boolean var6 = var4 == text.length() || !Character.isLetter(text.charAt(var4));
         if (var5 && var6) {
            return true;
         }

         var2 = var3 + 1;
      }
   }

   static String pick(xY girl, String[] pool) {
      return pool[girl.method_6051().method_43048(pool.length)];
   }

   static void guardOwner(class_3218 class_32182, xY xY2, class_3222 class_32222, long l, int n) {
        class_1308 class_13082;
        if (class_32222.method_37908() != class_32182 || xN.pinned(xY2)) {
            return;
        }
        class_1309 class_13092 = class_32222.method_6065();
        if (!(class_13092 instanceof class_1308 && (class_13082 = (class_1308)class_13092) instanceof class_1569 && class_13082.method_5805() && class_32222.field_6012 - class_32222.method_6117() <= n)) {
            return;
        }
        if (class_13082.method_5858((class_1297)xY2) > 576.0) {
            return;
        }
        if (l < READY.getOrDefault((((UUID)xY2.method_5667()) + ":guard"), 0L)) {
            return;
        }
        class_243 class_2432 = xN.spotNear(class_32182, xY2, class_13082.method_19538().method_1020(class_13082.method_5720().method_18805(1.4, 0.0, 1.4)), class_13082.method_36454());
        if (!class_32182.method_8587((class_1297)xY2, xY2.method_18377(xY2.method_18376()).method_30757(class_2432))) {
            return;
        }
        xN.cooldown(xY2, "guard", l, 200);
        xN.blinkTo(class_32182, xY2, class_2432);
        xY2.method_5988().method_6226((class_1297)class_13082, 90.0f, 90.0f);
        xY2.method_5980((class_1309)class_13082);
        xY2.method_6121((class_1297)class_13082);
        xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.traitGuard()), SpeechPriority.REACTION, "celestia_guard");
    }

   static double stat(xY girl, class_1320 attribute, UUID id, String name, double amount) {
      class_1324 var6 = girl.method_5996(attribute);
      if (var6 == null) {
         return 0.0;
      } else {
         class_1322 var7 = var6.method_6199(id);
         if (var7 != null && var7.method_6186() == amount) {
            return 0.0;
         } else {
            double var8 = var7 == null ? 0.0 : var7.method_6186();
            if (var7 != null) {
               var6.method_6200(id);
            }

            var6.method_26837(new class_1322(id, name, amount, class_1323.field_6328));
            return amount - var8;
         }
      }
   }

   static boolean busy(xY girl) {
      return girl.isPoweredOff()
         || girl.isHeldStill()
         || girl.method_5765()
         || girl.method_5782()
         || girl.getContactAction() != null
         || girl.isInNovelScene()
         || girl.isHandInHand()
         || girl.isLyingInBed()
         || girl.method_6113()
         || girl.isDancing()
         || tP.active(girl)
         || Fb.active(girl)
         || rV.playing(girl)
         || GATHERING.containsKey(girl.method_5667());
   }

   static void gatherWatch(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         Long var5 = GATHERING.get(girl.method_5667());
         if (var5 != null && var1.method_8503().method_30002().method_8510() >= var5) {
            if (girl.method_35057() instanceof class_3222 var3 && !var3.method_31481()) {
               gatherReturn(var1, girl, var3);
            } else {
               GATHERING.remove(girl.method_5667());
               girl.method_6016(class_1294.field_5905);
               girl.setFrozen(false);
               blinkFx(var1, girl.method_19538());

               for (class_1799 var7 : rollLoot(girl.method_6051(), girl.celestiaFavor().tier())) {
                  girl.method_5775(var7);
               }
            }
         }
      }
   }

   static boolean isCompliment(String text) {
      for (String var4 : new String[]{
         "красив", "прекрас", "очарова", "восхит", "милая", "чудесн", "великолеп", "богиня", "beautiful", "pretty", "gorgeous", "lovely", "cute", "stunning"
      }) {
         if (text.contains(var4)) {
            return true;
         }
      }

      return false;
   }

   static boolean names(String text) {
      return text.contains("селести") || text.contains("celestia") || text.contains("королев");
   }

   static void cooldown(xY xY2, String string, long l, int n) {
        READY.put((String)((Object)(((UUID)xY2.method_5667()) + ":" + (string))), l + (long)n);
    }

   static void carryHome(class_3218 world, xY girl, class_3222 owner, long now, boolean speak) {
      class_2338 var6 = girl.getHomePos().orElse(null);
      if (var6 != null && girl.isHomeInThisWorld()) {
         if (owner.method_37908() != world || owner.method_5858(girl) > 64.0) {
            girl.sayTo(owner, pick(girl, xQ.teleportHomeFar()));
         } else if (!waiting(girl, owner, "home", now)) {
            cooldown(girl, "home", now, 1200);
            blinkFx(world, owner.method_19538());
            blinkFx(world, girl.method_19538());
            class_243 var7 = class_243.method_24955(var6);
            owner.method_14251(world, var7.field_1352, var7.field_1351, var7.field_1350, owner.method_36454(), owner.method_36455());
            class_243 var8 = spotNear(world, girl, var7, owner.method_36454());
            girl.method_5942().method_6340();
            girl.method_5808(var8.field_1352, var8.field_1351, var8.field_1350, owner.method_36454(), 0.0F);
            blinkFx(world, var7);
            girl.requestAction("fix_hair");
            if (speak) {
               girl.sayTo(owner, pick(girl, xQ.teleportHome()));
            }
         }
      } else {
         girl.sayTo(owner, pick(girl, xQ.teleportHomeNoHome()));
      }
   }

   static void attractEnderman(class_3218 world, xY girl) {
      boolean var2 = world.method_27983() == class_1937.field_25181;
      if (var2 || world.method_27983() == class_1937.field_25179 && world.method_23886()) {
         if (!(girl.method_6051().method_43057() > 0.35F)) {
            int var3 = world.method_8390(class_1560.class, girl.method_5829().method_1014(48.0), e -> e.method_5805()).size();
            if (var3 < 2) {
               class_5819 var4 = girl.method_6051();
               double var5 = var4.method_43058() * Math.PI * 2.0;
               double var7 = 12.0 + var4.method_43058() * 16.0;
               int var9 = class_3532.method_15357(girl.method_23317() + Math.cos(var5) * var7);
               int var10 = class_3532.method_15357(girl.method_23321() + Math.sin(var5) * var7);
               if (world.method_8393(var9 >> 4, var10 >> 4)) {
                  if (!xq.isHomeTerritory(girl, new class_2338(var9, girl.method_31478(), var10))) {
                     int var11 = world.method_8624(class_2903.field_13203, var9, var10);
                     class_1560 var12 = (class_1560)class_1299.field_6091.method_5883(world);
                     if (var12 != null) {
                        var12.method_5808(var9 + 0.5, var11, var10 + 0.5, var4.method_43057() * 360.0F, 0.0F);
                        if (world.method_17892(var12)
                           && !world.method_8320(new class_2338(var9, var11 - 1, var10)).method_26215()
                           && world.method_8316(new class_2338(var9, var11, var10)).method_15769()) {
                           var12.method_5943(world, world.method_8404(var12.method_24515()), class_3730.field_16467, null, null);
                           world.method_8649(var12);
                           world.method_14199(
                              class_2398.field_11214, var12.method_23317(), var12.method_23323(0.5), var12.method_23321(), 30, 0.3, 1.0, 0.3, 0.3
                           );
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static boolean gathering(xY girl) {
      return GATHERING.containsKey(girl.method_5667());
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now, int period) {
      CALM_UNTIL.put(owner.method_5667(), owner.method_37908().method_8510() + 40L);
      Long var6 = GATHERING.get(girl.method_5667());
      if (var6 != null) {
         if (now >= var6) {
            gatherReturn(world, girl, owner);
         }
      } else {
         calmEndermen(world, girl, owner);
         if (now % 400L < period) {
            attractEnderman(world, girl);
         }

         if (girl.getMode() == BonfieMode.FOLLOW
            && !girl.method_24345()
            && owner.method_37908() == world
            && owner.method_5858(girl) > 400.0
            && !girl.method_5765()
            && !owner.method_7325()) {
            teleportToOwner(girl, owner, false);
         }

         guardOwner(world, girl, owner, now, period);
         manners(world, girl, owner, now, period);
      }
   }

   static boolean pinned(xY girl) {
      return girl.method_24345() || busy(girl);
   }

   static void onChat(class_3222 player, String raw) {
      String var2 = raw.toLowerCase(Locale.ROOT);
      xY var3 = null;
      if (names(var2)) {
         var3 = nearestOwned(player);
      }

      if (var3 == null) {
         k var4 = l.resolve(player, raw);
         if (var4 != null && var4.girl() instanceof xY var5 && var5.getVariant() == CompanionVariant.CELESTIA) {
            var3 = var5;
         }
      }

      if (var3 != null && !var3.isPoweredOff()) {
         boolean var7 = !u.get().isEnabled();
         if ((!var2.contains("домой") || !var2.contains("перенес") && !var2.contains("отнес") && !var2.contains("забери") && !var2.contains("телепорт"))
            && !var2.contains("take me home")) {
            if (!phrase(var2, "ко мне") && !phrase(var2, "сюда") && !phrase(var2, "come here") && !phrase(var2, "come to me")) {
               if (isCompliment(var2)) {
                  var3.triggerWinkFace(60);
                  if (var7) {
                     var3.sayTo(player, pick(var3, xQ.compliment()));
                  }
               }
            } else {
               teleportToOwner(var3, player, var7);
            }
         } else {
            if (var3.method_37908() instanceof class_3218 var8) {
               carryHome(var8, var3, player, var8.method_8503().method_30002().method_8510(), var7);
            }
         }
      }
   }

   static class_243 spotNear(class_3218 world, xY girl, class_243 around, float yaw) {
      double[][] var4 = new double[][]{{-1.6, 0.6}, {1.6, 0.6}, {0.0, -1.8}, {-1.2, -1.2}, {1.2, -1.2}, {0.0, 1.8}};
      float var5 = yaw * (float) (Math.PI / 180.0);
      double var6 = class_3532.method_15374(var5);
      double var8 = class_3532.method_15362(var5);

      for (double[] var13 : var4) {
         double var14 = around.field_1352 + var13[0] * var8 - var13[1] * var6;
         double var16 = around.field_1350 + var13[0] * var6 + var13[1] * var8;

         for (int var18 = 0; var18 <= 2; var18++) {
            class_243 var19 = new class_243(var14, Math.floor(around.field_1351) + var18, var16);
            if (world.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(var19))
               && !world.method_8320(class_2338.method_49638(var19).method_10074()).method_26215()) {
               return var19;
            }
         }
      }

      return around;
   }

   static boolean cooldownReady(xY xY2, String string, long l2) {
        if (!string.startsWith("celestia_")) {
            return false;
        }
        return l2 >= READY.getOrDefault((((UUID)xY2.method_5667()) + ":" + (string.substring(9))), 0L);
    }

   static void waterTick(xY xY2) {
        class_3222 class_32222;
        float f;
        class_1937 class_19372 = xY2.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 class_32182 = (class_3218)class_19372;
        if (xY2.isPoweredOff() || xY2.isHeldStill() || !xY2.method_5637()) {
            return;
        }
        float f2 = f = xY2.method_5799() ? 3.0f : 1.0f;
        if (xY2.method_6032() - f >= xY2.method_6063() * 0.33333334f) {
            xY2.method_6033(xY2.method_6032() - f);
            if (xY2.field_6012 % 40 == 0) {
                class_32182.method_43128(null, xY2.method_23317(), xY2.method_23318(), xY2.method_23321(), class_3417.field_14797, class_3419.field_15254, 0.6f, 1.1f);
            }
            class_32182.method_14199((class_2394)class_2398.field_11251, xY2.method_23317(), xY2.method_23323(0.6), xY2.method_23321(), 3, 0.25, 0.4, 0.25, 0.01);
        }
        long l2 = class_32182.method_8503().method_30002().method_8510();
        if (xN.pinned(xY2) || l2 < READY.getOrDefault((((UUID)xY2.method_5667()) + ":dry"), 0L)) {
            return;
        }
        xN.cooldown(xY2, "dry", l2, 40);
        class_243 class_2432 = xN.randomSpot(class_32182, xY2, 2.0, 16.0, true);
        if (class_2432 == null) {
            return;
        }
        xN.blinkTo(class_32182, xY2, class_2432);
        class_1309 class_13092 = xY2.method_35057();
        if (class_13092 instanceof class_3222 && (class_32222 = (class_3222)class_13092).method_5858((class_1297)xY2) < 1024.0 && l2 >= READY.getOrDefault((((UUID)xY2.method_5667()) + ":water_line"), 0L)) {
            xN.cooldown(xY2, "water_line", l2, 1200);
            xY2.triggerAngryFace(60);
            xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.traitWater()), SpeechPriority.REACTION, "celestia_water");
        }
    }

   static boolean teleportToOwner(xY xY2, class_3222 class_32222, boolean bl) {
        class_1937 class_19372 = xY2.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return false;
        }
        class_3218 class_32182 = (class_3218)class_19372;
        if (class_32222.method_37908() != class_32182) {
            if (bl) {
                xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.teleportOtherWorld()));
            }
            return false;
        }
        if (xN.busy(xY2)) {
            if (bl) {
                xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.busy()));
            }
            return false;
        }
        long l2 = class_32182.method_8503().method_30002().method_8510();
        Long l3 = READY.get((((UUID)xY2.method_5667()) + ":blink"));
        if (l3 != null && l2 < l3) {
            return false;
        }
        xN.cooldown(xY2, "blink", l2, 100);
        if (xY2.method_24345()) {
            xY2.method_24346(false);
            xY2.method_6179(false);
        }
        xY2.method_5942().method_6340();
        xN.blinkFx(class_32182, xY2.method_19538());
        class_243 class_2432 = xN.spotNear(class_32182, xY2, class_32222.method_19538(), class_32222.method_36454());
        xY2.method_5808(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, class_32222.method_36454(), 0.0f);
        xN.blinkFx(class_32182, class_2432);
        if (bl) {
            xY2.sayTo((class_1657)class_32222, xN.pick(xY2, xQ.teleportToPlayer()));
        }
        return true;
    }

   public static boolean calmsEndermenFor(class_1657 player) {
      Long var1 = CALM_UNTIL.get(player.method_5667());
      return var1 != null && player.method_37908().method_8510() <= var1;
   }

   static void blinkFx(class_3218 world, class_243 at) {
      world.method_14199(class_2398.field_11214, at.field_1352, at.field_1351 + 1.2, at.field_1350, 48, 0.4, 0.9, 0.4, 0.4);
      world.method_43128(null, at.field_1352, at.field_1351, at.field_1350, class_3417.field_14879, class_3419.field_15254, 0.9F, 0.85F);
   }

   static void register() {
      ServerMessageEvents.CHAT_MESSAGE.register((ChatMessage)(message, sender, params) -> onChat(sender, message.method_46291().getString()));
   }
}
