package ru.bonfiemod.obf;

import java.util.Map;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animatable.model.CoreGeoModel;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.AnimationController.AnimationStateHandler;
import software.bernie.geckolib.core.animation.AnimationController.State;
import software.bernie.geckolib.core.state.BoneSnapshot;

public final class FX<T extends GeoAnimatable> extends AnimationController<T> {
   private boolean flightBootstrapPass;
   private final Supplier<Gm> frameState;
   private byte clockPhase;
   private long clockStarted;
   private boolean flightNeedsBootstrap;
   private final Supplier<GirlEntity> girl;
   private byte clockAction;
   private int clockFamily;
   private long clockNonce;
   private final DoubleSupplier framePartialTick;
   private double firstFrameTick = Double.NaN;

   public FX(T animatable, String name, int transition, AnimationStateHandler<T> handler, Supplier<GirlEntity> girl, DoubleSupplier framePartialTick) {
      this((T)animatable, name, transition, handler, girlx, framePartialTickx, null);
   }

   protected double adjustTick(double tick) {
      double var3 = super.adjustTick(tick);
      GirlEntity var5 = this.girl.get();
      double var6 = this.framePartialTick == null ? tick : this.framePartialTick.getAsDouble();
      if (var5 == null) {
         if (this.clockFamily == 3) {
            this.clockFamily = 0;
            this.flightNeedsBootstrap = false;
            this.firstFrameTick = Double.NaN;
         }

         return var3;
      } else {
         Gm var8 = this.frameState == null ? Gn.snapshot(var5) : this.frameState.get();
         if (var8 != null && var8.phase() >= 1 && var8.phase() <= 4) {
            if (this.beginsPhase(1, var8.nonce(), var8.phase(), var8.action(), var8.started(), tick)) {
               return 0.0;
            } else {
               return var3 == 0.0 && this.getAnimationState() == State.TRANSITIONING
                  ? 0.0
                  : Gn.animationTick(var8, var5.method_37908().method_8510() + var6 - Math.floor(var6));
            }
         } else {
            GV var9 = GW.snapshot(var5);
            if (var9 != null && GW.rigShown(var5)) {
               if (this.beginsPhase(2, var9.nonce(), var9.phase(), (byte)0, var9.started(), tick)) {
                  return 0.0;
               } else {
                  return var3 == 0.0 && this.getAnimationState() == State.TRANSITIONING ? 0.0 : GW.animationTick(var5, var6);
               }
            } else if (var5 instanceof xY var10 && FD.isNyx(var10) && var10.nyxFlight().active() && !var10.isCarryingInArms()) {
               byte var11 = FD.animationPhase(var10.nyxFlightState());
               if (this.clockFamily != 3 || this.clockPhase != var11 || this.clockStarted != var10.nyxFlightStarted()) {
                  this.flightNeedsBootstrap = true;
               }

               if (this.beginsPhase(3, 0L, var11, (byte)0, var10.nyxFlightStarted(), tick) && this.flightNeedsBootstrap && !this.flightBootstrapPass) {
                  this.lastPollTime = Double.NaN;
                  return 0.0;
               } else {
                  return this.getAnimationState() == State.TRANSITIONING ? var10.nyxFlight().animationElapsed(var6) : var10.nyxFlight().animationTick(var6);
               }
            } else {
               this.clockFamily = 0;
               this.firstFrameTick = Double.NaN;
               return var3;
            }
         }
      }
   }

   public void process(
      CoreGeoModel<T> model,
      AnimationState<T> state,
      Map<String, CoreGeoBone> bones,
      Map<String, BoneSnapshot> snapshots,
      double seekTime,
      boolean crashWhenCantFindBone
   ) {
      super.process(model, state, bones, snapshots, seekTime, crashWhenCantFindBone);
      if (this.clockFamily == 3 && this.flightNeedsBootstrap && this.currentAnimation != null && this.getAnimationState() != State.STOPPED) {
         GirlEntity var8 = this.girl.get();
         if (var8 instanceof xY var9 && FD.isNyx(var9) && var9.nyxFlight().active() && !var9.isCarryingInArms()) {
            double var10 = this.framePartialTick == null ? seekTime : this.framePartialTick.getAsDouble();
            this.flightBootstrapPass = true;

            try {
               if (var9.nyxFlight().animationElapsed(var10) >= FD.animationBlendTicks(var9.nyxFlightState())) {
                  this.animationState = State.RUNNING;
               }

               this.getBoneAnimationQueues().clear();
               super.process(model, state, bones, snapshots, seekTime, crashWhenCantFindBone);
            } finally {
               this.flightBootstrapPass = false;
               this.flightNeedsBootstrap = false;
            }
         }
      }
   }

   private boolean beginsPhase(int family, long nonce, byte phase, byte action, long started, double seekTime) {
      boolean var10 = family != this.clockFamily
         || nonce != this.clockNonce
         || phase != this.clockPhase
         || action != this.clockAction
         || started != this.clockStarted;
      this.clockFamily = family;
      this.clockNonce = nonce;
      this.clockPhase = phase;
      this.clockAction = action;
      this.clockStarted = started;
      if (var10) {
         this.firstFrameTick = seekTime;
      }

      return var10 || this.firstFrameTick == seekTime;
   }

   public FX(
      T animatable,
      String name,
      int transition,
      AnimationStateHandler<T> handler,
      Supplier<GirlEntity> girl,
      DoubleSupplier framePartialTick,
      Supplier<Gm> frameState
   ) {
      super(animatable, name, transition, handler);
      this.girl = girlx;
      this.framePartialTick = framePartialTickx;
      this.frameState = frameStatex;
   }

   public FX(T animatable, String name, int transition, AnimationStateHandler<T> handler, Supplier<GirlEntity> girl) {
      this((T)animatable, name, transition, handler, girlx, null);
   }
}
