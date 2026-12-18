package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDamage;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1313;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2692;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_8111;
import net.minecraft.class_1297.class_4738;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import ru.bonfiemod.entity.companion.CompanionVariant;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;

public final class FD {
   private static final double MAX_ACCEPTED_DISTANCE = Math.hypot(1.6, 0.22) * 6.0 + 0.35;
   public static final class_2960 INPUT = new class_2960("bonfie", "nyx_flight");
   private int vertical;
   private UUID lastRider;
   public static final int DASH_BLEND_TICKS = 2;
   private UUID observedRider;
   private int ramAge;
   public static final byte DASH_RIGHT = 10;
   public static final byte LANDING = 5;
   public static final byte BOOST = 4;
   public static final int DASH_COOLDOWN_TICKS = 40;
   private int phaseTicks;
   public static final byte GROUND = 0;
   public static final byte TAKEOFF = 1;
   public static final byte DASH_FORWARD = 7;
   private class_1937 observedWorld;
   public static final byte DESCENDING = 6;
   private final xY girl;
   private double observedVerticalProgress;
   private long dashClock;
   private static final float TURN_SPEED = 22.0F;
   private static final double BOOST_SPEED = 1.6;
   public static final byte DASH_LEFT = 9;
   private static final double TAKEOFF_SPEED = 0.12;
   public static final int TRANSITION_TICKS = 32;
   private static final double MAX_ACCEPTED_HORIZONTAL = 9.950000000000001;
   private int blockedDescentTicks;
   private static final double DASH_PEAK_SPEED = 3.25;
   private byte clientPhase;
   private byte flapPhase;
   public static final double DASH_DISTANCE = 13.0;
   public static final int LANDING_BLEND_TICKS = 4;
   private class_243 lastSafe;
   public static final int MODE_BLEND_TICKS = 8;
   private class_243 lastObserved;
   private static final Map<UUID, Long> SAFE_FALL = new HashMap<>();
   private float observedYaw;
   private boolean controlsSuspended;
   private long inputAt = Long.MIN_VALUE;
   private static final double VERTICAL_SPEED = 0.22;
   public static final byte HOVER = 2;
   private long flapStarted;
   private static final double HOVER_AMPLITUDE = 0.06;
   private class_243 ramPosition;
   public static final int DASH_TICKS = 8;
   private long blockedDashClock;
   private static final double CRUISE_SPEED = 0.46;
   private final Map<UUID, Integer> ramReady;
   private boolean manualVertical;
   public static final byte DASH_BACKWARD = 8;
   public static final int DASH_TOTAL_TICKS = 10;
   public static final byte MAX_PHASE = 10;
   public static final byte CRUISE = 3;
   public static final class_2960 DASH_INPUT = new class_2960("bonfie", "nyx_dash");
   private float safeYaw;
   private long clientPhaseAt;
   private float dashHeading;
   private boolean landingRequested;
   private static final double MAX_ACCEPTED_VERTICAL = 9.850000000000001;
   private int dashReadyTick;
   private long flapBeat;
   private static final float MAX_ACCEPTED_YAW = 135.0F;

   static double hoverBobDelta(long started, double worldTick) {
      double var4 = animationTick((byte)2, started, worldTick) * Math.PI * 2.0 / 32.0;
      double var6 = animationTick((byte)2, started, worldTick + 1.0) * Math.PI * 2.0 / 32.0;
      return 0.06 * (Math.sin(var6) - Math.sin(var4));
   }

   public boolean active() {
      return this.phase() != 0;
   }

   public static class_243 dashVelocity(byte phase, float yaw, int tick) {
      if (isDash(phase) && tick >= 0 && tick < 8 && Float.isFinite(yaw)) {
         double var3 = Math.sin(Math.PI * (tick + 0.5) / 8.0);
         double var5 = 3.25 * var3 * var3;
         double var7 = phase == 7 ? 1.0 : (phase == 8 ? -1.0 : 0.0);
         double var9 = phase == 9 ? 1.0 : (phase == 10 ? -1.0 : 0.0);
         double var11 = Math.toRadians(yaw);
         return new class_243((var9 * Math.cos(var11) - var7 * Math.sin(var11)) * var5, 0.0, (var7 * Math.cos(var11) + var9 * Math.sin(var11)) * var5);
      } else {
         return class_243.field_1353;
      }
   }

