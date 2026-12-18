package ru.bonfiemod.obf;

import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.entity.companion.CompanionVariant;

public final class yz {
   public static boolean dispatch(xY girl, class_3222 owner, um entry) {
      return dispatch(girl, owner, entry, false);
   }

   private static String cooldownKey(String action) {
      if (!action.startsWith("femmi_") && !action.startsWith("makima_")) {
         int var1 = action.indexOf(95);
         return var1 < 0 ? null : action.substring(var1 + 1);
      } else {
         return action;
      }
   }

   private static boolean dispatch(xY girl, class_3222 owner, um entry, boolean automatic) {
      if (entry != null && uo.entry(girl.girlAssetId(), entry.action()) != null && girl.method_37908() instanceof class_3218 var4) {
         String var9 = entry.action();
         if (entry.channel() == ul.CIRCUS) {
            String var10 = var9.substring(var9.indexOf(95) + 1);
            xU.request(girl, owner, girl.girlAssetId() + ("switch".equals(var10) ? "remote" : var10));
            return true;
         } else {
            long var6 = var4.method_8503().method_30002().method_8510();
            boolean var8 = ready(girl, var9, var6);
            if (girl.getVariant().isMobGirl()) {
               if (automatic) {
                  yQ.requestAutomatic(girl, owner, var9);
               } else {
                  yQ.request(girl, owner, var9);
               }
            } else if (girl.getVariant().hasSisterKit()) {
               zr.request(girl, owner, var9);
            } else {
               switch (girl.getVariant()) {
                  case NILE:
                     yW.request(girl, owner, var9);
                     break;
                  case CELESTIA:
                     xN.request(girl, owner, var9);
                     break;
                  case TANGLE:
                     zH.request(girl, owner, var9);
                     break;
                  case ARI:
                  case SIERA:
                     xI.request(girl, owner, var9);
                     break;
                  default:
                     return false;
               }
            }

            return girl.getVariant().isMobGirl() && yQ.queued(girl, var9) || var8 && !ready(girl, var9, var6);
         }
      } else {
         return false;
      }
   }

   public static boolean dispatchAutomatic(xY girl, class_3222 owner, um entry) {
      return dispatch(girl, owner, entry, true);
   }

   private yz() {
   }

   public static boolean busy(xY girl) {
      return zr.busy(girl)
         || yQ.hasPendingManual(girl)
         || girl.isActionPlaying()
         || girl.isComplexAnimationPlaying()
         || girl.isHeldStill()
         || girl.isAwakening()
         || girl.inContactSequence()
         || girl.method_24345()
         || girl.method_6172()
         || girl.getWorkAnim() != 0
         || Gn.active(girl)
         || GW.active(girl)
         || Bn.playing(girl);
   }

   public static boolean ready(xY girl, String action, long now) {
      if (girl.getVariant().isMobGirl()) {
         return girl.mobGirlsState().readyAt(action) <= now && girl.canPerformMobAbility(action);
      } else if (girl.getVariant() == CompanionVariant.ARI || girl.getVariant() == CompanionVariant.SIERA) {
         return girl.ariSieraState().readyAt(action) <= now;
      } else if (girl.getVariant() == CompanionVariant.NILE) {
         return yW.cooldownReady(girl, action, now);
      } else if (girl.getVariant() == CompanionVariant.CELESTIA) {
         return xN.cooldownReady(girl, action, now);
      } else {
         String var4 = cooldownKey(action);
         return var4 == null
            ? false
            : zr.ready(girl, var4, now)
               && (!action.startsWith("femmi_") || zr.ready(girl, "femmi_action", now))
               && (!action.startsWith("makima_") || zr.ready(girl, "makima_orders", now));
      }
   }
}
