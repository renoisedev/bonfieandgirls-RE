package ru.bonfiemod.client.render.face;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import ru.bonfiemod.client.render.PartialTick;
import ru.bonfiemod.entity.face.FaceEmotion;
import ru.bonfiemod.entity.face.FaceTemperament;
import ru.bonfiemod.entity.face.MouthShape;
import ru.bonfiemod.obf.GW;
import ru.bonfiemod.obf.Ge;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gm;
import ru.bonfiemod.obf.Gn;
import ru.bonfiemod.obf.dC;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.eh;
import ru.bonfiemod.obf.ep;
import ru.bonfiemod.obf.hB;
import ru.bonfiemod.obf.iX;
import ru.bonfiemod.obf.tP;
import ru.bonfiemod.obf.zV;
import ru.bonfiemod.obf.zW;

public final class FaceAnimator {
   private static final Map<GirlEntity, FaceAnimator> STATES = new WeakHashMap<>();
   private static final float TAU_EMOTION = 3.2F;
   private static final float TAU_BLUSH = 5.0F;
   private static final float TAU_GAZE = 6.5F;
   private static final float TAU_PUPIL = 2.2F;
   private static final float TAU_PUPIL_DILATION = 12.0F;
   private static final float LOOK_YAW_MAX = 32.0F;
   private static final float LOOK_PITCH_MAX = 18.0F;
   private static final double LOOK_RANGE = 12.0;
   private static final double LOOK_RANGE_SQ = 144.0;
   private static final float PUPIL_ANGLE_SPAN = 45.0F;
   private static final float BLINK_EVERY = 100.0F;
   private static final float BLINK_CLOSE_T = 2.0F;
   private static final float BLINK_HOLD_T = 1.2F;
   private static final float BLINK_OPEN_T = 3.0F;
   private static final float BLINK_LEN = 6.2F;
   private static final float LATENCY_BASE = 5.0F;
   private static final float FLASH_TICKS = 7.0F;
   private float squint;
   private float browTilt;
   private float browLift;
   private float gaze;
   private float pitchBias;
   private float blush;
   private float tears;
   private float shut;
   private float lookYaw;
   private float lookPitch;
   private float pupilX;
   private float pupilY;
   private float pupilDilation = 0.56F;
   private boolean previewGaze;
   private float previewGazeX;
   private float previewGazeY;
   private long previewGazeNanos;
   private float power = 1.0F;
   private static final float FACE_POWER_MIN = 0.35F;
   private float browSkew;
   private static final float BROW_SKEW_MAX = 0.22F;
   private float sweatLeft;
   private float sweatIn = 180.0F;
   private static final float SWEAT_LEN = 30.0F;
   private static final float SWEAT_GAP_MIN = 180.0F;
   private static final float SWEAT_GAP_MAX = 440.0F;
   private float earDroop;
   private float earSpread;
   private float posture;
   private float tailMood;
   private float appliedHeadYaw;
   private float appliedHeadPitch;
   private float appliedEarLeftX;
   private float appliedEarLeftZ;
   private float appliedEarRightX;
   private float appliedEarRightZ;
   private float appliedPosture;
   private MouthShape mouth = MouthShape.NEUTRAL;
   private float travel = 1.0F;
   private FaceEmotion shown = FaceEmotion.NEUTRAL;
   private FaceEmotion pending = FaceEmotion.NEUTRAL;
   private float pendingFor;
   private FaceEmotion flash;
   private float flashLeft;
   private float residual;
   private FaceEmotion residualOf = FaceEmotion.NEUTRAL;
   private float blinkIn;
   private float blinkLeft;
   private float malfunctionBlink;
   private float malfunctionClock;
   private int blinkBurst;
   private int flirtyBlinksLeft;
   private float flirtyBlinkGap;
   private boolean flirtyBlinkActive;
   private float touchSquintLeft;
   private float touchSquintCooldown;
   private float touchSquint;
   private int squintMask = 3;
   private float idlePlayIn;
   private static final int SQUINT_LEFT = 1;
   private static final int SQUINT_RIGHT = 2;
   private static final int SQUINT_BOTH = 3;
   private static final float IDLE_PLAY_MIN = 160.0F;
   private static final float IDLE_PLAY_MAX = 440.0F;
   private int rng;
   private float asymmetry;
   private float lastTime = Float.NaN;
   private static final float SWEAT_BLUSH_FROM = 0.72F;
   private static final float WINCE_LEN = 15.0F;
   private static final float WINCE_SQUINT = 11.0F;
   private static final float WINCE_BROW = 7.0F;
   private static final float WINCE_HEAD_PITCH = 6.5F;
   private static final float WINCE_HEAD_YAW = 4.5F;
   private static final float WINCE_EAR_DROOP = 26.0F;
   private static final float WINCE_EAR_SPREAD = -20.0F;
   private static final float WINCE_TAIL = -0.7F;
   private float winceLeft;
   private float winceSide = 1.0F;
   private float winceGain = 1.0F;
   private int lastHurt;
   private int lastOwnerHurt;
   private static final float SYMPATHY_GAIN = 0.5F;
   private static final float SYMPATHY_RANGE_SQ = 576.0F;
   private static final float SHADE_FEAR = 1.0F;
   private static final float SHADE_ANGRY = 0.55F;
   private static final float SHADE_DESPAIR = 0.38F;
   private static final float SHADE_DESPAIR_MOOD = 25.0F;
   private static final float SHADE_POWER_FROM = 0.45F;
   private float faceShade;
   private float despair;
   private static final float DESPAIR_NARROW = 0.45F;
   private static final float DRIFT_YAW = 3.4F;
   private static final float DRIFT_PITCH = 1.9F;
   private static final float DRIFT_ROLL = 1.5F;
   private static final float DRIFT_YAW_PERIOD = 186.0F;
   private static final float DRIFT_PITCH_PERIOD = 134.0F;
   private static final float DRIFT_ROLL_PERIOD = 298.0F;
   private static final float DRIFT_TALK = 1.5F;
   private static final float DRIFT_TAU = 24.0F;
   private float driftClock = Float.NaN;
   private float driftGain;
   private float driftYaw;
   private float driftPitch;
   private float driftRoll;
   private float emotionTilt;
   private static final float SLY_TILT = 11.0F;
   private static final float ROLL_TILT = 5.0F;
   private float appliedHeadRoll;
   private static final float TWO_PI = (float) (Math.PI * 2);
   private static final float TEAR_LEN = 32.0F;
   private static final float TEAR_GAP_MIN = 14.0F;
   private static final float TEAR_GAP_MAX = 46.0F;
   private static final float TEAR_FROM = 0.18F;
   private static final float TEAR_SWELL = 0.28F;
   private static final float TEAR_DRY = 0.82F;
   private static final float TEAR_SEED = 0.34F;
   private final float[] tearAge = new float[2];
   private final float[] tearWait = new float[]{0.0F, 8.400001F};
   private static final float ANGER_POWER_FROM = 0.62F;
   private static final float ANGER_DELAY = 10.0F;
   private static final float ANGER_BEAT = 26.0F;
   private float angerMark;
   private float angerDelay = 10.0F;
   private float angerBeat;
   private static final double NEAR_LOOK_FAR = 2.0;
   private static final double NEAR_LOOK_NEAR = 1.0;
   private static final float NEAR_LOOK_SHARE = 0.45F;
   private static final float NEAR_LOOK_MAX = 12.0F;
   private static final float NEAR_LOOK_FRONT = 100.0F;
   private float touchGlanceLeft;
   private float touchGlanceIn = 60.0F;
   private float strongSquint;
   private float rollTime = Float.NaN;
   private float rollWeight;
   private float rollLid;
   private static final float TAU_STRONG_SQUINT = 3.5F;
   private static final float TAU_ROLL = 1.6F;
   private static final float ROLL_SIDE = 5.0F;
   private static final float ROLL_ARC = 15.0F;
   private static final float ROLL_HOLD = 27.0F;
   private static final float ROLL_END = 38.0F;
   private static final float ROLL_LID = 0.22F;
   private static final float ROLL_UP = 0.18F;
   private static final float ROLL_UP_SHORT_LID = 0.08F;