   public static double animationTick(byte phase, long started, double worldTick) {
      double var5 = Math.max(0.0, animationElapsed(started, worldTick) - animationBlendTicks(phase));
      int var7 = animationLengthTicks(phase);
      return phase != 1 && phase != 5 && !isDash(phase) ? var5 % var7 : Math.min(var7 - 1.0E-4, var5);
   }

   public boolean travel(class_243 input) {
      if (!this.active()) {
         return false;
      } else {
         this.girl.method_5875(true);
         this.girl.field_6017 = 0.0F;
         if (!this.girl.method_5787()) {
            return true;
         } else {
            class_1657 var2 = !this.controlsSuspended && this.girl.method_5642() instanceof class_1657 var3 ? var3 : null;
            float var29 = this.girl.method_36454();
            if (var2 != null) {
               float var30 = class_3532.method_15388(this.girl.method_36454(), var2.method_36454(), 22.0F);
               this.girl.method_36456(var30);
               this.girl.method_5636(var30);
               this.girl.method_5847(var30);
               this.girl.method_36457(0.0F);
            }

            class_243 var31 = targetVelocity(
               this.girl.method_36454(),
               var2 == null ? 0.0F : var2.method_36455(),
               var2 == null ? 0.0 : var2.field_6250,
               var2 == null ? 0.0 : var2.field_6212,
               this.girl.isRideRunning(),
               this.controlsSuspended ? 0 : this.vertical,
               this.manualVertical
            );
            double var5 = var31.field_1352;
            double var7 = var31.field_1350;
            double var9 = var31.field_1351 + (this.phase() == 2 ? hoverBobDelta(this.girl.nyxFlightStarted(), this.girl.method_37908().method_8510()) : 0.0);
            if (this.phase() == 1) {
               var5 *= 0.12;
               var7 *= 0.12;
               var9 = 0.12;
            }

            if (this.phase() == 6) {
               var5 *= 0.25;
               var7 *= 0.25;
               var9 = -0.22;
            }

            if (this.phase() == 5) {
               var5 = 0.0;
               var7 = 0.0;
               var9 = this.movementPhaseTicks() < 4 ? 0.0 : -0.12;
            }

            if (isDash(this.phase())) {
               long var11 = this.girl.nyxFlightStarted();
               if (this.dashClock != var11) {
                  this.dashClock = var11;
                  this.dashHeading = var2 == null ? this.girl.method_36454() : var2.method_36454();
               }

               class_243 var13 = this.blockedDashClock == var11
                  ? class_243.field_1353
                  : dashVelocity(this.phase(), this.dashHeading, this.movementPhaseTicks() - 2);
               var5 = var13.field_1352;
               var7 = var13.field_1350;
               var9 = this.manualVertical && !this.controlsSuspended ? this.vertical * 0.22 : 0.0;
            }

            class_243 var32 = new class_243(var5, var9, var7);
            class_243 var12 = this.girl.method_18798();
            double var33 = var32.method_37268() < 1.0E-4 ? 0.6 : 0.45;
            boolean var15 = !this.manualVertical && var2 != null && var2.field_6250 > 0.02 && (this.phase() == 3 || this.phase() == 4);
            class_243 var16 = this.phase() != 1 && this.phase() != 5 && !isDash(this.phase())
               ? new class_243(
                  class_3532.method_16436(var33, var12.field_1352, var32.field_1352),
                  var15 ? class_3532.method_16436(0.6, var12.field_1351, var32.field_1351) : var32.field_1351,
                  class_3532.method_16436(var33, var12.field_1350, var32.field_1350)
               )
               : var32;
            int var17 = this.movementPhaseTicks();
            class_243 var18 = this.girl.method_19538();
            double var19 = FE.movementFraction(this.girl, var18, var16, this.phase(), var17, var29, this.girl.method_36454());
            if (var19 < 1.0 && var29 != this.girl.method_36454()) {
               double var21 = FE.movementFraction(this.girl, var18, var16, this.phase(), var17, var29, var29);
               if (var21 > var19) {
                  this.girl.method_36456(var29);
                  this.girl.method_5636(var29);
                  this.girl.method_5847(var29);
                  var19 = var21;
               }
            }

            class_243 var35 = var16.method_1021(var19);
            if (!isDash(this.phase()) && var19 < 1.0) {
               for (class_243 var25 : new class_243[]{
                  new class_243(0.0, var16.field_1351, 0.0),
                  new class_243(var16.field_1352, var16.field_1351, 0.0),
                  new class_243(0.0, var16.field_1351, var16.field_1350)
               }) {
                  double var26 = FE.movementFraction(this.girl, var18, var25, this.phase(), var17, var29, this.girl.method_36454());
                  class_243 var28 = var25.method_1021(var26);
                  if (var28.method_1026(var16) > var35.method_1026(var16)) {
                     var35 = var28;
                  }
               }
            }

            if (isDash(this.phase()) && var19 < 1.0 && var16.method_37268() > 1.0E-8) {
               this.blockedDashClock = this.girl.nyxFlightStarted();
            }

            var16 = var35;
            if (this.girl.method_23318() + var35.field_1351 > this.girl.method_37908().method_31600() - 4) {
               var16 = new class_243(var35.field_1352, Math.min(0.0, var35.field_1351), var35.field_1350);
            }

            this.girl.method_18799(var16);
            this.girl.method_5784(class_1313.field_6308, var16);
            if (this.girl.field_5976) {
               this.girl.method_18800(0.0, var16.field_1351, 0.0);
            }

            return true;
         }
      }
   }

