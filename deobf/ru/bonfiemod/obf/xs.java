package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_11;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1548;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;

public final class xs {
   public static final double AA_RADIUS = 100.0;
   private boolean cannotReachTarget;
   private final GirlEntity girl;
   private static final double RANGED_STOP_DIST = 6.0;
   private static final float BULLET_DAMAGE = 15.0F;
   public static final double RANGED_MIN_DIST = 8.0;
   public static final int CONTROL_COOLDOWN = 760;
   public static final int BULLET_INTERVAL = 60;
   public static final int AA_VOLLEY = 6;
   private static final double MISSILE_VIEW_RANGE = 64.0;
   private boolean rangedEngaged;
   public static final float AA_MISSILE_DAMAGE = 21.0F;
   private int pendingShotAt;
   public static final int AA_MAX_PER_TARGET = 2;
   public static final int MISSILE_INTERVAL = 120;
   private class_1309 lastReachTarget;
   private int mountedSonicReadyAt;
   private int lastReachCheckTick = -100;
   private int controlReadyAt;
   public static final float SNIPER_DAMAGE = 100.0F;
   public static final int MISSILE_VOLLEY_MAX = 3;
   private static final int BANG_FIRE_TICK = 35;
   private xr pendingShot;
   public static final int AA_INTERVAL = 60;

   public boolean fireMountedSonic(class_1657 rider) {
      if (xA.canUse(this.girl, rider) && this.girl.field_6012 >= this.mountedSonicReadyAt) {
         this.mountedSonicReadyAt = this.girl.field_6012 + 100;
         xA.emit(this.girl, rider);
         return true;
      } else {
         return false;
      }
   }

   private static int missileColorFor(GirlEntity girl) {
      String var1 = girlx.girlAssetId();

      return switch (var1) {
         case "chiku" -> 16171850;
         case "fexa" -> 14701138;
         case "frenni" -> 7325695;
         case "marie" -> 5822923;
         case "elora" -> 11892454;
         default -> 15822504;
      };
   }

   public void fireSniperShot(class_1309 target) {
      if (this.girl.method_37908() instanceof class_3218 && target.method_5805() && this.girl.method_6057(target)) {
         this.queueShot(target, true);
      }
   }

   private void queueShot(class_1309 target, boolean sniper) {
      if (!this.girl.hasRider() && this.girl.prepareCombatPose()) {
         this.pendingShot = new xr(target, sniper);
         this.pendingShotAt = this.girl.field_6012 + 35;
         this.girl.requestActionForced("bang");
      }
   }

   private void fireSniperNow(class_1309 target) {
      if (this.girl.method_37908() instanceof class_3218 var2 && target.method_5805() && this.girl.method_6057(target)) {
         class_243 var10 = this.muzzlePos();
         class_243 var4 = target.method_19538().method_1031(0.0, target.method_17682() * 0.62, 0.0);
         class_243 var5 = var4.method_1020(var10);
         double var6 = var5.method_1033();
         if (!(var6 < 0.001)) {
            class_243 var8 = var5.method_1021(1.0 / var6);
            var2.method_14199(
               EW.SNIPER_BULLET,
               var10.field_1352,
               var10.field_1351,
               var10.field_1350,
               1,
               var8.field_1352 * 3.6,
               var8.field_1351 * 3.6,
               var8.field_1350 * 3.6,
               0.0
            );
            var2.method_43128(
               null,
               this.girl.method_23317(),
               this.girl.method_23318(),
               this.girl.method_23321(),
               Hn.SNIPER_SHOT,
               this.girl.method_5634(),
               1.1F,
               0.94F + this.girl.method_6051().method_43057() * 0.08F
            );
            if (!(target instanceof class_1657)) {
               boolean var9 = target.method_5643(this.girl.method_48923().method_48812(this.girl), 100.0F * this.girl.legendaryMultiplier());
               if (var9 && !target.method_5805()) {
                  this.girl.doubleMobDrops(target);
               }
            }
         }
      }
   }

   public void fireMissileVolley(class_1309 primary) {
      if (this.girl.method_37908() instanceof class_3218 var2) {
         ArrayList var7 = new ArrayList();
         if (primary != null && primary.method_5805()) {
            var7.add(primary);
         }

         List var4 = var2.method_8390(
            class_1308.class,
            this.girl.method_5829().method_1014(this.girl.rangedFollowAttackRange()),
            e -> e.method_5805() && e != primary && e instanceof class_1569 && !(e instanceof class_1548)
         );
         var4.sort(Comparator.comparingDouble(this.girl::method_5858));

         for (class_1308 var6 : var4) {
            if (var7.size() >= 3) {
               break;
            }

            var7.add(var6);
         }

         for (class_1309 var10 : var7) {
            this.spawnMissile(var2, var10, 40.0F);
         }

         if (!var7.isEmpty() && this.girl.method_35057() instanceof class_1657 var9) {
            this.girl.sayTo(var9, co.pick(this.girl, "combat/missile", this.girl.missileLinePool()));
         }
      }
   }