   private FaceAnimator(GirlEntity girl) {
      this.rng = girl.method_5628() * 2654435761L != 0L ? girl.method_5628() * 40503 + 12345 : 7;
      this.asymmetry = (girl.method_5628() * 37 % 17 - 8) / 8.0F * 0.14F;
      this.idlePlayIn = 80.0F + (girl.method_5628() & 127) + this.nextFloat() * 160.0F;
      this.malfunctionClock = girl.method_5628() % 73 * 2.17F;
   }

   public static FaceAnimator of(GirlEntity girl) {
      return STATES.computeIfAbsent(girl, FaceAnimator::new);
   }

   public static void triggerFlirtyBlink(GirlEntity girl) {
      of(girl).beginFlirtyBlink();
   }

   public static void triggerSquint(GirlEntity girl) {
      FaceAnimator var1 = of(girl);
      if (!(var1.touchSquintLeft > 0.0F) && !var1.flirtyBlinkActive) {
         var1.beginSquint(3);
      }
   }

   public static void maybeTriggerTouchSquint(GirlEntity girl) {
      FaceAnimator var1 = of(girl);
      if (dH.isActiveFor(girl.method_5628()) && !(var1.touchSquintLeft > 0.0F) && !(var1.touchSquintCooldown > 0.0F)) {
         if (var1.nextFloat() >= 0.35F) {
            var1.touchSquintCooldown = 18.0F + var1.nextFloat() * 22.0F;
         } else {
            var1.beginSquint(3);
         }
      }
   }

   private void beginFlirtyBlink() {
      this.flirtyBlinkActive = true;
      this.flirtyBlinksLeft = 2;
      this.flirtyBlinkGap = 0.0F;
      this.blinkBurst = 0;
      this.blinkLeft = 6.2F;
      this.blinkIn = 100.0F;
   }

   private void beginSquint(int mask) {
      if (mask == 0) {
         mask = 3;
      }

      this.squintMask = mask;
      this.touchSquintLeft = 60.0F + this.nextFloat() * 20.0F;
      this.touchSquintCooldown = this.touchSquintLeft + 60.0F + this.nextFloat() * 80.0F;
   }

   public void beginPreviewGaze(GirlEntity girl, float x, float y) {
      this.previewGaze = true;
      this.previewGazeX = class_3532.method_15363(x, -1.0F, 1.0F);
      this.previewGazeY = class_3532.method_15363(y, -1.0F, 1.0F);
      long var4 = System.nanoTime();
      float var6 = this.previewGazeNanos == 0L ? 1.0F : class_3532.method_15363((float)(var4 - this.previewGazeNanos) / 5.0E7F, 0.0F, 3.0F);
      this.previewGazeNanos = var4;
      zW var7 = girl.pupilReach();
      this.lookYaw = approach(this.lookYaw, this.previewGazeX * 14.0F, var6, 6.5F);
      this.lookPitch = approach(this.lookPitch, this.previewGazeY * 8.0F, var6, 6.5F);
      this.pupilX = approach(this.pupilX, this.previewGazeX * var7.x() * 0.82F, var6, 2.2F);
      float var8 = this.previewGazeY < 0.0F ? var7.up() : var7.down();
      this.pupilY = approach(this.pupilY, -this.previewGazeY * var8 * 0.82F, var6, 2.2F);
   }

   public void endPreviewGaze() {
      this.previewGaze = false;
   }

