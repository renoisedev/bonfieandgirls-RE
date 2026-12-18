package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1646;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5250;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.GirlStyle;

public final class yq {
   private static final int LAUGH_HEAL_COOLDOWN = 2400;
   private static final int PARTY_COOLDOWN = 6000;
   private static final Map<UUID, Long> PRIZE_DAY = new HashMap<>();
   private static final int SHOW_COOLDOWN = 1200;
   private static final Object[][] TASKS = new Object[][]{
      {class_1802.field_8279, 1},
      {class_1802.field_8861, 6},
      {class_1802.field_8803, 1},
      {class_1802.field_8583, 4},
      {class_1802.field_20412, 16},
      {class_1802.field_8229, 2},
      {class_1802.field_8491, 3},
      {class_1802.field_8880, 3},
      {class_1802.field_8600, 8},
      {class_1802.field_8810, 4},
      {class_1802.field_8179, 3},
      {class_1802.field_17531, 4},
      {class_1802.field_8276, 2},
      {class_1802.field_8606, 2},
      {class_1802.field_8153, 2},
      {class_1802.field_8745, 1}
   };
   static final int CONTEST_TICKS = 1200;
   private static final Map<UUID, yp> SHOWS = new HashMap<>();
   private static final int CONTEST_COOLDOWN = 3600;
   private static final Object[][] PRIZES = new Object[][]{
      {class_1802.field_8423, 4, 8, 1},
      {class_1802.field_17534, 1, 1, 1},
      {class_1802.field_8639, 3, 6, 1},
      {class_1802.field_8071, 2, 4, 1},
      {class_1802.field_8687, 1, 3, 2},
      {class_1802.field_8287, 2, 5, 2},
      {class_1802.field_8448, 1, 1, 2},
      {class_1802.field_8463, 1, 1, 3},
      {class_1802.field_8477, 1, 1, 3}
   };
   private static final int HERO_COOLDOWN = 24000;
   private static final Map<UUID, yo> CONTESTS = new HashMap<>();

   private static void give(class_3222 owner, List<class_1799> items) {
      for (class_1799 var3 : items) {
         class_1799 var4 = var3.method_7972();
         if (!owner.method_31548().method_7394(var4)) {
            owner.method_7328(var4, false);
         }
      }
   }