   public static int wingbeatTicks(byte phase) {
      if (isDash(phase)) {
         return 8;
      } else {
         return switch (animationPhase(phase)) {
            case 0 -> 0;
            default -> 32;
            case 3, 4 -> 24;
         };
      }
   }

   public PlayState animation(AnimationState<?> state) {
      state.getController().setAnimationSpeed(1.0);
      state.getController().transitionLength(animationBlendTicks(this.phase()));
      return state.setAndContinue(animation(this.phase(), "animation.bonfie.nyx_flight_"));
   }

   private void tickAerialRam() {
      class_243 var1 = this.girl.method_19538();
      class_243 var2 = this.ramPosition;
      int var3 = this.ramAge == Integer.MIN_VALUE ? 0 : this.girl.field_6012 - this.ramAge;
      this.ramPosition = var1;
      this.ramAge = this.girl.field_6012;
      if (this.girl.field_6012 % 200 == 0) {
         this.ramReady.entrySet().removeIf(entry -> entry.getValue() < this.girl.field_6012);
      }

      if (this.active()
         && !this.girl.method_24828()
         && var2 != null
         && var3 == 1
         && this.girl.method_5805()
         && !this.girl.isPoweredOff()
         && !this.girl.isDlcDormant()) {
         class_243 var4 = var1.method_1020(var2);
         if (!(var4.method_1027() < 0.04) && !(var4.method_1027() > 9.0)) {
            class_238 var5 = this.girl.method_5829();
            class_238 var6 = var5.method_997(var2.method_1020(var1)).method_18804(var4).method_1014(0.07);

            for (class_1308 var8 : this.girl.method_37908().method_8390(class_1308.class, var6, mob -> xy.canHit(this.girl, mob))) {
               if (this.ramReady.getOrDefault(var8.method_5667(), Integer.MIN_VALUE) <= this.girl.field_6012) {
                  class_238 var9 = var8.method_5829();
                  double var10 = (var5.field_1320 - var5.field_1323) * 0.5 + 0.07;
                  double var12 = (var5.field_1324 - var5.field_1321) * 0.5 + 0.07;
                  class_238 var14 = new class_238(
                     var9.field_1323 - var10,
                     var9.field_1322 - (var5.field_1325 - var5.field_1322) - 0.07,
                     var9.field_1321 - var12,
                     var9.field_1320 + var10,
                     var9.field_1325 + 0.07,
                     var9.field_1324 + var12
                  );
                  if ((var14.method_1006(var2) || !var14.method_992(var2, var1).isEmpty())
                     && var8.method_5643(this.girl.method_48923().method_48812(this.girl), 7.0F)) {
                     this.ramReady.put(var8.method_5667(), this.girl.field_6012 + 25);
                     class_243 var15 = var4.method_1029();
                     double var16 = 1.0 - class_3532.method_15350(var8.method_26825(class_5134.field_23718), 0.0, 1.0);
                     var8.method_5762(var15.field_1352 * 2.4 * var16, Math.max(0.65, var15.field_1351 * 0.9) * var16, var15.field_1350 * 2.4 * var16);
                     var8.field_6037 = true;
                  }
               }
            }
         }
      }
   }

