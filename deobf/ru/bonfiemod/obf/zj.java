package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1661;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3532;
import net.minecraft.class_5268;
import net.minecraft.class_7923;
import ru.bonfiemod.chatter.SpeechPriority;

public final class zj {
   private static final Map<UUID, zi> HOLO = new HashMap<>();
   private static final int PHANTOM_TICKS = 72000;
   static final double HOLO_RADIUS = 16.0;
   static final double SCAN_RADIUS = 24.0;
   private static final int FORECAST_COOLDOWN = 600;
   private static final int OPTIMIZE_COOLDOWN = 600;
   private static final int HOLO_COOLDOWN = 2400;
   private static final int SCAN_COOLDOWN = 1200;

   private static int category(class_1799 s) {
      if (s.method_7909() instanceof class_1747) {
         return 0;
      } else if (s.method_7963()) {
         return 1;
      } else {
         return s.method_19267() ? 2 : 3;
      }
   }

   private zj() {
   }

   private static boolean rainSoon(class_3218 world) {
      if (!world.method_8419() && !world.method_8546()) {
         if (world.method_27983() != class_1937.field_25179) {
            return false;
         } else {
            class_5268 var1 = world.method_8503().method_27728().method_27859();
            return var1.method_155() <= 0 && var1.method_190() < 3600;
         }
      } else {
         return true;
      }
   }