   public void update(GirlEntity girl) {
      float var2 = girl.field_6012 + PartialTick.now();
      float var3 = Float.isNaN(this.lastTime) ? 1.0F : var2 - this.lastTime;
      this.lastTime = var2;
      var3 = class_3532.method_15363(var3, 0.0F, 10.0F);
      FaceTemperament var4 = girl.faceTemperament();
      float var5 = safePace(var4);
      FaceEmotion var6 = this.adopt(girl, var4, var3);
      FaceEmotion var7 = this.flashLeft > 0.0F ? this.flash : var6;
      this.updateTouchSquint(girl, var7, var3, var5);
      this.power = approach(this.power, girl.getFacePower() / 100.0F, var3, 3.2F * var5);
      float var8 = var4.expressiveness() * Math.max(0.35F, this.power);
      float var9 = var7 == FaceEmotion.NEUTRAL ? var4.restingSmile() : 0.0F;
      float var10 = (var7.squintDeg() + var9 * 4.0F) * var8;
      float var11 = var7.browTiltDeg() * var8;
      if (var7 == FaceEmotion.ANGRY) {
         var11 *= var4.angerGain();
      }

      if (this.residual > 0.01F) {
         var10 += this.residualOf.squintDeg() * var8 * this.residual;
         var11 += this.residualOf.browTiltDeg() * var8 * this.residual;
         this.residual = approach(this.residual, 0.0F, var3, 14.0F);
      }

      this.squint = approach(this.squint, var10, var3, 3.2F * var5);
      this.browTilt = approach(this.browTilt, var11, var3, 3.2F * var5);
      this.browLift = approach(this.browLift, var7.browLift() * var8, var3, 3.2F * var5);
      this.pitchBias = approach(this.pitchBias, var7.headPitchDeg(), var3, 6.5F * var5);
      float var12 = ep.active(girl) ? 7.0F : 1.6F;
      this.shut = approach(this.shut, var7.shutsEyes() ? 1.0F : 0.0F, var3, var12);
      float var13 = girl.getBlushLevel() / 100.0F;
      this.blush = approach(this.blush, var13, var3, 5.0F);
      this.updateSweat(var3);
      this.updateAnger(var7, var3);
      this.updateShade(var7, girl, var3);
      this.updateWince(girl, var3);
      boolean var14 = var7 == FaceEmotion.SAD && (girl.getMood() < 25.0F || girl.isGestureCrying());
      this.tears = approach(this.tears, var14 ? 1.0F : 0.0F, var3, var14 ? 22.0F : 9.0F);
      this.updateTears(var3);
      float var15 = var7.gazeAside() + this.blush * 0.45F;
      this.gaze = approach(this.gaze, class_3532.method_15363(var15, -1.0F, 1.0F), var3, 6.5F * var5);
      this.pupilDilation = approach(this.pupilDilation, girl.getPupilDilation() / 100.0F, var3, 12.0F);
      this.updateStrongSquint(var7, var3);
      this.updateLook(girl, var7, var3, var5);
      this.updateBlink(girl, var7, var3, var5);
      this.updateBody(var7, var3, var5, var8);
      this.travel = approach(this.travel, 1.0F, var3, 3.2F * var5);
      if (this.travel >= 0.5F) {
         this.mouth = var7.mouth();
      }
   }

   private FaceEmotion adopt(GirlEntity girl, FaceTemperament mood, float dt) {
      FaceEmotion var4 = eh.emotion(girl);
      FaceEmotion var5 = var4 != null ? var4 : girl.getFaceEmotion();
      if (var5 != this.pending) {
         this.pending = var5;
         this.pendingFor = 0.0F;
      } else {
         this.pendingFor += dt;
      }

      if (this.flashLeft > 0.0F) {
         this.flashLeft -= dt;
      }

      float var6 = var5.isImmediate() ? 0.0F : 5.0F / Math.max(0.2F, mood.pace());
      if (this.pending != this.shown && this.pendingFor >= var6) {
         this.browSkew = (this.nextFloat() - 0.5F) * 2.0F * 0.22F;
         if (this.shown != FaceEmotion.NEUTRAL && Math.abs(this.shown.squintDeg()) > 3.0F) {
            this.residualOf = this.shown;
            this.residual = 0.35F;
         }

         if (isCheerful(this.pending) && girl.getMood() < 40.0F) {
            this.flash = FaceEmotion.SAD;
            this.flashLeft = 7.0F;
         }

         this.shown = this.pending;
         this.travel = 0.0F;
      }

      return this.shown;
   }

   private static boolean isCheerful(FaceEmotion e) {
      return e == FaceEmotion.HAPPY || e == FaceEmotion.LAUGH || e == FaceEmotion.FLIRT || e == FaceEmotion.SLY_GAZE;
   }

   private void updateBlink(GirlEntity girl, FaceEmotion visible, float dt, float pace) {
      this.updateMalfunctionBlink(girl, dt);
      if (visible != FaceEmotion.SLEEP && !girl.isLyingInBed() && (!visible.shutsEyes() || this.flirtyBlinkActive)) {
         if (this.blinkLeft > 0.0F) {
            this.blinkLeft = Math.max(0.0F, this.blinkLeft - dt);
         } else if (!this.flirtyBlinkActive) {
            this.blinkIn -= dt;
            if (!(this.blinkIn > 0.0F)) {
               this.blinkLeft = 6.2F;
               if (this.blinkBurst > 0) {
                  this.blinkBurst--;
                  this.blinkIn = 8.2F;
               } else {
                  float var5 = switch (visible) {
                     case FEAR, ANGRY, SURPRISE -> 0.55F;
                     case THOUGHTFUL -> 1.35F;
                     default -> 1.0F;
                  };
                  float var6 = 0.55F + this.nextFloat() * 0.9F;
                  this.blinkIn = 100.0F * var5 * var6 / Math.max(0.2F, pace);
                  if (visible == FaceEmotion.SURPRISE) {
                     this.blinkIn += 25.0F;
                  }

                  if (this.nextFloat() < 0.2F) {
                     this.blinkBurst = 1;
                  }
               }
            }
         } else if (this.flirtyBlinksLeft <= 0) {
            this.flirtyBlinkActive = false;
            this.blinkIn = 100.0F;
         } else {
            this.flirtyBlinkGap -= dt;
            if (this.flirtyBlinkGap <= 0.0F) {
               this.blinkLeft = 6.2F;
               this.flirtyBlinksLeft--;
               this.flirtyBlinkGap = 2.0F;
            }
         }
      } else {
         this.blinkLeft = 0.0F;
         this.flirtyBlinkActive = false;
         this.flirtyBlinksLeft = 0;
      }
   }