   public void tick() {
      if (!this.girl.method_37908().field_9236 && isNyx(this.girl)) {
         class_1657 var1 = this.girl.method_5642() instanceof class_1657 var2 ? var2 : null;
         if (!this.active()) {
            this.tickAerialRam();
            this.girl.method_5875(false);
            this.lastRider = var1 == null ? null : var1.method_5667();
            this.lastObserved = null;
            this.lastSafe = null;
            this.blockedDescentTicks = 0;
         } else {
            if (var1 instanceof class_3222 var10 && !var1.method_7340()) {
               this.validateVehicleMove(var10);
            } else if (var1 != null) {
               this.observe(var1);
            } else {
               this.lastObserved = null;
               this.lastSafe = null;
               this.observedRider = null;
            }

            this.tickAerialRam();
            if (this.lastRider != null && (var1 == null || !this.lastRider.equals(var1.method_5667()))) {
               class_3222 var11 = this.girl.method_5682().method_3760().method_14602(this.lastRider);
               if (var11 != null) {
                  SAFE_FALL.put(var11.method_5667(), var11.method_37908().method_8510() + 2400L);
                  var11.field_6017 = 0.0F;
                  var11.method_6092(new class_1293(class_1294.field_5906, 600, 0, true, true));
               }
            }

            this.lastRider = var1 == null ? null : var1.method_5667();
            if (var1 == null
               || !var1.method_5805()
               || !this.girl.method_6171(var1)
               || this.girl.isPoweredOff()
               || this.girl.method_6113()
               || this.girl.isDlcDormant()) {
               this.land();
            }

            double var12 = FE.volume(this.girl.method_37908(), this.girl, FE.wings(this.girl, this.girl.method_19538(), this.phase(), this.phaseTicks));
            double var4 = var1 != null && !var1.method_7340() ? this.observedVerticalProgress : this.girl.method_18798().field_1351;
            boolean var6 = false;
            if (this.phase() == 6 && var12 > 1.0E-6 && Math.abs(var4) < 0.005) {
               var6 = ++this.blockedDescentTicks >= 10;
            } else {
               this.blockedDescentTicks = 0;
            }

            if (this.inputAt == Long.MIN_VALUE || this.girl.method_37908().method_8510() - this.inputAt > 10L) {
               this.vertical = 0;
               this.manualVertical = false;
            }

            this.girl.method_5942().method_6340();
            this.girl.field_6017 = 0.0F;
            this.girl.method_5875(true);
            this.phaseTicks++;
            if (var6) {
               this.setPhase((byte)5);
            }

            if (isDash(this.phase())) {
               if (this.controlsSuspended || this.phaseTicks >= 10) {
                  this.girl.method_18799(class_243.field_1353);
                  this.setPhase(this.flightPhase(var1));
               }
            } else if (this.phase() == 1 && this.phaseTicks >= 32) {
               this.setPhase((byte)(!this.landingRequested && this.openWingSpace(class_243.field_1353) ? 2 : 6));
            } else if (this.phase() == 6) {
               if (this.groundDistance() <= 3.92) {
                  this.setPhase((byte)5);
               }
            } else if (this.phase() == 5) {
               class_243 var7 = this.phaseTicks >= 36 ? FE.landedPosition(this.girl) : null;
               if (var7 != null) {
                  boolean var8 = var7.method_1025(this.girl.method_19538()) > 1.0E-10;
                  this.girl.method_33574(var7);
                  this.setPhase((byte)0);
                  this.girl.method_5875(false);
                  this.girl.method_24830(true);
                  this.girl.method_18799(this.girl.method_18798().method_18805(0.3, 0.0, 0.3));
                  if (var8 && var1 instanceof class_3222 var9) {
                     var9.field_13987.method_14364(new class_2692(this.girl));
                  }
               }
            } else if (var1 != null && this.phase() != 1) {
               this.setPhase(this.flightPhase(var1));
            }

            this.tickFlapSound();
         }
      }
   }

   public double animationTick(double sample) {
      return animationTick(this.phase(), this.girl.nyxFlightStarted(), this.girl.method_37908().method_8510() + sample - Math.floor(sample));
   }

   private void setPhase(byte phase) {
      if (this.phase() != phase) {
         this.girl.setNyxFlightState(phase);
         if (phase != 0) {
            this.girl.interruptNyxRideAction();
         }

         this.phaseTicks = 0;
      }
   }

   private int movementPhaseTicks() {
      if (!this.girl.method_37908().field_9236) {
         return this.phaseTicks;
      } else if (isDash(this.phase())) {
         return (int)class_3532.method_15363((float)(this.girl.method_37908().method_8510() - this.girl.nyxFlightStarted()), 0.0F, 10.0F);
      } else {
         if (this.clientPhase != this.phase()) {
            this.clientPhase = this.phase();
            this.clientPhaseAt = this.girl.method_37908().method_8510();
         }

         return (int)Math.min(this.phase() == 5 ? 36L : 32L, Math.max(0L, this.girl.method_37908().method_8510() - this.clientPhaseAt));
      }
   }