   public void fireAaVolley() {
      if (this.girl.method_37908() instanceof class_3218 var1) {
         class_238 var9 = this.girl.method_5829().method_1014(100.0);
         ArrayList var3 = new ArrayList();

         for (class_1511 var5 : var1.method_8390(class_1511.class, var9, class_1297::method_5805)) {
            var3.add(var5);
         }

         List var10 = var1.method_8390(class_1308.class, var9, e -> e.method_5805() && e instanceof class_1569 && !(e instanceof GirlEntity));
         var10.sort(Comparator.comparingDouble(this.girl::method_5858));
         var3.addAll(var10);
         if (!var3.isEmpty()) {
            ArrayList var11 = new ArrayList();

            for (int var6 = 0; var6 < 2 && var11.size() < 6; var6++) {
               for (class_1297 var8 : var3) {
                  if (var11.size() < 6) {
                     var11.add(this.spawnMissile(var1, var8, 21.0F).method_5628());
                     continue;
                  }
               }
            }

            this.offerMissileView(var11);
         }
      }
   }

   private void offerMissileView(List<Integer> missiles) {
      if (!missiles.isEmpty() && this.girl.isAaMissileView()) {
         if (this.girl.method_35057() instanceof class_3222 var2) {
            if (var2.method_37908() == this.girl.method_37908()) {
               if (!(var2.method_5858(this.girl) > 4096.0)) {
                  Ev.sendMissileView(var2, this.girl, missiles);
               }
            }
         }
      }
   }

   private class_243 muzzlePos() {
      class_243 var1 = this.girl.method_5828(1.0F);
      double var2 = Math.sqrt(var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350);
      double var4 = var2 < 1.0E-4 ? 0.0 : var1.field_1352 / var2;
      double var6 = var2 < 1.0E-4 ? 0.0 : var1.field_1350 / var2;
      double var10 = -var4;
      double var12 = -0.5825;
      double var14 = 0.729375;
      return new class_243(
         this.girl.method_23317() + var4 * var12 + var6 * var14, this.girl.method_23318() + 2.396875, this.girl.method_23321() + var6 * var12 + var10 * var14
      );
   }

   public void tick() {
      if (this.pendingShot != null && this.girl.field_6012 >= this.pendingShotAt) {
         xr var1 = this.pendingShot;
         this.pendingShot = null;
         this.pendingShotAt = -1;
         if (var1.target.method_5805() && !this.girl.hasRider() && this.girl.isCombatPoseReady()) {
            if (var1.sniper) {
               this.fireSniperNow(var1.target);
            } else {
               this.fireBulletNow(var1.target);
            }
         }
      }
   }

   public boolean prefersRanged() {
      if (!this.girl.hasRangedWeapon()) {
         this.rangedEngaged = false;
         return false;
      } else {
         class_1309 var1 = this.girl.method_5968();
         if (var1 != null && var1.method_5805()) {
            if (var1 != this.lastReachTarget || this.girl.field_6012 - this.lastReachCheckTick >= 20) {
               this.lastReachCheckTick = this.girl.field_6012;
               this.lastReachTarget = var1;
               class_11 var2 = this.girl.method_5942().method_6349(var1, 1);
               this.cannotReachTarget = var2 == null || !var2.method_21655();
               if (!this.cannotReachTarget) {
                  class_243 var3 = this.girl.method_19538();
                  this.cannotReachTarget = !this.girl.hasCombatHeadroom(var3);

                  for (int var4 = var2.method_39(); var4 < var2.method_38() && !this.cannotReachTarget; var4++) {
                     if (!this.girl.hasCombatHeadroom(var2.method_31031(var4))) {
                        this.cannotReachTarget = true;
                        break;
                     }

                     class_243 var5 = var2.method_47(this.girl, var4);
                     double var6 = var5.field_1352 - var3.field_1352;
                     double var8 = var5.field_1350 - var3.field_1350;
                     int var10 = Math.max(1, (int)Math.ceil(Math.hypot(var6, var8) / 0.25));
                     double var11 = Math.max(var3.field_1351, var5.field_1351);

                     for (int var13 = 1; var13 <= var10; var13++) {
                        double var14 = (double)var13 / var10;
                        class_243 var16 = new class_243(var3.field_1352 + var6 * var14, var11, var3.field_1350 + var8 * var14);
                        if (!this.girl.hasCombatHeadroom(var16)) {
                           this.cannotReachTarget = true;
                           break;
                        }
                     }

                     var3 = var5;
                  }
               }
            }

            if (this.cannotReachTarget) {
               this.rangedEngaged = true;
               return true;
            } else {
               double var17 = this.girl.method_5739(var1);
               if (var17 >= 8.0) {
                  this.rangedEngaged = true;
               } else if (var17 <= 6.0) {
                  this.rangedEngaged = false;
               }

               return this.rangedEngaged;
            }
         } else {
            this.rangedEngaged = false;
            return false;
         }
      }
   }

