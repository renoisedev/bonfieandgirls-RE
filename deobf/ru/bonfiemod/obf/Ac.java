package ru.bonfiemod.obf;

import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3857;
import net.minecraft.class_3966;
import org.joml.Vector3f;

public class Ac extends class_3857 {
   public static final float SPLASH_SHARE = 0.5F;
   private double splashRadius;
   private float splashDamage;
   public static final float DAMAGE = 40.0F;
   private static final int MAX_AGE = 200;
   public static final double SPLASH_RADIUS = 4.0;
   private UUID controllerUuid;
   private class_1297 directHit;
   private static final double TURN = 0.28;
   private double speed;
   public static final int CONTROL_MAX_AGE = 600;
   private float steerYaw;
   private float damage = 40.0F;
   private static final double CONTROL_SPEED = 0.6;
   private boolean steered;
   private UUID targetUuid;
   private static final int DEFAULT_ROCKET_COLOR = 15822504;
   private static final double CONTROL_TURN = 0.45;
   private static final class_2940<Integer> ROCKET_COLOR = class_2945.method_12791(Ac.class, class_2943.field_13327);
   private float steerPitch;
   public static final double SPEED = 0.75;

   private class_2390 coloredDust(float scale) {
      int var2 = this.getRocketColor();
      return new class_2390(new Vector3f((var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F), scale);
   }

   public void setSpeed(double value) {
      this.speed = value;
   }

   public void setRocketColor(int rgb) {
      this.field_6011.method_12778(ROCKET_COLOR, rgb & 16777215);
   }

   protected void method_5693() {
      super.method_5693();
      this.field_6011.method_12784(ROCKET_COLOR, 15822504);
   }

   private void doubleDropIfKilled(class_1297 entity, boolean damaged) {
      if (damaged && entity instanceof class_1309 var3 && !var3.method_5805() && this.method_24921() instanceof GirlEntity var4) {
         var4.doubleMobDrops(var3);
      }
   }

   public boolean isControlledBy(UUID player) {
      return this.controllerUuid != null && this.controllerUuid.equals(player);
   }

   public void steer(float yaw, float pitch) {
      this.steerYaw = yaw;
      this.steerPitch = class_3532.method_15363(pitch, -90.0F, 90.0F);
      this.steered = true;
   }

   public void method_5652(class_2487 nbt) {
      super.method_5652(nbt);
      if (this.targetUuid != null) {
         nbt.method_25927("MissileTarget", this.targetUuid);
      }

      if (this.controllerUuid != null) {
         nbt.method_25927("MissileController", this.controllerUuid);
      }

      nbt.method_10548("MissileDamage", this.damage);
      nbt.method_10549("MissileSpeed", this.speed);
      nbt.method_10549("MissileSplash", this.splashRadius);
      nbt.method_10548("MissileSplashDamage", this.splashDamage);
      nbt.method_10569("MissileColor", this.getRocketColor());
   }

   public void setController(class_1657 controller) {
      this.controllerUuid = controller == null ? null : controller.method_5667();
      if (controller != null) {
         this.clearTarget();
         this.speed = 0.6;
      }
   }

   public void clearTarget() {
      this.targetUuid = null;
   }

   private void explode() {
      if (this.method_37908() instanceof class_3218 var1) {
         if (this.splashRadius > 0.0) {
            this.applySplash(var1);
         }

         var1.method_14199(class_2398.field_11236, this.method_23317(), this.method_23318(), this.method_23321(), 1, 0.0, 0.0, 0.0, 0.0);
         var1.method_14199(class_2398.field_11221, this.method_23317(), this.method_23318(), this.method_23321(), 1, 0.0, 0.0, 0.0, 0.0);
         var1.method_14199(this.coloredDust(1.75F), this.method_23317(), this.method_23318(), this.method_23321(), 24, 0.42, 0.42, 0.42, 0.11);
         var1.method_43128(null, this.method_23317(), this.method_23318(), this.method_23321(), class_3417.field_15152, this.method_5634(), 1.4F, 1.4F);
      }

      this.method_31472();
   }

   public void method_5749(class_2487 nbt) {
      super.method_5749(nbt);
      if (nbt.method_25928("MissileTarget")) {
         this.targetUuid = nbt.method_25926("MissileTarget");
      }

      if (nbt.method_25928("MissileController")) {
         this.controllerUuid = nbt.method_25926("MissileController");
      }

      if (nbt.method_10545("MissileDamage")) {
         this.damage = nbt.method_10583("MissileDamage");
      }

      if (nbt.method_10545("MissileSpeed")) {
         this.speed = nbt.method_10574("MissileSpeed");
      }

      if (nbt.method_10545("MissileSplash")) {
         this.splashRadius = nbt.method_10574("MissileSplash");
      }

      if (nbt.method_10545("MissileSplashDamage")) {
         this.splashDamage = nbt.method_10583("MissileSplashDamage");
      }

      if (nbt.method_10545("MissileColor")) {
         this.setRocketColor(nbt.method_10550("MissileColor"));
      }
   }

   public int controlTicksLeft() {
      return Math.max(0, 600 - this.field_6012);
   }

   protected void method_7454(class_3966 hit) {
      super.method_7454(hit);
      class_1297 var2 = hit.method_17782();
      if (var2 != this.method_24921() && !(var2 instanceof GirlEntity) && !(var2 instanceof class_1657)) {
         this.directHit = var2;
         boolean var3 = var2.method_5643(this.method_48923().method_48800(this, this.method_24921() instanceof class_1309 var4 ? var4 : null), this.damage);
         this.doubleDropIfKilled(var2, var3);
         if (var3 && this.method_24921() instanceof GirlEntity var7 && var7.method_35057() instanceof class_3222 var8 && var2 instanceof class_1569) {
            f.noteMissileHit(var8);
         }
      }
   }

   public Ac(class_1937 world, class_1309 owner, class_1297 target) {
      super(tU.HOMING_MISSILE, owner, world);
      this.speed = 0.75;
      this.splashRadius = 0.0;
      this.splashDamage = 0.0F;
      this.targetUuid = target != null && !(owner instanceof class_1657) ? target.method_5667() : null;
   }

   public Ac(class_1299<? extends Ac> type, class_1937 world) {
      super(type, world);
      this.speed = 0.75;
      this.splashRadius = 0.0;
      this.splashDamage = 0.0F;
   }

   private class_1297 target() {
      return this.targetUuid != null && this.method_37908() instanceof class_3218 var1 ? var1.method_14190(this.targetUuid) : null;
   }

   private class_1657 controller() {
      if (this.controllerUuid != null && this.method_37908() instanceof class_3218 var1) {
         return var1.method_14190(this.controllerUuid) instanceof class_1657 var4 && var4.method_5805() ? var4 : null;
      } else {
         return null;
      }
   }

   public static float splashDamageAt(double distance, double radius, float peak) {
      return !(radius <= 0.0) && !(distance >= radius) ? (float)(peak * (1.0 - distance / radius)) : 0.0F;
   }

   public void setSplash(double radius, float damage) {
      this.splashRadius = radius;
      this.splashDamage = damagex;
   }

   private void applySplash(class_3218 world) {
      class_1309 var2 = this.method_24921() instanceof class_1309 var3 ? var3 : null;
      class_238 var10 = this.method_5829().method_1014(this.splashRadius);

      for (class_1297 var5 : world.method_8333(this, var10, e -> e.method_5805() && !e.method_7325())) {
         if (var5 != this.directHit && var5 != this.method_24921() && !(var5 instanceof GirlEntity) && !(var5 instanceof class_1657)) {
            double var6 = var5.method_5829().method_1005().method_1022(this.method_19538());
            float var8 = splashDamageAt(var6, this.splashRadius, this.splashDamage);
            if (!(var8 <= 0.0F)) {
               boolean var9 = var5.method_5643(this.method_48923().method_48800(this, var2), var8);
               this.doubleDropIfKilled(var5, var9);
            }
         }
      }
   }

   protected class_1792 method_16942() {
      return class_1802.field_8675;
   }

   public int getRocketColor() {
      return (Integer)this.field_6011.method_12789(ROCKET_COLOR);
   }

   public void method_26962() {
      class_243 var1 = this.method_18798();
      double var2 = var1.method_37267();
      float var4 = (float)Math.toDegrees(Math.atan2(-var1.field_1352, var1.field_1350));
      float var5 = (float)(-Math.toDegrees(Math.atan2(var1.field_1351, var2)));
      this.method_36456(method_26960(this.field_5982, var4));
      this.method_36457(method_26960(this.field_6004, var5));
   }

   public boolean isControlled() {
      return this.controllerUuid != null;
   }

   public void setDamage(float value) {
      this.damage = value;
   }

   private void spawnExhaust(class_3218 world) {
      class_243 var2 = this.method_18798();
      class_243 var3 = var2.method_1027() < 1.0E-6 ? new class_243(0.0, 1.0, 0.0) : var2.method_1029();
      class_243 var4 = this.method_19538().method_1020(var3.method_1021(0.28));
      world.method_14199(class_2398.field_11251, var4.field_1352, var4.field_1351, var4.field_1350, 3, 0.028, 0.028, 0.028, 0.01);
      world.method_14199(class_2398.field_17430, var4.field_1352, var4.field_1351, var4.field_1350, 1, 0.012, 0.012, 0.012, 0.001);
      if ((this.field_6012 & 1) == 0) {
         world.method_14199(this.coloredDust(1.25F), var4.field_1352, var4.field_1351, var4.field_1350, 3, 0.035, 0.035, 0.035, 0.018);
      }
   }

   public void method_5773() {
      super.method_5773();
      if (!this.method_37908().field_9236) {
         if (this.field_6012 > (this.isControlled() ? 600 : 200)) {
            this.explode();
         } else {
            class_1297 var1 = this.target();
            class_243 var2 = this.method_18798();
            class_1657 var3 = this.controller();
            if (var3 != null) {
               if (this.steered) {
                  class_243 var4 = directionOf(this.steerYaw, this.steerPitch).method_1021(this.speed);
                  var2 = var2.method_1021(0.55).method_1019(var4.method_1021(0.45));
               }
            } else if (var1 != null && var1.method_5805()) {
               class_243 var6 = var1.method_19538()
                  .method_1031(0.0, var1.method_17682() * 0.5, 0.0)
                  .method_1020(this.method_19538())
                  .method_1029()
                  .method_1021(this.speed);
               var2 = var2.method_1021(0.72).method_1019(var6.method_1021(0.28));
            }

            double var7 = var2.method_1033();
            this.method_18799(var7 < 1.0E-4 ? new class_243(0.0, this.speed, 0.0) : var2.method_1021(this.speed / var7));
            this.spawnExhaust((class_3218)this.method_37908());
         }
      }
   }

   protected void method_7488(class_239 hit) {
      super.method_7488(hit);
      if (!this.method_37908().field_9236) {
         this.explode();
      }
   }

   public static class_243 directionOf(float yaw, float pitch) {
      float var2 = pitch * (float) (Math.PI / 180.0);
      float var3 = -yaw * (float) (Math.PI / 180.0);
      float var4 = class_3532.method_15362(var3);
      float var5 = class_3532.method_15374(var3);
      float var6 = class_3532.method_15362(var2);
      float var7 = class_3532.method_15374(var2);
      return new class_243(var5 * var6, -var7, var4 * var6);
   }

   protected float method_7490() {
      return 0.0F;
   }
}
