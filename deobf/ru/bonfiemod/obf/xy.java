package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3417;

public final class xy {
   public static final float DAMAGE = 8.0F;
   private int previousAge;
   private class_243 previous;
   public static final int HIT_COOLDOWN_TICKS = 25;
   private final Map<UUID, Integer> nextHit = new HashMap<>();
   private static final double MIN_STEP = 0.23;
   private final GirlEntity girl;

   public xy(GirlEntity girl) {
      this.previousAge = Integer.MIN_VALUE;
      this.girl = girlx;
   }

   public void tick() {
      if (this.girl.method_37908() instanceof class_3218 var1) {
         class_243 var15 = this.girl.method_19538();
         class_243 var3 = this.previous;
         int var4 = this.previousAge == Integer.MIN_VALUE ? 0 : this.girl.field_6012 - this.previousAge;
         this.previous = var15;
         this.previousAge = this.girl.field_6012;
         if (this.girl.field_6012 % 200 == 0) {
            this.nextHit.entrySet().removeIf(entry -> entry.getValue() < this.girl.field_6012);
         }

         if (var3 != null && var4 == 1 && this.available()) {
            class_243 var5 = var15.method_1020(var3);
            double var6 = var5.method_37268();
            if (!(var6 < 0.0529) && !(var6 > 9.0) && !(Math.abs(var5.field_1351) > 0.75)) {
               boolean var8 = this.girl.hasRider()
                  ? this.girl.isRideRunning()
                  : this.girl.method_5624() || !this.girl.method_5942().method_6357() && this.girl.method_5962().method_6242() > 1.1;
               if (var8) {
                  class_238 var9 = this.girl.method_5829();
                  class_238 var10 = var9.method_997(var3.method_1020(var15)).method_18804(var5).method_1009(0.07, 0.05, 0.07);
                  class_243 var11 = new class_243(var5.field_1352, 0.0, var5.field_1350).method_1029();
                  boolean var12 = false;

                  for (class_1308 var14 : var1.method_8390(class_1308.class, var10, mob -> canHit(this.girl, mob))) {
                     if (this.nextHit.getOrDefault(var14.method_5667(), Integer.MIN_VALUE) <= this.girl.field_6012
                        && !(var14.method_19538().method_1020(var3).method_1026(var11) < -0.1)
                        && crosses(var3, var15, var9, var14.method_5829())
                        && var14.method_5643(this.girl.method_48923().method_48812(this.girl), 8.0F)) {
                        this.nextHit.put(var14.method_5667(), this.girl.field_6012 + 25);
                        var14.method_6005(0.9, -var11.field_1352, -var11.field_1350);
                        var14.field_6037 = true;
                        var1.method_14199(
                           class_2398.field_11205, var14.method_23317(), var14.method_23323(0.5), var14.method_23321(), 4, 0.15, 0.15, 0.15, 0.03
                        );
                        var12 = true;
                     }
                  }

                  if (var12) {
                     this.girl.method_5783(class_3417.field_14999, 0.65F, 0.85F);
                  }
               }
            }
         }
      }
   }

   static boolean crosses(class_243 from, class_243 to, class_238 body, class_238 target) {
      double var4 = (body.field_1320 - body.field_1323) * 0.5 + 0.07;
      double var6 = (body.field_1324 - body.field_1321) * 0.5 + 0.07;
      class_238 var8 = new class_238(
         target.field_1323 - var4,
         target.field_1322 - (body.field_1325 - body.field_1322) - 0.05,
         target.field_1321 - var6,
         target.field_1320 + var4,
         target.field_1325 + 0.05,
         target.field_1324 + var6
      );
      return var8.method_1006(from) || var8.method_992(from, to).isPresent();
   }

   private boolean available() {
      return this.girl.method_5805()
         && !this.girl.method_31481()
         && this.girl.method_24828()
         && !this.girl.method_5799()
         && !this.girl.method_5771()
         && !this.girl.isPoweredOff()
         && !this.girl.isAwaitingBoot()
         && !this.girl.method_6113()
         && !this.girl.isDlcDormant()
         && !this.girl.isHeldStill()
         && !this.girl.isCarryingInArms()
         && !this.girl.method_24345()
         && !this.girl.method_6172()
         && !this.girl.inContactSequence()
         && !(this.girl instanceof xY var1 && FD.isNyx(var1) && var1.nyxFlight().active())
         && !Gn.active(this.girl)
         && !GW.active(this.girl);
   }

   public static boolean canHit(GirlEntity girl, class_1309 target) {
      return xx.canDamage(girlx, target);
   }
}