   private void fireBulletNow(class_1309 target) {
      if (this.girl.method_37908() instanceof class_3218 var2 && target.method_5805()) {
         class_243 var11 = this.muzzlePos();
         class_243 var4 = target.method_19538().method_1031(0.0, target.method_17682() * 0.6, 0.0);
         class_243 var5 = var4.method_1020(var11);
         double var6 = var5.method_1033();
         if (!(var6 < 0.001)) {
            var5 = var5.method_1021(1.0 / var6);
            int var8 = (int)Math.min(var6 * 2.0, 100.0);

            for (int var9 = 1; var9 <= var8; var9++) {
               class_243 var10 = var11.method_1019(var5.method_1021(var6 * var9 / var8));
               var2.method_14199(class_2398.field_29644, var10.field_1352, var10.field_1351, var10.field_1350, 1, 0.0, 0.0, 0.0, 0.0);
            }

            var2.method_43128(
               null, this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), class_3417.field_14970, this.girl.method_5634(), 0.7F, 1.8F
            );
            if (!(target instanceof class_1657)) {
               boolean var13 = target.method_5643(this.girl.method_48923().method_48812(this.girl), 15.0F * this.girl.legendaryMultiplier());
               if (var13 && !target.method_5805()) {
                  this.girl.doubleMobDrops(target);
               }
            }
         }
      }
   }

   private Ac spawnMissile(class_3218 world, class_1297 target, float damage) {
      damage *= this.girl.legendaryMultiplier();
      Ac var4 = new Ac(world, this.girl, target);
      var4.setDamage(damage);
      var4.setSplash(4.0, damage * 0.5F);
      var4.setRocketColor(missileColorFor(this.girl));
      if (this.girl.hasFastRocketsModule()) {
         var4.setSpeed(1.5);
      }

      class_243 var5 = this.girl.method_5828(1.0F).method_1021(-0.8);
      var4.method_5808(
         this.girl.method_23317() + var5.field_1352, this.girl.method_23323(1.2), this.girl.method_23321() + var5.field_1350, this.girl.method_36454(), 0.0F
      );
      var4.method_18800(var5.field_1352 * 0.5, 0.6, var5.field_1350 * 0.5);
      world.method_8649(var4);
      world.method_43128(
         null, this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), class_3417.field_14970, this.girl.method_5634(), 1.0F, 0.62F
      );
      if (this.girl.method_35057() instanceof class_3222 var6) {
         f.noteMissileLaunch(var6);
      }

      return var4;
   }

   public int controlCooldownLeft() {
      return Math.max(0, this.controlReadyAt - this.girl.field_6012);
   }

   public void fireBullet(class_1309 target) {
      if (this.girl.method_37908() instanceof class_3218 && target.method_5805()) {
         this.queueShot(target, false);
      }
   }

   public int fireControlledMissile(class_3222 owner) {
      if (this.girl.method_37908() instanceof class_3218 var2) {
         if (this.controlCooldownLeft() > 0) {
            return -1;
         } else {
            this.controlReadyAt = this.girl.field_6012 + 760;
            Ac var6 = new Ac(var2, this.girl, null);
            var6.setDamage(40.0F * this.girl.legendaryMultiplier());
            var6.setRocketColor(missileColorFor(this.girl));
            var6.setSplash(4.0, 20.0F * this.girl.legendaryMultiplier());
            var6.setController(owner);
            class_243 var4 = owner.method_5828(1.0F);
            class_243 var5 = owner.method_33571().method_1019(var4.method_1021(1.2)).method_1031(0.0, -0.2, 0.0);
            var6.method_5808(var5.field_1352, var5.field_1351, var5.field_1350, owner.method_36454(), owner.method_36455());
            var6.method_18799(var4.method_1021(0.6000000000000001));
            var2.method_8649(var6);
            var2.method_43128(
               null, this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), class_3417.field_14970, this.girl.method_5634(), 1.0F, 0.5F
            );
            f.noteMissileLaunch(owner);
            this.girl.requestAction("nod_smile");
            return var6.method_5628();
         }
      } else {
         return -1;
      }
   }

   public xs(GirlEntity girl) {
      this.cannotReachTarget = false;
      this.lastReachTarget = null;
      this.rangedEngaged = false;
      this.pendingShotAt = -1;
      this.girl = girlx;
   }
}