   private void updateMalfunctionBlink(GirlEntity girl, float dt) {
      int var3 = girl.getDurability();
      if (var3 > 30 || girl.isAwakening() || girl.isAwaitingBoot()) {
         this.malfunctionBlink = 0.0F;
      } else if (var3 <= 0) {
         this.malfunctionBlink = 1.0F;
      } else {
         this.malfunctionClock += dt;
         float var4 = (30 - var3 + 1.0F) / 30.0F;
         float var5 = 30.0F - var4 * 16.0F;
         float var6 = closePulse(this.malfunctionClock % var5, 1.6F, 1.0F, 2.4F);
         float var7 = 230.0F - var4 * 125.0F;
         float var8 = 5.0F + var4 * 16.0F;
         float var9 = closePulse((this.malfunctionClock + 37.0F) % var7, 2.5F, var8, 3.5F);
         this.malfunctionBlink = Math.max(var6, var9);
      }
   }

   private static float closePulse(float phase, float close, float hold, float open) {
      if (phase < close) {
         return smooth(phase / close);
      } else {
         phase -= close;
         if (phase < hold) {
            return 1.0F;
         } else {
            phase -= hold;
            return phase < open ? smooth(1.0F - phase / open) : 0.0F;
         }
      }
   }

   private void updateSweat(float dt) {
      if (this.blush < 0.72F) {
         this.sweatLeft = 0.0F;
         this.sweatIn = 180.0F;
      } else if (this.sweatLeft > 0.0F) {
         this.sweatLeft = Math.max(0.0F, this.sweatLeft - dt);
      } else {
         this.sweatIn -= dt;
         if (!(this.sweatIn > 0.0F)) {
            this.sweatLeft = 30.0F;
            this.sweatIn = 180.0F + this.nextFloat() * 260.0F;
         }
      }
   }

   public float sweat() {
      if (this.sweatLeft <= 0.0F) {
         return 0.0F;
      } else {
         float var1 = 1.0F - this.sweatLeft / 30.0F;
         return var1 < 0.15F ? var1 / 0.15F : Math.max(0.0F, 1.0F - (var1 - 0.15F) / 0.85F);
      }
   }

   public float sweatFall() {
      return this.sweatLeft <= 0.0F ? 0.0F : 1.0F - this.sweatLeft / 30.0F;
   }

   private void updateWince(GirlEntity girl, float dt) {
      int var3 = girl.field_6235;
      if (var3 > this.lastHurt) {
         this.hit(1.0F);
      }

      this.lastHurt = var3;
      class_746 var4 = class_310.method_1551().field_1724;
      if (var4 != null && girl.method_6171(var4) && var4.method_5858(girl) <= 576.0) {
         if (var4.field_6235 > this.lastOwnerHurt) {
            this.hit(0.5F);
         }

         this.lastOwnerHurt = var4.field_6235;
      } else {
         this.lastOwnerHurt = 0;
      }

      this.winceLeft = Math.max(0.0F, this.winceLeft - dt);
   }

   private void hit(float gain) {
      if (!(this.winceLeft > 0.0F) || !(gain < this.winceGain)) {
         this.winceGain = gain;
         this.winceLeft = 15.0F;
         this.winceSide = this.nextFloat() < 0.5F ? -this.winceSide : this.winceSide;
      }
   }

   public float wince() {
      if (this.winceLeft <= 0.0F) {
         return 0.0F;
      } else {
         float var1 = 1.0F - this.winceLeft / 15.0F;
         float var2 = var1 < 0.13F ? var1 / 0.13F : smooth(1.0F - (var1 - 0.13F) / 0.87F);
         return var2 * this.winceGain;
      }
   }

   public float winceSide() {
      return this.winceSide;
   }

   private void updateShade(FaceEmotion visible, GirlEntity girl, float dt) {
      float var4 = switch (visible) {
         case FEAR -> 1.0F;
         case ANGRY -> 0.55F;
         default -> 0.0F;
         case SAD -> girl.getMood() < 25.0F ? 0.38F : 0.0F;
      };
      if (this.power < 0.45F) {
         var4 = 0.0F;
      }

      this.faceShade = approach(this.faceShade, var4, dt, var4 > this.faceShade ? 1.8F : 9.0F);
      boolean var5 = visible == FaceEmotion.SAD && girl.getMood() < 25.0F;
      this.despair = approach(this.despair, var5 ? 1.0F : 0.0F, dt, var5 ? 26.0F : 11.0F);
   }

   public float despair() {
      return this.despair;
   }

   public float faceShade() {
      return this.faceShade;
   }

   private void updateDrift(GirlEntity girl, FaceEmotion visible, float dt, float pace) {
      if (Float.isNaN(this.driftClock)) {
         this.driftClock = girl.method_5628() % 211 * 7.3F;
      }

      this.driftClock = this.driftClock + dt / Math.max(0.2F, pace);
      boolean var5 = visible == FaceEmotion.SLEEP || girl.isLyingInBed();
      float var6 = !var5 && !visible.ownsHead() ? (girl.isTalking() ? 1.5F : 1.0F) : 0.0F;
      this.driftGain = approach(this.driftGain, var6, dt, 24.0F);
      float var7 = (float)Math.sin(this.driftClock / 446.40002F * (float) (Math.PI * 2) + 1.7F);
      this.driftYaw = this.driftGain * 3.4F * ((float)Math.sin(this.driftClock / 186.0F * (float) (Math.PI * 2)) * 0.72F + var7 * 0.28F);
      this.driftPitch = this.driftGain * 1.9F * (float)Math.sin(this.driftClock / 134.0F * (float) (Math.PI * 2) + 0.9F);
      this.driftRoll = this.driftGain * 1.5F * (float)Math.sin(this.driftClock / 298.0F * (float) (Math.PI * 2) + 2.4F);
      float var8 = (girl.method_5628() & 1) == 0 ? 1.0F : -1.0F;
      float var9 = visible == FaceEmotion.SLY_GAZE ? 11.0F : (visible == FaceEmotion.EYE_ROLL ? 5.0F : 0.0F);
      this.emotionTilt = approach(this.emotionTilt, var9 * var8, dt, 6.0F);
      this.driftRoll = this.driftRoll + this.emotionTilt;
   }

