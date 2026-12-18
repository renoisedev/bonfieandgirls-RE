package ru.bonfiemod.obf;

import java.util.ArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_1297.class_4738;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.BonfieMode;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.mood.MoodReason;

public final class FU {
   private static final double SHOULDER_BACK = 0.288;
   public static final int VANILLA_DAMAGE_IMMUNITY_TICKS = 10;
   private static final double RIDE_JUMP_MAX = 0.5752;
   private static final double PLAYER_HEIGHT_OFFSET = -0.35;
   private static final float RIDE_BULLET_DAMAGE = 15.0F;
   private static final float RIDE_SPEED = 0.45F;
   private static final float RIDE_JUMP_FULL_CHARGE = 90.0F;
   private static final int RIDE_TALK_INTERVAL = 2400;
   private float jumpCharge;
   private static final double RIDE_MISSILE_SPEED = 1.5;
   private static final double RIDE_MISSILE_SPLASH = 3.0;
   public static final int TRAMPLE_INTERVAL = 25;
   private static final float CARRY_TURN_PER_TICK = 4.0F;
   private static final float RIDE_MISSILE_DAMAGE = 40.0F;
   private static final double RIDE_JUMP_MIN = 0.42;
   private static final int RIDE_MOOD_INTERVAL = 200;
   private final xy ram;
   private int lastStory = -1;
   private static final int RIDE_STORY_COOLDOWN = 60;
   private int talkTick;
   private static final float CARRY_DEAD_ZONE = 25.0F;
   private static final int RIDE_MISSILE_COOLDOWN = 100;
   private int bulletReadyTick;
   private static final float RIDE_SPRINT = 1.75F;
   private static final double MIKO_SHOULDER_BACK = 1.0;
   private static final float RIDE_MISSILE_SPLASH_DAMAGE = 15.0F;
   public static final double SHOULDER_OFFSET = 1.576;
   private int missileReadyTick;
   private final GirlEntity girl;
   private static final int RIDE_BULLET_COOLDOWN = 20;
   private boolean wasRidden;
   private int storyReadyTick;

   public boolean canJump() {
      return this.girl.hasRider() && !this.girl.isCarryingInArms();
   }

   public boolean hasMusic() {
      return this.girl.getMusic().hasMusic();
   }

   public boolean tellStory(class_1657 rider) {
      if (this.girl.field_6012 < this.storyReadyTick) {
         return false;
      } else {
         this.storyReadyTick = this.girl.field_6012 + 60;
         String[] var2 = FP.of(this.girl);
         int var3;
         if (var2.length <= 1) {
            var3 = 0;
         } else {
            do {
               var3 = this.girl.method_6051().method_43048(var2.length);
            } while (var3 == this.lastStory);
         }

         this.lastStory = var3;
         this.girl.playTalkSound();
         this.girl.sayTo(rider, var2[var3]);
         return true;
      }
   }

   public class_243 steer(class_243 movementInput) {
      if (!this.girl.method_5805()) {
         return null;
      } else if (!(this.girl.method_5642() instanceof class_1657 var2)) {
         return null;
      } else if (this.girl.isCarryLifting()) {
         return new class_243(0.0, movementInput.field_1351, 0.0);
      } else {
         if (this.girl.isCarryingInArms()) {
            this.turnInArms(var2);
         } else {
            this.girl.method_36456(var2.method_36454());
            this.girl.field_5982 = this.girl.method_36454();
            this.girl.method_36457(var2.method_36455() * 0.5F);
            this.girl.method_36456(this.girl.method_36454() % 360.0F);
            this.girl.method_36457(this.girl.method_36455() % 360.0F);
            this.girl.field_6283 = this.girl.method_36454();
            this.girl.field_6241 = this.girl.field_6283;
         }

         float var7 = var2.field_6212 * 0.5F;
         float var4 = var2.field_6250;
         if (var4 <= 0.0F) {
            var4 *= 0.25F;
         }

         float var5 = (float)this.girl.method_26825(class_5134.field_23719);
         boolean var6 = this.girl.isRideRunning() && !this.girl.isCarryingInArms();
         this.girl.method_6125(var5 * (var6 ? 1.75F : 0.45F));
         this.applyJump(var4);
         return new class_243(var7, movementInput.field_1351, var4);
      }
   }

