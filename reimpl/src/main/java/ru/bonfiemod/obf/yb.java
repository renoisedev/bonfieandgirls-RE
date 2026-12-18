package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDamage;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1310;
import net.minecraft.class_1538;
import net.minecraft.class_1569;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5454;
import net.minecraft.class_5575;
import net.minecraft.class_8103;
import net.minecraft.server.MinecraftServer;
import ru.bonfiemod.entity.companion.CompanionVariant;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import ru.bonfiemod.obf.FD;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.uk;
import ru.bonfiemod.obf.xI;
import ru.bonfiemod.obf.xN;
import ru.bonfiemod.obf.xU;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.yQ;
import ru.bonfiemod.obf.yW;
import ru.bonfiemod.obf.ya;
import ru.bonfiemod.obf.zH;
import ru.bonfiemod.obf.zr;

public final class yb {
   static final double OMAMORI_RADIUS = 16.0;
   static final int AGILITY_TICKS = 3600;
   static final int STORM_COOLDOWN = 240;
   static final double STORM_RANGE = 7.0;
   static final double STEP_DISTANCE = 6.0;
   static final int TENKO_TARGETS = 3;
   static final int TENKO_COOLDOWN = 4800;
   static final double TENKO_RADIUS = 24.0;
   static final double EYES_RADIUS = 8.0;
   static final double RESONANCE_RADIUS = 8.0;
   static final float TENKO_DAMAGE = 14.0F;
   static final int TRICK_COOLDOWN = 400;
   static final int RESCUE_COOLDOWN = 2400;
   static final double PHOTO_RADIUS = 32.0;
   static final int SENSE_COOLDOWN = 400;
   static final int PHOTO_COOLDOWN = 3600;
   static final float STORM_DAMAGE = 6.0F;
   static final int SAKURA_LIFE = 200;
   static final int OMAMORI_COOLDOWN = 12000;
   static final Map<String, Long> READY = new HashMap<>();
   static final int SAKURA_COOLDOWN = 280;
   static final int STEP_COOLDOWN = 160;
   static final int PHOTO_TICKS = 600;
   static final int SAKURA_PERIOD = 40;
   static final int SHADOW_COOLDOWN = 300;
   static final double SHADOW_REACH = 48.0;
   static final int DARK_LIGHT = 4;
   static final double FEAR_RADIUS = 6.0;
   static final double SENSE_RADIUS = 12.0;
   static final int AGILITY_COOLDOWN = 7200;
   static final int PERIOD = 10;
   static final int STORM_TARGETS = 5;
   static final double MOON_RADIUS = 6.0;
   static final double SAKURA_RANGE = 8.0;
   static final List<ya> SAKURAS = new ArrayList<>();
   static final float SAKURA_DAMAGE = 5.0F;

   public static void mikoTenko(xY girl, class_3222 player) {
      if (player.method_37908() instanceof class_3218 var2) {
         long var9 = var2.method_8503().method_30002().method_8510();
         if (!ready(girl, "tenko", var9)) {
            girl.sayTo(player, class_2561.method_43469("bonfie.miko.ability.tenko_wait", new Object[]{secondsLeft(girl, "tenko", var9)}));
         } else {
            ArrayList<net.minecraft.class_1309> var5 = new ArrayList(
               var2.method_8390(class_1309.class, player.method_5829().method_1014(24.0), x -> x.method_5805() && x instanceof class_1569)
            );
            if (var5.isEmpty()) {
               girl.sayTo(player, "bonfie.miko.ability.tenko_none");
            } else {
               cooldown(girl, "tenko", var9, 4800);
               var5.sort(Comparator.comparingDouble(player::method_5858));

               for (class_1309 var7 : var5.subList(0, Math.min(3, var5.size()))) {
                  class_1538 var8 = (class_1538)class_1299.field_6112.method_5883(var2);
                  if (var8 != null) {
                     var8.method_24203(var7.method_23317(), var7.method_23318(), var7.method_23321());
                     var8.method_29498(true);
                     var2.method_8649(var8);
                  }

                  var7.method_5643(var2.method_48963().method_48812(girl), 14.0F * girl.legendaryMultiplier());
               }

               girl.requestAction("nod_smile");
               girl.sayTo(player, "bonfie.miko.ability.tenko");
            }
         }
      }
   }