   private void observe(class_1657 rider) {
      this.lastObserved = this.girl.method_19538();
      this.lastSafe = this.lastObserved;
      this.observedWorld = this.girl.method_37908();
      this.observedRider = rider.method_5667();
      this.observedYaw = this.girl.method_36454();
      this.safeYaw = this.observedYaw;
      this.observedVerticalProgress = 0.0;
   }

   public static class_243 mouthOffset(xY girl, double worldTick) {
      byte var3 = animationPhase(girlx.nyxFlightState());
      long var4 = girlx.nyxFlightStarted();
      double var6 = animationElapsed(var4, worldTick);
      int var8 = animationBlendTicks(var3);
      return var8 > 0 && var6 < var8
         ? girlx.nyxFlightMouthFrom().method_35590(FL.mouthPose(var3, 0.0), var6 / var8)
         : FL.mouthPose(var3, animationTick(var3, var4, worldTick));
   }

   public static RawAnimation animation(byte phase, String prefix) {
      String var2 = prefix + clipSuffix(phase);
      return phase != 1 && phase != 5 && !isDash(phase) ? RawAnimation.begin().thenLoop(var2) : RawAnimation.begin().thenPlayAndHold(var2);
   }

   private void tickFlapSound() {
      byte var1 = animationPhase(this.phase());
      long var2 = this.girl.nyxFlightStarted();
      double var4 = animationElapsed(var2, this.girl.method_37908().method_8510()) - animationBlendTicks(var1);
      int var6 = wingbeatTicks(var1);
      long var7 = var6 != 0 && !(var4 < 0.0) ? (long)Math.floor((var4 - var6 * 0.5) / var6) : Long.MIN_VALUE;
      if (this.active() && var2 == this.flapStarted && var1 == this.flapPhase) {
         if (var7 > this.flapBeat && var7 >= 0L && (var1 != 1 && var1 != 5 || var4 <= 26.0)) {
            this.girl.method_5783(class_3417.field_14550, 0.55F, var1 == 4 ? 1.15F : 0.95F);
         }

         this.flapBeat = var7;
      } else {
         this.flapStarted = var2;
         this.flapPhase = var1;
         this.flapBeat = var7;
      }
   }