   public float headRollDeg() {
      return this.driftRoll;
   }

   public float consumeHeadRoll() {
      float var1 = this.appliedHeadRoll;
      this.appliedHeadRoll = this.driftRoll;
      return var1;
   }

   private void updateTears(float dt) {
      if (this.tears < 0.18F) {
         this.tearAge[0] = this.tearAge[1] = 0.0F;
         this.tearWait[0] = 0.0F;
         this.tearWait[1] = 8.400001F;
      } else {
         for (int var2 = 0; var2 < 2; var2++) {
            if (this.tearAge[var2] > 0.0F) {
               this.tearAge[var2] = this.tearAge[var2] + dt;
               if (this.tearAge[var2] >= 32.0F) {
                  this.tearAge[var2] = 0.0F;
               }
            } else {
               this.tearWait[var2] = this.tearWait[var2] - dt;
               if (!(this.tearWait[var2] > 0.0F)) {
                  this.tearAge[var2] = 0.001F;
                  this.tearWait[var2] = 14.0F + this.nextFloat() * 32.0F;
               }
            }
         }
      }
   }

   public float tearDrop(int side) {
      float var2 = this.tearAge[side];
      if (var2 <= 0.0F) {
         return 0.0F;
      } else {
         float var3 = var2 / 32.0F;
         if (var3 < 0.12F) {
            return var3 / 0.12F;
         } else {
            return var3 > 0.82F ? Math.max(0.0F, 1.0F - (var3 - 0.82F) / 0.18F) : 1.0F;
         }
      }
   }

   public float tearStretch(int side) {
      float var2 = this.tearAge[side];
      if (var2 <= 0.0F) {
         return 0.34F;
      } else {
         float var3 = var2 / 32.0F;
         if (var3 <= 0.28F) {
            return 0.34F;
         } else {
            float var4 = smooth((var3 - 0.28F) / 0.53999996F);
            return 0.34F + 0.65999997F * var4;
         }
      }
   }

   private void updateAnger(FaceEmotion visible, float dt) {
      boolean var3 = visible == FaceEmotion.ANGRY && this.power >= 0.62F;
      if (var3) {
         this.angerDelay = Math.max(0.0F, this.angerDelay - dt);
      } else {
         this.angerDelay = 10.0F;
      }

      boolean var4 = var3 && this.angerDelay <= 0.0F;
      this.angerMark = approach(this.angerMark, var4 ? 1.0F : 0.0F, dt, var4 ? 2.5F : 7.0F);
      this.angerBeat += dt;
   }

   public float anger() {
      return this.angerMark;
   }

   public float angerPulse() {
      return 0.5F + 0.5F * (float)Math.sin(this.angerBeat / 26.0F * Math.PI * 2.0);
   }

   private void updateTouchSquint(GirlEntity girl, FaceEmotion visible, float dt, float pace) {
      boolean var5 = visible == FaceEmotion.SLEEP
         || girl.isLyingInBed()
         || visible.shutsEyes()
         || visible == FaceEmotion.WINK
         || visible == FaceEmotion.KISS
         || visible.squintDeg() < 0.0F;
      if (var5) {
         this.touchSquintLeft = 0.0F;
         this.touchSquint = approach(this.touchSquint, 0.0F, dt, 2.5F);
      } else {
         this.touchSquintLeft = Math.max(0.0F, this.touchSquintLeft - dt);
         this.touchSquintCooldown = Math.max(0.0F, this.touchSquintCooldown - dt);
         this.touchSquint = approach(this.touchSquint, this.touchSquintLeft > 0.0F ? 1.0F : 0.0F, dt, this.touchSquintLeft > 0.0F ? 3.2F : 4.0F);
         this.idlePlayIn -= dt;
         if (!(this.idlePlayIn > 0.0F)) {
            this.idlePlayIn = (160.0F + this.nextFloat() * 280.0F) / Math.max(0.2F, pace);
            if (dC.inScene(girl) || Gn.rigShown(girl) || GW.rigShown(girl)) {
               this.idlePlayIn *= 0.4F;
            }

            this.tryIdleEyePlay(girl);
         }
      }
   }

   private void tryIdleEyePlay(GirlEntity girl) {
      if (!this.flirtyBlinkActive && !(this.blinkLeft > 0.0F) && !(this.touchSquintLeft > 0.0F) && !(this.touchSquintCooldown > 0.0F) && girl.field_6235 <= 0) {
         if (this.nextFloat() < 0.42F) {
            this.beginFlirtyBlink();
         } else {
            float var3 = this.nextFloat();
            byte var2;
            if (var3 < 0.4F) {
               var2 = 1;
            } else if (var3 < 0.8F) {
               var2 = 2;
            } else {
               var2 = 3;
            }

            if (girl.hasEyePatch()) {
               var2 &= -2;
            }

            if (girl.hasLampEyes()) {
               var2 = 3;
            }

            if (var2 == 0) {
               var2 = 2;
            }

            this.beginSquint(var2);
         }
      }
   }