   private static void party(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "party", now, yr.cooldown())) {
         zr.cooldown(girl, "party", now, 6000);
         world.method_14199(class_2398.field_11248, girl.method_23317(), girl.method_23323(1.4), girl.method_23321(), 60, 1.2, 0.8, 1.2, 0.08);
         world.method_14199(class_2398.field_11224, girl.method_23317(), girl.method_23323(1.2), girl.method_23321(), 10, 1.0, 0.5, 1.0, 1.0);
         world.method_8396(null, girl.method_24515(), class_3417.field_15188, class_3419.field_15254, 1.2F, 1.0F);
         world.method_8396(null, girl.method_24515(), class_3417.field_14800, class_3419.field_15254, 1.0F, 1.1F);
         if (owner.method_37908() == world && owner.method_5858(girl) <= 256.0) {
            zr.hidden(owner, class_1294.field_5904, 1200, 0);
            zr.hidden(owner, class_1294.field_5913, 1200, 0);
         }

         for (class_1646 var6 : world.method_8390(class_1646.class, girl.method_5829().method_1014(16.0), class_1297::method_5805)) {
            zr.hidden(var6, class_1294.field_5904, 1200, 0);
            zr.hidden(var6, class_1294.field_5913, 1200, 0);
            world.method_14199(class_2398.field_11211, var6.method_23317(), var6.method_23320() + 0.3, var6.method_23321(), 4, 0.3, 0.2, 0.3, 0.0);
         }

         Ed.onPositiveInteraction(girl, 3.0F);
         girl.requestAction("chiku_clap");
         girl.sayTo(owner, zr.pick(girl, yr.party()));
         zr.addScale(girl, owner, 6.0F);
      }
   }

   private static void contest(xY girl, class_3222 owner, long now) {
      if (CONTESTS.containsKey(girl.method_5667())) {
         girl.sayTo(owner, zr.pick(girl, yr.contestActive()));
      } else if (!zr.waiting(girl, owner, "contest", now, yr.cooldown())) {
         zr.cooldown(girl, "contest", now, 3600);
         Object[] var4 = TASKS[girl.method_6051().method_43048(TASKS.length)];
         class_1792 var5 = (class_1792)var4[0];
         int var6 = (Integer)var4[1];
         CONTESTS.put(girl.method_5667(), new yo(var5, var6, now + 1200L));
         girl.requestAction("wave");
         girl.sayTo(
            owner,
            class_2561.method_43469(
               zr.pick(girl, yr.contestStart()),
               new Object[]{class_2561.method_43469("bonfie.ffreddy.ability.task", new Object[]{var6, new class_1799(var5).method_7964()})}
            )
         );
      }
   }

   private static void prize(class_3218 world, xY girl, class_3222 owner) {
      long var3 = world.method_8532() / 24000L;
      Long var5 = PRIZE_DAY.get(girl.method_5667());
      if (var5 != null && var5 == var3) {
         girl.sayTo(owner, zr.pick(girl, yr.prizeWait()));
      } else {
         PRIZE_DAY.put(girl.method_5667(), var3);
         int var6 = girl.sisterScale().tier() >= 3 ? 3 : 2;
         List var7 = rollPrize(girl, var6);
         class_5250 var8 = class_2561.method_43473();

         for (int var9 = 0; var9 < var7.size(); var9++) {
            if (var9 > 0) {
               var8.method_10852(class_2561.method_43471("bonfie.ffreddy.ability.list_sep"));
            }

            class_1799 var10 = (class_1799)var7.get(var9);
            var8.method_10852(class_2561.method_43469("bonfie.ffreddy.ability.task", new Object[]{var10.method_7947(), var10.method_7964()}));
         }

         give(owner, var7);
         girl.requestAction("gift_soft");
         girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, yr.prize()), new Object[]{var8}));
      }
   }

   static boolean handIn(xY girl, class_3222 owner, class_1799 stack) {
      yo var3 = CONTESTS.get(girl.method_5667());
      if (var3 != null && stack.method_31574(var3.item())) {
         if (stack.method_7947() < var3.count()) {
            return false;
         } else {
            if (!owner.method_31549().field_7477) {
               stack.method_7934(var3.count());
            }

            CONTESTS.remove(girl.method_5667());
            List var4 = rollPrize(girl, 1);
            give(owner, var4);
            owner.method_7255(15);
            girl.requestAction("laugh");
            girl.sayTo(owner, zr.pick(girl, yr.contestWin()));
            zr.addScale(girl, owner, 8.0F);
            return true;
         }
      } else {
         return false;
      }
   }

   private static String puppet(xY girl) {
      GirlStyle var1 = girl.getStyle();
      if (var1 == GirlStyle.FFREDDY_BONBON) {
         return "bonbon";
      } else {
         return var1 == GirlStyle.FFREDDY_BONNET ? "bonnet" : "solo";
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "ffreddy_party":
            party(world, girl, owner, now);
            break;
         case "ffreddy_show":
            show(girl, owner, now);
            break;
         case "ffreddy_contest":
            contest(girl, owner, now);
            break;
         case "ffreddy_prize":
            prize(world, girl, owner);
      }
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      class_3222 var4 = girl.method_35057() instanceof class_3222 var5 ? var5 : null;
      yp var7 = SHOWS.get(girl.method_5667());
      if (var7 != null && now >= var7.at()) {
         if (var7.next() < var7.lines().length && var4 != null) {
            girl.sayTo(var4, var7.lines()[var7.next()]);
            girl.requestAction(var7.next() % 2 == 0 ? "head_tilt_left" : "head_tilt_right");
            SHOWS.put(girl.method_5667(), new yp(var7.lines(), var7.next() + 1, now + 50L));
         } else {
            SHOWS.remove(girl.method_5667());
         }
      }

      yo var8 = CONTESTS.get(girl.method_5667());
      if (var8 != null && now >= var8.until()) {
         CONTESTS.remove(girl.method_5667());
         if (var4 != null) {
            girl.sayTo(var4, zr.pick(girl, yr.contestFail()));
         }

         zr.addScale(girl, var4, -2.0F);
      }
   }

   private yq() {
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (now % 100L < 10L
         && zr.ready(girl, "hero", now)
         && owner.method_5858(girl) < 256.0
         && !world.method_8390(class_1646.class, girl.method_5829().method_1014(32.0), class_1297::method_5805).isEmpty()) {
         zr.cooldown(girl, "hero", now, 24000);
         zr.hidden(owner, class_1294.field_18980, 2400, 0);
         girl.sayTo(owner, zr.pick(girl, yr.traitHero()), SpeechPriority.REACTION, "ffreddy_hero");
      }

      if (owner.method_6032() < owner.method_6063() / 3.0F
         && owner.method_6032() > 0.0F
         && zr.ready(girl, "laugh_heal", now)
         && owner.method_5858(girl) < 256.0) {
         zr.cooldown(girl, "laugh_heal", now, 2400);
         zr.hidden(owner, class_1294.field_5924, 160, 1);
         girl.requestAction("laugh");
         girl.sayTo(owner, zr.pick(girl, yr.traitLaugh()), SpeechPriority.URGENT, "ffreddy_laugh_heal");
      }

      if (girl.method_6051().method_43057() < 0.0020833334F) {
         String var6 = puppet(girl);

         String[] var5 = switch (var6) {
            case "bonbon" -> yr.mannerBonbon();
            case "bonnet" -> yr.mannerBonnet();
            default -> yr.mannerSolo();
         };
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "ffreddy_puppet");
      }

      if (now % 600L < 10L && owner.method_5858(girl) > 576.0) {
         zr.addScale(girl, owner, -1.0F);
      }
   }

   private static void show(xY girl, class_3222 owner, long now) {
      if (SHOWS.containsKey(girl.method_5667()) || zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, yr.busy()));
      } else if (!zr.waiting(girl, owner, "show", now, yr.cooldown())) {
         zr.cooldown(girl, "show", now, 1200);
         String var5 = puppet(girl);

         String[][] var4 = switch (var5) {
            case "bonbon" -> yr.showsBonbon();
            case "bonnet" -> yr.showsBonnet();
            default -> yr.showsSolo();
         };
         String[] var7 = var4[girl.method_6051().method_43048(var4.length)];
         SHOWS.put(girl.method_5667(), new yp(var7, 0, now));
         girl.method_5942().method_6340();
         zr.addScale(girl, owner, 5.0F);
      }
   }

   static void onChat(class_3218 world, xY girl, class_3222 player, String text) {
      boolean var4 = text.contains("хах")
         || text.contains("хаха")
         || zr.word(text, "ха")
         || zr.word(text, "лол")
         || zr.word(text, "lol")
         || text.contains("haha")
         || zr.word(text, "xd")
         || zr.word(text, "ахах");
      if (var4) {
         long var5 = zr.now(world);
         if (zr.ready(girl, "laugh_chat", var5)) {
            zr.cooldown(girl, "laugh_chat", var5, 600);
            girl.requestAction("laugh");
            if (!u.get().isEnabled()) {
               girl.sayTo(player, zr.pick(girl, yr.mannerLaugh()), SpeechPriority.REACTION, "ffreddy_laugh");
            }

            zr.addScale(girl, player, 2.0F);
         }
      }
   }

   static void announce(class_3222 player, class_2561 title) {
      if (player.method_37908() instanceof class_3218 var2) {
         Iterator var7 = var2.method_18023(
               tU.FFREDDY, player.method_5829().method_1014(32.0), g -> g.method_5805() && g.method_6171(player) && !g.isPoweredOff() && !g.isDlcDormant()
            )
            .iterator();
         if (var7.hasNext()) {
            xY var4 = (xY)var7.next();
            long var5 = zr.now(var2);
            if (zr.ready(var4, "announce", var5)) {
               zr.cooldown(var4, "announce", var5, 200);
               player.method_7255(10);
               var4.requestAction("chiku_clap");
               var4.sayTo(
                  player,
                  class_2561.method_43469(
                     zr.pick(var4, yr.traitAnnounce()),
                     new Object[]{class_2561.method_43470("«").method_10852(title).method_10852(class_2561.method_43470("»"))}
                  ),
                  SpeechPriority.REACTION,
                  "ffreddy_announce"
               );
               zr.addScale(var4, player, 4.0F);
            }
         }
      }
   }

   private static List<class_1799> rollPrize(xY girl, int rolls) {
      int var2 = girl.sisterScale().tier();
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < rolls; var4++) {
         Object[] var5;
         do {
            var5 = PRIZES[girl.method_6051().method_43048(PRIZES.length)];
         } while (var5[3] > var2);

         int var6 = (Integer)var5[1];
         int var7 = (Integer)var5[2];
         var3.add(new class_1799((class_1792)var5[0], var6 + girl.method_6051().method_43048(var7 - var6 + 1)));
      }

      return var3;
   }

   static void bite(xY girl, class_1297 target) {
      if (!"solo".equals(puppet(girl)) && target instanceof class_1309 var2) {
         var2.method_5643(girl.method_48923().method_48812(girl), 3.0F);
         var2.method_6005(0.6, girl.method_23317() - var2.method_23317(), girl.method_23321() - var2.method_23321());
         if (girl.method_37908() instanceof class_3218 var3
            && zr.ready(girl, "bite_line", zr.now(var3))
            && girl.method_35057() instanceof class_3222 var4
            && var4.method_5858(girl) < 576.0) {
            zr.cooldown(girl, "bite_line", zr.now(var3), 800);
            girl.sayTo(var4, zr.pick(girl, yr.traitBite()), SpeechPriority.REACTION, "ffreddy_bite");
         }
      }
   }
}
