package ru.bonfiemod.entity.face;

public enum FaceEmotion {
   NEUTRAL(0.0F, 0.0F, 0.0F, MouthShape.NEUTRAL, 0.0F, 0.0F),
   HAPPY(4.0F, -2.0F, 0.15F, MouthShape.SMILE, 0.0F, 0.0F),
   SAD(6.0F, -9.0F, -0.15F, MouthShape.SAD, 0.0F, 4.0F),
   LAUGH(9.0F, -4.0F, 0.25F, MouthShape.GRIN, 0.0F, -2.0F),
   WINK(0.0F, -3.0F, 0.1F, MouthShape.SMILE, 0.0F, 0.0F),
   BLUSH(3.0F, -2.0F, 0.0F, MouthShape.SMILE, 0.35F, 2.0F),
   FLIRT(7.0F, -3.0F, 0.1F, MouthShape.SMILE, 0.2F, 0.0F),
   FEAR(-2.0F, -6.0F, 0.3F, MouthShape.OPEN, 0.0F, 0.0F),
   PET(0.0F, -2.0F, 0.1F, MouthShape.SMILE, 0.0F, 0.0F),
   SLEEP(0.0F, 0.0F, 0.0F, MouthShape.NEUTRAL, 0.0F, 3.0F),
   KISS(4.0F, -2.0F, 0.0F, MouthShape.NEUTRAL, 0.0F, 0.0F),
   ANGRY(7.0F, 10.0F, -0.2F, MouthShape.TIGHT, 0.0F, 0.0F),
   SURPRISE(-5.0F, -10.0F, 0.35F, MouthShape.OPEN, 0.0F, -3.0F),
   THOUGHTFUL(3.0F, 4.0F, 0.05F, MouthShape.NEUTRAL, 0.5F, -2.0F),
   SQUINT_STRONG(9.0F, 6.0F, -0.1F, MouthShape.TIGHT, 0.0F, -1.0F),
   EYE_ROLL(0.0F, -4.0F, 0.2F, MouthShape.TIGHT, 0.0F, -6.0F),
   SLY_GAZE(7.0F, -2.0F, 0.05F, MouthShape.SMILE, 0.0F, 1.0F);

   private final float squintDeg;
   private final float browTiltDeg;
   private final float browLift;
   private final MouthShape mouth;
   private final float gazeAside;
   private final float headPitchDeg;
   public static final int EMOTION_TEST_TICKS = 120;
   private static final FaceEmotion[] BY_INDEX = values();

   private FaceEmotion(float var3, float var4, float var5, MouthShape var6, float var7, float var8) {
      this.squintDeg = var3;
      this.browTiltDeg = var4;
      this.browLift = var5;
      this.mouth = var6;
      this.gazeAside = var7;
      this.headPitchDeg = var8;
   }

   public float squintDeg() {
      return this.squintDeg;
   }

   public float browTiltDeg() {
      return this.browTiltDeg;
   }

   public float browLift() {
      return this.browLift;
   }

   public MouthShape mouth() {
      return this.mouth;
   }

   public float gazeAside() {
      return this.gazeAside;
   }

   public float headPitchDeg() {
      return this.headPitchDeg;
   }

   public boolean shutsEyes() {
      return this == SLEEP || this == PET;
   }

   public boolean ownsHead() {
      return this == SLEEP || this == KISS;
   }

   public boolean isImmediate() {
      return this == KISS || this == PET || this == SLEEP || this == FEAR || this == WINK;
   }

   public static FaceEmotion byIndex(int index) {
      return index >= 0 && index < BY_INDEX.length ? BY_INDEX[index] : NEUTRAL;
   }
}
