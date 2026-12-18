package ru.bonfiemod.obf;
import ru.bonfiemod.obf.Ef;
import ru.bonfiemod.obf.GirlEntity;

public final class Eg {
   static final float MOOD_WEIGHT = 0.6F;
   static final float AFFECTION_WEIGHT = 0.4F;

   public static float of(float mood, float affection) {
      float var2 = mood * 0.6F + affection * 0.4F;
      return clamp(var2 * 2.0F - 100.0F);
   }

   public static String promptLine(GirlEntity girlEntity) {
        float f = Eg.of(girlEntity);
        return ("emotional_temperature: " + ((int)Math.round(f)) + " (from -100 to +100). " + (Eg.guidance(Eg.band(f))));
    }

   Eg() {
   }

   static float clamp(float v) {
      return Math.max(-100.0F, Math.min(100.0F, v));
   }

   public static float of(GirlEntity girl) {
      return of(girl.getMood(), girl.getAffection());
   }

   public static Ef band(float et) {
      if (et >= 80.0F) {
         return Ef.LOVING;
      } else if (et >= 40.0F) {
         return Ef.HAPPY;
      } else if (et >= 0.0F) {
         return Ef.NEUTRAL;
      } else if (et >= -40.0F) {
         return Ef.SAD;
      } else {
         return et >= -80.0F ? Ef.UPSET : Ef.CRITICAL;
      }
   }

   public static Ef bandOf(GirlEntity girl) {
      return band(of(girl));
   }

   static String guidance(Ef band) {
      return switch (band) {
         case LOVING -> "You are overflowing with love right now: answer tenderly and playfully, compliment him, let the warmth show.";
         case HAPPY -> "You are happy: answer warmly and positively, take part in the conversation, offer things of your own.";
         case NEUTRAL -> "You are calm but not enthusiastic: answer plainly and briefly, without warmth you do not feel.";
         case SAD -> "You are sad: keep your answers short and quiet, you may complain a little, do not start anything of your own.";
         case UPSET -> "You are hurt and cross: answer curtly, allow yourself irony, do not pretend everything is fine.";
         case CRITICAL -> "You do not want to talk at all. One short line, no more.";
      };
   }
}