   static void miko(class_3218 world, xY girl, class_3222 owner, long now) {
      class_1309 var5 = girl.method_5968();
      if (var5 != null
         && var5.method_5805()
         && var5 instanceof class_1569
         && uk.mayAutomaticallyAct(girl)
         && girl.method_5858(var5) <= 144.0
         && ready(girl, "sakura", now)) {
         cooldown(girl, "sakura", now, 280);
         SAKURAS.add(new ya(world, girl.method_19538(), girl.method_5667(), now + 200L));
         world.method_14199(class_2398.field_43379, girl.method_23317(), girl.method_23318() + 1.0, girl.method_23321(), 30, 0.6, 0.6, 0.6, 0.02);
         world.method_8396(null, girl.method_24515(), class_3417.field_42559, class_3419.field_15254, 1.0F, 0.8F);
         girl.requestAction("nod_smile");
         girl.sayTo(owner, "bonfie.miko.ability.sakura");
      }

      if (world.method_8546() && owner.method_5858(girl) <= 64.0) {
         hidden(owner, class_1294.field_5917, 60, 0);
      }
   }

   static long secondsLeft(GirlEntity girlEntity, String string, long l) {
        Long l2 = READY.get((((UUID)girlEntity.method_5667()) + ":" + (string)));
        return l2 == null ? 0L : Math.max(1L, (l2 - l) / 20L);
    }

   yb() {
   }

   static void renamon(class_3218 world, xY girl, class_3222 owner, long now) {
      class_1309 var5 = girl.method_5968();
      if (var5 != null && var5.method_5805() && !girl.isSniperMode()) {
         if (uk.mayAutomaticallyAct(girl) && girl.method_5858(var5) > 36.0 && girl.method_5858(var5) < 576.0 && ready(girl, "step", now)) {
            cooldown(girl, "step", now, 160);
            class_243 var6 = var5.method_19538().method_1020(var5.method_5828(1.0F).method_18805(1.5, 0.0, 1.5));
            puff(world, girl);
            girl.method_5808(var6.field_1352, var5.method_23318(), var6.field_1350, girl.method_36454(), girl.method_36455());
            puff(world, girl);
         }

         if (uk.mayAutomaticallyAct(girl) && girl.method_5858(var5) <= 49.0 && ready(girl, "storm", now)) {
            cooldown(girl, "storm", now, 240);
            diamondStorm(world, girl, owner, var5);
         }
      } else if (world.method_23886() && owner.method_5858(girl) <= 36.0 && owner.method_6032() < owner.method_6063()) {
         hidden(owner, class_1294.field_5924, 60, 0);
      }

      if (ready(girl, "sense", now) && sneaking(world, owner) instanceof class_1309 var7) {
         cooldown(girl, "sense", now, 400);
         var7.method_6092(new class_1293(class_1294.field_5912, 80, 0, true, false, false));
         owner.method_7353(class_2561.method_43469("bonfie.renamon.ability.sense", new Object[]{girl.girlDisplayName()}), true);
      }
   }

   static class_1569 sneaking(class_3218 world, class_3222 owner) {
      class_243 var2 = owner.method_5828(1.0F).method_18805(1.0, 0.0, 1.0).method_1029();

      for (class_1297 var4 : world.method_8333(
         owner,
         owner.method_5829().method_1014(12.0),
         x -> x instanceof class_1309 && x instanceof class_1569 && x.method_5805() && owner.method_5858(x) <= 144.0 && owner.method_6057(x)
      )) {
         class_243 var5 = var4.method_19538().method_1020(owner.method_19538()).method_18805(1.0, 0.0, 1.0);
         if (!(var5.method_1027() < 0.001) && var2.method_1026(var5.method_1029()) < -0.5) {
            return (class_1569)var4;
         }
      }

      return null;
   }

   static void mikoTrick(class_3222 player, class_1282 source) {
      if (source.method_5529() instanceof class_1308 var2 && player.method_37908() instanceof class_3218 var3) {
         xY var8 = mikoNear(var3, player, 24.0);
         if (var8 != null) {
            long var5 = var3.method_8503().method_30002().method_8510();
            if (ready(var8, "trick", var5)) {
               cooldown(var8, "trick", var5, 400);
               var2.method_5980(null);
               var2.method_5942().method_6340();
               hidden(var2, class_1294.field_5909, 80, 1);
               var3.method_14199(class_2398.field_43379, var2.method_23317(), var2.method_23323(0.7), var2.method_23321(), 16, 0.4, 0.5, 0.4, 0.02);
               var3.method_8396(null, var2.method_24515(), class_3417.field_18265, class_3419.field_15254, 0.6F, 1.3F);
               var8.sayTo(player, "bonfie.miko.ability.trick");
            }
         }
      }
   }