   private void turnInArms(class_1657 rider) {
      this.girl.method_36457(0.0F);
      boolean var2 = Math.abs(rider.field_6250) > 0.001F || Math.abs(rider.field_6212) > 0.001F;
      if (var2) {
         float var3 = class_3532.method_15393(rider.method_36454() - this.girl.method_36454());
         if (Math.abs(var3) > 25.0F) {
            float var4 = var3 - Math.copySign(25.0F, var3);
            float var5 = class_3532.method_15363(var4, -4.0F, 4.0F);
            this.girl.method_36456(class_3532.method_15393(this.girl.method_36454() + var5));
         }
      }

      this.girl.field_6283 = this.girl.method_36454();
      this.girl.field_6241 = this.girl.field_6283;
   }

   public void onDismount() {
      Ht.play(this.girl, Hp.CLOTH_STROKE, 0.65F);
      this.girl.remember(MemoryKind.RIDE);
      this.girl.setRideRunning(false);
      this.girl.setCarryTick(0);
      this.stopMusic();
      this.girl.method_5980(null);
      this.girl.method_6015(null);
      this.girl.method_19540(false);
      this.girl.method_5942().method_6340();
      if (this.girl.method_35057() != null) {
         this.girl.method_5988().method_35111(this.girl.method_35057());
      }
   }

   public FU(GirlEntity girl) {
      this.girl = girlx;
      this.ram = new xy(girlx);
   }

   private void removeRiderFigure() {
      for (class_1297 var2 : new ArrayList(this.girl.method_5685())) {
         if (var2 instanceof FT var3) {
            var3.method_31472();
         }
      }
   }

   public void placePassenger(class_1297 passenger, class_4738 positionUpdater) {
      if (this.girl.isCarryingInArms()) {
         this.placeInArms(passenger, positionUpdater);
      } else {
         float var3 = this.girl.field_6283 * (float) (Math.PI / 180.0);
         double var4 = Math.sin(var3);
         double var6 = Math.cos(var3);
         double var8 = "miko".equals(this.girl.girlAssetId()) ? 1.0 : 0.288;
         double var10 = var4 * var8 * this.girl.modelScale();
         double var12 = -var6 * var8 * this.girl.modelScale();
         double var14 = passenger instanceof FT ? -0.35 : passenger.method_5678();
         positionUpdater.accept(
            passenger, this.girl.method_23317() + var10, this.girl.method_23318() + this.mountedHeightOffset() + var14, this.girl.method_23321() + var12
         );
         if (passenger instanceof FT) {
            passenger.method_36456(this.girl.field_6283);
            passenger.method_5847(this.girl.field_6283);
            passenger.field_5982 = this.girl.field_6283;
         }
      }
   }

