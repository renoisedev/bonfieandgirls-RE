package ru.bonfiemod.obf;

import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3612;
import ru.bonfiemod.chatter.SpeechPriority;

public final class uz {
   private static final int DECIDE_INTERVAL = 3600;
   private static final int LOOK_AROUND_R = 12;

   private static uy look(GirlEntity girl) {
      class_2338 var1 = girl.method_24515();
      boolean var2 = false;
      boolean var3 = false;
      int var4 = 0;
      int var5 = 0;

      for (class_2338 var7 : class_2338.method_10097(var1.method_10069(-12, -4, -12), var1.method_10069(12, 4, 12))) {
         class_2680 var8 = girl.method_37908().method_8320(var7);
         var5++;
         if (!var2 && var8.method_26227().method_39360(class_3612.field_15910)) {
            var2 = true;
         }

         if (!var3 && var8.method_26164(class_3481.field_15475)) {
            var3 = true;
         }

         if (var8.method_26164(class_3481.field_25806)) {
            var4++;
         }
      }

      boolean var9 = var5 > 0 && var4 * 2 > var5;
      return new uy(var2, var3, var9);
   }

   public static void decideAndAnnounce(GirlEntity girl) {
      decideAndApply(girl, true);
   }

   public static void decideAndApply(GirlEntity girl, boolean announce) {
      if (!girl.getTrip().isOnTrip()) {
         ux var2 = decide(girl);
         if (var2 != ux.MINE || !girl.getTrip().departTo(AF.MINE)) {
            if (var2 != ux.CHOP || !girl.getTrip().departTo(AF.SAWMILL)) {
               if (var2 == ux.MINE || var2 == ux.CHOP) {
                  var2 = ux.WALK;
               }

               var2.applyTo(girl);
               if (announce && girl.method_35057() instanceof class_1657 var3) {
                  girl.sayTo(var3, var2.lineKey(ci.girlId(girl)), SpeechPriority.RESPONSE, "autonomy/choice");
               }

               girl.requestAction("nod_smile");
            }
         }
      }
   }

   private uz() {
   }

   public static ux[] activities() {
      return ux.values();
   }

   public static void tick(GirlEntity girl) {
      if (girl.isAutonomous()) {
         if (!girl.getFreeWill().isBusyWithSelf()) {
            if (!girl.getNightSleep().isBusy()) {
               B.tick(girl);
               if (girl.field_6012 % 3600 == 0 && girl.field_6012 != 0) {
                  if (!girl.method_24345() && !girl.isLyingInBed() && !girl.hasRider() && !girl.isHeldStill() && girl.method_5968() == null) {
                     decideAndAnnounce(girl);
                  }
               }
            }
         }
      }
   }

   private static ux decide(GirlEntity girl) {
      long var1 = girl.method_37908().method_8532() % 24000L;
      boolean var3 = var1 > 13000L && var1 < 23000L;
      boolean var4 = var1 < 3000L;
      boolean var5 = girl.method_37908().method_8419();
      if (Ed.isSad(girl)) {
         return ux.WALK;
      } else if (var3) {
         return girl.getHomePos().isPresent() ? ux.GUARD : ux.WALK;
      } else if (var5) {
         return girl.method_6051().method_43056() ? ux.COOK : ux.TIDY;
      } else {
         ux var6 = B.plannedToday(girl);
         uy var7 = null;
         if (var6 == ux.FISH) {
            var7 = look(girl);
            if (!var7.water) {
               var6 = null;
            }
         }

         if (var6 != null) {
            return var6;
         } else if (var4) {
            return ux.CROPS;
         } else {
            if (var7 == null) {
               var7 = look(girl);
            }

            if (var7.water) {
               return ux.FISH;
            } else if (var7.trees) {
               return ux.CHOP;
            } else {
               return var7.underground ? ux.MINE : ux.WALK;
            }
         }
      }
   }
}