   static boolean mikoOmamori(class_3222 player, class_1282 source, float amount) {
      if (!(!(amount < player.method_6032()) && player.method_37908() instanceof class_3218 var3)) {
         return false;
      } else if (source.method_48789(class_8103.field_42242)) {
         return false;
      } else {
         xY var7 = mikoNear(var3, player, 16.0);
         if (var7 == null) {
            return false;
         } else {
            long var5 = var3.method_8503().method_30002().method_8510();
            if (!ready(var7, "omamori", var5)) {
               return false;
            } else {
               cooldown(var7, "omamori", var5, 12000);
               player.method_6033(Math.max(player.method_6032(), 6.0F));
               player.field_6008 = 20;
               var3.method_14199(class_2398.field_11220, player.method_23317(), player.method_23323(0.5), player.method_23321(), 40, 0.5, 0.8, 0.5, 0.3);
               var3.method_8396(null, player.method_24515(), class_3417.field_17265, class_3419.field_15248, 1.0F, 1.2F);
               var7.sayTo(player, "bonfie.miko.ability.omamori");
               return true;
            }
         }
      }
   }

   static void puff(class_3218 world, class_1297 who) {
      world.method_14199(class_2398.field_11237, who.method_23317(), who.method_23323(0.5), who.method_23321(), 14, 0.3, 0.6, 0.3, 0.01);
   }

   static void cooldown(GirlEntity girlEntity, String string, long l, int n) {
        READY.put((String)((Object)(((UUID)girlEntity.method_5667()) + ":" + (string))), l + (long)n);
    }

   static void onOwnerHurt(class_3222 player, class_1282 source, float amount) {
      if (source.method_5529() instanceof class_1308 var3 && player.method_37908() instanceof class_3218 var4) {
         long var11 = var4.method_8503().method_30002().method_8510();
         Iterator var7 = var4.method_8390(
               xY.class,
               player.method_5829().method_1014(48.0),
               g -> g.method_5805() && g.getVariant() == CompanionVariant.MALO && g.method_6171(player) && !g.isPoweredOff() && !g.hasRider()
            )
            .iterator();
         if (var7.hasNext()) {
            xY var8 = (xY)var7.next();
            if (ready(var8, "shadow", var11)) {
               cooldown(var8, "shadow", var11, 300);
               class_243 var9 = var3.method_19538().method_1020(var3.method_5828(1.0F).method_18805(1.4, 0.0, 1.4));
               puff(var4, var8);
               var8.method_5808(var9.field_1352, var3.method_23318(), var9.field_1350, var3.method_36454(), 0.0F);
               puff(var4, var8);
               var8.method_5980(var3);
               var4.method_8396(null, var8.method_24515(), class_3417.field_14879, class_3419.field_15254, 0.5F, 0.6F);
            }
         }
      }
   }

   static void maloRescue(MinecraftServer server, class_3222 player, long now) {
      for (class_3218 var5 : server.method_3738()) {
         Iterator var6 = var5.method_18198(
               class_5575.method_31795(xY.class), g -> g.method_5805() && g.getVariant() == CompanionVariant.MALO && g.method_6171(player) && !g.isPoweredOff()
            )
            .iterator();
         if (var6.hasNext()) {
            xY var7 = (xY)var6.next();
            if (var7.method_37908() == player.method_37908() && var7.method_5858(player) < 256.0) {
               return;
            }

            if (!ready(var7, "rescue", now)) {
               return;
            }

            cooldown(var7, "rescue", now, 2400);
            class_243 var8 = player.method_19538().method_1020(player.method_5828(1.0F).method_18805(1.5, 0.0, 1.5));
            puff(var5, var7);
            var7.setFrozen(false);
            var7.method_24346(false);
            var7.method_6179(false);
            var7.method_5942().method_6340();
            Object var9 = var7;
            if (!(var7.method_37908() != player.method_37908() && player.method_37908() instanceof class_3218 var10)) {
               var7.method_20620(var8.field_1352, var8.field_1351, var8.field_1350);
            } else {
               GirlEntity var12 = FabricDimensions.teleport(var7, var10, new class_5454(var8, class_243.field_1353, var7.method_36454(), var7.method_36455()));
               if (var12 != null) {
                  var9 = var12;
               }
            }

            puff((class_3218)player.method_37908(), (class_1297)var9);
            ((GirlEntity)var9).sayTo(player, "bonfie.malo.ability.rescue");
            return;
         }
      }
   }

   static xY mikoNear(class_3218 world, class_3222 player, double radius) {
      List<xY> var4 = world.method_8390(
         xY.class,
         player.method_5829().method_1014(radius),
         g -> g.method_5805() && g.getVariant() == CompanionVariant.MIKO && g.method_6171(player) && !g.isPoweredOff()
      );
      return var4.isEmpty() ? null : (xY)var4.get(0);
   }

