package ru.bonfiemod.obf;

import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public final class tM {
   public static final int WAIT_TICKS = 200;
   public static final String WAIT = "";
   public static final byte NONE = 0;
   public static final byte HAND = 2;
   public static final byte LAP = 1;

   public static String reason(GirlEntity girl, class_1657 player, String generic, boolean seated, boolean handSwitch) {
      if (Gn.active(girl) || Gn.playerBusy(player)) {
         return generic;
      } else if (GW.active(girl) || GW.playerBusy(player)) {
         return generic;
      } else if (!girl.method_5805() || girl.isPoweredOff() || girl.getDurability() <= 0 || girl.isDlcDormant()) {
         return generic;
      } else if (girl.method_5968() != null) {
         return "bonfie.interact.busy_fight";
      } else if (girl.method_6113() || girl.isLyingInBed()) {
         return "bonfie.interact.busy_sleep";
      } else if (seated && girl.method_5799()) {
         return "bonfie.interact.busy_water";
      } else if (player.method_5765() || player.method_6128() || player.method_31549().field_7479) {
         return "bonfie.interact.busy_you";
      } else if (!player.method_5805() || player.method_7325() || player.method_6113()) {
         return generic;
      } else if (girl.method_5765()
         || girl.method_5782()
         || girl.inContactSequence()
         || girl.isInNovelScene()
         || girl.isComplexAnimationPlaying()
         || girl.isDirectTouched()
         || tP.active(girl)
         || Fb.active(girl)) {
         return generic;
      } else if (playerInScene(player, girl, handSwitch)) {
         return generic;
      } else {
         return !girl.isActionPlaying() && (!seated || girl.method_24828()) ? null : "";
      }
   }

   public static String reason(GirlEntity girl, class_1657 player, String generic, boolean seated) {
      return reason(girl, player, generic, seated, false);
   }

   public static boolean playerInScene(class_1657 player, GirlEntity self) {
      return playerInScene(player, self, false);
   }

   public static boolean sceneBusy(GirlEntity girl, class_1657 player) {
      if (GW.active(girl)) {
         return true;
      } else if (Gn.active(girl)) {
         return true;
      } else {
         return girl.getHandHolderId() < 0
               && !tP.active(girl)
               && !Fb.active(girl)
               && !girl.isComplexAnimationPlaying()
               && !girl.isInNovelScene()
               && !girl.isDirectTouched()
               && !girl.method_5782()
               && !girl.method_5765()
               && !rV.playing(girl)
               && !rC.playing(girl)
               && !Bn.playing(girl)
            ? playerInScene(player, girl)
            : true;
      }
   }

   private tM() {
   }

   public static void tick(GirlEntity girl) {
      byte var1 = girl.pendingInteraction();
      if (var1 != 0) {
         if (girl.method_37908().method_8469(girl.pendingInteractionPlayer()) instanceof class_1657 var3 && var3.method_5805()) {
            boolean var4 = girl.field_6012 >= girl.pendingInteractionUntil();
            String var5 = var1 == 2 ? "bonfie.hand_hold.busy" : "bonfie.lap_rest.busy";
            String var6 = reason(girl, var3, var5, var1 != 2);
            if (!"".equals(var6) || var4) {
               byte var7 = girl.pendingInteractionKind();
               girl.clearPendingInteraction();
               if ("".equals(var6)) {
                  girl.refuseWithMessage(var5);
               } else {
                  if (var1 == 2) {
                     tL.start(girl, var3);
                  } else {
                     tP.start(girl, var3, var7);
                  }
               }
            }
         } else {
            girl.clearPendingInteraction();
         }
      }
   }

   private static boolean playerInScene(class_1657 player, GirlEntity self, boolean handSwitch) {
      if (GW.playerBusy(player)) {
         return true;
      } else if (Gn.playerBusy(player)) {
         return true;
      } else if (!player.method_5765() && !player.method_5782()) {
         if (player instanceof class_3222 var3) {
            if (rV.busy(var3) || Bn.busy(var3) || rC.busy(var3) || EE.isActive(var3)) {
               return true;
            }

            GirlEntity var4 = Hm.partner(var3);
            if (var4 != null && var4 != self) {
               return true;
            }
         }

         int var5 = player.method_5628();
         return !player.method_37908()
            .method_8390(
               GirlEntity.class,
               player.method_5829().method_1014(16.0),
               g -> g != self
                  && g.method_5805()
                  && (
                     tP.active(g) && g.getLapPlayerId() == var5
                        || Fb.active(g) && g.getPattyPlayer() == var5
                        || !handSwitch && g.getHandHolderId() == var5
                        || g.inContactSequence() && g.getContactPlayer() == player
                        || g.isSceneOwner(player)
                  )
            )
            .isEmpty();
      } else {
         return true;
      }
   }

   public static void defer(GirlEntity girl, class_1657 player, byte what, byte kind) {
      girl.setPendingInteraction(what, kind, player.method_5628(), girl.field_6012 + 200);
      player.method_7353(class_2561.method_43469("bonfie.interact.wait", new Object[]{girl.method_5476()}), true);
   }
}
