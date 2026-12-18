package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5134;
import net.minecraft.class_1322.class_1323;
import ru.bonfiemod.chatter.SpeechPriority;

public final class zE {
   public static final int HUNT_MIN_TICKS = 3600;
   public static final double RAGE_SPEED = 1.8;
   public static final double SPEED_BOOST = 0.4;
   public static final int RAGE_COOLDOWN = 300;
   public static final double HUNT_RADIUS = 16.0;
   public static final double OWNER_RADIUS = 32.0;
   public static final int PUNCH_HIT_TICK = 13;
   public static final double PUNCH_REACH = 2.4;
   static final String[] LAUGH_LINES = new String[]{
      "bonfie.vilma.prey_laugh.1",
      "bonfie.vilma.prey_laugh.2",
      "bonfie.vilma.prey_laugh.3",
      "bonfie.vilma.prey_laugh.4",
      "bonfie.vilma.prey_laugh.5",
      "bonfie.vilma.prey_laugh.6"
   };
   public static final float PUNCH_DAMAGE = 4.0F;
   public static final double STRIKE_REACH = 2.6;
   public static final double RAGE_RADIUS = 20.0;
   public static final int PUNCH_TICKS = 28;
   static final String[] JEALOUS_LINES = new String[]{
      "bonfie.vilma.jealous.1",
      "bonfie.vilma.jealous.2",
      "bonfie.vilma.jealous.3",
      "bonfie.vilma.jealous.4",
      "bonfie.vilma.jealous.5",
      "bonfie.vilma.jealous.6"
   };
   public static final int HUNT_MAX_TICKS = 7200;
   public static final int STUPOR_TICKS = 600;
   public static final double HUNT_SPEED = 1.6;
   public static final int RAGE_TIMEOUT = 200;
   public static final String PUNCH_CLIP = "vilma_face_punch";
   public static final int HUNT_TIMEOUT = 240;
   private static final UUID SPEED_ID = UUID.fromString("b6f0c4a1-3e2d-4f19-9c55-5a0d1e7a2f41");
   private static final Map<UUID, Long> NEXT_HUNT = new HashMap<>();
   public static final float STRIKE_DAMAGE = 70.0F;

   static void hitGirl(xY springy, GirlEntity victim) {
      if (springy.method_37908() instanceof class_3218 var2
         && zz.isScary(springy)
         && victim.method_37908() == var2
         && !(victim.method_5858(springy) > 20.25)
         && canBeVictim(victim, springy)) {
         float var6 = victim.method_6032();
         if (var6 > 1.0F) {
            victim.field_6008 = 0;
            victim.method_5643(zD.axeSource(var2, springy), 0.01F);
         }

         if (victim.method_5805()) {
            victim.method_6033(strikeHealth(var6));
         }

         zQ.boneCrunch(var2, victim);
         laugh(var2, springy, 12);
         zz.struck(victim, true);
         if (springy.method_35057() instanceof class_3222 var4 && var4.method_37908() == var2 && var4.method_5858(springy) < 1024.0) {
            springy.sayTo(var4, zr.pick(springy, LAUGH_LINES), SpeechPriority.REACTION, "vilma_prey_laugh");
         }
      }
   }

   static void punch(xY springy, class_3222 player) {
      if (springy.method_37908() instanceof class_3218 var2
         && player.method_5805()
         && !player.method_7325()
         && zz.isScary(springy)
         && player.method_37908() == var2
         && !(player.method_5858(springy) > 16.0)) {
         if (!player.method_7337() && !player.method_7325()) {
            float var4 = player.method_6032();
            if (var4 > 1.0F) {
               player.field_6008 = 0;
               player.method_5643(var2.method_48963().method_48812(springy), 0.01F);
            }

            if (player.method_5805()) {
               player.method_6033(punchHealth(var4));
            }

            zQ.markHurt(player);
         }

         player.method_6092(new class_1293(sS.STUPOR, 600, 0));
         player.method_6092(new class_1293(class_1294.field_5909, 600, 3));
         player.method_6092(new class_1293(class_1294.field_38092, 80, 0));
         var2.method_43128(
            null, player.method_23317(), player.method_23320(), player.method_23321(), class_3417.field_14967, class_3419.field_15251, 1.2F, 0.6F
         );
         var2.method_43128(
            null, player.method_23317(), player.method_23320(), player.method_23321(), class_3417.field_38075, class_3419.field_15251, 0.45F, 1.5F
         );
         var2.method_43128(
            null, springy.method_23317(), springy.method_23320(), springy.method_23321(), Hn.SPRINGY_COME_BACK, class_3419.field_15251, 1.0F, 0.9F
         );
         var2.method_43128(
            null, player.method_23317(), player.method_23320(), player.method_23321(), class_3417.field_14999, class_3419.field_15251, 1.0F, 0.7F
         );
         var2.method_14199(class_2398.field_11209, player.method_23317(), player.method_23320(), player.method_23321(), 6, 0.2, 0.2, 0.2, 0.1);
         springy.sayTo(player, zr.pick(springy, JEALOUS_LINES), SpeechPriority.URGENT, "vilma_jealous");
         laugh(var2, springy, 15);
      }
   }