   static void maloAura(class_3218 world, xY girl, class_3222 owner) {
      if (dark(world, girl)) {
         if (owner.method_5858(girl) <= 64.0) {
            hidden(owner, class_1294.field_5925, 240, 0);
         }

         for (class_1308 var4 : world.method_8390(
            class_1308.class, girl.method_5829().method_1014(6.0), m -> m.method_5805() && m.method_6046() == class_1310.field_6289
         )) {
            hidden(var4, class_1294.field_5911, 40, 0);
         }
      }
   }

   static void diamondStorm(class_3218 world, xY girl, class_3222 owner, class_1309 main) {
      class_243 var4 = main.method_19538().method_1020(girl.method_19538()).method_18805(1.0, 0.0, 1.0).method_1029();
      int var5 = 0;

      for (class_1309 var7 : world.method_8390(
         class_1309.class, girl.method_5829().method_1014(7.0), x -> x.method_5805() && x instanceof class_1569 && x != owner
      )) {
         class_243 var8 = var7.method_19538().method_1020(girl.method_19538()).method_18805(1.0, 0.0, 1.0);
         if (!(var8.method_1027() > 0.001) || !(var4.method_1026(var8.method_1029()) < 0.5)) {
            var7.method_5643(world.method_48963().method_48812(girl), 6.0F * girl.legendaryMultiplier());
            world.method_14199(class_2398.field_11207, var7.method_23317(), var7.method_23323(0.6), var7.method_23321(), 8, 0.3, 0.4, 0.3, 0.05);
            if (++var5 >= 5) {
               break;
            }
         }
      }

      world.method_14199(class_2398.field_11208, girl.method_23317(), girl.method_23323(0.7), girl.method_23321(), 24, 0.6, 0.5, 0.6, 0.3);
      world.method_8396(null, girl.method_24515(), class_3417.field_26980, class_3419.field_15254, 1.2F, 1.4F);
      girl.requestAction("uppercut");
      if (var5 > 0) {
         girl.sayTo(owner, "bonfie.renamon.ability.storm");
      }
   }

   static void tick(MinecraftServer server) {
      long var1 = server.method_30002().method_8510();

      for (class_3222 var4 : server.method_3760().method_14571()) {
         if (var4.method_37908() instanceof class_3218 var5) {
            for (xY var8 : var5.method_8390(
               xY.class, var4.method_5829().method_1014(64.0), g -> g.method_5805() && g.method_6171(var4) && !g.isPoweredOff() && !g.method_6113()
            )) {
               switch (var8.getVariant()) {
                  case MALO:
                     maloAura(var5, var8, var4);
                     break;
                  case RENAMON:
                     renamon(var5, var8, var4, var1);
                     break;
                  case MIKO:
                     miko(var5, var8, var4, var1);
                     break;
                  case NILE:
                     yW.tick(var5, var8, var4, var1, 10);
                     break;
                  case CELESTIA:
                     xN.tick(var5, var8, var4, var1, 10);
                     break;
                  case BALLORA:
                  case FFREDDY:
                  case FFOXY:
                  case LOLBIT:
                  case VILMA:
                  case ELIZA:
                  case ENNI:
                  case ANKHA:
                  case FLUTTERSHY:
                  case RORRE:
                  case TSIRA:
                  case FEMMI:
                  case MAKIMA:
                     zr.tick(var5, var8, var4, var1);
                     break;
                  case TANGLE:
                     zH.tick(var5, var8, var4, var1);
               }
            }

            if (var4.method_6032() < var4.method_6063() / 3.0F) {
               maloRescue(server, var4, var1);
            }
         }
      }

      tickSakuras(server, var1);
      yW.tickGlobal(server, var1);
      xI.tickGlobal(server, var1);
   }

   public static void maloPhoto(xY girl, class_3222 player) {
      if (player.method_37908() instanceof class_3218 var2) {
         long var8 = var2.method_8503().method_30002().method_8510();
         if (!ready(girl, "photo", var8)) {
            girl.sayTo(player, class_2561.method_43469("bonfie.malo.ability.photo_wait", new Object[]{secondsLeft(girl, "photo", var8)}));
         } else {
            cooldown(girl, "photo", var8, 3600);
            int var5 = 0;

            for (class_1309 var7 : var2.method_8390(class_1309.class, player.method_5829().method_1014(32.0), x -> x.method_5805() && x instanceof class_1569)) {
               var7.method_6092(new class_1293(class_1294.field_5912, 600, 0, true, false, false));
               var5++;
            }

            var2.method_8396(null, player.method_24515(), class_3417.field_17484, class_3419.field_15248, 1.0F, 1.3F);
            girl.sayTo(player, class_2561.method_43469(var5 == 0 ? "bonfie.malo.ability.photo_none" : "bonfie.malo.ability.photo", new Object[]{var5}));
            girl.requestAction("nod_smile");
         }
      }
   }