   public void tick() {
      this.ram.tick();
      if (!this.girl.supportsShoulderRide() && !this.girl.isCarryingInArms() && this.girl.method_5782()) {
         this.removeRiderFigure();
         this.girl.method_5772();
         this.wasRidden = false;
         this.onDismount();
      }

      if (!this.girl.hasRider()) {
         if (this.wasRidden) {
            this.wasRidden = false;
            this.removeRiderFigure();
            this.onDismount();
         }

         if (this.girl.getMode() == BonfieMode.RIDE) {
            this.girl.setMode(BonfieMode.FOLLOW);
         }
      } else {
         if (!this.wasRidden && !this.girl.isCarryingInArms()) {
            Ht.play(this.girl, Hp.LIFT, 0.65F);
         }

         this.wasRidden = true;
         this.ensureRiderFigure();
         if (this.girl.isCarryingInArms() && this.girl.carryTick() <= 60) {
            this.girl.setCarryTick(this.girl.carryTick() + 1);
            Ht.atTick(this.girl, Hp.LIFT, this.girl.carryTick(), 30);
         }

         if (!this.girl.isCarryingInArms()
            && !FD.isNyx(this.girl)
            && this.girl.method_37908().method_8419()
            && this.girl.method_37908().method_8311(this.girl.method_24515())) {
            if (this.girl.method_35057() instanceof class_1657 var4) {
               this.girl.sayTo(var4, this.pick("ride/rain", this.girl.rideRainLinePool()));
            }

            this.stopMusic();
            this.girl.method_5772();
         } else {
            this.girl.method_5942().method_6340();
            this.girl.method_5980(null);
            if (this.hasMusic() && this.girl.method_35057() instanceof class_1657 var1) {
               this.girl.getAttention().onRideMusicTick(var1);
            }

            if (this.girl.field_6012 % 200 == 0) {
               Ed.onPositiveInteraction(this.girl, 1.5F);
               this.girl.setMoodReason(MoodReason.TOGETHER);
            }

            this.girl.method_6015(null);
            this.girl.method_19540(false);
            if (this.girl.field_6012 >= this.talkTick
               && this.girl.method_35057() instanceof class_1657 var3
               && this.girl.sayTo(var3, this.pick("ride/talk", this.girl.rideLinePool()), SpeechPriority.AMBIENT, "ride/talk")) {
               this.talkTick = this.girl.field_6012 + 2400;
            }
         }
      }
   }

   public void nextTrack(class_1657 rider) {
      this.girl.getMusic().next(rider, Fz.PHANTOM);
   }

   public void chargeJump(int charge) {
      if (this.canJump()) {
         this.jumpCharge = Math.min(Math.max(charge, 0), 90) / 90.0F;
      }
   }

   private void placeInArms(class_1297 passenger, class_4738 positionUpdater) {
      float var3 = this.girl.field_6283 * (float) (Math.PI / 180.0);
      double var4 = this.girl.riderGripLift();
      if (passenger instanceof FT) {
         positionUpdater.accept(passenger, this.girl.method_23317(), this.girl.method_23318() + var4, this.girl.method_23321());
         passenger.method_36456(this.girl.field_6283);
         passenger.method_5847(this.girl.field_6283);
         passenger.field_5982 = this.girl.field_6283;
      } else {
         double[] var6 = this.girl.isCarryLifting() ? Fy.LIFT_EYE[Math.min(this.girl.carryTick() - 1, 60)] : Fy.HOLD_EYE;
         if (this.girl.method_37908().field_9236 && !this.girl.isCarryLifting()) {
            double[] var7 = Fx.eyeFor(this.girl.method_5628());
            if (var7 != null) {
               var6 = var7;
            }
         }

         double var17 = Math.sin(var3);
         double var9 = Math.cos(var3);
         double var11 = this.girl.method_23317() + var9 * var6[0] - var17 * var6[2];
         double var13 = this.girl.method_23321() + var17 * var6[0] + var9 * var6[2];
         double var15 = this.girl.method_23318() + var6[1] + var4 - passenger.method_5751();
         positionUpdater.accept(passenger, var11, var15, var13);
      }
   }

   private String pick(String poolId, String[] pool) {
      return co.pick(this.girl, poolId, pool);
   }

   public int currentTrackIndex() {
      return this.girl.getMusic().currentTrackIndex();
   }

   private void applyJump(float forward) {
      if (!(this.jumpCharge <= 0.0F)) {
         if (this.girl.method_24828()) {
            double var2 = (0.42 + 0.15520000000000006 * this.jumpCharge) * this.girl.jumpVelocityMultiplier();
            class_243 var4 = this.girl.method_18798();
            this.girl.method_18800(var4.field_1352, var2, var4.field_1350);
            if (forward > 0.0F) {
               float var5 = this.girl.method_36454() * (float) (Math.PI / 180.0);
               this.girl
                  .method_18799(this.girl.method_18798().method_1031(-0.4F * Math.sin(var5) * this.jumpCharge, 0.0, 0.4F * Math.cos(var5) * this.jumpCharge));
            }

            this.girl.field_6007 = true;
            this.jumpCharge = 0.0F;
         }
      }
   }

   public void stopMusic() {
      this.girl.getMusic().stop();
   }

