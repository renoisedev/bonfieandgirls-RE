package ru.bonfiemod.obf;

import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_3218;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.mood.MoodReason;

public final class Ed {
   private static final int DECAY_CHECK_INTERVAL = 200;
   public static final float TASK_REFUSE = 30.0F;
   private static final float WALK_BLUSH_CHANCE = 0.1F;
   private static final float THUNDER_MOOD_DECAY = 1.1F;
   private static final float COMFORT_SPAN = 10.0F;
   private static final float BASELINE_BASE = 25.0F;
   public static final float MAX = 100.0F;
   public static final float LOW_MOOD_THRESHOLD = 25.0F;
   public static final float SLEEP_REFUSE_AFFECTION = 50.0F;
   public static final float HIGH_MOOD_THRESHOLD = 70.0F;
   public static final float SAD_MOOD = 50.0F;
   private static final float RAIN_MOOD_DECAY = 0.5F;
   private static final int WALK_BLUSH_CHECK_INTERVAL = 100;
   private static final float MOOD_DECAY = 0.35F;
   private static final float BASELINE_PER_AFFECTION = 0.55F;
   public static final float DESPAIR = 10.0F;
   private static final float RECOVERY = 0.5F;
   private static final String[] SAD_LINES = new String[]{
      "bonfie.mood_system.1", "bonfie.mood_system.2", "bonfie.mood_system.3", "bonfie.mood_system.4", "bonfie.mood_system.5"
   };
   private static final int DECAY_GRACE_TICKS = 6000;
   public static final float MIN = 0.0F;

   private Ed() {
   }

   public static boolean refusesTasks(GirlEntity b) {
      return b.getMood() < 30.0F && b.getAffection() < 30.0F;
   }

   private static void tickWalkBlush(GirlEntity bonfie) {
      if (bonfie.field_6012 % 100 == 0) {
         if (!bonfie.isHeldStill() && !bonfie.method_24345() && !bonfie.method_6172() && !bonfie.isLyingInBed() && !bonfie.isStormScared()) {
            double var1 = bonfie.method_18798().field_1352;
            double var3 = bonfie.method_18798().field_1350;
            boolean var5 = var1 * var1 + var3 * var3 > 0.003;
            if (var5) {
               class_1309 var6 = bonfie.method_35057();
               if (var6 != null && !(bonfie.method_5858(var6) > 64.0)) {
                  if (bonfie.method_6051().method_43057() < 0.1F) {
                     bonfie.triggerBlushFace(60);
                  }
               }
            }
         }
      }
   }

   public static void decayMood(GirlEntity bonfie, float amount) {
      if (!bonfie.isMoodDecayFrozen()) {
         bonfie.setMood(clamp(bonfie.getMood() - amount));
      }
   }

   public static void decayAffection(GirlEntity bonfie, float amount) {
      if (!bonfie.isMoodDecayFrozen()) {
         bonfie.setAffection(clamp(bonfie.getAffection() - amount));
      }
   }

   public static float getWorkEfficiencyMultiplier(GirlEntity bonfie) {
      float var1 = bonfie.getMood();
      if (var1 >= 70.0F) {
         return 1.5F;
      } else if (var1 >= 50.0F) {
         return 1.0F;
      } else {
         return var1 > 25.0F ? 0.75F : 0.6F;
      }
   }

   public static void onStoryInteraction(GirlEntity bonfie, float affectionBase, float moodGain) {
      bonfie.markInteraction();
      bonfie.getRelationship().addStory(affectionBase);
      bonfie.setMood(clamp(bonfie.getMood() + moodGain));
   }

   public static void onAffectionateInteraction(GirlEntity bonfie, float affectionGain, float moodGain) {
      bonfie.markInteraction();
      bonfie.onCareReceived();
      bonfie.setAffection(clamp(bonfie.getAffection() + affectionGain));
      bonfie.setMood(clamp(bonfie.getMood() + moodGain));
      bonfie.getRelationship().checkStageUp();
   }

   public static boolean malfunctioning(GirlEntity b) {
      return b.getMood() <= 0.0F && b.getAffection() <= 0.0F;
   }

   public static boolean despairs(GirlEntity b) {
      return b.getMood() < 10.0F && b.getAffection() < 10.0F;
   }

   private static float clamp(float value) {
      return Math.max(0.0F, Math.min(100.0F, value));
   }