   static void spark(class_3218 world, class_243 from, class_243 to) {
      class_243 var3 = to.method_1020(from);
      int var4 = Math.max(4, (int)(var3.method_1033() * 3.0));

      for (int var5 = 0; var5 <= var4; var5++) {
         class_243 var6 = from.method_1019(var3.method_1021((double)var5 / var4));
         world.method_14199(class_2398.field_29644, var6.field_1352, var6.field_1351, var6.field_1350, 1, 0.05, 0.05, 0.05, 0.0);
      }
   }

   public static void register() {
      yW.register();
      xN.register();
      zr.register();
      xU.register();
      xI.register();
      yQ.register();
      FD.register();
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> {
         if (server.method_3780() % 10 == 0) {
            tick(server);
         }
      });
      ServerLivingEntityEvents.ALLOW_DAMAGE.register((AllowDamage)(entity, source, amount) -> {
         if (entity instanceof class_3222 var3) {
            if (mikoOmamori(var3, source, amount)) {
               return false;
            } else if (xI.protectOwner(var3, source, amount)) {
               return false;
            } else if (yQ.protectOwner(var3, source, amount)) {
               return false;
            } else {
               onOwnerHurt(var3, source, amount);
               mikoTrick(var3, source);
               return true;
            }
         } else {
            return true;
         }
      });
   }

   public static void renamonAgility(xY girl, class_3222 player) {
      long var2 = player.method_5682().method_30002().method_8510();
      if (!ready(girl, "agility", var2)) {
         girl.sayTo(player, class_2561.method_43469("bonfie.renamon.ability.agility_wait", new Object[]{secondsLeft(girl, "agility", var2)}));
      } else {
         cooldown(girl, "agility", var2, 7200);
         player.method_6092(new class_1293(class_1294.field_5904, 3600, 1, false, true, true));
         player.method_6092(new class_1293(class_1294.field_5913, 3600, 1, false, true, true));
         girl.sayTo(player, "bonfie.renamon.ability.agility");
         girl.requestAction("nod_smile");
      }
   }

   static boolean ready(GirlEntity girlEntity, String string, long l) {
        Long l2 = READY.get((((UUID)girlEntity.method_5667()) + ":" + (string)));
        return l2 == null || l >= l2;
    }

   static void tickSakuras(MinecraftServer server, long now) {
      if (!SAKURAS.isEmpty()) {
         Iterator<ya> var3 = SAKURAS.iterator();

         while (var3.hasNext()) {
            ya var4 = (ya)var3.next();
            if (now < var4.until() && var4.world().method_8503() == server) {
               var4.world()
                  .method_14199(class_2398.field_43379, var4.at().field_1352, var4.at().field_1351 + 0.6, var4.at().field_1350, 3, 0.25, 0.4, 0.25, 0.0);
               if ((var4.until() - now) % 40L < 10L) {
                  class_1297 var5 = var4.world().method_14190(var4.girl());
                  class_1309 var6 = null;
                  double var7 = 64.0;

                  for (class_1309 var10 : var4.world()
                     .method_8390(class_1309.class, new class_238(var4.at(), var4.at()).method_1014(8.0), x -> x.method_5805() && x instanceof class_1569)) {
                     double var11 = var10.method_5707(var4.at());
                     if (var11 < var7) {
                        var7 = var11;
                        var6 = var10;
                     }
                  }

                  if (var6 != null) {
                     var6.method_5643(
                        var5 instanceof class_1309 var13 ? var4.world().method_48963().method_48812(var13) : var4.world().method_48963().method_48831(),
                        5.0F * (var5 instanceof GirlEntity var14 ? var14.legendaryMultiplier() : 1)
                     );
                     spark(var4.world(), var4.at().method_1031(0.0, 1.2, 0.0), var6.method_19538().method_1031(0.0, var6.method_17682() * 0.6, 0.0));
                     var4.world().method_8396(null, var6.method_24515(), class_3417.field_14956, class_3419.field_15254, 0.35F, 1.6F);
                  }
               }
            } else {
               var3.remove();
            }
         }
      }
   }

   static void hidden(class_1309 who, class_1291 effect, int ticks, int amp) {
      who.method_6092(new class_1293(effect, ticks, amp, true, false, false));
   }

   static boolean dark(class_3218 world, class_1297 at) {
      return world.method_22339(at.method_24515()) <= 4;
   }
}