   private static void forecast(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "forecast", now, zk.cooldown())) {
         zr.cooldown(girl, "forecast", now, 600);
         girl.sayTo(owner, zr.pick(girl, zk.abilityForecast()));
         long var5 = Math.floorMod(world.method_8532(), 24000L);
         if (var5 < 12000L) {
            girl.sayTo(
               owner,
               class_2561.method_43469(
                  zr.pick(girl, zk.abilityForecastDay()), new Object[]{Math.max(1, class_3532.method_15386((float)(12000L - var5) / 1200.0F))}
               )
            );
         } else {
            girl.sayTo(
               owner,
               class_2561.method_43469(
                  zr.pick(girl, zk.abilityForecastNight()), new Object[]{Math.max(1, class_3532.method_15386((float)(24000L - var5) / 1200.0F))}
               )
            );
         }

         if (rainSoon(world)) {
            girl.sayTo(owner, zr.pick(girl, zk.abilityForecastRain()));
         }

         int var7 = owner.method_14248().method_15025(class_3468.field_15419.method_14956(class_3468.field_15429));
         if (var7 >= 72000 && world.method_8597().comp_642()) {
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, zk.abilityForecastPhantom()), new Object[]{var7 / 24000}));
         }

         zr.addScale(girl, owner, 0.5F);
      }
   }

   private static void hologram(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "hologram", now, zk.cooldown())) {
         List var5 = zr.monsters(world, girl, 16.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, zk.abilityHologramNone()));
         } else {
            zr.cooldown(girl, "hologram", now, 2400);
            class_243 var6 = girl.method_5720().method_18805(1.0, 0.0, 1.0);
            if (var6.method_1027() < 1.0E-4) {
               var6 = new class_243(0.0, 0.0, 1.0);
            }

            class_243 var7 = girl.method_19538().method_1019(var6.method_1029().method_1021(6.0));
            class_243 var8 = zr.spotNear(world, girl, var7, girl.method_36454());
            if (var8 != null) {
               var7 = var8;
            }

            HOLO.put(girl.method_5667(), new zi(now + 120L, var7));
            lure(world, girl, var7);
            world.method_43128(null, var7.field_1352, var7.field_1351, var7.field_1350, class_3417.field_26980, class_3419.field_15254, 1.0F, 1.5F);
            girl.requestAction("hand_flex");
            girl.sayTo(owner, zr.pick(girl, zk.abilityHologram()));
            zr.addScale(girl, owner, 2.0F);
         }
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      zi var4 = HOLO.get(girl.method_5667());
      if (var4 != null) {
         if (now > var4.until()) {
            HOLO.remove(girl.method_5667());
         } else {
            lure(world, girl, var4.at());
         }
      }
   }

   static void onCare(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         zr.addScale(girl, null, 1.5F);
         long var6 = zr.now(var1);
         if (zr.ready(girl, "sync", var6) && girl.method_35057() instanceof class_3222 var4 && var4.method_37908() == var1 && var4.method_5858(girl) < 256.0) {
            zr.cooldown(girl, "sync", var6, 2400);
            girl.sayTo(var4, zr.pick(girl, zk.traitSync()), SpeechPriority.REACTION, "rorre_sync");
         }
      }
   }

   private static void lure(class_3218 world, xY girl, class_243 at) {
      world.method_14199(class_2398.field_11207, at.field_1352, at.field_1351 + 1.0, at.field_1350, 12, 0.25, 0.8, 0.25, 0.01);

      for (class_1308 var4 : zr.monsters(world, girl, 16.0)) {
         var4.method_5980(null);
         var4.method_5942().method_6337(at.field_1352, at.field_1351, at.field_1350, 1.2);
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.method_6051().method_43057() < 0.0013888889F) {
         String[] var5 = girl.method_6051().method_43056() ? zk.mannerNoted() : zk.mannerPercent();
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "rorre_manner");
      }

      if (now % 600L < 10L) {
         double var7 = owner.method_5858(girl);
         if (var7 > 1024.0) {
            zr.addScale(girl, owner, -0.5F);
         } else if (var7 < 100.0) {
            zr.addScale(girl, owner, 0.25F);
         }
      }
   }

   static void glitch(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         long var6 = zr.now(var1);
         if (zr.ready(girl, "glitch", var6)) {
            if (girl.method_35057() instanceof class_3222 var4 && var4.method_37908() == var1 && var4.method_5858(girl) < 576.0) {
               zr.cooldown(girl, "glitch", var6, 800);
               var1.method_14199(class_2398.field_29644, girl.method_23317(), girl.method_23323(0.7), girl.method_23321(), 12, 0.3, 0.5, 0.3, 0.05);
               girl.sayTo(var4, zr.pick(girl, zk.traitGlitch()), SpeechPriority.REACTION, "rorre_glitch");
            }
         }
      }
   }

   private static void optimize(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "optimize", now, zk.cooldown())) {
         zr.cooldown(girl, "optimize", now, 600);
         class_1661 var5 = owner.method_31548();
         class_1799[] var6 = new class_1799[27];
         ArrayList var7 = new ArrayList();

         for (int var8 = 9; var8 < 36; var8++) {
            class_1799 var9 = var5.method_5438(var8);
            var6[var8 - 9] = var9.method_7972();
            if (!var9.method_7960()) {
               class_1799 var10 = var9.method_7972();

               for (class_1799 var12 : var7) {
                  if (var10.method_7960()) {
                     break;
                  }

                  if (class_1799.method_31577(var12, var10) && var12.method_7947() < var12.method_7914()) {
                     int var13 = Math.min(var10.method_7947(), var12.method_7914() - var12.method_7947());
                     var12.method_7933(var13);
                     var10.method_7934(var13);
                  }
               }

               if (!var10.method_7960()) {
                  var7.add(var10);
               }
            }
         }

         var7.sort(
            Comparator.comparingInt(zj::category)
               .thenComparingInt(s -> class_7923.field_41178.method_10206(s.method_7909()))
               .thenComparing(Comparator.comparingInt(class_1799::method_7947).reversed())
         );
         int var14 = 0;

         for (int var15 = 0; var15 < 27; var15++) {
            class_1799 var16 = var15 < var7.size() ? (class_1799)var7.get(var15) : class_1799.field_8037;
            if (!class_1799.method_7973(var6[var15], var16)) {
               var14++;
            }

            var5.method_5447(9 + var15, var16);
         }

         var5.method_5431();
         world.method_8396(null, owner.method_24515(), (class_3414)class_3417.field_15015.comp_349(), class_3419.field_15254, 0.5F, 1.6F);
         girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, zk.abilityOptimize()), new Object[]{var14}));
         zr.addScale(girl, owner, 1.0F);
      }
   }

   private static void scan(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "scan", now, zk.cooldown())) {
         List var5 = zr.monsters(world, girl, 24.0);
         if (var5.isEmpty()) {
            girl.sayTo(owner, zr.pick(girl, zk.abilityScanNone()));
         } else {
            zr.cooldown(girl, "scan", now, 1200);

            for (class_1308 var7 : var5) {
               var7.method_6092(new class_1293(class_1294.field_5912, 200, 0, false, false, false));
            }

            world.method_8396(null, girl.method_24515(), class_3417.field_15045, class_3419.field_15254, 1.0F, 1.8F);
            girl.requestAction("look_around");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, zk.abilityScan()), new Object[]{var5.size()}));
            zr.addScale(girl, owner, 1.0F);
         }
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "rorre_scan":
            scan(world, girl, owner, now);
            break;
         case "rorre_forecast":
            forecast(world, girl, owner, now);
            break;
         case "rorre_hologram":
            hologram(world, girl, owner, now);
            break;
         case "rorre_optimize":
            optimize(world, girl, owner, now);
      }
   }
}
