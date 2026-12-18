package ru.bonfiemod.obf;

import net.minecraft.class_3218;
import net.minecraft.class_3222;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.obf.Bn;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.ul;
import ru.bonfiemod.obf.um;
import ru.bonfiemod.obf.uo;
import ru.bonfiemod.obf.xI;
import ru.bonfiemod.obf.xN;
import ru.bonfiemod.obf.xU;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.yQ;
import ru.bonfiemod.obf.yW;
import ru.bonfiemod.obf.zH;
import ru.bonfiemod.obf.zr;

public final class yz {
   public static boolean dispatch(xY girl, class_3222 owner, um entry) {
      return dispatch(girl, owner, entry, false);
   }

   static String cooldownKey(String action) {
      if (!action.startsWith("femmi_") && !action.startsWith("makima_")) {
         int var1 = action.indexOf(95);
         return var1 < 0 ? null : action.substring(var1 + 1);
      } else {
         return action;
      }
   }

   static boolean dispatch(xY xY2, class_3222 class_32222, um um2, boolean bl) {
        Object object;
        if (um2 == null || uo.entry(xY2.girlAssetId(), um2.action()) == null || !((object = xY2.method_37908()) instanceof class_3218)) {
            return false;
        }
        class_3218 class_32182 = (class_3218)object;
        object = um2.action();
        if (um2.channel() == ul.CIRCUS) {
            String string = ((String)object).substring(((String)object).indexOf(95) + 1);
            xU.request(xY2, class_32222, (String)((Object)(((String)xY2.girlAssetId()) + "_" + ("switch".equals(string) ? "remote" : string))));
            return true;
        }
        long l = class_32182.method_8503().method_30002().method_8510();
        boolean bl2 = yz.ready(xY2, (String)object, l);
        if (xY2.getVariant().isMobGirl()) {
            if (bl) {
                yQ.requestAutomatic(xY2, class_32222, (String)object);
            } else {
                yQ.request(xY2, class_32222, (String)object);
            }
        } else if (xY2.getVariant().hasSisterKit()) {
            zr.request(xY2, class_32222, (String)object);
        } else {
            switch (xY2.getVariant()) {
                case NILE: {
                    yW.request(xY2, class_32222, (String)object);
                    break;
                }
                case CELESTIA: {
                    xN.request(xY2, class_32222, (String)object);
                    break;
                }
                case TANGLE: {
                    zH.request(xY2, class_32222, (String)object);
                    break;
                }
                case ARI: 
                case SIERA: {
                    xI.request(xY2, class_32222, (String)object);
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        return xY2.getVariant().isMobGirl() && yQ.queued(xY2, (String)object) || bl2 && !yz.ready(xY2, (String)object, l);
    }

   public static boolean dispatchAutomatic(xY girl, class_3222 owner, um entry) {
      return dispatch(girl, owner, entry, true);
   }

   yz() {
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
