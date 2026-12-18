package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_8103;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class ys {
   private static final Map<UUID, Long> STARE_UNTIL = new HashMap<>();
   private static final int CARE_COOLDOWN = 1200;
   static final double STARE_RADIUS = 8.0;
   static final double FRIENDS_RADIUS = 12.0;
   private static final int FRIENDS_COOLDOWN = 2400;
   private static final int WINGS_COOLDOWN = 2400;
   private static final int STARE_COOLDOWN = 1800;

   private static void care(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "care", now, yt.cooldown())) {
         class_1309 var5 = null;
         float var6 = 1.0F;

         for (class_1309 var8 : world.method_8390(
            class_1309.class,
            girl.method_5829().method_1014(12.0),
            e -> e.method_5805() && (e instanceof class_1429 || e instanceof class_1321 var2 && var2.method_6181() && var2.method_6171(owner))
         )) {
            float var9 = var8.method_6032() / var8.method_6063();
            if (var9 < var6) {
               var6 = var9;
               var5 = var8;
            }
         }

         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, yt.abilityCareNone()));
         } else {
            zr.cooldown(girl, "care", now, 1200);
            var5.method_6025(var5.method_6063() * 0.6F);
            zr.hidden(var5, class_1294.field_5924, 200, 1);
            world.method_14199(class_2398.field_11201, var5.method_23317(), var5.method_23323(1.0), var5.method_23321(), 5, 0.3, 0.3, 0.3, 0.0);
            girl.method_5988().method_6226(var5, 30.0F, 30.0F);
            girl.requestAction("gift_soft");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yt.abilityCare()), new Object[]{var5.method_5476()}));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   static void observeDamage(class_1309 victim, class_1282 source) {
      boolean var2 = source.method_48789(class_8103.field_42249);
      boolean var3 = victim instanceof class_1429 && source.method_5529() != null;
      if ((var2 || var3) && victim.method_37908() instanceof class_3218 var4) {
         long var12 = zr.now(var4);

         for (xY var8 : var4.method_8390(
            xY.class,
            victim.method_5829().method_1014(16.0),
            g -> g.getVariant() == CompanionVariant.FLUTTERSHY && g.method_5805() && !g.isPoweredOff() && !g.isDlcDormant()
         )) {
            if (var8.method_35057() instanceof class_3222 var9 && var9.method_37908() == var4 && !(var9.method_5858(var8) > 1024.0)) {
               if (var2) {
                  if (zr.ready(var8, "loud", var12)) {
                     zr.cooldown(var8, "loud", var12, 1200);
                     var8.triggerThoughtfulFace(60);
                     var8.sayTo(var9, zr.pick(var8, yt.traitLoud()), SpeechPriority.REACTION, "fluttershy_loud");
                     zr.addScale(var8, var9, -3.0F);
                  }
               } else {
                  if (source.method_5529() instanceof class_1308 var13 && var13.method_5805() && var13 instanceof class_1569) {
                     freeze(var4, var13, 60);
                  }

                  if (zr.ready(var8, "animal_hurt", var12)) {
                     zr.cooldown(var8, "animal_hurt", var12, 1200);
                     var8.sayTo(var9, zr.pick(var8, yt.traitAnimalHurt()), SpeechPriority.REACTION, "fluttershy_animal");
                  }
               }
            }
         }
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "fluttershy_friends":
            friends(world, girl, owner, now);
            break;
         case "fluttershy_stare":
            stare(world, girl, owner, now);
            break;
         case "fluttershy_wings":
            wings(world, girl, owner, now);
            break;
         case "fluttershy_care":
            care(world, girl, owner, now);
      }
   }

   private ys() {
   }

   private static void friends(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "friends", now, yt.cooldown())) {
         List var5 = world.method_8390(class_1429.class, girl.method_5829().method_1014(12.0), class_1297::method_5805);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yt.abilityFriendsNone()));
         } else {
            zr.cooldown(girl, "friends", now, 2400);

            for (class_1429 var7 : var5) {
               var7.method_6025(var7.method_6063() * 0.5F);
               if (!(var7 instanceof class_1321 var8 && var8.method_24345())) {
                  var7.method_5942().method_6335(girl, 1.0);
               }

               world.method_14199(class_2398.field_11201, var7.method_23317(), var7.method_23323(1.0), var7.method_23321(), 2, 0.3, 0.2, 0.3, 0.0);
            }

            girl.requestAction("gift_soft");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yt.abilityFriends()), new Object[]{var5.size()}));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   private static void freeze(class_3218 world, class_1308 m, int ticks) {
      m.method_5980(null);
      m.method_5942().method_6340();
      zr.hidden(m, class_1294.field_5909, ticks, 6);
      zr.hidden(m, class_1294.field_5911, ticks, 1);
      world.method_14199(class_2398.field_11215, m.method_23317(), m.method_23320(), m.method_23321(), 10, 0.3, 0.3, 0.3, 0.2);
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      Long var4 = STARE_UNTIL.get(girl.method_5667());
      if (var4 != null) {
         if (now > var4) {
            STARE_UNTIL.remove(girl.method_5667());
         } else {
            for (class_1308 var6 : zr.monsters(world, girl, 8.0)) {
               if (var6.method_5968() != null) {
                  var6.method_5980(null);
               }
            }
         }
      }
   }

   private static void wings(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "wings", now, yt.cooldown())) {
         zr.cooldown(girl, "wings", now, 2400);
         zr.hidden(owner, class_1294.field_5906, 200, 0);
         world.method_14199(class_2398.field_11204, owner.method_23317(), owner.method_23323(0.5), owner.method_23321(), 10, 0.4, 0.3, 0.4, 0.02);
         world.method_8396(null, owner.method_24515(), class_3417.field_14925, class_3419.field_15254, 0.8F, 1.2F);
         girl.sayTo(owner, zr.pick(girl, yt.abilityWings()));
         zr.addScale(girl, owner, 1.0F);
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.method_6051().method_43057() < 0.0013888889F) {
         String[] var5 = girl.method_6051().method_43056() ? yt.mannerYay() : yt.mannerSorry();
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "fluttershy_manner");
      }

      if (now % 600L < 10L) {
         double var8 = owner.method_5858(girl);
         if (var8 > 1024.0) {
            zr.addScale(girl, owner, -0.5F);
         } else if (var8 < 144.0) {
            boolean var7 = !world.method_8390(class_1429.class, girl.method_5829().method_1014(8.0), class_1297::method_5805).isEmpty();
            zr.addScale(girl, owner, var7 ? 0.6F : 0.2F);
         }
      }
   }

   private static void stare(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "stare", now, yt.cooldown())) {
         List var5 = zr.monsters(world, girl, 8.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yt.abilityStareNone()));
         } else {
            zr.cooldown(girl, "stare", now, 1800);
            STARE_UNTIL.put(girl.method_5667(), now + 100L);

            for (class_1308 var7 : var5) {
               freeze(world, var7, 100);
            }

            girl.sayTo(owner, zr.pick(girl, yt.abilityStare()));
            zr.addScale(girl, owner, 3.0F);
         }
      }
   }
}