   private void updateLook(GirlEntity girl, FaceEmotion visible, float dt, float pace) {
      float var5 = 0.0F;
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      boolean var9 = false;
      if (!this.previewGaze) {
         this.tickTouchGlance(girl, dt);
      }

      FaceAnimator.LookTarget var10 = this.previewGaze ? null : this.gazeTarget(girl, visible);
      if (this.previewGaze) {
         var5 = this.previewGazeX * 14.0F;
         var6 = this.previewGazeY * 8.0F;
      } else if (var10 != null) {
         class_243 var11 = var10.position();
         double var12 = var11.field_1352 - girl.method_23317();
         double var14 = var11.field_1350 - girl.method_23321();
         float var16 = (float)(class_3532.method_15349(var14, var12) * (180.0 / Math.PI) - 90.0);
         var7 = class_3532.method_15393(var16 - girl.field_6283);
         double var17 = var11.field_1351 - girl.method_23320();
         double var19 = Math.sqrt(var12 * var12 + var14 * var14);
         var8 = (float)(-class_3532.method_15349(var17, Math.max(0.1, var19)) * (180.0 / Math.PI));
         if (var10.turnsHead()) {
            float var21 = !girl.isWatchingNearbyOwner() && !girl.isAlwaysLookingAtOwner() ? 32.0F : 60.0F;
            var5 = -class_3532.method_15363(var7 * 0.85F, -var21, var21);
            var6 = class_3532.method_15363(var8 * 0.6F, -18.0F, 18.0F);
         }

         var9 = true;
      }

      if (!this.previewGaze && (var10 == null || !var10.turnsHead())) {
         var5 += this.gaze * 32.0F * 0.55F;
         var6 += this.pitchBias;
         var6 = class_3532.method_15363(var6 + this.nearLookDown(girl), -18.0F, 18.0F);
      }

      if (!this.previewGaze) {
         this.updateDrift(girl, visible, dt, pace);
         var5 += this.driftYaw;
         var6 += this.driftPitch;
      }

      if (!this.previewGaze && girl.snackOwnsHead()) {
         var5 = 0.0F;
         var6 = 0.0F;
      }

      Gm var23 = Gn.snapshot(girl);
      if (!this.previewGaze && var23 != null && Gn.rigShown(girl)) {
         boolean var24 = var23.phase() == 3 && var23.kind() != Ge.BACK_HUG;
         var5 = var24 ? 0.0F : class_3532.method_15363(var5, -12.0F, 12.0F);
         var6 = var24 ? 0.0F : class_3532.method_15363(var6, -5.0F, 5.0F);
      }

      this.lookYaw = approach(this.lookYaw, var5, dt, 6.5F * pace);
      this.lookPitch = approach(this.lookPitch, var6, dt, 6.5F * pace);
      float var25 = 0.0F;
      float var13 = 0.0F;
      zW var28 = girl.pupilReach();
      if (this.previewGaze) {
         var25 = this.previewGazeX * var28.x() * 0.82F;
         float var15 = this.previewGazeY < 0.0F ? var28.up() : var28.down();
         var13 = -this.previewGazeY * var15 * 0.82F;
      } else if (var9) {
         float var29 = var28.span() > 0.0F ? var28.span() : 45.0F;
         float var31 = class_3532.method_15363(var7 + this.lookYaw, -var29, var29);
         float var33 = class_3532.method_15363(var8 - this.lookPitch, -var29, var29);
         var25 = -var31 / var29 * var28.x();
         var13 = -var33 / var29 * (var33 > 0.0F ? var28.up() : var28.down());
      }

      if (!var9) {
         var25 += this.gaze * 0.25F;
      }

      if (this.rollWeight > 0.001F) {
         float[] var30 = this.rollPupil(girl, var28);
         var25 += (var30[0] - var25) * this.rollWeight;
         var13 += (var30[1] - var13) * this.rollWeight;
         float var32 = Math.max(var28.up(), rollUp(girl, var28) * this.rollWeight);
         this.pupilX = approach(this.pupilX, class_3532.method_15363(var25, -var28.x(), var28.x()), dt, 1.6F);
         this.pupilY = approach(this.pupilY, class_3532.method_15363(var13, -var28.down(), var32), dt, 1.6F);
      } else {
         this.pupilX = approach(this.pupilX, class_3532.method_15363(var25, -var28.x(), var28.x()), dt, 2.2F);
         this.pupilY = approach(this.pupilY, class_3532.method_15363(var13, -var28.down(), var28.up()), dt, 2.2F);
      }
   }

