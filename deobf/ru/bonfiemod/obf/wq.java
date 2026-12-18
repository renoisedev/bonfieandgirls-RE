package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import ru.bonfiemod.chatter.SpeechPriority;

public final class wq {
   private boolean announced;
   private static final int STEP = 20;
   private int forcedTicks;
   private static final int REPATH_INTERVAL = 10;
   private int approachTicks;
   public static final long NIGHT_END = 23000L;
   private static final int WALK_LIMIT = 64;
   private int repathTimer;
   private static final double ARRIVE_SQ = 9.0;
   private static final double TALK_RANGE_SQ = 576.0;
   public static final int WAKE_VARIANTS = 10;
   private static final int APPROACH_TIMEOUT = 800;
   public static final long NIGHT_START = 13000L;
   private final GirlEntity girl;
   private wp phase = wp.AWAKE;
   private static final int LANDING_SEARCH = 6;
   private boolean ordered;

   private boolean isNight() {
      long var1 = this.girl.method_37908().method_8532() % 24000L;
      return var1 >= 13000L && var1 < 23000L;
   }

   private boolean say(String event, int variants) {
      class_1657 var3 = this.nearbyOwner();
      if (var3 == null) {
         return false;
      } else {
         String var4 = event + ci.girlId(this.girl);
         String[] var5 = new String[variants];

         for (int var6 = 0; var6 < variants; var6++) {
            var5[var6] = var4 + (var6 + 1);
         }

         String var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","night/">(event);
         return this.girl.sayTo(var3, co.pick(this.girl, var7, var5), SpeechPriority.RESPONSE, var7);
      }
   }

   public boolean isBusy() {
      return this.phase != wp.AWAKE;
   }

   public wp getPhase() {
      return this.phase;
   }

   private void sayStatus() {
      class_1657 var1 = this.nearbyOwner();
      if (var1 != null) {
         int var2 = Math.round(this.girl.method_6032() / this.girl.method_6063() * 100.0F);
         int var3 = Math.round(this.girl.getMood() / 100.0F * 100.0F);
         this.girl
            .sayTo(
               var1,
               class_2561.method_43469("bonfie.night.status", new Object[]{var2, this.girl.getProtection(), var3}),
               SpeechPriority.RESPONSE,
               "night/status"
            );
      }
   }

   private void wakeQuietly() {
      if (this.forcedTicks <= 0 || this.ordered) {
         if (this.phase != wp.AWAKE) {
            this.phase = wp.AWAKE;
            this.forcedTicks = 0;
            this.ordered = false;
            this.girl.setSleeping(false);
            this.girl.updateFaceFromMood();
         }
      }
   }

   public wq(GirlEntity girl) {
      this.girl = girlx;
   }

   private void beginNight() {
      this.girl.clearWorkState();
      this.girl.method_5942().method_6340();
      class_2338 var1 = this.homeHere();
      if (var1 == null) {
         this.announce("sleep_home");
         this.fallAsleep();
      } else if (var1.method_19771(this.girl.method_24515(), 64.0)) {
         this.phase = wp.GOING_HOME;
         this.approachTicks = 0;
         this.repathTimer = 0;
         this.announce("sleep_home");
      } else {
         this.announce("sleep_far");
         this.teleportHome(var1);
         this.fallAsleep();
      }
   }

   private void announce(String event) {
      if (!this.announced) {
         this.announced = true;
         this.say(event, 2);
      }
   }

   private void fallAsleep() {
      this.phase = wp.ASLEEP;
      this.girl.method_5942().method_6340();
      this.girl.setSleeping(true);
      this.girl.updateFaceFromMood();
   }

   private boolean allowed() {
      if (this.girl.hasEndlessCharge()) {
         return false;
      } else if (!this.girl.getFreeWill().isEnabled()) {
         return false;
      } else if (this.girl.getTrip().isOnTrip()) {
         return false;
      } else if (this.girl.hasRider() || this.girl.isHeldStill()) {
         return false;
      } else if (this.girl.method_5968() != null) {
         return false;
      } else {
         return switch (this.girl.getMode()) {
            case GATHER, CARETAKER, WANDER, REST -> true;
            default -> false;
         };
      }
   }

   public boolean canBeginForcedCharge() {
      return this.girl.hasEndlessCharge() ? false : this.forcedTicks > 0 || !this.girl.hasRider();
   }

   public void writeNbt(class_2487 nbt) {
      nbt.method_10567("BonfieNightPhase", (byte)this.phase.ordinal());
      nbt.method_10569("BonfieNightForced", this.forcedTicks);
      nbt.method_10556("BonfieNightOrdered", this.ordered);
   }

   public boolean beginOrderedCharge(int ticks) {
      if (!this.canBeginOrderedCharge(ticks)) {
         return false;
      } else {
         this.forcedTicks = ticks;
         this.ordered = true;
         this.phase = wp.ASLEEP;
         this.announced = true;
         this.fallAsleep();
         return true;
      }
   }

