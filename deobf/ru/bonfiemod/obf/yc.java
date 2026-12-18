package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class yc {
   private static final int ICE_COOLDOWN = 2400;
   private static final int CLAW_COOLDOWN = 600;
   private static final int SHOW_COOLDOWN = 3600;
   static final double ICE_RADIUS = 10.0;
   private static final int GATHER_COOLDOWN = 1200;
   static final double CLAW_RADIUS = 12.0;
   private static final Map<UUID, Long> CALM_UNTIL = new HashMap<>();

   private static void claw(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "claw", now, yd.cooldown())) {
         List var5 = world.method_8390(class_1542.class, girl.method_5829().method_1014(12.0), e -> e.method_5805() && !e.method_6983().method_7960());
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yd.abilityClawNone()));
         } else {
            zr.cooldown(girl, "claw", now, 600);
            int var6 = 0;

            for (class_1542 var8 : var5) {
               if (var6 >= 64) {
                  break;
               }

               world.method_14199(class_2398.field_11205, var8.method_23317(), var8.method_23318() + 0.2, var8.method_23321(), 3, 0.1, 0.1, 0.1, 0.02);
               var8.method_5814(owner.method_23317(), owner.method_23318() + 0.3, owner.method_23321());
               var8.method_18799(class_243.field_1353);
               var6++;
            }

            world.method_8396(null, owner.method_24515(), class_3417.field_24063, class_3419.field_15254, 0.8F, 1.4F);
            girl.requestAction("hand_flex");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yd.abilityClaw()), new Object[]{var6}));
            zr.addScale(girl, owner, 1.0F);
         }
      }
   }

   private yc() {
   }

   private static void show(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, yd.busy()));
      } else if (!zr.waiting(girl, owner, "show", now, yd.cooldown())) {
         zr.cooldown(girl, "show", now, 3600);
         List var5 = world.method_8390(
            GirlEntity.class,
            girl.method_5829().method_1014(16.0),
            g -> g != girl && g.method_5805() && g.method_6171(owner) && !g.isPoweredOff() && !g.method_6113()
         );

         for (GirlEntity var7 : var5) {
            var7.triggerGiftWowFace(60);
            var7.requestAction("chiku_clap");
         }

         world.method_14199(class_2398.field_11224, girl.method_23317(), girl.method_23323(1.1), girl.method_23321(), 10, 0.6, 0.4, 0.6, 1.0);
         world.method_8396(null, girl.method_24515(), class_3417.field_14709, class_3419.field_15254, 0.6F, 1.4F);
         girl.requestAction("bonfie_twirl");
         girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yd.abilityShow()), new Object[]{var5.size()}));
         zr.addScale(girl, owner, 3.0F + var5.size());
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.method_6051().method_43057() < 0.0013888889F) {
         String[] var5 = girl.method_6051().method_43056() ? yd.mannerOkay() : yd.mannerRingmaster();
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "eliza_manner");
      }

      if (now % 600L < 10L) {
         double var7 = owner.method_5858(girl);
         if (var7 > 576.0) {
            zr.addScale(girl, owner, -1.0F);
            if (zr.ready(girl, "lonely_line", now) && girl.method_6051().method_43048(3) == 0) {
               zr.cooldown(girl, "lonely_line", now, 6000);
               girl.sayTo(owner, zr.pick(girl, yd.traitLonely()), SpeechPriority.AMBIENT, "eliza_lonely");
            }
         } else if (var7 < 100.0) {
            zr.addScale(girl, owner, 0.25F);
         }
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      Long var4 = CALM_UNTIL.get(girl.method_5667());
      if (var4 != null) {
         if (now > var4) {
            CALM_UNTIL.remove(girl.method_5667());
         } else {
            for (class_1308 var6 : zr.monsters(world, girl, 10.0)) {
               if (var6.method_5968() != null) {
                  var6.method_5980(null);
               }
            }
         }
      }
   }

   private static void icecream(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "icecream", now, yd.cooldown())) {
         zr.cooldown(girl, "icecream", now, 2400);
         owner.method_7344().method_7585(4, 0.6F);
         world.method_8396(null, owner.method_24515(), class_3417.field_20614, class_3419.field_15248, 0.7F, 1.3F);
         List var5 = zr.monsters(world, girl, 10.0);
         if (var5.isEmpty()) {
            girl.requestAction("gift_soft");
            girl.sayTo(owner, zr.pick(girl, yd.abilityIcecreamNone()));
            zr.addScale(girl, owner, 1.0F);
         } else {
            CALM_UNTIL.put(girl.method_5667(), now + 200L);

            for (class_1308 var7 : var5) {
               var7.method_5980(null);
               var7.method_5942().method_6340();
               world.method_14199(class_2398.field_28013, var7.method_23317(), var7.method_23323(0.8), var7.method_23321(), 8, 0.3, 0.4, 0.3, 0.02);
            }

            girl.requestAction("gift_soft");
            girl.sayTo(owner, zr.pick(girl, yd.abilityIcecream()));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "eliza_icecream":
            icecream(world, girl, owner, now);
            break;
         case "eliza_claw":
            claw(world, girl, owner, now);
            break;
         case "eliza_show":
            show(world, girl, owner, now);
            break;
         case "eliza_gather":
            gather(world, girl, owner, now);
      }
   }

   private static void gather(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "gather", now, yd.cooldown())) {
         List var5 = world.method_8390(
            xY.class,
            girl.method_5829().method_1014(32.0),
            g -> g != girl
               && g.method_5805()
               && g.getVariant().isSisterLocation()
               && g.method_6171(owner)
               && !g.isPoweredOff()
               && !g.isDlcDormant()
               && !zr.busy(g)
               && !g.method_24345()
         );
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yd.abilityGatherNone()));
         } else {
            zr.cooldown(girl, "gather", now, 1200);
            int var6 = 0;

            for (xY var8 : var5) {
               if (var8.method_5858(girl) < 9.0) {
                  var6++;
               } else {
                  class_243 var9 = zr.spotNear(world, var8, girl.method_19538(), girl.method_36454());
                  if (var9 != null) {
                     world.method_14199(class_2398.field_11203, var8.method_23317(), var8.method_23323(0.5), var8.method_23321(), 10, 0.3, 0.5, 0.3, 0.02);
                     var8.method_5942().method_6340();
                     var8.method_5859(var9.field_1352, var9.field_1351, var9.field_1350);
                     var8.method_5988().method_6226(girl, 30.0F, 30.0F);
                     var6++;
                  }
               }
            }

            girl.requestAction("wave");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yd.abilityGather()), new Object[]{var6}));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   static void onOwnerKill(class_3222 player, class_1309 killed) {
      if (killed instanceof class_1569 && player.method_37908() instanceof class_3218 var2) {
         long var7 = zr.now(var2);

         for (xY var6 : var2.method_8390(
            xY.class,
            player.method_5829().method_1014(16.0),
            g -> g.getVariant() == CompanionVariant.ELIZA && g.method_5805() && g.method_6171(player) && !g.isPoweredOff() && !g.isDlcDormant()
         )) {
            zr.addScale(var6, player, 2.0F);
            if (zr.ready(var6, "applause", var7)) {
               zr.cooldown(var6, "applause", var7, 1200);
               var6.requestAction("chiku_clap");
               var6.sayTo(player, zr.pick(var6, yd.traitApplause()), SpeechPriority.REACTION, "eliza_applause");
            }
         }
      }
   }
}