   public static void register() {
      ServerPlayNetworking.registerGlobalReceiver(DASH_INPUT, (server, player, handler, buf, sender) -> {
         short var5 = buf.readUnsignedByte();
         server.execute(() -> {
            if (player.method_5854() instanceof xY var2 && isNyx(var2)) {
               var2.nyxFlight().requestDash(player, var5);
            }
         });
      });
      ServerPlayNetworking.registerGlobalReceiver(
         INPUT,
         (server, player, handler, buf, sender) -> {
            boolean var5 = buf.readBoolean();
            int var6 = class_3532.method_15340(buf.readByte(), -1, 1);
            boolean var7 = buf.readBoolean();
            boolean var8 = buf.readBoolean();
            server.execute(
               () -> {
                  if (player.method_5854() instanceof xY var5x
                     && isNyx(var5x)
                     && var5x.method_6171(player)
                     && var5x.method_5642() == player
                     && !var5x.isCarryingInArms()
                     && var5x.method_5805()
                     && var5x.getVariant().isAvailable()) {
                     var5x.nyxFlight().acceptInput(player, var5, var6, var7, var8);
                  }
               }
            );
         }
      );
      ServerLivingEntityEvents.ALLOW_DAMAGE.register((AllowDamage)(entity, source, amount) -> {
         if (entity instanceof class_3222 var3 && source.method_49708(class_8111.field_42345)) {
            Long var4 = SAFE_FALL.remove(var3.method_5667());
            return var4 == null || var4 < var3.method_37908().method_8510();
         } else {
            return true;
         }
      });
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> SAFE_FALL.entrySet().removeIf(entry -> {
         class_3222 var2 = server.method_3760().method_14602(entry.getKey());
         return var2 == null || var2.method_24828() || !var2.method_5805() || var2.method_37908().method_8510() > entry.getValue();
      }));
      ServerLifecycleEvents.SERVER_STOPPED.register((ServerStopped)server -> SAFE_FALL.clear());
   }

   public static String clipSuffix(byte phase) {
      return switch (phase) {
         case 1 -> "takeoff";
         case 2, 6 -> "hover";
         case 3 -> "cruise";
         case 4 -> "boost";
         case 5 -> "land";
         case 7 -> "dash_forward";
         case 8 -> "dash_backward";
         case 9 -> "dash_left";
         case 10 -> "dash_right";
         default -> "ground";
      };
   }

   public void acceptInput(class_3222 rider, boolean toggle, int direction) {
      this.acceptInput(rider, toggle, direction, direction != 0, false);
   }

   private boolean openWingSpace(class_243 movement) {
      return FE.volume(this.girl.method_37908(), this.girl, this.wingBox().method_18804(movement)) <= 1.0E-6;
   }

   public FD(xY girl) {
      this.clientPhase = 0;
      this.ramAge = Integer.MIN_VALUE;
      this.ramReady = new HashMap<>();
      this.flapStarted = Long.MIN_VALUE;
      this.flapPhase = 0;
      this.flapBeat = Long.MIN_VALUE;
      this.dashReadyTick = Integer.MIN_VALUE;
      this.dashClock = Long.MIN_VALUE;
      this.blockedDashClock = Long.MIN_VALUE;
      this.girl = girlx;
   }

   public static void placePassenger(xY girl, class_1297 passenger, class_4738 updater) {
      double var3 = Math.toRadians(girlx.field_6283);
      class_243 var5 = passenger instanceof class_1657 ? cameraOffset(girlx, girlx.method_37908().method_8510()) : new class_243(0.0, 1.24243773, 0.64692224);
      updater.accept(
         passenger,
         girlx.method_23317() - Math.cos(var3) * var5.field_1352 + Math.sin(var3) * var5.field_1350,
         girlx.method_23318() + var5.field_1351,
         girlx.method_23321() - Math.sin(var3) * var5.field_1352 - Math.cos(var3) * var5.field_1350
      );
      if (passenger instanceof FT) {
         passenger.method_36456(girlx.field_6283);
         passenger.field_5982 = girlx.field_6283;
         passenger.method_5847(girlx.field_6283);
      }
   }

   private byte flightPhase(class_1657 rider) {
      boolean var2 = rider != null && !this.controlsSuspended && Math.abs(rider.field_6250) + Math.abs(rider.field_6212) > 0.02;
      return (byte)(var2 ? (this.girl.isRideRunning() ? 4 : 3) : 2);
   }

   public void write(class_2487 nbt) {
      nbt.method_10556("NyxFlying", this.active());
   }

   public void localVertical(int direction) {
      this.localControls(direction, direction != 0, false);
   }

   private double groundDistance() {
      class_243 var1 = this.girl.method_19538().method_1031(0.0, 0.05, 0.0);
      class_3965 var2 = this.girl
         .method_37908()
         .method_17742(new class_3959(var1, var1.method_1031(0.0, -5.0, 0.0), class_3960.field_17558, class_242.field_1347, this.girl));
      return var2.method_17783() == class_240.field_1333 ? Double.POSITIVE_INFINITY : Math.max(0.0, this.girl.method_23318() - var2.method_17784().field_1351);
   }

   public static int animationLengthTicks(byte phase) {
      if (isDash(phase)) {
         return 8;
      } else {
         return switch (animationPhase(phase)) {
            case 3 -> 24;
            case 4 -> 24;
            default -> 32;
         };
      }
   }

   public void acceptInput(class_3222 rider, boolean toggle, int direction, boolean manual, boolean suspended) {
      if (!this.girl.method_37908().field_9236
         && rider.method_5854() == this.girl
         && this.girl.method_6171(rider)
         && this.girl.method_5642() == rider
         && !this.girl.isCarryingInArms()
         && this.girl.method_5805()
         && this.girl.getVariant().isAvailable()) {
         this.vertical = class_3532.method_15340(direction, -1, 1);
         this.manualVertical = manual || this.vertical != 0;
         this.controlsSuspended = suspended;
         this.inputAt = this.girl.method_37908().method_8510();
         if (toggle && !suspended) {
            if (this.active()) {
               this.land();
               rider.method_7353(class_2561.method_43471("bonfie.nyx.flight.landing"), true);
            } else if (!this.girl.isPoweredOff()
               && !this.girl.method_6113()
               && !this.girl.isHeldStill()
               && !this.girl.isDlcDormant()
               && this.girl.method_37908().method_8587(this.girl, this.girl.method_5829().method_1012(0.0, 4.09, 0.0))
               && !(FE.volume(this.girl.method_37908(), this.girl, this.wingBox().method_989(0.0, 3.84, 0.0)) > 1.0E-6)
               && FE.clearTakeoff(this.girl.method_37908(), this.girl, 0.12)) {
               this.landingRequested = false;
               this.lastRider = rider.method_5667();
               this.setPhase((byte)1);
               this.observe(rider);
               this.girl.method_5875(true);
               this.girl.method_18800(this.girl.method_18798().field_1352 * 0.25, 0.12, this.girl.method_18798().field_1350 * 0.25);
               this.girl.method_5942().method_6340();
               this.girl.method_5783(class_3417.field_14671, 0.85F, 1.05F);
               rider.method_7353(class_2561.method_43471("bonfie.nyx.flight.started"), true);
            } else {
               rider.method_7353(class_2561.method_43471("bonfie.nyx.flight.blocked"), true);
            }
         }
      }
   }

   public static boolean canDash(byte phase) {
      return phase == 2 || phase == 3 || phase == 4;
   }

   public static byte animationPhase(byte phase) {
      return phase == 6 ? 2 : phase;
   }

   public double animationElapsed(double sample) {
      return animationElapsed(this.girl.nyxFlightStarted(), this.girl.method_37908().method_8510() + sample - Math.floor(sample));
   }

   public static class_243 mouthPosition(xY girl, double worldTick) {
      class_243 var3 = mouthOffset(girlx, worldTick);
      double var4 = Math.toRadians(girlx.field_6283);
      return girlx.method_19538()
         .method_1031(
            -Math.cos(var4) * var3.field_1352 + Math.sin(var4) * var3.field_1350,
            var3.field_1351,
            -Math.sin(var4) * var3.field_1352 - Math.cos(var4) * var3.field_1350
         );
   }

   public static int animationBlendTicks(byte phase) {
      if (isDash(phase)) {
         return 2;
      } else {
         return switch (animationPhase(phase)) {
            case 0, 1 -> 0;
            case 5 -> 4;
            default -> 8;
         };
      }
   }

   public static boolean isNyx(GirlEntity girl) {
      return girlx instanceof xY var1 && var1.getVariant() == CompanionVariant.NYX;
   }

   public static class_243 cameraOffset(xY girl, double worldTick) {
      byte var3 = animationPhase(girlx.nyxFlightState());
      long var4 = girlx.nyxFlightStarted();
      double var6 = animationElapsed(var4, worldTick);
      int var8 = animationBlendTicks(var3);
      return var8 > 0 && var6 < var8
         ? girlx.nyxFlightCameraFrom().method_35590(FL.cameraPose(var3, 0.0), var6 / var8)
         : FL.cameraPose(var3, animationTick(var3, var4, worldTick));
   }

   private class_238 wingBox() {
      return FE.wings(this.girl, this.girl.method_19538(), (byte)2, 0);
   }

   public void land() {
      if (this.active()) {
         this.landingRequested = true;
         if (this.phase() != 1 && this.phase() != 5) {
            this.setPhase((byte)6);
         }
      }
   }

   public void read(class_2487 nbt) {
      if (isNyx(this.girl) && nbt.method_10577("NyxFlying")) {
         this.setPhase((byte)6);
         this.girl.method_5875(true);
      }
   }

   public byte phase() {
      return this.girl.nyxFlightState();
   }

   public static boolean isDash(byte phase) {
      return phase >= 7 && phase <= 10;
   }

   public static double animationElapsed(long started, double worldTick) {
      return Double.isFinite(worldTick) ? Math.max(0.0, worldTick - started) : 0.0;
   }

   private void validateVehicleMove(class_3222 rider) {
      if (this.lastObserved != null && this.observedWorld == this.girl.method_37908() && rider.method_5667().equals(this.observedRider)) {
         class_243 var2 = this.lastObserved;
         class_243 var3 = this.girl.method_19538();
         class_243 var4 = var3.method_1020(var2);
         float var5 = this.girl.method_36454();
         double var6 = isDash(this.phase()) ? 19.85 : 9.950000000000001;
         double var8 = isDash(this.phase()) ? Math.hypot(3.25, 0.22) * 6.0 + 0.35 : MAX_ACCEPTED_DISTANCE;
         boolean var10 = Double.isFinite(var3.field_1352)
            && Double.isFinite(var3.field_1351)
            && Double.isFinite(var3.field_1350)
            && Float.isFinite(var5)
            && Math.abs(class_3532.method_15393(var5 - this.observedYaw)) <= 135.0F
            && var4.method_37268() <= var6 * var6
            && Math.abs(var4.field_1351) <= 9.850000000000001
            && var4.method_1027() <= var8 * var8
            && (var3.field_1351 <= this.girl.method_37908().method_31600() - 4 || var3.field_1351 <= var2.field_1351);
         class_243 var11 = var2;
         float var12 = this.observedYaw;
         if (var10) {
            double var13 = FE.movementFraction(this.girl, var2, var4, this.phase(), this.phaseTicks, this.observedYaw, var5);
            if (var13 >= 0.999999999) {
               var11 = var3;
               var12 = var5;
            }
         }

         if (var11.method_1025(var3) > 1.0E-10 || Math.abs(class_3532.method_15393(var12 - var5)) > 0.001) {
            if (!var10 && this.lastSafe != null && this.lastSafe.method_1025(var2) < 25.0) {
               var11 = this.lastSafe;
               var12 = this.safeYaw;
            }

            this.girl.method_5808(var11.field_1352, var11.field_1351, var11.field_1350, var12, 0.0F);
            this.girl.method_5636(var12);
            this.girl.method_5847(var12);
            this.girl.method_18799(class_243.field_1353);
            rider.field_13987.method_14364(new class_2692(this.girl));
         }

         this.observedVerticalProgress = var11.field_1351 - var2.field_1351;
         this.lastObserved = var11;
         this.observedYaw = var12;
         if (FE.volume(this.girl.method_37908(), this.girl, FE.wings(this.girl, var11, this.phase(), this.phaseTicks + 1)) <= 1.0E-6) {
            this.lastSafe = var11;
            this.safeYaw = var12;
         }
      } else {
         this.observe(rider);
      }
   }

   static class_243 targetVelocity(float yaw, float pitch, double forward, double sideways, boolean boost, int vertical, boolean manual) {
      forward = Double.isFinite(forward) ? class_3532.method_15350(forward, -1.0, 1.0) : 0.0;
      sideways = Double.isFinite(sideways) ? class_3532.method_15350(sideways, -1.0, 1.0) * 0.65 : 0.0;
      if (forward < 0.0) {
         forward *= 0.45;
      }

      double var9 = Math.max(1.0, Math.hypot(sideways, forward));
      double var11 = boost ? 1.6 : 0.46;
      double var13 = Math.toRadians(Float.isFinite(yaw) ? yaw : 0.0);
      double var15 = forward > 0.02 && !manual && Float.isFinite(pitch) ? Math.toRadians(class_3532.method_15363(-pitch, -90.0F, 90.0F)) : 0.0;
      double var17 = forward * Math.cos(var15);
      return new class_243(
         (sideways * Math.cos(var13) - var17 * Math.sin(var13)) * var11 / var9,
         manual ? class_3532.method_15340(verticalx, -1, 1) * 0.22 : forward * Math.sin(var15) * var11 / var9,
         (var17 * Math.cos(var13) + sideways * Math.sin(var13)) * var11 / var9
      );
   }

   public boolean requestDash(class_3222 rider, int direction) {
      if (!this.girl.method_37908().field_9236
         && direction >= 0
         && direction <= 3
         && canDash(this.phase())
         && rider.method_5854() == this.girl
         && rider.method_5805()
         && this.girl.method_6171(rider)
         && this.girl.method_5642() == rider
         && !this.girl.isCarryingInArms()
         && this.girl.method_5805()
         && !this.girl.isPoweredOff()
         && !this.girl.method_6113()
         && !this.girl.isDlcDormant()
         && this.girl.getVariant().isAvailable()
         && !this.controlsSuspended
         && this.girl.field_6012 >= this.dashReadyTick) {
         this.dashReadyTick = this.girl.field_6012 + 40;
         this.setPhase((byte)(7 + direction));
         this.dashHeading = rider.method_36454();
         this.dashClock = this.girl.nyxFlightStarted();
         this.blockedDashClock = Long.MIN_VALUE;
         this.girl.method_18799(class_243.field_1353);
         this.girl.method_5942().method_6340();
         return true;
      } else {
         return false;
      }
   }

   public void localControls(int direction, boolean manual, boolean suspended) {
      if (this.girl.method_37908().field_9236) {
         this.vertical = class_3532.method_15340(direction, -1, 1);
         this.manualVertical = manual || this.vertical != 0;
         this.controlsSuspended = suspended;
      }
   }
}