   public double mountedHeightOffset() {
      return (1.576 - this.girl.shoulderDrop() + this.girl.riderGripLift() + -0.35) * this.girl.modelScale() - -0.35;
   }

   public boolean fireBullet(class_1657 rider) {
      if (!(this.girl.method_37908() instanceof class_3218 var2)) {
         return false;
      } else if (this.girl.field_6012 < this.bulletReadyTick) {
         return false;
      } else {
         this.bulletReadyTick = this.girl.field_6012 + 20;
         double var17 = 90.0;
         class_243 var5 = rider.method_33571();
         class_243 var6 = rider.method_5828(1.0F);
         class_243 var7 = var5.method_1019(var6.method_1021(var17));
         class_3966 var8 = class_1675.method_18075(
            rider,
            var5,
            var7,
            rider.method_5829().method_18804(var6.method_1021(var17)).method_1014(2.0),
            e -> e.method_5805() && e != this.girl && !(e instanceof GirlEntity) && !(e instanceof class_1657),
            var17 * var17
         );
         class_243 var9 = var8 != null ? var8.method_17784() : var7;
         class_243 var10 = new class_243(this.girl.method_23317(), this.girl.method_23323(1.05), this.girl.method_23321());
         class_243 var11 = var9.method_1020(var10);
         double var12 = var11.method_1033();
         int var14 = (int)Math.min(var12 * 2.0, 100.0);

         for (int var15 = 1; var15 <= var14; var15++) {
            class_243 var16 = var10.method_1019(var11.method_1021((double)var15 / var14));
            var2.method_14199(class_2398.field_29644, var16.field_1352, var16.field_1351, var16.field_1350, 1, 0.0, 0.0, 0.0, 0.0);
         }

         var2.method_43128(
            null, this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), class_3417.field_14970, this.girl.method_5634(), 0.7F, 1.8F
         );
         if (var8 != null) {
            var8.method_17782().method_5643(this.girl.method_48923().method_48812(this.girl), 15.0F);
         }

         return true;
      }
   }

   public boolean fireMissile(class_1657 rider) {
      if (this.girl.method_37908() instanceof class_3218 var2) {
         if (this.girl.field_6012 < this.missileReadyTick) {
            return false;
         } else {
            this.missileReadyTick = this.girl.field_6012 + 100;
            Ac var7 = new Ac(var2, this.girl, null);
            var7.setDamage(40.0F);
            var7.setSpeed(1.5);
            var7.setSplash(3.0, 15.0F);
            class_243 var4 = rider.method_5828(1.0F);
            var7.method_5808(
               this.girl.method_23317() + var4.field_1352 * 0.8,
               this.girl.method_23323(1.05),
               this.girl.method_23321() + var4.field_1350 * 0.8,
               this.girl.method_36454(),
               0.0F
            );
            var7.method_18799(var4.method_1021(1.5));
            var2.method_8649(var7);
            if (this.girl.method_35057() instanceof class_3222 var5) {
               f.noteMissileLaunch(var5);
            }

            var2.method_43128(
               null, this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), class_3417.field_14702, this.girl.method_5634(), 1.2F, 0.9F
            );
            if (this.girl.method_35057() instanceof class_1657 var8) {
               this.girl.sayTo(var8, this.pick("ride/fire", this.girl.rideFireLinePool()));
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private void ensureRiderFigure() {
      if (!this.girl.method_37908().field_9236) {
         if (!FT.ridesOn(this.girl)) {
            FT var1 = (FT)tU.RIDER.method_5883(this.girl.method_37908());
            if (var1 != null) {
               var1.method_5808(this.girl.method_23317(), this.girl.method_23318(), this.girl.method_23321(), this.girl.field_6283, 0.0F);
               class_1309 var2 = this.girl.method_5642();
               var1.setOwnerId(var2 != null ? var2.method_5628() : -1);
               this.girl.method_37908().method_8649(var1);
               var1.method_5873(this.girl, true);
            }
         }
      }
   }

   public void cancelJump() {
      this.jumpCharge = 0.0F;
   }
}