   private class_1657 nearbyOwner() {
      class_1309 var1 = this.girl.method_35057();
      if (var1 instanceof class_1657 var2) {
         if (var1.method_37908() != this.girl.method_37908()) {
            return null;
         } else {
            return this.girl.method_5858(var1) > 576.0 ? null : var2;
         }
      } else {
         return null;
      }
   }

   private void wakeUp() {
      this.phase = wp.AWAKE;
      this.forcedTicks = 0;
      this.ordered = false;
      this.girl.setSleeping(false);
      this.girl.updateFaceFromMood();
      this.girl.requestActionForced("stretch");
      if (this.say("wake", 10)) {
         this.sayStatus();
      }
   }

   public boolean beginForcedCharge(int ticks) {
      if (this.girl.hasEndlessCharge()) {
         return false;
      } else if (this.forcedTicks > 0) {
         return true;
      } else if (!this.canBeginForcedCharge()) {
         return false;
      } else {
         this.forcedTicks = ticks;
         this.ordered = false;
         this.phase = wp.ASLEEP;
         this.announced = true;
         this.fallAsleep();
         return true;
      }
   }

   public boolean isGoingHome() {
      return this.phase == wp.GOING_HOME;
   }

   public boolean isForcedCharge() {
      return this.forcedTicks > 0;
   }

   private void tickApproach() {
      class_2338 var1 = this.homeHere();
      if (var1 == null) {
         this.fallAsleep();
      } else if (this.girl.method_5649(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5) <= 9.0) {
         this.fallAsleep();
      } else if (++this.approachTicks >= 800) {
         this.announced = false;
         this.announce("sleep_far");
         this.teleportHome(var1);
         this.fallAsleep();
      } else {
         if (--this.repathTimer <= 0) {
            this.repathTimer = 10;
            this.girl.method_5942().method_6337(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5, 0.85);
         }
      }
   }

   public void readNbt(class_2487 nbt) {
      wp[] var2 = wp.values();
      this.phase = var2[Math.floorMod(nbt.method_10571("BonfieNightPhase"), var2.length)];
      if (this.phase == wp.GOING_HOME) {
         this.phase = wp.AWAKE;
      }

      this.approachTicks = 0;
      this.repathTimer = 0;
      this.announced = false;
      this.forcedTicks = Math.max(0, nbt.method_10550("BonfieNightForced"));
      this.ordered = nbt.method_10577("BonfieNightOrdered");
      if (this.forcedTicks > 0) {
         this.phase = wp.ASLEEP;
      }

      this.girl.setSleeping(this.phase == wp.ASLEEP);
   }

   private void teleportHome(class_2338 home) {
      class_2338 var2 = xq.landingSpotNear(this.girl, home, 6);
      if (var2 != null) {
         this.girl.method_5942().method_6340();
         this.girl.method_5808(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5, this.girl.method_36454(), 0.0F);
      }
   }

   public void onTimeSkipped(long ticks) {
      if (this.forcedTicks > 0 && ticks > 0L) {
         this.forcedTicks = (int)Math.max(0L, this.forcedTicks - ticks);
         if (this.forcedTicks <= 0) {
            this.wakeUp();
         }
      }
   }

   public void tick() {
      if (!this.girl.hasEndlessCharge()) {
         if (this.forcedTicks > 0) {
            if (--this.forcedTicks <= 0) {
               this.wakeUp();
            }
         } else {
            if (this.phase == wp.GOING_HOME) {
               this.tickApproach();
            }

            if (this.girl.field_6012 % 20 == 0) {
               if (!this.allowed()) {
                  this.wakeQuietly();
               } else {
                  boolean var1 = this.isNight();
                  if (!var1) {
                     this.announced = false;
                  }

                  switch (this.phase) {
                     case AWAKE:
                        if (var1) {
                           this.beginNight();
                        }
                        break;
                     case GOING_HOME:
                        if (!var1) {
                           this.wakeQuietly();
                        }
                        break;
                     case ASLEEP:
                        if (!var1) {
                           this.wakeUp();
                        }
                  }
               }
            }
         }
      } else {
         if (this.phase != wp.AWAKE || this.forcedTicks > 0) {
            this.phase = wp.AWAKE;
            this.forcedTicks = 0;
            this.ordered = false;
            this.girl.setSleeping(false);
            this.girl.updateFaceFromMood();
         }
      }
   }

   public boolean canBeginOrderedCharge(int ticks) {
      return ticks > 0 && this.forcedTicks <= 0 && this.phase == wp.AWAKE && !this.girl.hasRider() && !this.girl.hasEndlessCharge();
   }

   public static String[] events() {
      return new String[]{"sleep_home", "sleep_far", "wake"};
   }

   private class_2338 homeHere() {
      return this.girl.chargeSpotHere();
   }
}
