package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1293;
import net.minecraft.class_1588;
import net.minecraft.class_1928;
import net.minecraft.class_1937;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.scene.ContactGesture;

public final class Hm {
   public static final int SIT_TICKS = 20;
   private static final Map<UUID, Hl> ACTIVE = new HashMap<>();
   private static final int WALK_MIN = 40;
   private static final int WAKE_LIE_TICKS = 30;
   private static final double WALK_SLACK = 2.5;
   private static final int BUFF_DURATION_TICKS = 6000;
   private static final double WALK_TICKS_PER_BLOCK = 11.0;
   private static final int GIRL_GRACE = 200;
   public static final int LIE_TICKS = 30;
   public static final int TURN_TICKS = 20;
   private static final double DOOR_REACH = 1.1;
   private static final int WALK_MAX = (int)Math.ceil(825.0);
   private static final int WAKE_WALK_MAX = 120;
   private static final double PLAYER_ARRIVED = 0.6;
   private static final int PLAYER_LIE_DELAY = 25;
   private static final int FADE_OUT_TICKS = 140;
   private static final int CHATTER_EVERY = 80;
   public static final float PLAYER_WALK = 0.5F;
   private static final int SETTLE_FACE_AT = 25;
   private static final int GETUP_TICKS = 40;
   public static final int SETTLE_TICKS = 90;
   private static final int FADE_IN_TICKS = 40;
   private static final double ARRIVED = 1.4;
   private static final double PLAYER_ARRIVED_DROP = 0.1;

   public static boolean begin(class_3218 world, class_3222 player, GirlEntity girl) {
      if (Gn.active(girl) || Gn.playerBusy(player)) {
         return false;
      } else if (!world.method_23886()) {
         girl.sayTo(player, "bonfie.sleep.not_night");
         return false;
      } else if (!player.method_7337() && monstersNear(world, player)) {
         girl.sayTo(player, "bonfie.sleep.monsters");
         return false;
      } else {
         Hg var3 = Hg.findNear(world, player.method_24515());
         if (var3 == null) {
            girl.sayTo(player, Hg.anyBedNear(world, player.method_24515()) ? "bonfie.sleep.need_double" : "bonfie.sleep.no_bed");
            return false;
         } else {
            Hl var4 = new Hl(girl, var3);
            double var5 = Math.max(player.method_19538().method_1022(var4.playerApproach), girl.method_19538().method_1022(var4.girlApproach));
            var4.walkLimit = (int)Math.max(40.0, Math.min((double)WALK_MAX, Math.ceil(var5 * 11.0 * 2.5)));
            ACTIVE.put(player.method_5667(), var4);
            girl.sayTo(player, girl.sleepInviteLine());
            girl.setSleepWalkTarget(class_2338.method_49638(var4.girlApproach));
            girl.setLyingInBed(false);
            Ev.sendSleepCutscene(player, girl, total(var4), var4.playerApproach, var3.sittingYaw());
            return true;
         }
      }
   }

   public static void abort(class_3222 player) {
      if (player != null) {
         Hl var1 = ACTIVE.remove(player.method_5667());
         if (var1 != null) {
            var1.girl.setSleepWalkTarget(null);
            var1.girl.setSleepHold(false);
            var1.girl.setLyingInBed(false);
            var1.girl.method_5875(false);
            if (player.field_13987 != null && !player.method_31481()) {
               Ev.sendSleepFade(player, 1, false);
               Ev.sendSleepCutsceneEnd(player);
            }
         }
      }
   }

   private static void openDoorAhead(class_1937 world, class_243 from, class_243 dir) {
      double var3 = Math.sqrt(dir.field_1352 * dir.field_1352 + dir.field_1350 * dir.field_1350);
      if (!(var3 < 1.0E-4)) {
         double var5 = from.field_1352 + dir.field_1352 / var3 * 1.1;
         double var7 = from.field_1350 + dir.field_1350 / var3 * 1.1;

         for (int var9 = 0; var9 <= 1; var9++) {
            class_2338 var10 = class_2338.method_49637(var5, from.field_1351 + var9, var7);
            class_2680 var11 = world.method_8320(var10);
            boolean var12 = var11.method_26204() instanceof class_2323 var13 && var13.method_51169().comp_1471();
            boolean var15 = var11.method_26204() instanceof class_2349;
            if ((var12 || var15) && !(Boolean)var11.method_11654(class_2741.field_12537)) {
               world.method_8652(var10, (class_2680)var11.method_11657(class_2741.field_12537, true), 10);
               world.method_8396(null, var10, var12 ? class_3417.field_14664 : class_3417.field_14766, class_3419.field_15245, 1.0F, 1.0F);
               return;
            }
         }
      }
   }