   private float nearLookDown(GirlEntity girl) {
      if (!girl.isLyingInBed() && !girl.method_24345() && !girl.method_6172() && !girl.hasRider() && !girl.method_6113()) {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1687 == null) {
            return 0.0F;
         } else {
            class_1657 var3 = var2.field_1687.method_18460(girl, 2.0);
            if (var3 != null && var3.method_5805()) {
               double var4 = var3.method_23317() - girl.method_23317();
               double var6 = var3.method_23321() - girl.method_23321();
               double var8 = Math.sqrt(var4 * var4 + var6 * var6);
               if (var8 > 2.0) {
                  return 0.0F;
               } else {
                  float var10 = (float)(class_3532.method_15349(var6, var4) * (180.0 / Math.PI) - 90.0);
                  if (Math.abs(class_3532.method_15393(var10 - girl.field_6283)) > 100.0F) {
                     return 0.0F;
                  } else {
                     double var11 = girl.method_23320() - (var3.method_23318() + var3.method_5751());
                     if (var11 <= 0.0) {
                        return 0.0F;
                     } else {
                        float var13 = (float)(class_3532.method_15349(var11, Math.max(0.2, var8)) * (180.0 / Math.PI));
                        float var14 = (float)class_3532.method_15350((2.0 - var8) / 1.0, 0.0, 1.0);
                        return Math.min(12.0F, var13 * 0.45F) * var14;
                     }
                  }
               }
            } else {
               return 0.0F;
            }
         }
      } else {
         return 0.0F;
      }
   }

   private void tickTouchGlance(GirlEntity girl, float dt) {
      if (!dH.isActiveFor(girl.method_5628())) {
         this.touchGlanceLeft = 0.0F;
      } else if (this.touchGlanceLeft > 0.0F) {
         this.touchGlanceLeft -= dt;
      } else {
         this.touchGlanceIn -= dt;
         if (this.touchGlanceIn <= 0.0F) {
            this.touchGlanceLeft = 30.0F + this.nextFloat() * 50.0F;
            this.touchGlanceIn = 60.0F + this.nextFloat() * 140.0F;
         }
      }
   }

   private FaceAnimator.LookTarget gazeTarget(GirlEntity girl, FaceEmotion visible) {
      if (Gn.rigShown(girl) || GW.rigShown(girl)) {
         return null;
      } else if (!visible.ownsHead() && !girl.isLyingInBed() && !girl.hasRider() && !tP.clipOwnsHead(girl)) {
         class_310 var3 = class_310.method_1551();
         if (var3.field_1687 == null) {
            return null;
         } else if (!dH.isActiveFor(girl.method_5628())) {
            class_1657 var4 = menuPlayer(girl, var3);
            if (var4 != null) {
               return new FaceAnimator.LookTarget(var4.method_19538().method_1031(0.0, var4.method_5751() * 0.95, 0.0), true);
            } else {
               int var5 = girl.getGazeEntityId();
               if (var5 != 0) {
                  class_1297 var6 = var3.field_1687.method_8469(var5);
                  if (var6 != null && var6.method_5805() && var6.method_5858(girl) < 1600.0) {
                     return new FaceAnimator.LookTarget(var6.method_19538().method_1031(0.0, var6.method_5751() * 0.9, 0.0), true);
                  }
               }

               if (girl.isAlwaysLookingAtOwner() || girl.isWatchingNearbyOwner()) {
                  class_1657 var9 = nearbyOwner(girl);
                  if (var9 != null) {
                     return new FaceAnimator.LookTarget(var9.method_19538().method_1031(0.0, var9.method_5751() * 0.95, 0.0), true);
                  }
               }

               Optional var10 = girl.getGazePoint();
               if (var10.isPresent()) {
                  class_2338 var7 = (class_2338)var10.get();
                  class_243 var8 = new class_243(var7.method_10263() + 0.5, var7.method_10264() + 0.5, var7.method_10260() + 0.5);
                  if (var8.method_1025(girl.method_19538()) < 576.0) {
                     return new FaceAnimator.LookTarget(var8, true);
                  }
               }

               return null;
            }
         } else {
            return !(this.touchGlanceLeft <= 0.0F) && !girl.isTouchPoseActive() && var3.field_1724 != null
               ? new FaceAnimator.LookTarget(var3.field_1724.method_19538().method_1031(0.0, var3.field_1724.method_5751() * 0.95, 0.0), false)
               : null;
         }
      } else {
         return null;
      }
   }

   private void updateBody(FaceEmotion visible, float dt, float pace, float expressive) {
      float var5 = 0.0F;
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      switch (visible) {
         case FEAR:
            var5 = 28.0F;
            var6 = -16.0F;
            var7 = 3.0F;
            var8 = -0.35F;
            break;
         case ANGRY:
            var5 = 22.0F;
            var6 = -12.0F;
            var7 = -1.5F;
            var8 = 0.35F;
            break;
         case SURPRISE:
            var5 = -16.0F;
            var6 = 10.0F;
            var7 = -2.5F;
            var8 = 0.5F;
            break;
         case THOUGHTFUL:
            var5 = 8.0F;
            var6 = -4.0F;
            var8 = -0.2F;
            break;
         case SAD:
            var5 = 34.0F;
            var7 = 4.5F;
            var8 = -0.55F;
            break;
         case LAUGH:
            var5 = -10.0F;
            var6 = 6.0F;
            var7 = -1.5F;
            var8 = 0.75F;
            break;
         case HAPPY:
         case FLIRT:
         case SLY_GAZE:
            var5 = -7.0F;
            var6 = 4.0F;
            var8 = 0.55F;
            break;
         case SQUINT_STRONG:
            var5 = 10.0F;
            var6 = -8.0F;
            var7 = -1.0F;
            var8 = 0.15F;
            break;
         case EYE_ROLL:
            var5 = 14.0F;
            var6 = 2.0F;
            var7 = 1.0F;
            var8 = -0.25F;
            break;
         case SLEEP:
            var5 = 26.0F;
            var7 = 2.0F;
      }

      this.earDroop = approach(this.earDroop, var5 * expressive, dt, 3.2F * pace * 1.4F);
      this.earSpread = approach(this.earSpread, var6 * expressive, dt, 3.2F * pace * 1.4F);
      this.posture = approach(this.posture, var7 * expressive, dt, 6.5F * pace);
      this.tailMood = approach(this.tailMood, var8 * expressive, dt, 6.5F * pace);
   }

   private static class_1657 menuPlayer(GirlEntity girl, class_310 mc) {
      class_1657 var2 = nearbyPlayer(girl, mc);
      if (var2 == null) {
         return null;
      } else if (mc.field_1755 instanceof iX var3 && var3.entityId() == girl.method_5628()) {
         return var2;
      } else {
         return mc.field_1755 instanceof hB var5 && var5.entityId() == girl.method_5628() ? var2 : null;
      }
   }

   private static class_1657 nearbyPlayer(GirlEntity girl, class_310 mc) {
      class_746 var2 = mc.field_1724;
      return var2 != null && var2.method_5805() && !(var2.method_5858(girl) > 144.0) ? var2 : null;
   }

   private static class_1657 nearbyOwner(GirlEntity girl) {
      return girl.method_35057() instanceof class_1657 var1 && var1.method_5805() && !(var1.method_5858(girl) > 144.0) ? var1 : null;
   }

   private float nextFloat() {
      this.rng = this.rng * 1103515245 + 12345;
      return (this.rng >>> 8 & 16777215) / 1.6777216E7F;
   }

   private static float safePace(FaceTemperament mood) {
      return 1.0F / Math.max(0.2F, mood.pace());
   }

   private static float approach(float value, float target, float dt, float tau) {
      if (tau <= 0.0F) {
         return target;
      } else {
         float var4 = 1.0F - (float)Math.exp(-dt / tau);
         return value + (target - value) * var4;
      }
   }

   private static float smooth(float x) {
      x = class_3532.method_15363(x, 0.0F, 1.0F);
      return x * x * (3.0F - 2.0F * x);
   }

   public FaceEmotion shownEmotion() {
      return this.flashLeft > 0.0F ? this.flash : this.shown;
   }

   public float squintDeg(float slant, boolean left) {
      float var3 = this.squint + this.browTilt;
      return var3 * (1.0F + (left ? this.asymmetry : -this.asymmetry)) + slant + this.winceSquint();
   }

   public float squintDeg() {
      return this.squint + this.browTilt + this.winceSquint();
   }

   public float browTiltDeg() {
      return this.browTilt + this.wince() * 7.0F;
   }

   private float winceSquint() {
      return this.wince() * 11.0F;
   }

   public float browLift() {
      return this.browLift;
   }

   public float browLiftLeft() {
      return this.browLift * (1.0F + this.browSkew);
   }

   public float browLiftRight() {
      return this.browLift * (1.0F - this.browSkew);
   }

   public float blush() {
      return this.blush;
   }

   public float tears() {
      return this.tears;
   }

   public float shut() {
      return this.shut;
   }

   public MouthShape mouth() {
      return this.mouth;
   }

   public float blink() {
      if (this.blinkLeft <= 0.0F) {
         return this.malfunctionBlink;
      } else {
         float var1 = 6.2F - this.blinkLeft;
         if (var1 < 2.0F) {
            return Math.max(this.malfunctionBlink, smooth(var1 / 2.0F));
         } else {
            var1 -= 2.0F;
            if (var1 < 1.2F) {
               return 1.0F;
            } else {
               var1--;
               return Math.max(this.malfunctionBlink, smooth(1.0F - var1 / 3.0F));
            }
         }
      }
   }

   public boolean isFlirtyBlinking() {
      return this.flirtyBlinkActive;
   }

   public float malfunctionBlink() {
      return this.malfunctionBlink;
   }

   public float touchSquint() {
      return this.touchSquint;
   }

   public float strongSquint() {
      return this.strongSquint;
   }

   public float rollLid() {
      return this.rollLid;
   }

   private void updateStrongSquint(FaceEmotion visible, float dt) {
      boolean var3 = visible == FaceEmotion.SQUINT_STRONG || visible == FaceEmotion.SLY_GAZE;
      this.strongSquint = approach(this.strongSquint, var3 ? 1.0F : 0.0F, dt, 3.5F);
      if (visible == FaceEmotion.EYE_ROLL) {
         this.rollTime = Float.isNaN(this.rollTime) ? 0.0F : this.rollTime + dt;
      } else {
         this.rollTime = Float.NaN;
      }

      float var4 = Float.isNaN(this.rollTime) ? -1.0F : this.rollTime;
      float var5 = var4 < 0.0F ? 0.0F : (var4 < 27.0F ? 1.0F : 1.0F - smooth((var4 - 27.0F) / 11.0F));
      this.rollWeight = approach(this.rollWeight, var5, dt, 1.2F);
      float var6 = var4 < 0.0F ? 0.0F : smooth(var4 / 4.0F) * (var4 < 27.0F ? 1.0F : 1.0F - smooth((var4 - 27.0F) / 11.0F) * 0.6F);
      this.rollLid = approach(this.rollLid, var6 * 0.22F, dt, 1.4F);
   }

   private float[] rollPupil(GirlEntity girl, zW reach) {
      float var3 = Float.isNaN(this.rollTime) ? 38.0F : this.rollTime;
      float var4 = (girl.method_5628() & 1) == 0 ? 1.0F : -1.0F;
      float var5 = rollUp(girl, reach);
      float var6;
      float var7;
      if (var3 < 5.0F) {
         float var8 = smooth(var3 / 5.0F);
         var6 = -var4 * 0.5F * var8;
         var7 = var5 * 0.55F * var8;
      } else if (var3 < 15.0F) {
         float var10 = smooth((var3 - 5.0F) / 10.0F);
         float var9 = (float) Math.PI * var10;
         var6 = -var4 * 0.5F * (float)Math.cos(var9);
         var7 = var5 * (0.55F + 0.45F * (float)Math.sin(var9));
      } else {
         var6 = var4 * 0.5F;
         var7 = var5 * 0.75F;
      }

      return new float[]{var6 * reach.x(), var7};
   }

   private static float rollUp(GirlEntity girl, zW reach) {
      if (!girl.hasEyelids()) {
         return 0.0F;
      } else {
         float var2 = girl.getEyelidCloseScale() >= 2.0F ? 0.18F : 0.08F;
         return Math.min(var2, Math.max(reach.up(), reach.down() * 0.65F));
      }
   }

   public boolean squintsLeft() {
      return (this.squintMask & 1) != 0;
   }

   public boolean squintsRight() {
      return (this.squintMask & 2) != 0;
   }

   public float pupilX() {
      return this.pupilX;
   }

   public float pupilY() {
      return this.pupilY;
   }

   public float pupilDilation() {
      return this.pupilDilation * (1.0F - 0.45F * this.despair);
   }

   public int pupilFrame() {
      return zV.frame(Math.round(this.pupilDilation * 100.0F));
   }

   public float earDroopDeg() {
      return this.earDroop + this.wince() * 26.0F;
   }

   public float earSpreadDeg() {
      return this.earSpread + this.wince() * -20.0F;
   }

   public float postureDeg() {
      return this.posture;
   }

   public float tailMood() {
      return class_3532.method_15363(this.tailMood + this.wince() * -0.7F, -1.5F, 1.5F);
   }

   public float consumeHeadYaw() {
      float var1 = this.appliedHeadYaw;
      this.appliedHeadYaw = this.headYawDeg();
      return var1;
   }

   public float consumeHeadPitch() {
      float var1 = this.appliedHeadPitch;
      this.appliedHeadPitch = this.headPitchDeg();
      return var1;
   }

   public float consumeEar(boolean left, boolean axisZ, float value) {
      if (left) {
         if (axisZ) {
            float var7 = this.appliedEarLeftZ;
            this.appliedEarLeftZ = value;
            return var7;
         } else {
            float var6 = this.appliedEarLeftX;
            this.appliedEarLeftX = value;
            return var6;
         }
      } else if (axisZ) {
         float var5 = this.appliedEarRightZ;
         this.appliedEarRightZ = value;
         return var5;
      } else {
         float var4 = this.appliedEarRightX;
         this.appliedEarRightX = value;
         return var4;
      }
   }

   public float consumePosture() {
      float var1 = this.appliedPosture;
      this.appliedPosture = this.posture;
      return var1;
   }

   public float headYawDeg() {
      return this.lookYaw + this.wince() * 4.5F * this.winceSide;
   }

   public float headPitchDeg() {
      return this.lookPitch + this.wince() * 6.5F;
   }

   private record LookTarget(class_243 position, boolean turnsHead) {
   }
}
