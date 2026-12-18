package ru.bonfiemod.entity.face;

public enum GoldieMouth {
   DEFAULT("Defoult_mouth"),
   SMILE("Smile"),
   JOY("Defoult_mouthJoy"),
   SAD("Defoult_mouthSad"),
   TALK("Talk1");

   private final String bone;

   private GoldieMouth(String var3) {
      this.bone = var3;
   }

   public String bone() {
      return this.bone;
   }

   public static GoldieMouth of(FaceEmotion emotion, boolean hurt, int talkFrame) {
      if (emotion == FaceEmotion.KISS) {
         return TALK;
      } else if (talkFrame > 0) {
         return TALK;
      } else if (!hurt && emotion != FaceEmotion.ANGRY) {
         return switch (emotion) {
            case HAPPY, FLIRT, PET, WINK, BLUSH, SLY_GAZE -> SMILE;
            case LAUGH -> JOY;
            case SURPRISE, FEAR -> TALK;
            case SAD -> SAD;
            default -> DEFAULT;
         };
      } else {
         return SAD;
      }
   }

   public static GoldieMouth of(FaceEmotion emotion, boolean hurt, int talkFrame, boolean blushing) {
      GoldieMouth var4 = of(emotion, hurt, talkFrame);
      return blushing && var4 == DEFAULT ? SMILE : var4;
   }
}
