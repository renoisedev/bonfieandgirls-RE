package ru.bonfiemod.entity.face;

public enum GoldieEyeState {
   DOTS("EyeWhiteDots"),
   CROSS("EyeWhiteCross"),
   HEART("EyeWhiteHeart");

   private final String bone;
   private static final int PERIOD = 140;
   private static final int DARK_TICKS = 3;
   private static final int GAP_TICKS = 4;

   private GoldieEyeState(String var3) {
      this.bone = var3;
   }

   public String bone() {
      return this.bone;
   }

   public static GoldieEyeState of(boolean hurt, FaceEmotion emotion) {
      return of(hurt, emotion, false);
   }

   public static GoldieEyeState of(boolean hurt, FaceEmotion emotion, boolean blushing) {
      if (!hurt && emotion != FaceEmotion.ANGRY) {
         return switch (emotion) {
            case FLIRT, KISS, PET, BLUSH, SLY_GAZE -> HEART;
            case SAD, FEAR -> DOTS;
            default -> blushing ? HEART : DOTS;
         };
      } else {
         return CROSS;
      }
   }

   public static boolean lampLit(int age, int seed) {
      int var2 = Math.floorMod(age + Math.floorMod(seed, 140), 140);
      if (var2 < 3) {
         return false;
      } else {
         boolean var3 = Math.floorMod((age + seed) / 140, 4) == 0;
         return !var3 || var2 < 7 || var2 >= 10;
      }
   }
}
