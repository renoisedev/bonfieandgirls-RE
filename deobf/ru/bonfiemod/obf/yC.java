package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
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
import net.minecraft.class_7045;
import net.minecraft.class_8103;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class yC {
   private static final int FALL_COOLDOWN = 6000;
   private static final int HACK_COOLDOWN = 7200;
   private static final int REBOOT_COOLDOWN = 12000;
   private static final Map<UUID, Long> DEAL_DONE = new HashMap<>();
   private static final int VILLAGE_COOLDOWN = 1200;
   private static final Map<UUID, Long> DEAL_SHOWN = new HashMap<>();
   private static final Object[][] GIVES = new Object[][]{
      {class_1802.field_8687, 4},
      {class_1802.field_8287, 6},
      {class_1802.field_8071, 6},
      {class_1802.field_8477, 1},
      {class_1802.field_8634, 3},
      {class_1802.field_8448, 1},
      {class_1802.field_8175, 1},
      {class_1802.field_8463, 1}
   };
   static final double STANDBY_RADIUS = 10.0;
   private static final int STANDBY_COOLDOWN = 2400;
   private static final Object[][] WANTS = new Object[][]{
      {class_1802.field_8725, 16},
      {class_1802.field_27022, 8},
      {class_1802.field_8620, 6},
      {class_1802.field_8713, 16},
      {class_1802.field_8155, 8},
      {class_1802.field_8601, 8},
      {class_1802.field_8861, 20},
      {class_1802.field_8276, 8},
      {class_1802.field_8695, 4},
      {class_1802.field_8759, 10}
   };

   static void reboot(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1 && girl.method_5805()) {
         if (!(girl.method_6032() >= girl.method_6063() * 0.2F)) {
            long var6 = zr.now(var1);
            if (zr.ready(girl, "reboot", var6)) {
               zr.cooldown(girl, "reboot", var6, 12000);
               girl.method_6033(Math.max(girl.method_6032(), girl.method_6063() * 0.3F));
               girl.method_6092(new class_1293(class_1294.field_5907, 60, 4, false, false, true));
               var1.method_14199(class_2398.field_29644, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 30, 0.4, 0.8, 0.4, 0.1);
               var1.method_8396(null, girl.method_24515(), class_3417.field_14891, class_3419.field_15254, 1.0F, 1.5F);
               if (girl.method_35057() instanceof class_3222 var4 && var4.method_5858(girl) < 1024.0) {
                  girl.sayTo(var4, zr.pick(girl, yD.traitReboot()), SpeechPriority.REACTION, "lolbit_reboot");
               }
            }
         }
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "lolbit_deal":
            deal(world, girl, owner);
            break;
         case "lolbit_standby":
            standby(world, girl, owner, now);
            break;
         case "lolbit_hack":
            hack(world, girl, owner, now);
            break;
         case "lolbit_village":
            village(world, girl, owner, now);
      }
   }

   static boolean handIn(xY girl, class_3222 owner, class_1799 stack) {
      if (!(girl.method_37908() instanceof class_3218 var3)) {
         return false;
      } else {
         long var11 = day(var3);
         Long var6 = DEAL_SHOWN.get(girl.method_5667());
         Long var7 = DEAL_DONE.get(girl.method_5667());
         if (var6 != null && var6 == var11 && (var7 == null || var7 != var11)) {
            Object[][] var8 = offer(var3, girl);
            if (!stack.method_31574((class_1792)var8[0][0])) {
               return false;
            } else {
               int var9 = (Integer)var8[0][1];
               if (stack.method_7947() < var9) {
                  girl.sayTo(owner, zr.pick(girl, yD.dealWrong()));
                  return true;
               } else {
                  if (!owner.method_31549().field_7477) {
                     stack.method_7934(var9);
                  }

                  class_1799 var10 = new class_1799((class_1792)var8[1][0], (Integer)var8[1][1]);
                  if (!owner.method_31548().method_7394(var10)) {
                     owner.method_7328(var10, false);
                  }

                  DEAL_DONE.put(girl.method_5667(), var11);
                  var3.method_8396(null, girl.method_24515(), class_3417.field_14815, class_3419.field_15254, 0.7F, 1.6F);
                  girl.requestAction("nod_smile");
                  girl.sayTo(owner, zr.pick(girl, yD.dealDone()));
                  zr.addScale(girl, owner, 6.0F);
                  return true;
               }
            }
         } else {
            return false;
         }
      }
   }

   private static long day(class_3218 world) {
      return world.method_8532() / 24000L;
   }

   private yC() {
   }

   private static void village(class_3218 world, xY girl, class_3222 owner, long now) {
      if (world.method_27983() != class_1937.field_25179) {
         girl.sayTo(owner, zr.pick(girl, yD.villageNone()));
      } else if (!zr.waiting(girl, owner, "village", now, yD.cooldown())) {
         class_2338 var5 = world.method_8487(class_7045.field_37045, girl.method_24515(), 100, false);
         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, yD.villageNone()));
         } else {
            zr.cooldown(girl, "village", now, 1200);
            double var6 = var5.method_10263() + 0.5 - girl.method_23317();
            double var8 = var5.method_10260() + 0.5 - girl.method_23321();
            int var10 = (int)Math.round(Math.sqrt(var6 * var6 + var8 * var8));
            girl.method_5988().method_20248(girl.method_23317() + var6, girl.method_23320(), girl.method_23321() + var8);
            girl.sayTo(
               owner,
               class_2561.method_43469(
                  zr.pick(girl, yD.village()), new Object[]{class_2561.method_43471(zr.direction(CompanionVariant.LOLBIT, var6, var8)), var10}
               )
            );
         }
      }
   }

   private static void hack(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "hack", now, yD.cooldown())) {
         zr.cooldown(girl, "hack", now, 7200);
         zr.hidden(owner, class_1294.field_5926, 3600, 0);
         zr.hidden(owner, class_1294.field_5917, 3600, 1);
         world.method_14199(class_2398.field_29644, owner.method_23317(), owner.method_23323(0.7), owner.method_23321(), 16, 0.4, 0.6, 0.4, 0.05);
         girl.requestAction("hand_flex");
         girl.sayTo(owner, zr.pick(girl, yD.hack()));
         zr.addScale(girl, owner, 3.0F);
      }
   }

   private static Object[][] offer(class_3218 world, xY girl) {
      long var2 = day(world) * 31L + girl.method_5667().getLeastSignificantBits();
      Random var4 = new Random(var2);
      return new Object[][]{WANTS[var4.nextInt(WANTS.length)], GIVES[var4.nextInt(GIVES.length)]};
   }

   static void selfTick(class_3218 world, xY girl, long now) {
   }

   static void onChat(class_3218 world, xY girl, class_3222 player, String raw, String text) {
      if (zr.word(text, "lol") || zr.word(text, "лол")) {
         long var5 = zr.now(world);
         if (zr.ready(girl, "lol", var5)) {
            zr.cooldown(girl, "lol", var5, 600);
            girl.method_6092(new class_1293(class_1294.field_5905, 30, 0, false, false, false));
            world.method_14199(class_2398.field_29644, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 20, 0.3, 0.8, 0.3, 0.1);
            if (!u.get().isEnabled()) {
               girl.sayTo(player, zr.pick(girl, yD.mannerLol()), SpeechPriority.REACTION, "lolbit_lol");
            }

            zr.addScale(girl, player, 1.0F);
         }
      }
   }

   private static void standby(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "standby", now, yD.cooldown())) {
         List var5 = zr.monsters(world, girl, 10.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yD.standbyNone()));
         } else {
            zr.cooldown(girl, "standby", now, 2400);

            for (class_1308 var7 : var5) {
               var7.method_5980(null);
               var7.method_5942().method_6340();
               zr.hidden(var7, class_1294.field_5909, 100, 6);
               zr.hidden(var7, class_1294.field_5911, 100, 1);
               world.method_14199(class_2398.field_29644, var7.method_23317(), var7.method_23323(0.6), var7.method_23321(), 10, 0.3, 0.5, 0.3, 0.05);
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_19344, class_3419.field_15254, 0.9F, 1.8F);
            girl.sayTo(owner, zr.pick(girl, yD.standby()));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   static int round(double v) {
      return class_3532.method_15357(v + 0.5);
   }

   static boolean catchFall(class_3222 player, class_1282 source) {
      if (source.method_48789(class_8103.field_42250) && player.method_37908() instanceof class_3218 var2) {
         for (xY var4 : var2.method_18023(
            tU.LOLBIT, player.method_5829().method_1014(32.0), g -> g.method_5805() && g.method_6171(player) && !g.isPoweredOff() && !g.isDlcDormant()
         )) {
            long var5 = zr.now(var2);
            if (zr.ready(var4, "fall", var5)) {
               zr.cooldown(var4, "fall", var5, 6000);
               var2.method_14199(class_2398.field_29644, player.method_23317(), player.method_23318() + 0.2, player.method_23321(), 20, 0.4, 0.1, 0.4, 0.1);
               var4.sayTo(player, zr.pick(var4, yD.traitFall()), SpeechPriority.REACTION, "lolbit_fall");
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static void glitchHit(xY girl, class_1297 target) {
      if (target instanceof class_1309 var2 && var2.method_5805() && !(var2 instanceof class_1657)) {
         if (girl.method_37908() instanceof class_3218 var3 && !(girl.method_6051().method_43057() >= 0.2F)) {
            class_243 var14 = var2.method_19538().method_1020(girl.method_19538()).method_18805(1.0, 0.0, 1.0);
            if (var14.method_1027() < 1.0E-4) {
               var14 = new class_243(1.0, 0.0, 0.0);
            }

            class_243 var5 = var2.method_19538().method_1019(var14.method_1029().method_1021(3.0));
            class_2338 var6 = class_2338.method_49638(var5);

            for (int var7 = 1; var7 >= -2; var7--) {
               class_2338 var8 = var6.method_10086(var7);
               class_243 var9 = class_243.method_24955(var8);
               if (var3.method_8587(var2, var2.method_18377(var2.method_18376()).method_30757(var9)) && !var3.method_8320(var8.method_10074()).method_26215()) {
                  var3.method_14199(class_2398.field_29644, var2.method_23317(), var2.method_23323(0.5), var2.method_23321(), 12, 0.3, 0.4, 0.3, 0.05);
                  var2.method_5859(var9.field_1352, var9.field_1351, var9.field_1350);
                  var2.method_6092(new class_1293(class_1294.field_5912, 60, 0, false, false, false));
                  long var10 = zr.now(var3);
                  if (zr.ready(girl, "glitch_line", var10) && girl.method_35057() instanceof class_3222 var12 && var12.method_5858(girl) < 576.0) {
                     zr.cooldown(girl, "glitch_line", var10, 600);
                     girl.sayTo(var12, zr.pick(girl, yD.traitGlitchHit()), SpeechPriority.REACTION, "lolbit_glitch_hit");
                  }

                  return;
               }
            }
         }
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      float var5 = girl.sisterScale().tier() == 1 ? 3.0F : 6.0F;
      if (girl.method_6051().method_43057() < 10.0F / (1200.0F * var5)) {
         girl.sayTo(owner, zr.pick(girl, yD.mannerGlitch()), SpeechPriority.AMBIENT, "lolbit_glitch");
      }

      if (now % 600L < 10L) {
         double var6 = owner.method_5858(girl);
         if (world.method_8546()) {
            zr.addScale(girl, owner, -1.5F);
         } else if (var6 > 1024.0) {
            zr.addScale(girl, owner, -1.0F);
         } else if (var6 < 100.0) {
            zr.addScale(girl, owner, 0.5F);
         }
      }
   }

   private static void deal(class_3218 world, xY girl, class_3222 owner) {
      long var3 = day(world);
      Long var5 = DEAL_DONE.get(girl.method_5667());
      if (var5 != null && var5 == var3) {
         girl.sayTo(owner, zr.pick(girl, yD.dealUsed()));
      } else {
         Object[][] var6 = offer(world, girl);
         DEAL_SHOWN.put(girl.method_5667(), var3);
         girl.requestAction("hand_flex");
         girl.sayTo(
            owner,
            class_2561.method_43469(
               zr.pick(girl, yD.deal()),
               new Object[]{
                  class_2561.method_43469("bonfie.lolbit.ability.item", new Object[]{var6[0][1], new class_1799((class_1792)var6[0][0]).method_7964()}),
                  class_2561.method_43469("bonfie.lolbit.ability.item", new Object[]{var6[1][1], new class_1799((class_1792)var6[1][0]).method_7964()})
               }
            )
         );
      }
   }
}
