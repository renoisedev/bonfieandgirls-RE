package ru.bonfiemod.obf;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_1428;
import net.minecraft.class_1429;
import net.minecraft.class_1430;
import net.minecraft.class_1452;
import net.minecraft.class_1472;
import net.minecraft.class_1548;
import net.minecraft.class_1569;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1352.class_4134;
import ru.bonfiemod.entity.BonfieFollowPolicy;
import ru.bonfiemod.entity.BonfieGatherTask;
import ru.bonfiemod.entity.BonfieMode;

public class vM extends class_1352 {
   private static final double RADIUS = 50.0;
   private static final int COOLDOWN = 70;
   private static final int EMPTY_COOLDOWN = 30;
   private int readyAge;
   private static final double MELEE_SQ = 9.0;
   private final GirlEntity bonfie;
   private static final double BEHIND = 1.4;

   public vM(GirlEntity bonfie) {
      this.bonfie = bonfiex;
      this.method_6265(EnumSet.noneOf(class_4134.class));
   }

   private class_243 behind(class_1309 victim) {
      class_243 var2 = class_243.method_1030(0.0F, victim.method_43078()).method_1029();
      double[][] var3 = new double[][]{
         {-var2.field_1352 * 1.4, -var2.field_1350 * 1.4},
         {-var2.field_1352 * 0.9, -var2.field_1350 * 0.9},
         {-var2.field_1352 * 1.4 - var2.field_1350 * 0.8, -var2.field_1350 * 1.4 + var2.field_1352 * 0.8},
         {-var2.field_1352 * 1.4 + var2.field_1350 * 0.8, -var2.field_1350 * 1.4 - var2.field_1352 * 0.8}
      };

      for (double[] var7 : var3) {
         double var8 = victim.method_23317() + var7[0];
         double var10 = victim.method_23321() + var7[1];
         class_2338 var12 = class_2338.method_49637(var8, victim.method_23318(), var10);

         for (int var13 = 0; var13 >= -2; var13--) {
            class_2338 var14 = var12.method_10069(0, var13, 0);
            if (this.bonfie.method_37908().method_8393(var14.method_10263() >> 4, var14.method_10260() >> 4) && xq.canStandAt(this.bonfie, var14)) {
               return new class_243(var14.method_10263() + 0.5, var14.method_10264(), var14.method_10260() + 0.5);
            }
         }
      }

      return null;
   }

   private class_1309 findVictim() {
      class_238 var1 = this.bonfie.method_5829().method_1009(50.0, 24.0, 50.0);
      List var2 = this.hunting()
         ? this.bonfie
            .method_37908()
            .method_8390(
               class_1429.class,
               var1,
               e -> e.method_5805()
                  && !e.method_6109()
                  && (e instanceof class_1430 || e instanceof class_1452 || e instanceof class_1428 || e instanceof class_1472)
            )
         : this.bonfie.method_37908().method_8390(class_1309.class, var1, e -> e.method_5805() && this.allowedPrey(e) && this.bonfie.method_18395(e));
      return var2.stream().filter(this.bonfie::method_6057).min(Comparator.comparingDouble(this.bonfie::method_5858)).orElse(null);
   }

   public boolean method_6266() {
      return false;
   }

   private boolean escorting() {
      return this.bonfie.getMode() == BonfieMode.FOLLOW && this.bonfie.getFollowPolicy() != BonfieFollowPolicy.PASSIVE;
   }

   private boolean isGoldie() {
      return "goldie".equals(this.bonfie.girlAssetId());
   }

   private boolean allowedPrey(class_1309 e) {
      if (!(e instanceof class_1569)) {
         return false;
      } else if (e instanceof class_1548) {
         return false;
      } else {
         return this.bonfie.getFollowPolicy() == BonfieFollowPolicy.HOSTILE_ONLY ? this.bonfie.isTrulyAggressive(e) : true;
      }
   }

   public boolean method_6264() {
      if (!this.isGoldie() || !this.bonfie.method_6181()) {
         return false;
      } else if (this.bonfie.field_6012 < this.readyAge) {
         return false;
      } else if (this.bonfie.isLyingInBed()
         || this.bonfie.method_24345()
         || this.bonfie.isHeldStill()
         || this.bonfie.hasRider()
         || this.bonfie.method_5765()
         || this.bonfie.method_6113()) {
         return false;
      } else if (this.bonfie.isInPairScene()
         || this.bonfie.isDirectTouched()
         || this.bonfie.isStormScared()
         || this.bonfie.isInNovelScene()
         || this.bonfie.isPoweredOff()) {
         return false;
      } else {
         return this.bonfie.isSniperMode() && this.escorting() ? false : this.escorting() || this.hunting();
      }
   }

   public void method_6269() {
      this.readyAge = this.bonfie.field_6012 + 30;
      class_1309 var1 = this.findVictim();
      if (var1 != null) {
         if (this.bonfie.method_5858(var1) <= 9.0) {
            this.bonfie.method_5980(var1);
         } else {
            class_243 var2 = this.behind(var1);
            if (var2 != null) {
               class_3218 var3 = (class_3218)this.bonfie.method_37908();
               puff(var3, this.bonfie.method_23317(), this.bonfie.method_23323(0.5), this.bonfie.method_23321());
               this.bonfie.method_5808(var2.field_1352, var2.field_1351, var2.field_1350, this.bonfie.method_36454(), this.bonfie.method_36455());
               this.bonfie.method_5942().method_6340();
               this.bonfie.method_5988().method_6226(var1, 90.0F, 90.0F);
               puff(var3, var2.field_1352, var2.field_1351 + 1.0, var2.field_1350);
               var3.method_8396(null, class_2338.method_49638(var2), class_3417.field_14879, class_3419.field_15254, 0.7F, 1.35F);
               this.bonfie.method_5980(var1);
               this.bonfie.method_6121(var1);
               this.bonfie.method_6104(class_1268.field_5808);
               this.readyAge = this.bonfie.field_6012 + 70;
            }
         }
      }
   }

   private static void puff(class_3218 world, double x, double y, double z) {
      world.method_14199(class_2398.field_11214, x, y, z, 24, 0.3, 0.6, 0.3, 0.4);
   }

   private boolean hunting() {
      return this.bonfie.getMode() == BonfieMode.GATHER && this.bonfie.getGatherTask() == BonfieGatherTask.HUNT;
   }
}
