package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.EnumSet;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1657;
import net.minecraft.class_3222;
import net.minecraft.class_1352.class_4134;

public class xp extends class_1352 {
   private boolean reporting;
   private static final double START_RANGE_SQ = 400.0;
   private static final int PAUSE_TICKS = 20;
   private boolean asked;
   private static final int REPATH_INTERVAL = 10;
   public static final String NODE_ID = "wish_offer";
   private int repathTimer;
   private static final double REACH_SQ = 3.0;
   private int approachTicks;
   private static final int APPROACH_TIMEOUT = 240;
   private final GirlEntity bonfie;
   private int pauseTicks;

   private static sb option(String label) {
      sb var1 = new sb();
      var1.label = label;
      return var1;
   }

   public boolean method_6266() {
      class_1309 var1 = this.bonfie.method_35057();
      return !this.bonfie.isPoweredOff()
         && !this.asked
         && this.approachTicks < 240
         && this.bonfie.getWishes().momentIsRight()
         && var1 != null
         && !(var1 instanceof class_1657 var2 && !this.bonfie.mayDisturb(var2));
   }

   public boolean method_6264() {
      if (this.bonfie.isPoweredOff()) {
         return false;
      } else if (this.bonfie.isChoreBusy()) {
         return false;
      } else if (!this.bonfie.getWishes().momentIsRight()) {
         return false;
      } else {
         this.reporting = this.bonfie.getWishes().hasFulfilledWish();
         if (!this.reporting && !this.bonfie.getWishes().readyToAsk()) {
            return false;
         } else {
            class_1309 var1 = this.bonfie.method_35057();
            return var1 instanceof class_1657 var2 && !this.bonfie.mayDisturb(var2) ? false : var1 != null && this.bonfie.method_5858(var1) <= 400.0;
         }
      }
   }

   public void method_6268() {
      class_1309 var1 = this.bonfie.method_35057();
      if (var1 != null) {
         if (var1 instanceof class_1657 var2 && !this.bonfie.mayDisturb(var2)) {
            this.asked = true;
         } else {
            this.approachTicks++;
            this.bonfie.method_5988().method_6226(var1, 30.0F, 30.0F);
            if (this.bonfie.method_5858(var1) > 3.0) {
               if (--this.repathTimer <= 0) {
                  this.repathTimer = 10;
                  this.bonfie.method_5942().method_6335(var1, 0.7);
               }
            } else {
               this.bonfie.method_5942().method_6340();
               if (this.reporting) {
                  this.asked = true;
                  if (var1 instanceof class_3222 var7) {
                     this.bonfie.getWishes().deliver(var7);
                  }
               } else {
                  if (this.pauseTicks == 20) {
                     this.bonfie.requestAction("think_pose");
                  }

                  if (--this.pauseTicks <= 0) {
                     String var6 = this.bonfie.getWishes().offer();
                     this.asked = true;
                     if (var6 != null && var1 instanceof class_3222 var3) {
                        sc var4 = new sc();
                        var4.id = "wish_offer";
                        var4.text = var6;
                        ArrayList var5 = new ArrayList();
                        var5.add(option("bonfie.wish.option.yes"));
                        var5.add(option("bonfie.wish.option.no"));
                        var4.options = var5;
                        this.bonfie.markMenuFocus(var3);
                        Ev.sendDialogueLine(var3, this.bonfie.method_5628(), var4);
                        this.bonfie.playTalkSound();
                     }
                  }
               }
            }
         }
      }
   }

   public void method_6269() {
      this.approachTicks = 0;
      this.repathTimer = 0;
      this.pauseTicks = 20;
      this.asked = false;
   }

   public void method_6270() {
      this.bonfie.method_5942().method_6340();
   }

   public xp(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.of(class_4134.field_18405, class_4134.field_18406));
   }
}