   private static void applyThresholdEffects(GirlEntity bonfie) {
      float var1 = bonfie.getMood();
      if (bonfie.field_6012 % 20 == 0) {
         if (var1 >= 70.0F) {
            bonfie.method_6092(new class_1293(class_1294.field_5904, 40, 0, true, false));
            bonfie.method_6092(new class_1293(class_1294.field_5924, 40, 0, true, false));
         } else if (var1 <= 25.0F) {
            bonfie.method_6092(new class_1293(class_1294.field_5909, 40, 0, true, false));
            bonfie.method_6092(new class_1293(class_1294.field_5911, 40, 0, true, false));
            if (bonfie.field_6012 % 800 == 0 && !despairs(bonfie)) {
               bonfie.requestAction("cry");
            }
         }
      }
   }

   public static float moodBaseline(GirlEntity bonfie) {
      float var1 = 25.0F + bonfie.getAffection() * 0.55F;
      return clamp(var1 + comfort(bonfie) * 10.0F);
   }

   public static void onPositiveInteraction(GirlEntity bonfie, float moodGain) {
      bonfie.markInteraction();
      bonfie.setMood(clamp(bonfie.getMood() + moodGain));
   }

   private static float comfort(GirlEntity bonfie) {
      float var1 = 0.0F;
      int var2 = 0;
      var1 += bonfie.method_6032() / bonfie.method_6063() * 2.0F - 1.0F;
      var2++;
      var1 += bonfie.getHomePos().isPresent() ? 0.5F : -0.5F;
      var2++;
      if (bonfie.method_37908() instanceof class_3218 var3) {
         boolean var9 = !var3.method_8390(GirlEntity.class, bonfie.method_5829().method_1014(12.0), g -> g != bonfie && g.method_5805() && g.method_6181())
            .isEmpty();
         var1 += var9 ? 0.5F : 0.0F;
         var2++;
      }

      return var2 == 0 ? 0.0F : Math.max(-1.0F, Math.min(1.0F, var1 / var2));
   }

   public static boolean isSad(GirlEntity bonfie) {
      return bonfie.getMood() <= 25.0F;
   }

   public static boolean refusesSleep(GirlEntity b) {
      return b.getAffection() < 50.0F;
   }

   public static boolean isHappy(GirlEntity bonfie) {
      return bonfie.getMood() >= 70.0F;
   }

   private static void tickSadPleas(GirlEntity bonfie) {
      if (bonfie.field_6012 % 1200 == 0 && bonfie.method_6051().method_43048(2) == 0) {
         MoodReason var1 = bonfie.getMoodReason();
         if (var1 != MoodReason.NONE && !var1.isGood()) {
            bonfie.speakToOwner(var1.lineKey(ci.girlId(bonfie)), 800, SpeechPriority.AMBIENT);
         } else {
            bonfie.speakAmbient("mood/sad", SAD_LINES, 800);
         }
      }
   }

   public static void tick(GirlEntity bonfie) {
      int var1 = 200 * bonfie.legendaryMultiplier();
      if (bonfie.field_6012 % var1 == 0 && bonfie.field_6012 > 0) {
         float var2 = moodBaseline(bonfie);
         float var3 = bonfie.getMood();
         if (var3 > var2 && bonfie.ticksSinceInteraction() > 6000) {
            decayMood(bonfie, Math.min(0.35F, var3 - var2));
            bonfie.setMoodReason(MoodReason.LONELY);
         } else if (var3 < var2) {
            bonfie.setMood(clamp(var3 + Math.min(0.5F, var2 - var3)));
         }
      }

      bonfie.getRelationship().tick();
      if (bonfie.field_6012 % var1 == 0
         && bonfie.field_6012 > 0
         && bonfie.ticksSinceInteraction() > 6000
         && bonfie.method_37908().method_8419()
         && bonfie.method_37908().method_8311(bonfie.method_24515())) {
         boolean var4 = bonfie.method_37908().method_8546();
         decayMood(bonfie, var4 ? 1.1F : 0.5F);
         bonfie.setMoodReason(var4 ? MoodReason.STORM : MoodReason.RAIN);
      }

      if (bonfie.field_6012 % 1600 == 0 && bonfie.getMood() >= 90.0F) {
         bonfie.requestAction("laugh");
      }

      if (bonfie.getMood() < 50.0F) {
         tickSadPleas(bonfie);
      }

      tickWalkBlush(bonfie);
      applyThresholdEffects(bonfie);
   }
}