   private static void tickWakeWalk(class_3222 player, Hl st) {
      openDoorAhead(player.method_37908(), player.method_19538(), st.playerStand.method_1020(player.method_19538()));
      openDoorAhead(st.girl.method_37908(), st.girl.method_19538(), st.girlApproach.method_1020(st.girl.method_19538()));
      boolean var2 = girlArrived(st);
      boolean var3 = player.method_23318() <= st.playerStand.field_1351 + 0.1;
      if (var2 && var3 || st.ticks >= 120) {
         st.girl.setSleepWalkTarget(null);
         st.girl.setSleepHold(false);
         Ev.sendSleepCutsceneEnd(player);
         st.girl.setContactLineOverride(st.girl.wakeHugLine());
         st.girl.setContactSlowApproach(true);
         Ev.runPhysicalContact(st.girl, player, ContactGesture.HER_HUG.id());
         ACTIVE.remove(player.method_5667());
      }
   }

   private static void tickWalk(class_3222 player, Hl st) {
      if (st.ticks < st.walkLimit || girlArrived(st) && playerArrived(player, st)) {
         if (st.girlStep == Hj.WALKING && st.ticks % 80 == 0 && st.ticks > 0) {
            class_5250 var3 = class_2561.method_43471(st.girl.sleepWalkLine());
            Ev.sendCutsceneLine(player, st.girl, var3);
            st.girl.startTalking(var3);
         }

         openDoorAhead(player.method_37908(), player.method_19538(), st.playerApproach.method_1020(player.method_19538()));
         if (st.girlStep == Hj.WALKING) {
            openDoorAhead(st.girl.method_37908(), st.girl.method_19538(), st.girlApproach.method_1020(st.girl.method_19538()));
         }

         tickGirlWalk(st);
         tickPlayerWalk(player, st);
         boolean var4 = st.playerSatAt >= 0 && st.ticks - st.playerSatAt >= 20;
         if (st.girlStep == Hj.SEATED && var4) {
            enter(st, Hk.SETTLE, st.girlSeat(), st.bed.sittingYaw());
         }
      } else {
         GirlEntity var2 = st.girl;
         abort(player);
         var2.sayTo(player, "bonfie.sleep.no_way");
      }
   }

   private Hm() {
   }

   private static void enter(Hl st, Hk phase, class_243 from, float fromYaw) {
      st.phase = phase;
      st.ticks = 0;
      st.from = from;
      st.fromYaw = fromYaw;
   }

