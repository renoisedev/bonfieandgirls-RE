package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_1799;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;

public final class yF {
   private static final Map<xY, Long> HALT = new WeakHashMap<>();
   private static final String[] ACTIONS = new String[]{
      "makima_halt", "makima_bang", "makima_verdict", "makima_contract", "makima_survey", "makima_formation", "makima_confiscate", "makima_recovery"
   };
   private static final class_1291[] HARMFUL = new class_1291[]{
      class_1294.field_5899,
      class_1294.field_5920,
      class_1294.field_5919,
      class_1294.field_5911,
      class_1294.field_5909,
      class_1294.field_5901,
      class_1294.field_5903,
      class_1294.field_5916
   };

   private static boolean needsCare(class_1309 entity) {
      if (!(entity.method_6032() < entity.method_6063()) && !entity.method_5809()) {
         for (class_1291 var4 : HARMFUL) {
            if (entity.method_6059(var4)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static void formation(class_3218 world, xY girl, class_3222 owner, long now) {
      finish(girl, owner, "makima_formation", now, 150, "makima_formation");
      List var5 = allies(world, girl, owner);

      for (class_1309 var7 : var5) {
         zr.hidden(var7, class_1294.field_5910, 900, 1);
         zr.hidden(var7, class_1294.field_5904, 900, 1);
         zr.hidden(var7, class_1294.field_5917, 900, 1);
      }

      girl.sayTo(owner, class_2561.method_43469(yG.key("ability.formation"), new Object[]{var5.size()}));
   }

   private static void finish(xY girl, class_3222 owner, String action, long now, int seconds, String animation) {
      zr.cooldown(girl, action, now, seconds * 20);
      zr.cooldown(girl, "makima_orders", now, 60);
      girl.requestAction(animation);
      zr.addScale(girl, owner, 2.0F);
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      if (Arrays.asList(ACTIONS).contains(action)) {
         if (girl.method_5805()
            && owner.method_5805()
            && girl.method_6171(owner)
            && owner.method_37908() == world
            && !(owner.method_5858(girl) > 1024.0)
            && !girl.isDlcDormant()) {
            if (zr.busy(girl) || girl.isActionPlaying()) {
               girl.sayTo(owner, zr.pick(girl, yG.busy()));
            } else if (!zr.waiting(girl, owner, "makima_orders", now, yG.cooldown())) {
               if (!zr.waiting(girl, owner, action, now, yG.cooldown())) {
                  switch (action) {
                     case "makima_halt":
                        halt(world, girl, owner, now);
                        break;
                     case "makima_bang":
                        strike(world, girl, owner, now, false);
                        break;
                     case "makima_verdict":
                        strike(world, girl, owner, now, true);
                        break;
                     case "makima_contract":
                        contract(world, girl, owner, now);
                        break;
                     case "makima_survey":
                        survey(world, girl, owner, now);
                        break;
                     case "makima_formation":
                        formation(world, girl, owner, now);
                        break;
                     case "makima_confiscate":
                        confiscate(world, girl, owner, now);
                        break;
                     case "makima_recovery":
                        recovery(world, girl, owner, now);
                  }
               }
            }
         }
      }
   }

   private static void halt(class_3218 world, xY girl, class_3222 owner, long now) {
      List var5 = visibleEnemies(world, girl, 14.0);
      if (var5.isEmpty()) {
         none(girl, owner);
      } else {
         finish(girl, owner, "makima_halt", now, 80, "makima_order");
         HALT.put(girl, now + 160L);

         for (class_1308 var7 : var5) {
            stop(var7, 160);
         }

         girl.sayTo(owner, class_2561.method_43469(yG.key("ability.halt"), new Object[]{var5.size()}));
         world.method_14199(class_2398.field_11215, girl.method_23317(), girl.method_23320(), girl.method_23321(), 16, 0.4, 0.3, 0.4, 0.1);
      }
   }

   private static class_1308 aim(class_3218 world, xY girl, class_3222 owner, boolean verdict) {
      class_243 var4 = owner.method_33571();
      class_243 var5 = owner.method_5828(1.0F);
      class_1308 var6 = visibleEnemies(world, girl, 32.0).stream().filter(owner::method_6057).filter(e -> {
         class_243 var3 = e.method_5829().method_1005().method_1020(var4);
         return var3.method_1027() <= 1024.0 && var3.method_1029().method_1026(var5) > 0.94;
      }).min(Comparator.comparingDouble(owner::method_5858)).orElse(null);
      if (var6 != null) {
         return var6;
      } else {
         return !(
               girl.method_5968() instanceof class_1308 var7
                  && var7 instanceof class_1569
                  && var7.method_5805()
                  && var7.method_37908() == world
                  && !var7.method_5722(girl)
                  && girl.method_5858(var7) <= 1024.0
                  && owner.method_5858(var7) <= 1024.0
                  && girl.method_6057(var7)
                  && owner.method_6057(var7)
                  && (!verdict || var7.method_6032() <= var7.method_6063() * 0.35F)
            )
            ? null
            : var7;
      }
   }

   private static void contract(class_3218 world, xY girl, class_3222 owner, long now) {
      finish(girl, owner, "makima_contract", now, 180, "makima_contract");
      zr.hidden(owner, class_1294.field_5898, 1200, 3);
      zr.hidden(owner, class_1294.field_5907, 1200, 1);
      zr.hidden(owner, class_1294.field_5918, 1200, 0);
      world.method_14199(class_2398.field_11207, owner.method_23317(), owner.method_23323(0.5), owner.method_23321(), 14, 0.4, 0.5, 0.4, 0.02);
      girl.sayTo(owner, yG.key("ability.contract"));
   }

   private static List<class_1309> allies(class_3218 world, xY girl, class_3222 owner) {
      ArrayList var3 = new ArrayList();
      if (owner.method_5858(girl) <= 400.0) {
         var3.add(owner);
      }

      var3.addAll(
         world.method_8390(
            GirlEntity.class,
            girl.method_5829().method_1014(20.0),
            g -> g.method_5805() && g.method_6171(owner) && !g.isDlcDormant() && !g.isPoweredOff() && girl.method_5858(g) <= 400.0
         )
      );
      return var3;
   }

   private static void confiscate(class_3218 world, xY girl, class_3222 owner, long now) {
      int var5 = 0;

      for (class_1542 var7 : world.method_8390(
         class_1542.class,
         girl.method_5829().method_1014(16.0),
         e -> e.method_5805() && !e.method_6977() && girl.method_5858(e) <= 256.0 && girl.method_6057(e)
      )) {
         class_2487 var8 = new class_2487();
         var7.method_5652(var8);
         if ((!var8.method_25928("Owner") || var8.method_25926("Owner").equals(owner.method_5667()))
            && (!var8.method_25928("Thrower") || var8.method_25926("Thrower").equals(owner.method_5667()))) {
            class_1799 var9 = var7.method_6983();
            int var10 = var9.method_7947();
            owner.method_31548().method_7394(var9);
            var5 += var10 - var9.method_7947();
            if (var9.method_7960()) {
               var7.method_31472();
            } else {
               var7.method_6979(var9);
            }
         }
      }

      if (var5 == 0) {
         girl.sayTo(owner, yG.key("ability.confiscate_none"));
      } else {
         finish(girl, owner, "makima_confiscate", now, 25, "makima_order");
         world.method_8396(null, owner.method_24515(), class_3417.field_15197, class_3419.field_15248, 0.6F, 0.9F);
         girl.sayTo(owner, class_2561.method_43469(yG.key("ability.confiscate"), new Object[]{var5}));
      }
   }

   private static void strike(class_3218 world, xY girl, class_3222 owner, long now, boolean verdict) {
      class_1308 var6 = aim(world, girl, owner, verdict);
      if (var6 == null) {
         none(girl, owner);
      } else if (verdict && var6.method_6032() > var6.method_6063() * 0.35F) {
         girl.sayTo(owner, yG.key("ability.verdict_healthy"));
      } else {
         float var7 = verdict ? Math.min(80.0F, Math.max(40.0F, var6.method_6032() + 1.0F)) : 32.0F;
         if (!var6.method_5643(world.method_48963().method_48802(owner), var7)) {
            girl.sayTo(owner, yG.key("ability.resisted"));
         } else {
            finish(girl, owner, verdict ? "makima_verdict" : "makima_bang", now, verdict ? 90 : 35, verdict ? "makima_verdict" : "makima_bang");
            var6.method_6005(0.8, girl.method_23317() - var6.method_23317(), girl.method_23321() - var6.method_23321());
            world.method_14199(class_2398.field_11205, var6.method_23317(), var6.method_23323(0.5), var6.method_23321(), 18, 0.3, 0.3, 0.3, 0.1);
            world.method_8396(null, var6.method_24515(), class_3417.field_38830, class_3419.field_15254, 0.45F, 1.5F);
            girl.sayTo(owner, yG.key(verdict ? "ability.verdict" : "ability.bang"));
         }
      }
   }

   public static String[] actions() {
      return (String[])ACTIONS.clone();
   }

   private static void recovery(class_3218 world, xY girl, class_3222 owner, long now) {
      List var5 = allies(world, girl, owner).stream().filter(yF::needsCare).toList();
      if (var5.isEmpty()) {
         girl.sayTo(owner, yG.key("ability.recovery_none"));
      } else {
         finish(girl, owner, "makima_recovery", now, 120, "makima_contract");

         for (class_1309 var7 : var5) {
            var7.method_6025(Math.max(12.0F, var7.method_6063() * 0.4F));

            for (class_1291 var11 : HARMFUL) {
               var7.method_6016(var11);
            }

            var7.method_5646();
            zr.hidden(var7, class_1294.field_5924, 240, 1);
            world.method_14199(class_2398.field_11201, var7.method_23317(), var7.method_23323(0.7), var7.method_23321(), 3, 0.3, 0.2, 0.3, 0.0);
         }

         girl.sayTo(owner, class_2561.method_43469(yG.key("ability.recovery"), new Object[]{var5.size()}));
      }
   }

   private static void stop(class_1308 foe, int ticks) {
      foe.method_5980(null);
      foe.method_5942().method_6340();
      zr.hidden(foe, class_1294.field_5909, ticks, 6);
      zr.hidden(foe, class_1294.field_5911, ticks, 2);
   }

   private static List<class_1308> visibleEnemies(class_3218 world, xY girl, double radius) {
      return world.method_8390(
         class_1308.class,
         girl.method_5829().method_1014(radius),
         e -> e.method_5805() && e instanceof class_1569 && !e.method_5722(girl) && girl.method_5858(e) <= radius * radius && girl.method_6057(e)
      );
   }

   private static void none(xY girl, class_3222 owner) {
      girl.sayTo(owner, zr.pick(girl, yG.noTarget()));
   }

   private yF() {
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (now % 600L < 10L && owner.method_5858(girl) <= 144.0) {
         zr.addScale(girl, owner, 0.3F);
      }
   }

   private static void survey(class_3218 world, xY girl, class_3222 owner, long now) {
      List var5 = visibleEnemies(world, girl, 48.0);
      if (var5.isEmpty()) {
         none(girl, owner);
      } else {
         finish(girl, owner, "makima_survey", now, 45, "makima_survey");

         for (class_1308 var7 : var5) {
            zr.hidden(var7, class_1294.field_5912, 600, 0);
         }

         class_1308 var8 = var5.stream().min(Comparator.comparingDouble(owner::method_5858)).orElseThrow();
         girl.sayTo(
            owner, class_2561.method_43469(yG.key("ability.survey"), new Object[]{var5.size(), var8.method_5476(), (int)Math.ceil(owner.method_5739(var8))})
         );
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      Long var4 = HALT.get(girl);
      if (var4 != null) {
         if (now < var4 && girl.method_5805() && !girl.isPoweredOff() && !girl.isDlcDormant()) {
            for (class_1308 var6 : visibleEnemies(world, girl, 14.0)) {
               stop(var6, (int)(var4 - now));
            }
         } else {
            HALT.remove(girl);
         }
      }
   }
}
