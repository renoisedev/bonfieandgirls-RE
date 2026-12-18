package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import ru.bonfiemod.chatter.SpeechPriority;

public final class ym {
   static final int HIDE_MAX = 20;
   private static final int HIDE_COOLDOWN = 1200;
   private static final int DARK_LIGHT = 7;
   private static final int FREEZE_TICKS = 60;
   static final int HIDE_SECONDS = 90;
   private static final Map<UUID, yl> HIDING = new HashMap<>();
   private static final int CURTAIN_COOLDOWN = 4800;
   private static final int SPOTLIGHT_COOLDOWN = 2400;
   private static final int FLASHLIGHT_COOLDOWN = 6000;
   private static final Map<UUID, Long> FROZEN = new HashMap<>();

   private static void spotlight(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "spotlight", now, yn.cooldown())) {
         List var5 = zr.monsters(world, girl, 16.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, yn.spotlightNone()));
         } else {
            zr.cooldown(girl, "spotlight", now, 2400);

            for (class_1308 var7 : var5) {
               zr.hidden(var7, class_1294.field_5912, 300, 0);
               zr.hidden(var7, class_1294.field_5911, 300, 0);
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_14703, class_3419.field_15254, 0.8F, 1.6F);
            girl.requestAction("look_around");
            girl.sayTo(owner, zr.pick(girl, yn.spotlight()));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   private static void poof(class_3218 world, class_243 at) {
      world.method_14199(class_2398.field_11237, at.field_1352, at.field_1351 + 1.2, at.field_1350, 24, 0.4, 0.8, 0.4, 0.02);
      world.method_43128(null, at.field_1352, at.field_1351, at.field_1350, class_3417.field_24630, class_3419.field_15254, 0.9F, 1.1F);
   }

   private static void flashlight(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "flashlight", now, yn.cooldown())) {
         zr.cooldown(girl, "flashlight", now, 6000);
         zr.hidden(owner, class_1294.field_5925, 3600, 0);
         world.method_8396(null, owner.method_24515(), class_3417.field_14962, class_3419.field_15248, 0.8F, 1.6F);
         girl.requestAction("wink");
         girl.sayTo(owner, zr.pick(girl, yn.flashlight()));
         zr.addScale(girl, owner, 3.0F);
      }
   }

   static boolean holding(xY girl) {
      return HIDING.containsKey(girl.method_5667()) || FROZEN.containsKey(girl.method_5667());
   }

   private ym() {
   }

   private static void curtain(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "curtain", now, yn.cooldown())) {
         zr.cooldown(girl, "curtain", now, 4800);
         zr.hidden(owner, class_1294.field_5905, 600, 0);

         for (class_1308 var6 : zr.monsters(world, owner, 16.0)) {
            if (var6.method_5968() == owner) {
               var6.method_5980(null);
            }
         }

         world.method_14199(class_2398.field_11237, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 50, 1.0, 0.8, 1.0, 0.02);
         world.method_8396(null, owner.method_24515(), class_3417.field_15226, class_3419.field_15254, 1.0F, 0.6F);
         girl.requestAction("fix_dress");
         girl.sayTo(owner, zr.pick(girl, yn.curtain()));
         zr.addScale(girl, owner, 3.0F);
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!HIDING.containsKey(girl.method_5667())) {
         boolean var5 = world.method_22339(girl.method_24515()) <= 7;
         if (var5) {
            zr.hidden(girl, class_1294.field_5904, 30, 0);
            zr.hidden(girl, class_1294.field_5910, 30, 0);
            if (zr.ready(girl, "dark_line", now) && girl.method_6051().method_43057() < 0.05F) {
               zr.cooldown(girl, "dark_line", now, 6000);
               girl.sayTo(owner, zr.pick(girl, yn.traitDark()), SpeechPriority.REACTION, "ffoxy_dark");
            }
         }

         if (!FROZEN.containsKey(girl.method_5667()) && holdsLight(owner) && zr.looksInFace(owner, girl) && zr.ready(girl, "freeze", now)) {
            zr.cooldown(girl, "freeze", now, 1200);
            FROZEN.put(girl.method_5667(), now + 60L);
            girl.method_5942().method_6340();
            girl.setFrozen(true);
            girl.sayTo(owner, zr.pick(girl, yn.traitFreeze()), SpeechPriority.REACTION, "ffoxy_freeze");
            zr.addScale(girl, owner, 2.0F);
         }

         if (world.method_23886()
            && girl.sisterScale().tier() >= 3
            && zr.ready(girl, "boo", now)
            && !zr.busy(girl)
            && !girl.method_24345()
            && !girl.isHeldStill()
            && girl.method_6051().method_43057() < 0.0013888889F) {
            class_243 var6 = owner.method_19538().method_1020(owner.method_5720().method_18805(1.6, 0.0, 1.6));
            class_243 var7 = zr.spotNear(world, girl, var6, owner.method_36454());
            if (var7 != null) {
               zr.cooldown(girl, "boo", now, 12000);
               poof(world, girl.method_19538());
               girl.method_5942().method_6340();
               girl.method_5808(var7.field_1352, var7.field_1351, var7.field_1350, owner.method_36454() + 180.0F, 0.0F);
               girl.requestAction("fexa_pounce");
               world.method_8396(null, girl.method_24515(), class_3417.field_18265, class_3419.field_15254, 0.9F, 1.3F);
               girl.sayTo(owner, zr.pick(girl, yn.mannerBoo()), SpeechPriority.REACTION, "ffoxy_boo");
            }
         }

         if (girl.method_6051().method_43057() < 0.0016666667F) {
            girl.sayTo(owner, zr.pick(girl, yn.mannerTease()), SpeechPriority.AMBIENT, "ffoxy_tease");
         }

         if (now % 600L < 10L) {
            if (var5 && owner.method_5858(girl) < 144.0) {
               zr.addScale(girl, owner, 1.0F);
            } else if (world.method_8530() && world.method_8314(class_1944.field_9284, girl.method_24515()) >= 14) {
               zr.addScale(girl, owner, -0.5F);
            }
         }
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "ffoxy_flashlight":
            flashlight(world, girl, owner, now);
            break;
         case "ffoxy_hide":
            hide(world, girl, owner, now);
            break;
         case "ffoxy_curtain":
            curtain(world, girl, owner, now);
            break;
         case "ffoxy_spotlight":
            spotlight(world, girl, owner, now);
      }
   }

   private static class_243 hidingSpot(class_3218 world, xY girl, class_3222 owner) {
      for (int var3 = 0; var3 < 40; var3++) {
         double var4 = girl.method_6051().method_43058() * Math.PI * 2.0;
         double var6 = 8.0 + girl.method_6051().method_43058() * 12.0;
         int var8 = class_3532.method_15357(owner.method_23317() + Math.cos(var4) * var6);
         int var9 = class_3532.method_15357(owner.method_23321() + Math.sin(var4) * var6);
         if (world.method_8393(var8 >> 4, var9 >> 4)) {
            for (int var10 = 4; var10 >= -4; var10--) {
               class_2338 var11 = new class_2338(var8, class_3532.method_15357(owner.method_23318()) + var10, var9);
               if (!world.method_8320(var11.method_10074()).method_26220(world, var11.method_10074()).method_1110()
                  && world.method_8316(var11).method_15769()
                  && world.method_8316(var11.method_10084()).method_15769()) {
                  class_243 var12 = class_243.method_24955(var11);
                  if (world.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(var12)) && (!xq.isHomeTerritory(girl, var11) || var10 <= 2)) {
                     class_243 var13 = var12.method_1031(0.0, 2.3, 0.0);
                     class_3965 var14 = world.method_17742(new class_3959(owner.method_33571(), var13, class_3960.field_23142, class_242.field_1348, owner));
                     if (var14.method_17783() == class_240.field_1332) {
                        return var12;
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private static void hide(class_3218 world, xY girl, class_3222 owner, long now) {
      if (holding(girl) || zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, yn.busy()));
      } else if (!zr.waiting(girl, owner, "hide", now, yn.cooldown())) {
         class_243 var5 = hidingSpot(world, girl, owner);
         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, yn.noSpot()));
         } else {
            zr.cooldown(girl, "hide", now, 1200);
            girl.sayTo(owner, zr.pick(girl, yn.hideStart()));
            poof(world, girl.method_19538());
            if (girl.method_24345()) {
               girl.method_24346(false);
               girl.method_6179(false);
            }

            girl.method_5942().method_6340();
            girl.method_5808(var5.field_1352, var5.field_1351, var5.field_1350, girl.method_6051().method_43057() * 360.0F, 0.0F);
            girl.setFrozen(true);
            HIDING.put(girl.method_5667(), new yl(owner.method_5667(), now + 1800L, now + 300L, Math.sqrt(owner.method_5858(girl))));
         }
      }
   }

   static void backstab(xY girl, class_1297 target) {
      if (target instanceof class_1309 var2 && var2.method_5805()) {
         class_243 var3 = var2.method_5720().method_18805(1.0, 0.0, 1.0);
         class_243 var4 = girl.method_19538().method_1020(var2.method_19538()).method_18805(1.0, 0.0, 1.0);
         if (!(var3.method_1027() < 1.0E-4) && !(var4.method_1027() < 1.0E-4)) {
            if (!(var3.method_1029().method_1026(var4.method_1029()) > -0.3)) {
               float var5 = (float)(girl.method_26825(class_5134.field_23721) * 0.5);
               var2.field_6008 = 0;
               var2.method_5643(girl.method_48923().method_48812(girl), var5);
               if (girl.method_37908() instanceof class_3218 var6
                  && zr.ready(girl, "sneak_line", zr.now(var6))
                  && girl.method_35057() instanceof class_3222 var7
                  && var7.method_5858(girl) < 576.0) {
                  zr.cooldown(girl, "sneak_line", zr.now(var6), 800);
                  girl.sayTo(var7, zr.pick(girl, yn.traitSneak()), SpeechPriority.REACTION, "ffoxy_sneak");
               }
            }
         }
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      Long var4 = FROZEN.get(girl.method_5667());
      if (var4 != null && now >= var4) {
         FROZEN.remove(girl.method_5667());
         if (!HIDING.containsKey(girl.method_5667())) {
            girl.setFrozen(false);
         }
      }

      yl var5 = HIDING.get(girl.method_5667());
      if (var5 != null) {
         class_3222 var6 = girl.method_35057() instanceof class_3222 var7 && var7.method_5667().equals(var5.owner()) ? var7 : null;
         if (var6 != null && var6.method_37908() == world) {
            double var10 = Math.sqrt(var6.method_5858(girl));
            if (var10 <= 2.5) {
               endHide(girl);
               girl.requestAction("laugh");
               girl.triggerGiftWowFace(50);
               var6.method_7255(20);
               girl.sayTo(var6, zr.pick(girl, yn.hideFound()));
               zr.addScale(girl, var6, 10.0F);
            } else if (now >= var5.until()) {
               endHide(girl);
               girl.sayTo(var6, zr.pick(girl, yn.hideLost()));
               zr.addScale(girl, var6, -3.0F);
            } else {
               if (now >= var5.hint()) {
                  boolean var9 = var10 < var5.lastDist() - 0.5 || var10 < 6.0;
                  girl.sayTo(var6, zr.pick(girl, var9 ? yn.hideWarm() : yn.hideCold()));
                  HIDING.put(girl.method_5667(), new yl(var5.owner(), var5.until(), now + 300L, var10));
               }
            }
         } else {
            endHide(girl);
         }
      }
   }

   private static void endHide(xY girl) {
      HIDING.remove(girl.method_5667());
      if (!FROZEN.containsKey(girl.method_5667())) {
         girl.setFrozen(false);
      }
   }

   private static boolean holdsLight(class_3222 owner) {
      for (class_1799 var4 : new class_1799[]{owner.method_6047(), owner.method_6079()}) {
         if (var4.method_31574(class_1802.field_8810)
            || var4.method_31574(class_1802.field_22001)
            || var4.method_31574(class_1802.field_16539)
            || var4.method_31574(class_1802.field_22016)
            || var4.method_31574(class_1802.field_8801)
            || var4.method_31574(class_1802.field_22017)) {
            return true;
         }
      }

      return false;
   }
}