   private static double ease(double u) {
      double var2 = class_3532.method_15350(u, 0.0, 1.0);
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   static void tick(class_3222 player) {
      Hl var1 = ACTIVE.get(player.method_5667());
      if (var1 != null) {
         if (player.method_5805() && var1.girl.method_5805() && var1.girl.method_37908() == player.method_37908()) {
            var1.ticks++;
            switch (var1.phase) {
               case WALK:
                  tickWalk(player, var1);
                  break;
               case SETTLE:
                  tickSettle(player, var1);
                  break;
               case GIRL_LIE:
                  tickGirlLie(player, var1);
                  break;
               case PLAYER_LIE:
                  tickPlayerLie(player, var1);
                  break;
               case ASLEEP:
                  tickAsleep(player, var1);
                  break;
               case WAKE:
                  tickWake(player, var1);
                  break;
               case WAKE_WALK:
                  tickWakeWalk(player, var1);
            }
         } else {
            abort(player);
         }
      }
   }

   private static void tickGirlWalk(Hl st) {
      switch (st.girlStep) {
         case WALKING:
            if (!girlArrived(st)) {
               return;
            }

            st.girl.setSleepWalkTarget(null);
            st.girl.method_5942().method_6340();
            st.girl.method_5875(true);
            st.girl.method_18799(class_243.field_1353);
            st.girl.setSleepHold(true);
            st.from = st.girl.method_19538();
            st.fromYaw = st.girl.method_36454();
            st.girlStep = Hj.TURNING;
            st.girlTicks = 0;
            break;
         case TURNING:
            st.girlTicks++;
            double var3 = ease(st.girlTicks / 20.0);
            place(st.girl, st.from, lerpYaw(st.fromYaw, st.bed.sittingYaw(), (float)var3));
            if (st.girlTicks < 20) {
               return;
            }

            st.girl.setSleepScenePose(2);
            st.girl.requestActionForced("sleep_sit_bed");
            st.from = st.girl.method_19538();
            st.girlStep = Hj.SITTING;
            st.girlTicks = 0;
            break;
         case SITTING:
            st.girlTicks++;
            double var1 = ease(st.girlTicks / 20.0);
            place(st.girl, st.from.method_35590(st.girlSeat(), var1), st.bed.sittingYaw());
            if (st.girlTicks < 20) {
               return;
            }

            st.girlStep = Hj.SEATED;
            st.girlTicks = 0;
            break;
         case SEATED:
            place(st.girl, st.girlSeat(), st.bed.sittingYaw());
      }
   }

   private static void place(GirlEntity girl, class_243 at, float yaw) {
      girl.method_18799(class_243.field_1353);
      girl.method_5942().method_6340();
      girl.method_5808(at.field_1352, at.field_1351, at.field_1350, yaw, 0.0F);
      girl.setSleepSceneYaw(yaw);
      girl.method_5847(yaw);
      girl.method_5636(yaw);
   }

   private static void tickSettle(class_3222 player, Hl st) {
      place(st.girl, st.girlSeat(), st.bed.sittingYaw());
      if (st.ticks == 1) {
         st.girl.requestActionForced(playerOnHerLeft(player, st) ? "sleep_sit_turn_l" : "sleep_sit_turn_r");
      }

      if (st.ticks == 25) {
         st.girl.sayTo(player, st.girl.sleepSettleLine());
      }

      if (st.ticks >= 90) {
         st.girl.setSleepScenePose(3);
         st.girl.requestActionForced("sleep_lie_down");
         enter(st, Hk.GIRL_LIE, st.girlSeat(), st.bed.sittingYaw());
      }
   }

   private static boolean monstersNear(class_3218 world, class_3222 player) {
      class_243 var2 = player.method_19538();
      return !world.method_8390(
            class_1588.class,
            new class_238(
               var2.field_1352 - 8.0, var2.field_1351 - 5.0, var2.field_1350 - 8.0, var2.field_1352 + 8.0, var2.field_1351 + 5.0, var2.field_1350 + 8.0
            ),
            hostile -> hostile.method_7076(player)
         )
         .isEmpty();
   }

   private static boolean playerArrived(class_3222 player, Hl st) {
      double var2 = player.method_23317() - st.playerApproach.field_1352;
      double var4 = player.method_23321() - st.playerApproach.field_1350;
      return var2 * var2 + var4 * var4 <= 0.36 && player.method_23318() >= st.playerApproach.field_1351 - 0.1;
   }

   private static void tickPlayerWalk(class_3222 player, Hl st) {
      if (st.playerSatAt < 0) {
         if (playerArrived(player, st)) {
            st.playerSatAt = st.ticks;
            Ev.broadcastSleepSit(player, st.girl);
            if (st.girlStep == Hj.WALKING) {
               st.walkLimit = Math.min(st.walkLimit, st.ticks + 200);
            }
         }
      }
   }

   private static void tickPlayerLie(class_3222 player, Hl st) {
      if (st.ticks == 25) {
         Ev.broadcastSleepLieDown(player, st.girl);
      }

      if (st.ticks >= 55) {
         Ev.sendSleepFade(player, 140, true);
         enter(st, Hk.ASLEEP, st.from, st.bed.lyingYaw());
      }
   }

   public static boolean isAsleep(class_3222 player) {
      Hl var1 = ACTIVE.get(player.method_5667());
      return var1 != null && (var1.phase == Hk.ASLEEP || var1.phase == Hk.WAKE);
   }

   private static void tickGirlLie(class_3222 player, Hl st) {
      double var2 = ease(st.ticks / 30.0);
      float var4 = lerpYaw(st.bed.sittingYaw(), st.bed.lyingYaw(), (float)var2);
      place(st.girl, st.from.method_35590(st.girlLie(), var2), var4);
      if (st.ticks >= 30) {
         class_243 var5 = st.girlLie();
         st.girl.method_5808(var5.field_1352, var5.field_1351, var5.field_1350, st.bed.lyingYaw(), 0.0F);
         st.girl.method_5847(st.bed.lyingYaw());
         st.girl.method_5636(st.bed.lyingYaw());
         st.girl.setLyingInBed(true);
         st.girl.remember(MemoryKind.SLEEP);
         st.girl.setSleepHold(false);
         enter(st, Hk.PLAYER_LIE, var5, st.bed.lyingYaw());
      }
   }

   private static void fallAsleep(class_3222 player, Hl st) {
      class_3218 var2 = (class_3218)player.method_37908();
      player.method_26284(var2.method_27983(), st.playerSide, st.bed.sittingYaw(), false, false);
      player.method_7266(class_3468.field_15419.method_14956(class_3468.field_15429));
      b.homeSlept(player);
      boolean var3 = player.method_5682() == null
         || player.method_5682().method_3760().method_14571().stream().allMatch(p -> p == player || p.method_7325() || p.method_6113() || isAsleep(p));
      if (var3 && var2.method_8450().method_8355(class_1928.field_19396)) {
         long var4 = var2.method_8532() + 24000L;
         var2.method_29199(var4 - var4 % 24000L);
      }

      if (var3 && var2.method_8419() && var2.method_8450().method_8355(class_1928.field_19406)) {
         var2.method_27910(0, 0, false, false);
      }

      player.method_6092(new class_1293(sS.MECHANICAL_INTERVENTION, 6000, 0, false, false, true));
      st.girl.getEnergyComponent().fullCharge();
   }

   private static int total(Hl st) {
      return st.walkLimit + 200 + 20 + 90 + 30 + 25 + 30 + 140 + 40 + 30 + 40 + 120;
   }

   private static boolean girlArrived(Hl st) {
      return st.girl.method_19538().method_1025(st.girlApproach) <= 1.9599999999999997;
   }

   public static GirlEntity partner(class_3222 player) {
      Hl var1 = ACTIVE.get(player.method_5667());
      return var1 == null ? null : var1.girl;
   }

   private static void tickWake(class_3222 player, Hl st) {
      if (st.ticks == 70) {
         Ev.broadcastSleepGetUp(player, st.girl);
      }

      if (st.ticks >= 110) {
         Ev.sendCutsceneWalk(player, st.playerStand, st.bed.sittingYaw());
         st.girl.setLyingInBed(false);
         st.girl.method_5875(false);
         st.girl.setSleepWalkTarget(class_2338.method_49638(st.girlApproach));
         enter(st, Hk.WAKE_WALK, st.girlApproach, st.bed.sittingYaw());
      }
   }

   private static boolean playerOnHerLeft(class_3222 player, Hl st) {
      class_243 var2 = st.girlSeat();
      double var3 = Math.toRadians(st.bed.sittingYaw());
      double var5 = Math.cos(var3);
      double var7 = Math.sin(var3);
      return (player.method_23317() - var2.field_1352) * var5 + (player.method_23321() - var2.field_1350) * var7 >= 0.0;
   }

   private static void tickAsleep(class_3222 player, Hl st) {
      if (st.ticks >= 140) {
         fallAsleep(player, st);
         Ev.sendSleepFade(player, 40, false);
         enter(st, Hk.WAKE, st.from, st.bed.lyingYaw());
      }
   }

   private static float lerpYaw(float from, float to, float u) {
      return from + class_3532.method_15393(to - from) * u;
   }
}
