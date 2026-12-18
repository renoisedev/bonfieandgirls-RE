package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_2902.class_2903;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class yh {
   private static final Set<UUID> UNDERGROUND = new HashSet<>();
   private static final int EXIT_COOLDOWN = 1200;
   private static final int WIRES_COOLDOWN = 600;
   private static final Map<UUID, Long> MASK_UNTIL = new HashMap<>();
   static final double WIRES_RADIUS = 12.0;
   static final int MASK_SECONDS = 15;
   private static final int MASK_COOLDOWN = 2400;
   static final int EXIT_RADIUS = 48;
   private static final int BORROW_COOLDOWN = 3600;

   private static void exit(class_3218 world, xY girl, class_3222 owner, long now) {
      class_2338 var5 = girl.method_24515();
      if (world.method_8597().comp_642() && !world.method_8597().comp_643() && !world.method_8311(var5.method_10084())) {
         if (!zr.waiting(girl, owner, "exit", now, yi.cooldown())) {
            int var6 = 0;
            int var7 = 0;
            int var8 = 0;
            double var9 = Double.MAX_VALUE;
            boolean var11 = false;

            for (byte var12 = 2; var12 <= 48; var12 += 2) {
               for (int var13 = -var12; var13 <= var12; var13 += 2) {
                  int[][] var14 = new int[][]{{var13, -var12}, {var13, var12}, {-var12, var13}, {var12, var13}};

                  for (int[] var18 : var14) {
                     int var19 = var5.method_10263() + var18[0];
                     int var20 = var5.method_10260() + var18[1];
                     if (world.method_8393(var19 >> 4, var20 >> 4)) {
                        int var21 = world.method_8624(class_2903.field_13203, var19, var20) - var5.method_10264();
                        double var22 = Math.sqrt(var18[0] * var18[0] + var18[1] * var18[1]) + Math.max(0, var21) * 2.0;
                        if (var22 < var9) {
                           var9 = var22;
                           var6 = var18[0];
                           var7 = var18[1];
                           var8 = Math.max(0, var21);
                           var11 = true;
                        }
                     }
                  }
               }
            }

            if (!var11) {
               girl.sayTo(owner, zr.pick(girl, yi.abilityExitNone()));
            } else {
               zr.cooldown(girl, "exit", now, 1200);
               girl.method_5988().method_20248(girl.method_23317() + var6, girl.method_23320(), girl.method_23321() + var7);
               girl.sayTo(
                  owner,
                  class_2561.method_43469(
                     zr.pick(girl, yi.abilityExit()), new Object[]{class_2561.method_43471(zr.direction(CompanionVariant.ENNI, var6, var7)), var8}
                  )
               );
            }
         }
      } else {
         girl.sayTo(owner, zr.pick(girl, yi.abilityExitNone()));
      }
   }

   static void voices(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         long var6 = zr.now(var1);
         if (zr.ready(girl, "voices", var6)) {
            if (girl.method_35057() instanceof class_3222 var4 && var4.method_37908() == var1 && var4.method_5858(girl) < 576.0) {
               zr.cooldown(girl, "voices", var6, 800);
               girl.sayTo(var4, zr.pick(girl, yi.traitVoices()), SpeechPriority.REACTION, "enni_voices");
            }
         }
      }
   }

   private static void mask(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "mask", now, yi.cooldown())) {
         zr.cooldown(girl, "mask", now, 2400);
         MASK_UNTIL.put(girl.method_5667(), now + 300L);
         zr.shedAggro(world, girl, 16.0);
         zr.shedAggro(world, owner, 16.0);
         world.method_14199(class_2398.field_11251, girl.method_23317(), girl.method_23320(), girl.method_23321(), 12, 0.2, 0.2, 0.2, 0.01);
         girl.requestAction("fix_hair");
         girl.sayTo(owner, zr.pick(girl, yi.abilityMask()));
         zr.addScale(girl, owner, 1.0F);
      }
   }

   private yh() {
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "enni_mask":
            mask(world, girl, owner, now);
            break;
         case "enni_wires":
            wires(world, girl, owner, now);
            break;
         case "enni_borrow":
            borrow(world, girl, owner, now);
            break;
         case "enni_exit":
            exit(world, girl, owner, now);
      }
   }

   private static void wires(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, yi.busy()));
      } else if (!zr.waiting(girl, owner, "wires", now, yi.cooldown())) {
         boolean var5 = owner.method_5869() || owner.method_5771();
         if (var5 && owner.method_37908() == world && owner.method_5858(girl) < 144.0) {
            class_243 var6 = zr.spotNear(world, girl, girl.method_19538(), girl.method_36454());
            if (var6 != null) {
               zr.cooldown(girl, "wires", now, 600);
               owner.method_5646();
               owner.method_5859(var6.field_1352, var6.field_1351, var6.field_1350);
               owner.field_6017 = 0.0F;
               spark(world, owner);
               girl.requestAction("hand_flex");
               girl.sayTo(owner, zr.pick(girl, yi.abilityWiresRescue()));
               zr.addScale(girl, owner, 3.0F);
               return;
            }
         }

         class_1308 var13 = null;
         double var7 = Double.MAX_VALUE;

         for (class_1308 var10 : zr.monsters(world, girl, 12.0)) {
            double var11 = var10.method_5858(girl);
            if (var11 > 6.25 && var11 < var7) {
               var7 = var11;
               var13 = var10;
            }
         }

         if (var13 == null) {
            girl.sayTo(owner, zr.pick(girl, yi.abilityWiresNone()));
         } else {
            zr.cooldown(girl, "wires", now, 600);
            class_243 var14 = girl.method_19538().method_1020(var13.method_19538());
            double var15 = Math.max(1.0, var14.method_1033());
            class_243 var12 = var14.method_1021(Math.min(1.6, var15 * 0.18) / var15).method_1031(0.0, 0.35, 0.0);
            var13.method_18799(var12);
            var13.field_6037 = true;
            var13.method_5942().method_6340();
            spark(world, var13);
            girl.method_5988().method_6226(var13, 30.0F, 30.0F);
            girl.requestAction("hand_flex");
            girl.sayTo(owner, zr.pick(girl, yi.abilityWires()));
            zr.addScale(girl, owner, 1.0F);
         }
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.method_6051().method_43057() < 0.0013888889F) {
         String[] var5 = girl.method_6051().method_43056() ? yi.mannerWe() : yi.mannerWires();
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "enni_manner");
      }

      if (world.method_8597().comp_642() && !world.method_8597().comp_643()) {
         class_2338 var7 = girl.method_24515().method_10086(2);
         boolean var6 = world.method_8311(var7);
         if (!var6 && girl.method_23318() < world.method_8615() - 4) {
            UNDERGROUND.add(girl.method_5667());
         } else if (var6 && UNDERGROUND.remove(girl.method_5667()) && zr.ready(girl, "outside", now)) {
            zr.cooldown(girl, "outside", now, 2400);
            girl.sayTo(owner, zr.pick(girl, yi.traitOutside()), SpeechPriority.REACTION, "enni_outside");
            zr.addScale(girl, owner, 2.0F);
         }
      }

      if (now % 600L < 10L) {
         double var8 = owner.method_5858(girl);
         if (var8 > 1024.0) {
            zr.addScale(girl, owner, -1.0F);
         } else if (var8 < 100.0) {
            zr.addScale(girl, owner, 0.4F);
         }
      }
   }

   private static void spark(class_3218 world, class_1297 who) {
      world.method_14199(class_2398.field_29644, who.method_23317(), who.method_23323(0.5), who.method_23321(), 16, 0.3, 0.5, 0.3, 0.1);
      world.method_8396(null, who.method_24515(), class_3417.field_24062, class_3419.field_15254, 1.0F, 0.8F);
   }

   private static void borrow(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "borrow", now, yi.cooldown())) {
         xY var5 = null;
         double var6 = Double.MAX_VALUE;

         for (xY var9 : world.method_8390(
            xY.class,
            girl.method_5829().method_1014(16.0),
            g -> g != girl
               && g.method_5805()
               && g.getVariant().isSisterLocation()
               && g.getVariant() != CompanionVariant.ENNI
               && !g.isPoweredOff()
               && !g.isDlcDormant()
         )) {
            double var10 = var9.method_5858(girl);
            if (var10 < var6) {
               var6 = var10;
               var5 = var9;
            }
         }

         if (var5 == null) {
            girl.sayTo(owner, zr.pick(girl, yi.abilityBorrowNone()));
         } else {
            zr.cooldown(girl, "borrow", now, 3600);
            switch (var5.getVariant()) {
               case BALLORA:
                  zr.hidden(owner, class_1294.field_5924, 200, 0);
                  break;
               case FFREDDY:
                  zr.hidden(owner, class_1294.field_5898, 600, 0);
                  break;
               case FFOXY:
                  zr.hidden(owner, class_1294.field_5905, 200, 0);
                  break;
               case LOLBIT:
                  zr.hidden(owner, class_1294.field_5926, 1200, 0);
                  break;
               case VILMA:
                  zr.hidden(owner, class_1294.field_5907, 300, 0);
                  break;
               case ELIZA:
                  owner.method_7344().method_7585(3, 0.4F);
                  break;
               default:
                  zr.hidden(owner, class_1294.field_5904, 300, 0);
            }

            spark(world, owner);
            girl.method_5988().method_6226(var5, 30.0F, 30.0F);
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yi.abilityBorrow()), new Object[]{var5.method_5476()}));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      Long var4 = MASK_UNTIL.get(girl.method_5667());
      if (var4 != null) {
         if (now > var4) {
            MASK_UNTIL.remove(girl.method_5667());
         } else {
            zr.shedAggro(world, girl, 16.0);
         }
      }
   }
}
