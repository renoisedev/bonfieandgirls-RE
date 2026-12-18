package ru.bonfiemod.entity.face;

public enum MouthShape {
   NEUTRAL(null),
   SMILE("mouth_emo_smile"),
   GRIN("mouth_emo_grin"),
   SAD("mouth_emo_sad"),
   TIGHT("mouth_emo_tight"),
   OPEN("mouth_emo_open");

   private final String bone;

   private MouthShape(String var3) {
      this.bone = var3;
   }

   public String bone() {
      return this.bone;
   }

   public static String[] bones() {
      MouthShape[] var0 = values();
      int var1 = 0;

      for (MouthShape var5 : var0) {
         if (var5.bone != null) {
            var1++;
         }
      }

      String[] var8 = new String[var1];
      int var9 = 0;

      for (MouthShape var7 : var0) {
         if (var7.bone != null) {
            var8[var9++] = var7.bone;
         }
      }

      return var8;
   }
}
