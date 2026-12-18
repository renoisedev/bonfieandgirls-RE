package ru.bonfiemod.obf;

import ru.bonfiemod.entity.face.FaceEmotion;

public final class sq {
   public static volatile sp concert = girl -> null;
   public static volatile sp face = girl -> null;

   private static si key(GirlEntity girl) {
      si var1 = face.faceOf(girl);
      return var1 != null ? var1 : concert.faceOf(girl);
   }

   public static boolean talking(GirlEntity girl, boolean own) {
      si var2 = key(girl);
      return var2 == null ? own : var2.talk;
   }

   public static int blush(GirlEntity girl, int own) {
      si var2 = key(girl);
      return var2 == null ? own : var2.blush;
   }

   private sq() {
   }

   public static FaceEmotion emotion(GirlEntity girl, FaceEmotion own) {
      si var2 = key(girl);
      if (var2 == null) {
         return own;
      } else {
         try {
            return FaceEmotion.valueOf(var2.emotion);
         } catch (IllegalArgumentException var4) {
            return own;
         }
      }
   }
}
