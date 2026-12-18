package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class xB {
   private static final int RA_COOLDOWN = 6000;
   private static final Map<UUID, Long> USED_DAY = new HashMap<>();
   static final double STORM_RADIUS = 8.0;
   private static final int STORM_COOLDOWN = 2400;
   static final double ANKH_RADIUS = 64.0;
   private static final int TRIBUTE_COOLDOWN = 1200;
   private static final Set<UUID> ARMED = new HashSet<>();

   static boolean saveOwner(class_3222 player, class_1282 source) {
      if (!ARMED.isEmpty() && player.method_37908() instanceof class_3218 var2) {
         Iterator var5 = var2.method_8390(
               xY.class,
               player.method_5829().method_1014(64.0),
               g -> g.getVariant() == CompanionVariant.ANKHA
                  && g.method_5805()
                  && g.method_6171(player)
                  && ARMED.contains(g.method_5667())
                  && !g.isPoweredOff()
                  && !g.isDlcDormant()
            )
            .iterator();
         if (var5.hasNext()) {
            xY var4 = (xY)var5.next();
            ARMED.remove(var4.method_5667());
            USED_DAY.put(var4.method_5667(), day(var2));
            player.method_6033(6.0F);
            player.method_5646();
            player.method_6092(new class_1293(class_1294.field_5924, 100, 1));
            player.method_6092(new class_1293(class_1294.field_5907, 60, 2));
            var2.method_14199(class_2398.field_11220, player.method_23317(), player.method_23323(0.6), player.method_23321(), 40, 0.5, 0.8, 0.5, 0.3);
            var2.method_8396(null, player.method_24515(), class_3417.field_14931, class_3419.field_15248, 0.8F, 1.2F);
            var4.triggerGiftWowFace(40);
            var4.sayTo(player, zr.pick(var4, xC.traitAnkhSaved()), SpeechPriority.URGENT, "ankha_ankh");
            zr.addScale(var4, player, 4.0F);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static class_1799 goldInHand(class_3222 owner) {
      for (class_1799 var4 : new class_1799[]{owner.method_6047(), owner.method_6079()}) {
         if (var4.method_31574(class_1802.field_8695) || var4.method_31574(class_1802.field_33402) || var4.method_31574(class_1802.field_8494)) {
            return var4;
         }
      }

      return null;
   }

   private xB() {
   }

   private static long day(class_3218 world) {
      return world.method_8532() / 24000L;
   }

   private static void ra(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!world.method_8530() || !world.method_8311(owner.method_24515().method_10084())) {
         girl.sayTo(owner, zr.pick(girl, xC.abilityRaNone()));
      } else if (!zr.waiting(girl, owner, "ra", now, xC.cooldown())) {
         zr.cooldown(girl, "ra", now, 6000);
         zr.hidden(owner, class_1294.field_5910, 2400, 0);
         zr.hidden(owner, class_1294.field_5904, 2400, 0);
         world.method_14199(class_2398.field_11207, owner.method_23317(), owner.method_23323(0.8), owner.method_23321(), 18, 0.4, 0.7, 0.4, 0.02);
         world.method_8396(null, owner.method_24515(), class_3417.field_14891, class_3419.field_15254, 0.8F, 1.3F);
         girl.requestAction("hand_flex");
         girl.sayTo(owner, zr.pick(girl, xC.abilityRa()));
         zr.addScale(girl, owner, 2.0F);
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "ankha_ra":
            ra(world, girl, owner, now);
            break;
         case "ankha_sandstorm":
            sandstorm(world, girl, owner, now);
            break;
         case "ankha_ankh":
            ankh(world, girl, owner);
            break;
         case "ankha_tribute":
            tribute(world, girl, owner, now);
      }
   }

   private static void tribute(class_3218 world, xY girl, class_3222 owner, long now) {
      class_1799 var5 = goldInHand(owner);
      if (var5 == null) {
         girl.sayTo(owner, zr.pick(girl, xC.abilityTributeNone()));
      } else if (!zr.waiting(girl, owner, "tribute", now, xC.cooldown())) {
         zr.cooldown(girl, "tribute", now, 1200);
         boolean var6 = var5.method_31574(class_1802.field_8494);
         if (!owner.method_31549().field_7477) {
            var5.method_7934(1);
         }

         zr.hidden(owner, class_1294.field_5926, 6000, var6 ? 1 : 0);
         world.method_14199(class_2398.field_29643, owner.method_23317(), owner.method_23323(0.7), owner.method_23321(), 14, 0.4, 0.6, 0.4, 0.05);
         world.method_8396(null, girl.method_24515(), class_3417.field_14741, class_3419.field_15254, 1.0F, 1.0F);
         girl.requestAction("nod_smile");
         girl.sayTo(owner, zr.pick(girl, xC.abilityTribute()));
         zr.addScale(girl, owner, var6 ? 6.0F : 4.0F);
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.method_6051().method_43057() < 0.0013888889F) {
         String[] var5 = girl.method_6051().method_43056() ? xC.mannerMortal() : xC.mannerAhem();
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "ankha_manner");
      }

      if (now % 600L < 10L) {
         double var7 = owner.method_5858(girl);
         if (world.method_8520(girl.method_24515().method_10084())) {
            zr.addScale(girl, owner, -0.5F);
            if (zr.ready(girl, "dirt_line", now) && girl.method_6051().method_43048(3) == 0) {
               zr.cooldown(girl, "dirt_line", now, 12000);
               girl.sayTo(owner, zr.pick(girl, xC.traitDirt()), SpeechPriority.AMBIENT, "ankha_dirt");
            }
         } else if (var7 > 1024.0) {
            zr.addScale(girl, owner, -0.5F);
         } else if (var7 < 100.0) {
            zr.addScale(girl, owner, 0.25F);
         }
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
   }

   static void onChat(class_3218 world, xY girl, class_3222 player, String text) {
      if (zr.isCompliment(text)) {
         long var4 = zr.now(world);
         if (zr.ready(girl, "praise", var4)) {
            zr.cooldown(girl, "praise", var4, 1200);
            zr.addScale(girl, player, 2.0F);
         }
      }
   }

   private static void sandstorm(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "sandstorm", now, xC.cooldown())) {
         List var5 = zr.monsters(world, girl, 8.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, xC.abilitySandstormNone()));
         } else {
            zr.cooldown(girl, "sandstorm", now, 2400);
            class_2388 var6 = new class_2388(class_2398.field_11206, class_2246.field_10102.method_9564());

            for (class_1308 var8 : var5) {
               var8.method_5980(null);
               var8.method_5942().method_6340();
               zr.hidden(var8, class_1294.field_5919, 80, 0);
               zr.hidden(var8, class_1294.field_5909, 80, 2);
               world.method_14199(var6, var8.method_23317(), var8.method_23323(0.7), var8.method_23321(), 20, 0.5, 0.6, 0.5, 0.02);
            }

            world.method_14199(var6, girl.method_23317(), girl.method_23323(0.5), girl.method_23321(), 40, 2.6666666666666665, 0.8, 2.6666666666666665, 0.02);
            world.method_8396(null, girl.method_24515(), class_3417.field_15020, class_3419.field_15254, 1.0F, 0.6F);
            girl.requestAction("bonfie_twirl");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, xC.abilitySandstorm()), new Object[]{var5.size()}));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   private static void ankh(class_3218 world, xY girl, class_3222 owner) {
      Long var3 = USED_DAY.get(girl.method_5667());
      if (!ARMED.contains(girl.method_5667()) && (var3 == null || var3 != day(world))) {
         ARMED.add(girl.method_5667());
         world.method_14199(class_2398.field_11220, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 16, 0.3, 0.6, 0.3, 0.1);
         world.method_8396(null, owner.method_24515(), class_3417.field_15119, class_3419.field_15254, 0.9F, 1.2F);
         girl.requestAction("gift_soft");
         girl.sayTo(owner, zr.pick(girl, xC.abilityAnkh()));
         zr.addScale(girl, owner, 3.0F);
      } else {
         girl.sayTo(owner, zr.pick(girl, xC.abilityAnkhUsed()));
      }
   }
}