   static void laugh(class_3218 world, xY springy, int clipLeft) {
      world.method_43128(
         null,
         springy.method_23317(),
         springy.method_23320(),
         springy.method_23321(),
         class_3417.field_19153,
         class_3419.field_15251,
         1.1F,
         0.55F + springy.method_6051().method_43057() * 0.1F
      );
      long var3 = zr.now(world);
      zQ.later(var3, clipLeft, () -> {
         if (springy.method_5805()) {
            springy.requestActionForced("laugh");
         }
      });
   }

   static void boost(xY springy, boolean on) {
      class_1324 var2 = springy.method_5996(class_5134.field_23719);
      if (var2 != null) {
         if (var2.method_6199(SPEED_ID) != null) {
            var2.method_6200(SPEED_ID);
         }

         if (on) {
            var2.method_26835(new class_1322(SPEED_ID, "springy_hunt", 0.4, class_1323.field_6330));
         }
      }
   }

   static void scheduleNextHunt(xY springy, long now, int min, int spread) {
      NEXT_HUNT.put(springy.method_5667(), now + min + springy.method_6051().method_43048(Math.max(1, spread)));
   }

   private zE() {
   }

   static boolean huntDue(xY springy, long now) {
      Long var3 = NEXT_HUNT.get(springy.method_5667());
      if (var3 == null) {
         NEXT_HUNT.put(springy.method_5667(), now + 2400L + springy.method_6051().method_43048(2400));
         return false;
      } else {
         return now >= var3;
      }
   }

   public static boolean inContactWith(GirlEntity g, class_1657 p) {
      if (g != null && p != null && g.method_5805()) {
         if (g.inContactSequence() && !g.isContactApproaching() && g.getContactPlayer() == p) {
            return true;
         } else if (tP.active(g) && g.getLapPlayerId() == p.method_5628()) {
            return true;
         } else if (Fb.active(g) && g.getPattyPlayer() == p.method_5628()) {
            return true;
         } else if (g.getHandHolderId() == p.method_5628()) {
            return true;
         } else if (g.isDirectTouched() && g.getMenuFocusPlayer() == p) {
            return true;
         } else {
            return p.method_5854() != g && !g.method_5626(p) ? p instanceof class_3222 var2 && Hm.partner(var2) == g : true;
         }
      } else {
         return false;
      }
   }

   public static float strikeHealth(float health) {
      return Math.min(health, Math.max(1.0F, health - 70.0F));
   }

   public static float punchHealth(float health) {
      return Math.min(health, Math.max(1.0F, health - 4.0F));
   }

   public static void interrupt(GirlEntity g, class_3222 p) {
      if (g.inContactSequence() && g.getContactPlayer() == p) {
         g.clearContactSequence();
         Ev.sendSleepCutsceneEnd(p);
         Ev.broadcastSleepClipStop(p, g);
      }

      if (tP.active(g) && g.getLapPlayerId() == p.method_5628()) {
         tP.stop(g);
      }

      if (Fb.active(g) && g.getPattyPlayer() == p.method_5628()) {
         Fb.requestQuit(p);
         Fb.stop(g);
      }

      if (g.getHandHolderId() == p.method_5628()) {
         tL.stop(g);
      }

      if (g.isDirectTouched()) {
         g.clearDirectTouch(p);
      }

      if (Hm.partner(p) == g) {
         Hm.abort(p);
      }

      if (p.method_5854() == g) {
         p.method_5848();
      }

      g.requestActionForced("shiver");
      zz.struck(g, true);
   }

   static boolean canBeVictim(GirlEntity v, xY springy) {
      if (v != springy && !zz.isSpringy(v) && v.method_5805() && !v.method_31481()) {
         if (v.isPoweredOff() || v.isDlcDormant() || v.isAwaitingBoot() || v.method_6032() <= 1.5F) {
            return false;
         } else if (!v.isInPairScene()
            && !v.isInNovelScene()
            && !v.method_5765()
            && !v.method_5782()
            && !v.method_6113()
            && !v.isLyingInBed()
            && !v.isDirectTouched()) {
            return v.method_35057() instanceof class_3222 var2 && Gu.watching(var2) ? false : springy.method_6057(v);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static void clearTransientState() {
      NEXT_HUNT.clear();
   }

   static GirlEntity contactPartner(class_3222 player, xY springy) {
      for (GirlEntity var3 : player.method_37908().method_8390(GirlEntity.class, player.method_5829().method_1014(6.0), g -> g != springy && !zz.isSpringy(g))) {
         if (inContactWith(var3, player)) {
            return var3;
         }
      }

      return null;
   }

   static GirlEntity pickVictim(xY springy) {
      GirlEntity var1 = null;
      double var2 = 256.0;

      for (GirlEntity var5 : springy.method_37908().method_8390(GirlEntity.class, springy.method_5829().method_1014(16.0), v -> canBeVictim(v, springy))) {
         double var6 = var5.method_5858(springy);
         if (var6 < var2) {
            var2 = var6;
            var1 = var5;
         }
      }

      return var1;
   }
}
